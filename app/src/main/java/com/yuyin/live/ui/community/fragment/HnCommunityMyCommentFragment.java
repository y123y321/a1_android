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
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.community.activity.HnCommunityCommentActivity;
import com.yuyin.live.ui.community.activity.HnCommunityDetailActivity;
import com.yuyin.live.ui.community.adapter.HnCommunityMyCommentAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.reslibrarytwo.model.HnCommunityMyCommentModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：我的评论帖子
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnCommunityMyCommentFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;


    private List<HnCommunityMyCommentModel.DBean.ItemsBean> mData = new ArrayList<>();
    private HnCommunityMyCommentAdapter mAdapter;

    private HnCommunityBiz mCommunityBiz;
    private int mPage = 1;
    private View mEmptyLayout;


    public static HnCommunityMyCommentFragment getInstance() {
        HnCommunityMyCommentFragment fragment = new HnCommunityMyCommentFragment();
        return fragment;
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
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data_comment_community));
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
        mCommunityBiz.getCommunityMyComment(mPage);

    }


    private void initAdapter() {
        if (mActivity == null) return;

        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCommunityMyCommentAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());

        mRecycler.setAdapter(mAdapter);


        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(mActivity, mData.get(position).getComment_user_id());
                } else if (view.getId() == R.id.mIvUserHead) {
                    HnUserHomeActivity.luncher(mActivity, mData.get(position).getUser_id());
                } else if (view.getId() == R.id.mTvContent) {
                    if (TextUtils.isEmpty(mData.get(position).getShort_posts_id()) || "0".equals(mData.get(position).getShort_posts_id())) {
                        mActivity.setTipDialog(HnUiUtils.getString(R.string.now_no_community_delete), HnTipDialog.Builder.ICON_TYPE_FAIL);
                    } else {
                        if ("Y".equals(mData.get(position).getIs_comment())) {
                            HnCommunityDetailActivity.luncher(mActivity, mData.get(position).getShort_posts_id());
                        } else {
                            HnCommunityCommentActivity.luncher(mActivity, mData.get(position).getComment_id(), mData.get(position).getShort_posts_id());
                        }
                    }

                } else if (view.getId() == R.id.mRlClick) {
                    if (TextUtils.isEmpty(mData.get(position).getShort_posts_id()) || "0".equals(mData.get(position).getShort_posts_id())) {
                        mActivity.setTipDialog(HnUiUtils.getString(R.string.now_no_community_delete), HnTipDialog.Builder.ICON_TYPE_FAIL);
                    } else {
                        HnCommunityDetailActivity.luncher(mActivity, mData.get(position).getShort_posts_id());
                    }
                }
            }
        });


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data_comment_community));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initListener() {

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                mCommunityBiz.getCommunityMyComment(mPage);
            }
        });
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                mCommunityBiz.getCommunityMyComment(mPage);
            }
        });

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCommunityBiz == null) return;
        mActivity.closeRefresh(mRefresh);
        if (mCommunityBiz.Commnunity_MyCommentList.equals(type)) {
            showSuccessView();
            HnCommunityMyCommentModel model = (HnCommunityMyCommentModel) obj;
            if (model == null || model.getD() == null || model.getD().getItems() == null) {
                setEmpty();
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getItems());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();

                }
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
                setEmpty();

            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCommunityBiz == null) return;
        mActivity.closeRefresh(mRefresh);
        showSuccessView();
        if (mCommunityBiz.Commnunity_MyCommentList.equals(type)) {
            HnToastUtils.showToastShort(msg);
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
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
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoading);
    }


    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
    }


}
