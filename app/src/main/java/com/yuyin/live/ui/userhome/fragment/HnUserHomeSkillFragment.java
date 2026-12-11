package com.yuyin.live.ui.userhome.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.skill.activity.HnSkillUserCenterActivity;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeSkillAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：用户主页小视频
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUserHomeSkillFragment extends BaseScollFragment {
    public static final String TAG = "HnUserHomeSkillFragment";
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;

    private View mEmptyLayout;
    private int mPage = 1;
    private String mUid;

//    private HnSkillUserSkillAdapter mAdapter;
    private List<HnSkillUserListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnUserHomeSkillAdapter mAdapter;

    private HnUserMessageDetailModel.DBean mUserBean;

    public static HnUserHomeSkillFragment newInstance(String uid) {
        return new HnUserHomeSkillFragment();
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mUid = getArguments().getString("id","");
        if (mRefresh != null && mRefresh.getLayoutParams() != null){
            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) mRefresh.getLayoutParams();
            params.leftMargin = (int) HnUtils.dp2px(getResources(),16.0f);
            params.bottomMargin = (int) HnUtils.dp2px(getResources(),64.0f);
            mRefresh.setLayoutParams(params);
        }
        initAdapter();
        setLisenter();
    }

    @Override
    public void fetchData() {
        if (mActivity != null){
            mUserBean = ((HnUserHomeActivity) mActivity).getUserInfo();
        }
        if (mUserBean != null && mUserBean.getTechnician_list() != null && !mUserBean.getTechnician_list().isEmpty()){
            refreshFinish();
            refreshComplete();
            if (mPage == 1) {
                mData.clear();
            }
            mData.addAll(mUserBean.getTechnician_list());
            mAdapter.addData(mUserBean.getTechnician_list());
            mAdapter.notifyDataSetChanged();
            showEmptyView();
        }else {
            refreshFinish();
            refreshComplete();
            showEmptyView();
        }
    }


    private void initAdapter() {
        setLoadViewState(HnLoadingLayout.Loading, mLoading);
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                fetchData();
            }
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));

        mAdapter = new HnUserHomeSkillAdapter(HnUserControl.getInstance().isMe(mUid));
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
    }

    private void setLisenter() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
//        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
//        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
//        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
//            @Override
//            public void onLoadMore() {
//                mAdapter.getLoadMoreModule().loadMoreEnd(false);
//            }
//        });

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                if (position >= mData.size()) return;
//                switch (view.getId()) {
//                    case R.id.mTvOrders:
//                        HnSkillSureOrderActivity.luncher(mActivity, mUid, mData.get(position).getTechnician_id());
//                        break;
//                    case R.id.mRlClick:
//                        HnSkillUserCenterActivity.luncher(
//                                mActivity,
//                                mUid,
//                                mData.get(position).getTechnician_id(),
//                                mData.get(position).getSkill_name()
//                        );
//                        break;
//                }
                switch (view.getId()){
                    case R.id.mRlRoot:
                        if (mActivity == null) return;
                        HnSkillUserCenterActivity.luncher(
                                mActivity,
                                mData.get(position).getUser_id(),
                                mData.get(position).getTechnician_id(),
                                mData.get(position).getSkill_name()
                        );
                        break;
                    case R.id.mTvOrders:
                        HnSkillSureOrderDialog
                                .newInstance(mData.get(position).getUser_id(),mData.get(position).getTechnician_id())
                                .show(getChildFragmentManager(),"");
                        break;
                }
            }
        });

    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoading);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }


    @Override
    public void onDestroy() {
        super.onDestroy();

    }

    @Override
    public void pullToRefresh() {
        mPage = 1;
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (this.getActivity() instanceof HnUserHomeActivity) {
            ((HnUserHomeActivity) (this.getActivity())).refreshComplete();
        }
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }

    @Override
    public void onPause() {
        super.onPause();
        if(mAdapter != null){
            HnLogUtils.logMediaPlayRelease(getClass().getSimpleName() + " onPause");
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser){
            if(mAdapter != null){
//                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName() + " setUserVisibleHint:");
//                mAdapter.setPlayingStop();
            }
        }
    }
}
