package com.yuyin.live.ui.wall.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.HnBaseApplication;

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
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnConfessionWallCommDetailModel;
import com.reslibrarytwo.model.HnConfessionWallCommentModel;
import com.reslibrarytwo.model.HnWallAddCommModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.wall.adapter.HnConfessionWallCommReplyAdapter;
import com.yuyin.live.biz.HnWallBiz;
import com.yuyin.live.ui.community.dialog.HnCommentInputDialog;
import com.yuyin.live.utils.OnTextSendListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

public class HnConfessionWallCommActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mHnLoadingLayout;
    @BindView(R.id.mTvMsg)
    TextView mTvMsg;
    @BindView(R.id.iv_emoji)
    ImageView ivEmoji;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mLLInput)
    LinearLayout mLLInput;

    private int mPage = 1;
    private List<HnConfessionWallCommentModel.DBean.ListBean> mData = new ArrayList<>();

    /**
     * 输入框
     */
    private HnCommentInputDialog mInputTextDialog;
    private HnWallBiz mWallBiz;
    private HnConfessionWallCommReplyAdapter mAdapter;

    private ViewHolder mHolder;
    private HnConfessionWallCommentModel.DBean.ListBean mDbean;
    private String mWallId, mCommId;
    private boolean isSetMessage = false;
    private int mAtUserItem = -1;


    public static void luncher(Activity activity, HnConfessionWallCommentModel.DBean.ListBean bean, String mPostsId) {
        activity.startActivity(new Intent(activity, HnConfessionWallCommActivity.class)
                .putExtra("bean", bean)
                .putExtra("id", mPostsId));
    }

    public static void luncher(Activity activity, String commid, String mPostsId) {
        activity.startActivity(new Intent(activity, HnConfessionWallCommActivity.class)
                .putExtra("commid", commid)
                .putExtra("id", mPostsId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.bbs_activity_community_comment;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);

        mHnLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mHnLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mHnLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getInitData();
            }
        });
        mDbean = getIntent().getParcelableExtra("bean");
        mWallId = getIntent().getStringExtra("id");
        mWallBiz = new HnWallBiz(this);
        mWallBiz.setListener(this);

        initAdapter();
        initListener();
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setItemAnimator(null);

        mAdapter = new HnConfessionWallCommReplyAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        View mHeaderView = getLayoutInflater().inflate(R.layout.bbs_activity_community_comment_head, null);
        mHolder = new ViewHolder(mHeaderView);
        mHolder.mTvZanNum.setVisibility(View.GONE);

        mAdapter.addHeaderView(mHeaderView);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());

        mHolder.mIvImag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mDbean == null) return;
                HnUserHomeActivity.luncher(HnConfessionWallCommActivity.this, mDbean.getUser_id());
            }
        });


    }

    private void setHeadMessage() {
        if (mDbean == null || mHolder == null) return;
        mLLInput.setVisibility(View.VISIBLE);
        FrescoExtKt.setControllerDefUrl(mHolder.mIvImag, mDbean.getUser_avatar());
        mHolder.mTvName.setText( HnColorfulNicknameUtil.buildNickname(mDbean.getUser_nickname(), mDbean.getUser_colorful_nickname()));
        try {
            HnEmojiUtil.handlerEmojiText(mHolder.mTvContent, mDbean.getLove_wal_reply_content(), this, false);
        } catch (Exception e) {
            mHolder.mTvContent.setText(mDbean.getLove_wal_reply_content());
        }
        try {
            mHolder.mTvAddressAndTime.setText(DataTimeUtils.timecha(mDbean.getLove_wall_reply_create_time()));
        } catch (Exception e) {
            mHolder.mTvAddressAndTime.setText("刚刚");
        }
        HnLevelUtil.setUserLevel(mHolder.mIvCharmLv, mDbean.getUser_charm_level(),
                mHolder.mIvRichLv, mDbean.getUser_rich_level(),
                mHolder.mIvMedal, mDbean.getUser_nobility_source());
        if (HnConstants.BOY.equals(mDbean.getUser_gender())) {//男
            mHolder.mTvSexAge.setLeftDrawable(R.drawable.icon_boy_single);
        } else {
            mHolder.mTvSexAge.setLeftDrawable(R.drawable.icon_gril_single);
        }
        mHolder.mIvVip.setVisibility(View.GONE);
    }

    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                mWallBiz.getWallComment(mWallId, mCommId, mPage);
            }
        });

        findViewById(R.id.mIvFinish).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage = mPage + 1;
                mWallBiz.getWallComment(mWallId, mCommId, mPage);
            }
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(HnConfessionWallCommActivity.this, mData.get(position).getUser_id());
                } else if (view.getId() == R.id.mTvDelete) {
                    if (position < mData.size() && HnUserControl.getInstance().getUserInfo().getUser_id().equals(mData.get(position).getUser_id())) {
                        CommDialog.newInstance(HnConfessionWallCommActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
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
                } else if (view.getId() == R.id.mRlClick) {
                    mAtUserItem = position;
                    if (mInputTextDialog == null) initInputDialog();
                    if (mInputTextDialog != null)
                        mInputTextDialog.setHintText("@" + mData.get(position).getUser_nickname(), true);
                    showInputMsgDialog();
                }
            }
        });


    }


    private void initInputDialog() {
        mInputTextDialog = HnCommentInputDialog.newInstance();
        mInputTextDialog.setmOnTextSendListener(new OnTextSendListener() {
            @Override
            public void onTextSend(String msg, boolean isDanmu) {
                if (isFinishing() || TextUtils.isEmpty(mWallId)) return;
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                if (!HnUserControl.getInstance().isHavePhone()) {
                    noBindPhone();
                    return;
                }
                if (mWallBiz != null)
                    if (mAtUserItem != -1 && mAtUserItem < mData.size()) {
                        mWallBiz.addComm(mCommId, msg, mWallId, mData.get(mAtUserItem).getUser_id());
                    } else {
                        mWallBiz.addComm(mCommId, msg, mWallId, null);
                    }

            }

            @Override
            public void onTextMsg(final String msg) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (TextUtils.isEmpty(msg)) {
                            mTvMsg.setText("");
                        } else {
                            try {
                                HnEmojiUtil.handlerEmojiText(mTvMsg, msg, HnConfessionWallCommActivity.this, false);
                            } catch (Exception e) {
                            }
                        }
                        if (TextUtils.isEmpty(mTvMsg.getText().toString()))
                            mTvSend.setSelected(false);
                        else
                            mTvSend.setSelected(true);
                    }
                });
            }
        });
    }

    @Override
    public void getInitData() {
        if (mDbean == null) {
            mCommId = getIntent().getStringExtra("commid");
            mWallBiz.getCommDetail(mCommId);
        } else {
            mCommId = mDbean.getLove_wall_reply_id();
            setHeadMessage();
        }
        mPage = 1;
        mWallBiz.getWallComment(mWallId, mCommId, mPage);

    }

    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog() {
        if (mInputTextDialog == null) initInputDialog();
        mInputTextDialog.setCommentText(mTvMsg.getText().toString());
        mInputTextDialog.show(getFragmentManager(), "commentInputDialog");
    }


    @OnClick({R.id.mLLInput})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mLLInput:
                mAtUserItem = -1;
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
        if (mWallBiz.WallCommDetail.equals(type)) {
            HnConfessionWallCommDetailModel model = (HnConfessionWallCommDetailModel) obj;
            if (model.getD() != null && !TextUtils.isEmpty(model.getD().getLove_wall_reply_id())) {
                mDbean = model.getD();
                setHeadMessage();
            } else {
                if (mHolder != null) {
                    mHolder.mRlHead.setVisibility(View.GONE);
                }
            }
        } else if (mWallBiz.WallCommData.equals(type)) {
            closeRefresh(mRefresh);
            showSuccessView();
            HnConfessionWallCommentModel model = (HnConfessionWallCommentModel) obj;
            if (model.getD() == null || model.getD().getList() == null) {
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getList());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            setEmpty();
        } else if (mWallBiz.WallCommAdd.equals(type)) {
            HnWallAddCommModel model = (HnWallAddCommModel) obj;
            if (model.getD() != null) {
                mData.add(0, model.getD());
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment_Reply, mCommId, model.getD()));
                setTipDialog("评论成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                setEmpty();
                if (mRecycler != null) mRecycler.scrollToPosition(0);
            }
        } else if (mWallBiz.WallCommDelete.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(response);
            if (item >= mData.size()) return;
            mData.remove(item);
            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }
            setTipDialog(HnUiUtils.getString(R.string.delete_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            setEmpty();
            if (mData.size() > 0) {
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_CommentReply_Delete_Success, mCommId, mData.get(0)));
            } else {
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_CommentReply_Delete_Success, mCommId));
            }

        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mWallBiz == null) return;
        if (mWallBiz.WallCommDetail.equals(type)) {
            if (mHolder != null) {
                mHolder.mRlHead.setVisibility(View.GONE);
            }
        } else if (mWallBiz.WallCommData.equals(type)) {
            closeRefresh(mRefresh);
            showSuccessView();
            HnToastUtils.showToastShort(msg);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            setCommentDeleteState();

        } else if (mWallBiz.WallCommAdd.equals(type)) {
            if (HnServiceErrorUtil.NOT_BIND_PHONE == code)
                noBindPhone();
            else
                HnToastUtils.showCenterToast( msg);
        } else {
            HnToastUtils.showCenterToast( msg);
        }
    }

    private void noBindPhone() {
        HnBindPhoneHintActivity.luncher(HnConfessionWallCommActivity.this,"绑定手机才能评论哦~");
    }


    private void setEmpty() {
        if (isFinishing() || mHolder == null) return;
        if (mData == null || mData.size() < 1) {
            mHolder.mTvEmpty.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefRes(mHolder.empty_img,R.drawable.icon_def_empty);
        } else {
            mHolder.mTvEmpty.setVisibility(View.GONE);
        }
    }

    /**
     * 设置评论删除状态
     */
    private void setCommentDeleteState() {
        if (isFinishing() || mHnLoadingLayout == null) return;
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
            mHnLoadingLayout.setEmptyText("请检查网络是否正常");
            setLoadViewState(HnLoadingLayout.No_Network, mHnLoadingLayout);
        } else {
            mHnLoadingLayout.setEmptyText("此条评论已删除");
            setLoadViewState(HnLoadingLayout.Empty, mHnLoadingLayout);
        }
        mLLInput.setVisibility(View.GONE);
    }

    /**
     * 有直播列表数据时调用
     */
    public void showSuccessView() {
        if (mHnLoadingLayout == null) return;
        setLoadViewState(HnLoadingLayout.Success, mHnLoadingLayout);
    }

    static class ViewHolder {
        @BindView(R.id.mIvImag)
        FrescoImageView mIvImag;
        @BindView(R.id.mTvZanNum)
        TextView mTvZanNum;
        @BindView(R.id.mTvName)
        TextView mTvName;
        @BindView(R.id.mTvAddressAndTime)
        HnSkinTextView mTvAddressAndTime;
        @BindView(R.id.mTvContent)
        TextView mTvContent;
        @BindView(R.id.mTvEmpty)
        LinearLayout mTvEmpty;
        @BindView(R.id.empty_img)
        FrescoImageView empty_img;
        @BindView(R.id.mLlHead)
        LinearLayout mLlHead;
        @BindView(R.id.mIvVip)
        ImageView mIvVip;
        @BindView(R.id.mTvSexAge)
        HnSkinCenterTextView mTvSexAge;
        @BindView(R.id.mIvRichLv)
        ImageView mIvRichLv;
        @BindView(R.id.mIvCharmLv)
        ImageView mIvCharmLv;
        @BindView(R.id.mIvMedal)
        FrescoImageView mIvMedal;
        @BindView(R.id.mRlHead)
        RelativeLayout mRlHead;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }
}
