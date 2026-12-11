package com.yuyin.live.ui.community.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.dialog.HnTipDialog;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.community.activity.HnCommunityCommentActivity;
import com.yuyin.live.ui.community.activity.HnCommunityDetailActivity;
import com.yuyin.live.ui.wall.activity.HnConfessionWallCommActivity;
import com.yuyin.live.ui.wall.activity.HnConfessionWallDetailActivity;
import com.yuyin.live.ui.community.adapter.HnCommunityMsgAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnCommunityMessageModel;
import com.yuyin.live.ui.community.dialog.HnCommentInputDialog;
import com.yuyin.live.utils.OnTextSendListener;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 类描述：我的动态消息
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnCommunityMsgFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;


    private List<HnCommunityMessageModel.DBean.ItemsBean> mData = new ArrayList<>();
    private HnCommunityMsgAdapter mAdapter;

    private HnCommunityBiz mCommunityBiz;
    private int mPage = 1;
    private View mEmptyLayout;

    /**
     * 输入框
     */
    private HnCommentInputDialog mInputTextDialog;
    private int mReplyItem = -1;

    public static HnCommunityMsgFragment getInstance() {
        HnCommunityMsgFragment f = new HnCommunityMsgFragment();
        return f;
    }

    @Override
    public int getContentViewId() {
        return R.layout.bbs_fragment_community_list;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);
        mLoading.setStatus(HnLoadingLayout.Loading);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data_community_msg));
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                fetchData();
            }
        });

        initAdapter();
        initListener();
    }

    @Override
    public void fetchData() {
        mPage = 1;
        mCommunityBiz.getCommunityMessage(mPage);
    }


    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog() {
        if (mInputTextDialog == null)
            initInputDialog();
        mInputTextDialog.show(mActivity.getFragmentManager(), "commentInputDialog");
    }

    private void initAdapter() {
        if (this == null) return;

        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCommunityMsgAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(mActivity, mData.get(position).getSend_user_id());
                } else if (view.getId() == R.id.mIvUserHead) {
                    HnUserHomeActivity.luncher(mActivity, mData.get(position).getUser_id());
                } else if (view.getId() == R.id.mTvReply) {
                    mReplyItem = position;
                    if (mInputTextDialog != null)
                        mInputTextDialog.setHintText("@" + mData.get(position).getSend_user_nickname(), true);
                    showInputMsgDialog();
                } else if (view.getId() == R.id.mLlContent || view.getId() == R.id.mRlClick) {
                    // //love_wall_reply(表白墙评论回复)', 'love_wall_comment(表白墙评论)', 'love_wall_like(表白墙点赞)'
                    if ("love_wall_comment".equals(mData.get(position).getMessage_type())
                            || "love_wall_like".equals(mData.get(position).getMessage_type())) {
                        HnConfessionWallDetailActivity.luncher(mActivity, null, mData.get(position).getShort_posts_id());
                    } else if ("love_wall_reply".equals(mData.get(position).getMessage_type())) {
                        HnConfessionWallCommActivity.luncher(mActivity,mData.get(position).getMessage_target_extra().getComment_id(),mData.get(position).getShort_posts_id());
                    } else if ("reply_delete".equals(mData.get(position).getMessage_type()) || TextUtils.isEmpty(mData.get(position).getMessage_target_extra().getComment_id())
                            || "0".equals(mData.get(position).getMessage_target_extra().getComment_id())) {
                        mActivity.setTipDialog(HnUiUtils.getString(R.string.now_no_community_comment_delete), HnTipDialog.Builder.ICON_TYPE_FAIL);
                    } else if ("posts_delete".equals(mData.get(position).getMessage_type()) || TextUtils.isEmpty(mData.get(position).getShort_posts_id())
                            || "0".equals(mData.get(position).getShort_posts_id())) {
                        mActivity.setTipDialog(HnUiUtils.getString(R.string.now_no_community_delete), HnTipDialog.Builder.ICON_TYPE_FAIL);
                    } else {
                        if (!"reply".equals(mData.get(position).getMessage_type())) {
                            HnCommunityDetailActivity.luncher(mActivity, mData.get(position).getShort_posts_id());
                        } else {
                            HnCommunityCommentActivity.luncher(mActivity, mData.get(position).getMessage_target_extra().getComment_id(), mData.get(position).getShort_posts_id());
                        }
                    }
                }
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data_community_msg));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initListener() {

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                mCommunityBiz.getCommunityMessage(mPage);
            }
        });
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(3);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                mCommunityBiz.getCommunityMessage(mPage);
            }
        });

        initInputDialog();
    }

    private void initInputDialog() {
        mInputTextDialog = HnCommentInputDialog.newInstance();
        mInputTextDialog.setmOnTextSendListener(new OnTextSendListener() {
            @Override
            public void onTextSend(String msg, boolean isDanmu) {
                if (getActivity() == null) return;
                if (TextUtils.isEmpty(msg)) {
                    return;
                }

                if (!HnUserControl.getInstance().isHavePhone()) {
                    noBindPhone();
                    return;
                }
                if (mReplyItem == -1 || mReplyItem >= mData.size()) {
                    return;
                }
                if (mCommunityBiz != null) {
                    if ("reply".equals(mData.get(mReplyItem).getMessage_type())) {

                        mCommunityBiz.addCommunityCommentReply(msg, mData.get(mReplyItem).getMessage_target_extra().getComment_id(),
                                mData.get(mReplyItem).getShort_posts_id(), mData.get(mReplyItem).getSend_user_id());
                    } else if ("comment".equals(mData.get(mReplyItem).getMessage_type())) {
                        mCommunityBiz.addCommunityComment(mData.get(mReplyItem).getShort_posts_id(), msg);
                    }
                }
            }

            @Override
            public void onTextMsg(String msg) {

            }
        });
    }

    private void noBindPhone() {
        HnBindPhoneHintActivity.luncher(mActivity,"绑定手机才能评论哦~");
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        if (mCommunityBiz.Commnunity_Message.equals(type)) {
            showSuccessView();
            HnCommunityMessageModel model = (HnCommunityMessageModel) obj;
            if (model == null || model.getD() == null || model.getD().getItems() == null) {
                setEmpty();
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getItems());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();

                }
                HnUiUtils.setRefreshMode(mAdapter, mPage, 10, mData.size());
                setEmpty();

            }
        } else if (mCommunityBiz.Commnunity_AddCommentReply.equals(type) || mCommunityBiz.Commnunity_AddComment.equals(type)) {
            mActivity.setTipDialog("回复成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        showSuccessView();
        if (mCommunityBiz.Commnunity_Message.equals(type)) {
            HnToastUtils.showToastShort(msg);
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 10, mData.size());
        } else {
            HnToastUtils.showCenterToast( msg);
        }
    }

    private void setEmpty() {
        if (mActivity == null) return;
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoading);
    }

    /**
     * 有直播列表数据时调用
     */
    public void showSuccessView() {
        if (mLoading == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoading);
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
    }


}
