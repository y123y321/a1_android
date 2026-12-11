package com.yuyin.live.ui.community.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.HnBaseApplication;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.hn.library.utils.HnLevelUtil;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.dialog.CommDialog;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.dialog.HnTipDialog;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.adapter.HnCommunityCommentAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnCommunityCommentReplyModel;
import com.reslibrarytwo.model.HnCommunitySendCommentModel;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.emoji.HnEmojiUtil;
import com.yuyin.live.ui.community.dialog.HnCommentInputDialog;
import com.hn.library.view.edit.HnSkinTextView;
import com.yuyin.live.utils.OnTextSendListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

/**
 * 评论详情  及回复评论
 */

public class HnCommunityCommentActivity extends BaseActivity implements BaseRequestStateListener {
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
    private List<HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean> mData = new ArrayList<>();

    /**
     * 输入框
     */
    private HnCommentInputDialog mInputTextDialog;
    private HnCommunityBiz mCommunityBiz;
    private HnCommunityCommentAdapter mAdapter;

    private ViewHolder mHolder;
    private HnCommunityCommentReplyModel.DBean.CommentBean mDbean;
    private String mCommentId, mPostsId;
    private boolean isSetMessage = false;
    private int mAtUserItem = -1;


    public static void luncher(Activity activity, String commentId, String mPostsId) {
        activity.startActivity(new Intent(activity, HnCommunityCommentActivity.class)
                .putExtra("commentId", commentId)
                .putExtra("mPostsId", mPostsId));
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
        mCommentId = getIntent().getStringExtra("commentId");
        mPostsId = getIntent().getStringExtra("mPostsId");
        mCommunityBiz = new HnCommunityBiz(this);
        mCommunityBiz.setBaseRequestStateListener(this);

        initAdapter();
        initListener();
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setItemAnimator(null);

        mAdapter = new HnCommunityCommentAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        View mHeaderView = getLayoutInflater().inflate(R.layout.bbs_activity_community_comment_head, null);
        mHolder = new ViewHolder(mHeaderView);
        mHolder.mTvZanNum.setVisibility(View.VISIBLE);

        mAdapter.addHeaderView(mHeaderView);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());

        mHolder.mIvImag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mDbean == null) return;
                HnUserHomeActivity.luncher(HnCommunityCommentActivity.this, mDbean.getUser_id());
            }
        });
        mHolder.mTvZanNum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mDbean == null) return;
                if (TextUtils.isEmpty(mDbean.getComment_like_id()) || "0".equals(mDbean.getComment_like_id())) {
                    mCommunityBiz.addCommunityCommentZan(mDbean.getComment_id(), "Y", 0);
                } else {
                    mCommunityBiz.addCommunityCommentZan(mDbean.getComment_id(), "N", 0);
                }
            }
        });

    }

    private void setHeadMessage() {
        if (mDbean == null || mHolder == null) return;
        mLLInput.setVisibility(View.VISIBLE);
        FrescoExtKt.setControllerDefUrl(mHolder.mIvImag, mDbean.getUser_avatar());
        mHolder.mTvName.setText( HnColorfulNicknameUtil.buildNickname(mDbean.getUser_nickname(), mDbean.getUser_colorful_nickname()));
        try {
            HnEmojiUtil.handlerEmojiText(mHolder.mTvContent, mDbean.getComment_content(), this, false);
        } catch (Exception e) {
            mHolder.mTvContent.setText(mDbean.getComment_content());
        }

        mHolder.mTvZanNum.setText(HnUtils.setNoPoint(mDbean.getComment_like_num() + ""));
        if (TextUtils.isEmpty(mDbean.getComment_like_id()) || "0".equals(mDbean.getComment_like_id())) {
            mHolder.mTvZanNum.setSelected(false);
            mHolder.mTvZanNum.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_s));
        } else {
            mHolder.mTvZanNum.setSelected(true);
            mHolder.mTvZanNum.setTextColor(ContextCompat.getColor(this, R.color.community_zan_select_color));
        }
        try {
            mHolder.mTvAddressAndTime.setText(DataTimeUtils.timecha(mDbean.getCreate_time()));
        } catch (Exception e) {
            mHolder.mTvAddressAndTime.setText("刚刚");
        }
        HnLevelUtil.setUserLevel(mHolder.mIvCharmLv, mDbean.getUser_charm_level(),
                mHolder.mIvRichLv, mDbean.getUser_rich_level(),
                mHolder.mIvMedal,mDbean.getUser_nobility_source());
        if (HnConstants.BOY.equals(mDbean.getUser_gender())) {//男
            mHolder.mTvSexAge.setLeftDrawable(R.drawable.icon_boy_single);
        } else {
            mHolder.mTvSexAge.setLeftDrawable(R.drawable.icon_gril_single);
        }

        if ("Y".equals(mDbean.getUser_is_member())) {
            mHolder.mIvVip.setVisibility(View.VISIBLE);
        } else {
            mHolder.mIvVip.setVisibility(View.GONE);
        }
    }

    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                mCommunityBiz.getCommunityCommentReplyList(mPage, mCommentId);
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
                mCommunityBiz.getCommunityCommentReplyList(mPage, mCommentId);
            }
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(HnCommunityCommentActivity.this, mData.get(position).getUser_id());
                } else if (view.getId() == R.id.mTvDelete) {
                    if (position < mData.size() && HnUserControl.getInstance().getUserInfo().getUser_id().equals(mData.get(position).getUser_id())) {
                        CommDialog.newInstance(HnCommunityCommentActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                if (mCommunityBiz != null)
                                    mCommunityBiz.getCommunityCommentReplyDelete(mData.get(position).getReply_id(), position);
                            }
                        }).setContent(HnUiUtils.getString(R.string.community_delete_comment)).show();
                    }
                } else if (view.getId() == R.id.mRlClick) {
                    mAtUserItem = position;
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
                if (isFinishing() || TextUtils.isEmpty(mCommentId)) return;
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                if (!HnUserControl.getInstance().isHavePhone()) {
                    noBindPhone();
                    return;
                }
                if (mCommunityBiz != null)
                    if (mAtUserItem != -1 && mAtUserItem < mData.size()) {
                        mCommunityBiz.addCommunityCommentReply(msg, mCommentId, mPostsId, mData.get(mAtUserItem).getUser_id());
                    } else {
                        mCommunityBiz.addCommunityCommentReply(msg, mCommentId, mPostsId);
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
                                HnEmojiUtil.handlerEmojiText(mTvMsg, msg, HnCommunityCommentActivity.this, false);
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
        mPage = 1;
        mCommunityBiz.getCommunityCommentReplyList(mPage, mCommentId);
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
        if (isFinishing() || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_CommentReplyList.equals(type)) {
            closeRefresh(mRefresh);
            showSuccessView();
            HnCommunityCommentReplyModel model = (HnCommunityCommentReplyModel) obj;
            if (model.getD().getComment() != null && !TextUtils.isEmpty(model.getD().getComment().getComment_id())
                    && !"0".equals(model.getD().getComment().getComment_id())) {
                mDbean = model.getD().getComment();
                if (!isSetMessage) {
                    setHeadMessage();
                    isSetMessage = true;
                }
            } else {
                setCommentDeleteState();
                return;
            }

            if (model.getD() == null || model.getD().getReply() == null || model.getD().getReply().getItems() == null) {
                setEmpty();
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getReply().getItems());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
                setEmpty();

            }
        } else if (mCommunityBiz.Commnunity_CommentZan.equals(type)) {

            if (TextUtils.isEmpty(response)) return;
            if (TextUtils.isEmpty(mDbean.getComment_like_id()) || "0".equals(mDbean.getComment_like_id())) {
                mDbean.setComment_like_id(response);
                mDbean.setComment_like_num(mDbean.getComment_like_num() + 1);
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment_Click_Zan, response));
            } else {
                mDbean.setComment_like_id(null);
                mDbean.setComment_like_num(mDbean.getComment_like_num() - 1);
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_Comment_Click_Zan, response));
            }

            setHeadMessage();
        } else if (mCommunityBiz.Commnunity_AddCommentReply.equals(type)) {
            HnCommunitySendCommentModel model = (HnCommunitySendCommentModel) obj;
            if (model.getD() != null && model.getD().getReply() != null && !TextUtils.isEmpty(model.getD().getReply().getReply_id())) {
                HnCommunitySendCommentModel.DBean.ReplyBean commentBean = model.getD().getReply();

                HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean itemsBean = new HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean();
                itemsBean.setAt_user_id(commentBean.getAt_user_id());
                itemsBean.setAt_user_nickname(commentBean.getAt_user_nickname());
                itemsBean.setCreate_time(commentBean.getCreate_time());
                itemsBean.setUser_avatar(commentBean.getUser_avatar());
                itemsBean.setUser_id(commentBean.getUser_id());
                itemsBean.setUser_rich_level(commentBean.getUser_rich_level());
                itemsBean.setUser_charm_level(commentBean.getUser_charm_level());
                itemsBean.setUser_nobility_source(commentBean.getUser_nobility_source());
                itemsBean.setUser_nickname(commentBean.getUser_nickname());
                itemsBean.setReply_content(commentBean.getReply_content());
                itemsBean.setUser_gender(commentBean.getUser_gender());
                itemsBean.setReply_id(commentBean.getReply_id());

                mData.add(0, itemsBean);
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment_Reply, mCommentId, itemsBean));


            } else {
                mPage = 1;
                mCommunityBiz.getCommunityCommentReplyList(mPage, mCommentId);
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment_Reply, mCommentId, null));
            }
            setTipDialog("评论成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            setEmpty();
            if (mRecycler != null) mRecycler.scrollToPosition(0);
        } else if (mCommunityBiz.Commnunity_CommentReply_Delete.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (item >= mData.size()) return;
            mData.remove(item);
            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }
            setTipDialog(HnUiUtils.getString(R.string.delete_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            if (mData.size() > 0) {
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_CommentReply_Delete_Success, mCommentId, mData.get(0)));
            } else {
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_CommentReply_Delete_Success, mCommentId));
            }
            setEmpty();
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_CommentReplyList.equals(type)) {
            closeRefresh(mRefresh);
            showSuccessView();
            HnToastUtils.showToastShort(msg);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            setCommentDeleteState();

        } else if (mCommunityBiz.Commnunity_AddCommentReply.equals(type)) {
            if (HnServiceErrorUtil.NOT_BIND_PHONE == code)
                noBindPhone();
            else
                HnToastUtils.showCenterToast(  msg);
        } else {
            HnToastUtils.showCenterToast( msg);
        }
    }

    private void noBindPhone() {
        HnBindPhoneHintActivity.luncher(HnCommunityCommentActivity.this,"绑定手机才能评论哦~");
    }

    private void noBuyVip() {
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
//                startActivity(new Intent(HnCommunityCommentActivity.this, HnMyVipMemberActivity.class));
            }
        }).setContent("您的回复次数已达上限，开通VIP可以无限回复哦~").setRightText("去购买").show();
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

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }
}
