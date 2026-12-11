package com.yuyin.live.ui.wall.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnConfessionWallCommentModel;
import com.reslibrarytwo.model.HnConfessionWallDetailModel;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnWallAddCommModel;
import com.reslibrarytwo.model.HnWallModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.wall.adapter.HnConfessionWallCommentAdapter;
import com.yuyin.live.biz.HnWallBiz;
import com.yuyin.live.ui.community.dialog.HnCommentInputDialog;
import com.yuyin.live.ui.wall.dialog.HnConfessionWallReportDialog;
import com.yuyin.live.ui.wall.dialog.HnConfessionWallReportOtherDialog;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.utils.OnTextSendListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class HnConfessionWallDetailActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvChatMsg)
    TextView mTvChatMsg;
    @BindView(R.id.mTvSend)
    TextView mTvSend;

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;


    private ViewHolder mHolder;
    private HnCommentInputDialog mInputTextDialog;
    private HnWallModel.DBean.ListBean mBean;
    private String mWallId;
    private HnWallBiz mWallBiz;
    private String mAtUserCommId = "-1", mReplyId = "0";//回复
    private HnConfessionWallCommentAdapter mAdapter;
    private List<HnConfessionWallCommentModel.DBean.ListBean> mData = new ArrayList<>();
    private int mPage = 1;
    private CountDownTimer mCountDownTimer;

    public static void luncher(Activity activity, HnWallModel.DBean.ListBean bean, String id) {
        activity.startActivity(new Intent(activity, HnConfessionWallDetailActivity.class)
                .putExtra("bean", bean)
                .putExtra("id", id));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_comfession_wall_detail;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setMainColorTitleBar();
        mBean = getIntent().getParcelableExtra("bean");
        mWallId = getIntent().getStringExtra("id");
        setShowBack(true);
        setShowSubTitle(true);
        setSubLeftDrawable(R.drawable.icon_wall_report);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mBean == null) return;
                HnConfessionWallReportDialog.newInstance(mWallId).setOnItemClickListener(new HnConfessionWallReportDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String skillId) {
                        HnConfessionWallReportOtherDialog.getInstance(mWallId).show(getSupportFragmentManager(), "");
                    }
                }).show(getSupportFragmentManager(), "");
            }
        });
        setTitle("表白详情");
        mWallBiz = new HnWallBiz(this);
        mWallBiz.setListener(this);
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        initAdapter();
        initListener();

    }

    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getCommData();
                mWallBiz.getWallDetail(mWallId, true);
            }
        });
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage = mPage + 1;
                getCommData();
            }
        });
    }

    private void initAdapter() {
        mAdapter = new HnConfessionWallCommentAdapter(mData);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);

        View head = LayoutInflater.from(this).inflate(R.layout.layout_head_confession_wall, null);
        mHolder = new ViewHolder(head);
        mAdapter.addHeaderView(head);
        mHolder.mIvSendHead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mBean == null) return;
                HnUserHomeActivity.luncher(HnConfessionWallDetailActivity.this, mBean.getUser_id());
            }
        });
        mHolder.mIvToHead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mBean == null) return;
                HnUserHomeActivity.luncher(HnConfessionWallDetailActivity.this, mBean.getGet_user_id());
            }
        });
        mHolder.mTvComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mBean == null) return;
                mAtUserCommId = "-1";
                if (mInputTextDialog != null)
                    mInputTextDialog.setHintText("输入评论内容", false);
                showInputMsgDialog();
            }
        });
        mHolder.mTvLike.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mBean == null) return;
                mWallBiz.getWallLike(mBean.getLove_wall_id(), mBean.getMy_like_flg(), -1);
            }
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                switch (view.getId()) {
                    case R.id.mIvImag:
                        HnUserHomeActivity.luncher(HnConfessionWallDetailActivity.this, mData.get(position).getUser_id());
                        break;
                    case R.id.mTvDelete:
                        if (position < mData.size() && HnUserControl.getInstance().getUserInfo().getUser_id().equals(mData.get(position).getUser_id())) {
                            CommDialog.newInstance(HnConfessionWallDetailActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {

                                }

                                @Override
                                public void rightClick() {
                                    if (mWallBiz != null)
                                        mWallBiz.deleteComm(mData.get(position).getLove_wall_reply_id(), position);
                                }
                            }).setContent(HnUiUtils.getString(R.string.community_delete_comment)).show();
                        }
                        break;
                    case R.id.mRlItem:
                        if (!"0".equals(mData.get(position).getLove_wall_reply_number())) {
                            HnConfessionWallCommActivity.luncher(HnConfessionWallDetailActivity.this,
                                    mData.get(position), mWallId);
                        } else {
                            atAtherUser(mData.get(position).getUser_id(),
                                    mData.get(position).getUser_nickname(),
                                    mData.get(position).getLove_wall_reply_id());
                        }
                        break;
                }
            }
        });
    }

    @Override
    public void getInitData() {
        if (mBean != null && !TextUtils.isEmpty(mBean.getLove_wall_id())) {
            setMessage();
            mWallBiz.getWallDetail(mWallId, false);
        } else {
            mWallBiz.getWallDetail(mWallId, true);
        }
        getCommData();

    }

    private void getCommData() {
        mWallBiz.getWallComment(mWallId, "0", mPage);
    }

    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog() {
        if (mInputTextDialog == null) initInputDialog();
        mInputTextDialog.setCommentText(mTvChatMsg.getText().toString());
        mInputTextDialog.show(getFragmentManager(), "commentInputDialog");
    }

    private void initInputDialog() {
        mInputTextDialog = HnCommentInputDialog.newInstance();
        mInputTextDialog.setmOnTextSendListener(new OnTextSendListener() {
            @Override
            public void onTextSend(String msg, boolean isDanmu) {
                if (isFinishing()) return;
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                if (mBean == null) return;
                if (!HnUserControl.getInstance().isHavePhone()) {
                    noBindPhone();
                    return;
                }
                if (mWallBiz != null) {
                    if (!TextUtils.isEmpty(mAtUserCommId) && !"-1".equals(mAtUserCommId)) {
                        mWallBiz.addComm(mReplyId, msg, mWallId, mAtUserCommId);
                    } else {
                        mWallBiz.addComm("0", msg, mWallId, null);
                    }

                }
            }

            @Override
            public void onTextMsg(String msg) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (TextUtils.isEmpty(msg)) {
                            mTvChatMsg.setText("");
                        } else {
                            try {
                                HnEmojiUtil.handlerEmojiText(mTvChatMsg, msg, HnConfessionWallDetailActivity.this, false);
                            } catch (Exception e) {
                            }
                        }
                        if (TextUtils.isEmpty(mTvChatMsg.getText().toString()))
                            mTvSend.setSelected(false);
                        else
                            mTvSend.setSelected(true);
                    }
                });
            }
        });
    }

    /**
     * AT他人显示弹窗
     *
     * @param mAtUserName
     */
    public void atAtherUser(String mAtCommentId, String mAtUserName, String replyId) {
        mAtUserCommId = mAtCommentId;
        mReplyId = replyId;
        if (mInputTextDialog == null) initInputDialog();
        if (mInputTextDialog != null)
            mInputTextDialog.setHintText("@" + mAtUserName, true);
        showInputMsgDialog();
    }

    private void noBindPhone() {
        HnBindPhoneHintActivity.luncher(HnConfessionWallDetailActivity.this, "绑定手机才能评论哦~");
    }


    @OnClick({R.id.mLlBottom, R.id.mTvSend})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSend:
                if (mWallBiz != null && !TextUtils.isEmpty(mTvChatMsg.getText().toString())) {
                    if (!TextUtils.isEmpty(mAtUserCommId) && !"-1".equals(mAtUserCommId)) {
                        mWallBiz.addComm(mReplyId, mTvChatMsg.getText().toString(), mWallId, mAtUserCommId);
                    } else {
                        mWallBiz.addComm("0", mTvChatMsg.getText().toString(), mWallId, null);
                    }
                    mTvChatMsg.setText("");
                }
                break;
            case R.id.mLlBottom:
                mAtUserCommId = "-1";
                if (mInputTextDialog != null)
                    mInputTextDialog.setHintText("输入评论内容", false);
                showInputMsgDialog();
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mWallBiz == null) return;
        if (mWallBiz.WallCommData.equals(type)) {
            closeRefresh(mRefresh);
            HnConfessionWallCommentModel model = (HnConfessionWallCommentModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                setEmpty();
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getList());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
                setEmpty();
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            }
        } else if (mWallBiz.WallDetail.equals(type)) {
            HnConfessionWallDetailModel model = (HnConfessionWallDetailModel) obj;
            if (model.getD() != null && !TextUtils.isEmpty(model.getD().getLove_wall_id())) {
                mBean = model.getD();
                if ("Y".equals(response)) {
                    setMessage();
                } else {
                    setCommentNum();
                    setLikeState();
                }


                try {
                    if (!TextUtils.isEmpty(mBean.getLove_wall_surplus_time()))
                        startCountDown(Long.parseLong(mBean.getLove_wall_surplus_time()));
                } catch (Exception e) {
                }
            }
        } else if (mWallBiz.WallLike.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            mBean.setMy_like_flg("Y".equals(mBean.getMy_like_flg()) ? "N" : "Y");
            mBean.setLove_wall_like_number(model.getD().getLove_wall_like_number());
            setLikeState();
        } else if (mWallBiz.WallCommDelete.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            int pos = Integer.parseInt(response);
            if (pos >= mData.size()) return;
            mBean.setLove_wall_comment_number(model.getD().getLove_wall_comment_number());
            mData.remove(pos);
            mAdapter.notifyDataSetChanged();
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.delete_success));
            setEmpty();
        } else if (mWallBiz.WallCommAdd.equals(type)) {
            HnWallAddCommModel model = (HnWallAddCommModel) obj;
            if (TextUtils.isEmpty(response) || "0".equals(response)) {
                mData.add(0, model.getD());
                mAdapter.notifyDataSetChanged();
                if (mRecycler != null && mData.size() > 0) mRecycler.scrollToPosition(0);
            } else {
                for (int i = 0; i < mData.size(); i++) {
                    if (mData.get(i).getLove_wall_reply_id().equals(response)) {
                        mData.get(i).setLove_wall_reply_number(Integer.parseInt(mData.get(i).getLove_wall_reply_number()) + 1 + "");
                        mData.get(i).setLast_user_id(HnUserControl.getInstance().getUserId());
                        mData.get(i).setLast_user_nickname(HnUserControl.getInstance().getUserName());
                        mData.get(i).setLove_wall_last_reply_content(model.getD().getLove_wal_reply_content());
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();
                        break;
                    }
                }
            }
            setEmpty();
            mBean.setLove_wall_comment_number(Integer.parseInt(mBean.getLove_wall_comment_number()) + 1 + "");
            setCommentNum();
            setTipDialog("评论成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mWallBiz == null) return;
        if (mWallBiz.WallCommData.equals(type)) {
            closeRefresh(mRefresh);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            setEmpty();
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    private void startCountDown(long time) {
        stopCountDown();
        mCountDownTimer = new CountDownTimer(time * 1000, 1000) {
            public void onTick(long millisUntilFinished) {
                if (mHolder != null) {
                    mHolder.mTvCountDown.setText(getListDay(millisUntilFinished / 1000));
                }
            }

            public void onFinish() {
                if (mHolder != null) {
                    mHolder.mTvCountDown.setVisibility(View.GONE);
                }
            }
        };
        mCountDownTimer.start();
    }

    public String getListDay(long second) {
        long days = second / (60 * 60 * 24); //换算成天数
        long hours = (second - days * (60 * 60 * 24)) / (60 * 60); //换算成小时
        long minutes = (second - days * (60 * 60 * 24) - hours * (60 * 60)) / (60); //换算成分钟
        long secend = second - days * (60 * 60 * 24) - hours * (60 * 60) - minutes * 60;


        String hour = "", miu = "", sec = "";
        if (hours >= 10) hour = String.valueOf(hours);
        else hour = "0" + String.valueOf(hours);

        if (minutes >= 10) miu = String.valueOf(minutes);
        else miu = "0" + String.valueOf(minutes);

        if (secend >= 10) sec = String.valueOf(secend);
        else sec = "0" + String.valueOf(secend);
        if (days > 0) {
            return days + "天" + hour + "时" + miu + "分" + sec + "秒";
        } else {
            return hour + "时" + miu + "分" + sec + "秒";
        }


    }

    private void stopCountDown() {
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
    }

    private void setMessage() {
        if (mBean == null || isFinishing() || mHolder == null) return;
        if (!TextUtils.isEmpty(mBean.getLove_wall_create_time())) {
            mHolder.mTvTime.setText(DataTimeUtils.timecha(mBean.getLove_wall_create_time()));
        } else {
            mHolder.mTvTime.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
        FrescoExtKt.setControllerOriginal(mHolder.mIvGiftImg, mBean.getLove_wall_gift_logo());
        FrescoExtKt.setControllerDefUrlNoPlace( mHolder.mIvSendHead, mBean.getUser_avatar());
        if (!TextUtils.isEmpty(mBean.getUser_frame_source())) {
            mHolder.mIvSendHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mHolder.mIvSendHeadWear, mBean.getUser_frame_source());
        } else {
            mHolder.mIvSendHeadWear.setVisibility(View.GONE);
        }
        mHolder.mTvSendName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));
        HnLevelUtil.setUserLevel(mHolder.mIvSendCharmLv, mBean.getUser_charm_level(),
                mHolder.mIvSendRichLv, mBean.getUser_rich_level(),
                mHolder.mIvSendMedal, mBean.getUser_nobility_source());

        FrescoExtKt.setControllerDefUrlNoPlace( mHolder.mIvToHead, mBean.getGet_user_avatar());
        if (!TextUtils.isEmpty(mBean.getGet_user_frame_source())) {
            mHolder.mIvToHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mHolder.mIvToHeadWear, mBean.getGet_user_frame_source());
        } else {
            mHolder.mIvToHeadWear.setVisibility(View.GONE);
        }
        mHolder.mTvToName.setText(HnColorfulNicknameUtil.buildNickname(mBean.getGet_user_nickname(), null));
        HnLevelUtil.setUserLevel(mHolder.mIvToCharmLv, mBean.getGet_user_charm_level(),
                mHolder.mIvToRichLv, mBean.getGet_user_rich_level(),
                mHolder.mIvToMedal, mBean.getGet_user_nobility_source());
        mHolder.mTvContent.setText(mBean.getLove_wall_content());
        setCommentNum();
        setLikeState();
    }

    private void setCommentNum() {
        if (mBean == null || isFinishing() || mHolder == null) return;
        if (Integer.parseInt(mBean.getLove_wall_comment_number()) < 0) {
            mBean.setLove_wall_comment_number("0");
        }
        mHolder.mTvComment.setText("0".equals(mBean.getLove_wall_comment_number()) ? HnUiUtils.getString(R.string.comment) : mBean.getLove_wall_comment_number());

    }

    private void setLikeState() {
        if (mBean == null || isFinishing() || mHolder == null) return;
        mHolder.mTvLike.setText(mBean.getLove_wall_like_number());
        if ("Y".equals(mBean.getMy_like_flg())) {
            mHolder.mTvLike.setLeftDrawable(R.drawable.icon_wall_fabulous_select);
            mHolder.mTvLike.setTextColor(0xffFF6B64);
        } else {
            mHolder.mTvLike.setLeftDrawable(R.drawable.icon_wall_fabulous_unchecked);
            mHolder.mTvLike.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_s));
        }

    }

    private void setEmpty() {
        if (mHolder == null || isFinishing()) return;
        if (mData.size() > 0) {
            mHolder.llEmptyView.setVisibility(View.GONE);
        } else {
            mHolder.llEmptyView.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefRes(mHolder.empty_img,R.drawable.icon_def_empty);
        }
    }

    static class ViewHolder {
        @BindView(R.id.mTvTime)
        TextView mTvTime;
        @BindView(R.id.mTvCountDown)
        TextView mTvCountDown;
        @BindView(R.id.mIvGiftImg)
        FrescoImageView mIvGiftImg;
        @BindView(R.id.mIvSendHeadWear)
        FrescoImageView mIvSendHeadWear;
        @BindView(R.id.mIvSendHead)
        FrescoImageView mIvSendHead;
        @BindView(R.id.mTvSendName)
        TextView mTvSendName;
        @BindView(R.id.mIvSendMedal)
        FrescoImageView mIvSendMedal;
        @BindView(R.id.mIvSendRichLv)
        ImageView mIvSendRichLv;
        @BindView(R.id.mIvSendCharmLv)
        ImageView mIvSendCharmLv;
        @BindView(R.id.mIvToHeadWear)
        FrescoImageView mIvToHeadWear;
        @BindView(R.id.mIvToHead)
        FrescoImageView mIvToHead;
        @BindView(R.id.mTvToName)
        TextView mTvToName;
        @BindView(R.id.mIvToMedal)
        FrescoImageView mIvToMedal;
        @BindView(R.id.mIvToRichLv)
        ImageView mIvToRichLv;
        @BindView(R.id.mIvToCharmLv)
        ImageView mIvToCharmLv;
        @BindView(R.id.mTvContent)
        SuperTextView mTvContent;
        @BindView(R.id.mTvComment)
        HnSkinCenterTextView mTvComment;
        @BindView(R.id.mTvLike)
        HnSkinCenterTextView mTvLike;
        @BindView(R.id.llEmptyView)
        LinearLayout llEmptyView;
        @BindView(R.id.empty_img)
        FrescoImageView empty_img;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);

        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updataMsg(EventBusBean bean) {
        if (HnConstants.EventBus.Community_Comment_Reply.equals(bean.getType())) {
            String id = bean.getObj().toString();
            HnConfessionWallCommentModel.DBean.ListBean itemsBean = (HnConfessionWallCommentModel.DBean.ListBean) bean.getOtherObj();
            if (!TextUtils.isEmpty(id)) {
                mBean.setLove_wall_comment_number(Integer.parseInt(mBean.getLove_wall_comment_number()) + 1 + "");
                setCommentNum();
                for (int i = 0; i < mData.size(); i++) {
                    if (id.equals(mData.get(i).getLove_wall_reply_id())) {
                        mData.get(i).setLove_wall_reply_number(Integer.parseInt(mData.get(i).getLove_wall_reply_number()) + 1 + "");
                        mData.get(i).setLast_user_nickname(HnUserControl.getInstance().getUserName());
                        mData.get(i).setLast_user_id(HnUserControl.getInstance().getUserId());
                        mData.get(i).setLove_wall_last_reply_content(itemsBean.getLove_wal_reply_content());
                        break;
                    }
                }
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
        } else if (HnConstants.EventBus.Community_CommentReply_Delete_Success.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mData.size(); i++) {
                    if (id.equals(mData.get(i).getLove_wall_reply_id())) {
                        if (0 == bean.getPos()) {
                            HnConfessionWallCommentModel.DBean.ListBean itemsBean = (HnConfessionWallCommentModel.DBean.ListBean) bean.getOtherObj();
                            if (itemsBean == null) {
                                mData.get(i).setLast_user_id("0");
                                mData.get(i).setLove_wall_reply_number("0");
                            } else {
                                mData.get(i).setLast_user_nickname(itemsBean.getUser_nickname());
                                mData.get(i).setLast_user_id(itemsBean.getUser_id());
                                mData.get(i).setLove_wall_last_reply_content(itemsBean.getLove_wal_reply_content());
                                mData.get(i).setLove_wall_reply_number(Integer.parseInt(mData.get(i).getLove_wall_reply_number()) - 1 + "");
                            }
                        } else {
                            mData.get(i).setLast_user_id("0");
                            mData.get(i).setLove_wall_reply_number("0");
                        }
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();
                        break;
                    }
                }
                mBean.setLove_wall_comment_number(Integer.parseInt(mBean.getLove_wall_comment_number()) - 1 + "");
                setCommentNum();
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_WALL_DETAIL(),random);
    }

    @Override
    public void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_DISCOVERY_WALL_DETAIL(),random);
    }
}
