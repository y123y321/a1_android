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
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.dialog.CommDialog;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.dialog.HnTipDialog;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.community.activity.HnCommunityCommentActivity;
import com.yuyin.live.ui.community.activity.HnCommunityDetailActivity;
import com.yuyin.live.ui.community.adapter.HnCommunityCommentListAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnCommunityBiz;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnCommunityCommentModle;
import com.reslibrarytwo.model.HnCommunityCommentReplyModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 打赏的人
 */

public class HnCommunityDetailCommentFragment extends BaseScollFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;

    private List<HnCommunityCommentModle.DBean.ItemsBean> mData = new ArrayList<>();
    private HnCommunityCommentListAdapter mAdapter;

    private HnCommunityBiz mCommunityBiz;
    private int mPage = 1;
    private View mEmptyLayout;

    private String mPostsId;

    public static HnCommunityDetailCommentFragment getInstance() {
        HnCommunityDetailCommentFragment fragment = new HnCommunityDetailCommentFragment();
        return fragment;
    }


    @Override
    public int getContentViewId() {
        return R.layout.bbs_fragment_community_comment;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mPostsId = getArguments().getString("postsId");
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);
        mLoading.setStatus(HnLoadingLayout.Loading);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data));


        initAdapter();
        initListener();
    }

    @Override
    public void fetchData() {
        mPostsId = getArguments().getString("postsId");
        mPage = 1;
        mCommunityBiz.getCommunityCommentList(mPage, mPostsId);
    }


    private void initAdapter() {

        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCommunityCommentListAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initListener() {

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage = mPage + 1;
                mCommunityBiz.getCommunityCommentList(mPage, mPostsId);
            }
        });

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size() || TextUtils.isEmpty(mData.get(position).getComment_id()))
                    return;
                if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mData.get(position).getComment_like_id()) || "0".equals(mData.get(position).getComment_like_id())) {
                        mCommunityBiz.addCommunityCommentZan(mData.get(position).getComment_id(), "Y", position);
                    } else {
                        mCommunityBiz.addCommunityCommentZan(mData.get(position).getComment_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(mActivity, mData.get(position).getUser_id());
                } else if (view.getId() == R.id.mTvDelete) {
                    if (position < mData.size() && HnUserControl.getInstance().getUserInfo().getUser_id().equals(mData.get(position).getUser_id())) {
                        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                if (position >= mData.size() || TextUtils.isEmpty(mData.get(position).getComment_id()))
                                    return;
                                if (mCommunityBiz != null)
                                    mCommunityBiz.getCommunityCommentDelete(mData.get(position).getComment_id(), position);
                            }
                        }).setContent(HnUiUtils.getString(R.string.community_delete_comment)).show();
                    }
                } else if (view.getId() == R.id.mRlItem) {
                    if (mData.get(position).getReply_num() > 0) {
                        HnCommunityCommentActivity.luncher(mActivity, mData.get(position).getComment_id(), mPostsId);
                    } else {
                        if (getActivity() instanceof HnCommunityDetailActivity) {
                            ((HnCommunityDetailActivity) (getActivity())).atAtherUser(mData.get(position).getComment_id(), mData.get(position).getUser_nickname());
                        }
                    }
                }
            }
        });
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        refreshComplete();
        if (mCommunityBiz.Commnunity_CommentList.equals(type)) {
            showSuccessView();
            HnCommunityCommentModle model = (HnCommunityCommentModle) obj;
            if (model == null || model.getD() == null || model.getD().getItems() == null) {
                setEmpty();
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getItems());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
                setEmpty();
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            }
        } else if (mCommunityBiz.Commnunity_Comment_Delete.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (item >= mData.size()) return;
            if (getActivity() instanceof HnCommunityDetailActivity) {
                ((HnCommunityDetailActivity) (getActivity())).deleteCommunityComment(mData.get(item).getReply_num());
            }
            mData.remove(item);

            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }

            mActivity.setTipDialog(HnUiUtils.getString(R.string.delete_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        } else if (mCommunityBiz.Commnunity_CommentZan.equals(type)) {

            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (item >= mData.size()) return;
            if (TextUtils.isEmpty(mData.get(item).getComment_like_id()) || "0".equals(mData.get(item).getComment_like_id())) {
                mData.get(item).setComment_like_id(response);
                mData.get(item).setComment_like_num(mData.get(item).getComment_like_num() + 1);
                if (getActivity() instanceof HnCommunityDetailActivity) {
                    ((HnCommunityDetailActivity) (getActivity())).updateCommLikeNum(true);
                }
            } else {
                mData.get(item).setComment_like_id(null);
                mData.get(item).setComment_like_num(mData.get(item).getComment_like_num() - 1);
                if (getActivity() instanceof HnCommunityDetailActivity) {
                    ((HnCommunityDetailActivity) (getActivity())).updateCommLikeNum(false);
                }
            }
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        refreshComplete();
        showSuccessView();

        if (mCommunityBiz.Commnunity_CommentList.equals(type)) {
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            setEmpty();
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
    public void pullToRefresh() {
        fetchData();
    }


    @Override
    public void refreshComplete() {
        if (this.getActivity() instanceof HnCommunityDetailActivity) {
            ((HnCommunityDetailActivity) (this.getActivity())).refreshComplete();
        }
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updataMsg(EventBusBean bean) {
        if (HnConstants.EventBus.Community_Comment_Click_Zan.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mData.size(); i++) {
                    if (id.equals(mData.get(i).getComment_id())) {
                        if (1 == bean.getPos()) {
                            mData.get(i).setComment_like_id(id);
                            mData.get(i).setComment_like_num(mData.get(i).getComment_like_num() + 1);
                        } else {
                            mData.get(i).setComment_like_id(null);
                            mData.get(i).setComment_like_num(mData.get(i).getComment_like_num() - 1);
                        }
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();
                        break;
                    }
                }
            }

        } else if (HnConstants.EventBus.Community_Comment_Reply.equals(bean.getType())) {
            String id = bean.getObj().toString();
            HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean itemsBean = (HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean) bean.getOtherObj();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mData.size(); i++) {
                    if (id.equals(mData.get(i).getComment_id())) {
                        if (1 == bean.getPos()) {
                            mData.get(i).setReply_num(mData.get(i).getReply_num() + 1);
                        } else {
                            mData.get(i).setReply_num(mData.get(i).getReply_num() - 1);
                        }
                        if (itemsBean != null) {
                            mData.get(i).setShow_reply_user_nickname(itemsBean.getUser_nickname());
                            mData.get(i).setShow_reply_user_id(itemsBean.getUser_id());
                            mData.get(i).setShow_reply_content(itemsBean.getReply_content());
                        }
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();

                        break;
                    }
                }
            }
        } else if (HnConstants.EventBus.Community_CommentReply_Delete_Success.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                for (int i = 0; i < mData.size(); i++) {
                    if (id.equals(mData.get(i).getComment_id())) {
                        if (0 == bean.getPos()) {
                            HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean itemsBean = (HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean) bean.getOtherObj();
                            if (itemsBean == null) {
                                mData.get(i).setShow_reply_user_id("0");
                            } else {
                                mData.get(i).setShow_reply_content(itemsBean.getReply_content());
                                mData.get(i).setShow_reply_user_id(itemsBean.getUser_id());
                                mData.get(i).setShow_reply_user_nickname(itemsBean.getUser_nickname());
                                mData.get(i).setReply_num(mData.get(i).getReply_num() - 1);
                            }
                        } else {
                            mData.get(i).setShow_reply_user_id("0");
                        }
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();
                        break;
                    }
                }
            }
        }

    }

    public void addCommunity(HnCommunityCommentModle.DBean.ItemsBean itemsBean) {
        mData.add(0, itemsBean);
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
        setEmpty();
        if (mRecycler != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }
}
