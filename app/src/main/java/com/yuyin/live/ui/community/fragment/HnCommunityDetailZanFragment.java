package com.yuyin.live.ui.community.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.community.activity.HnCommunityDetailActivity;
import com.yuyin.live.ui.community.adapter.HnCommunityZanPeopleAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnCommunityBiz;
import com.reslibrarytwo.model.HnCommunityZanPeopleModel;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 赞的人
 */

public class HnCommunityDetailZanFragment extends BaseScollFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;

    private List<HnCommunityZanPeopleModel.DBean.ItemsBean> mData = new ArrayList<>();
    private HnCommunityZanPeopleAdapter mAdapter;

    private HnCommunityBiz mCommunityBiz;
    private int mPage = 1;
    private View mEmptyLayout;
    private String mPostsId;

    public static HnCommunityDetailZanFragment getInstance() {
        HnCommunityDetailZanFragment fragment = new HnCommunityDetailZanFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.bbs_fragment_community_list;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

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
        if (mActivity == null || !isAdded()) return;
        mPostsId = getArguments().getString("postsId");
        mPage = 1;
        mCommunityBiz.getCommunityZanPeople(mPage, mPostsId);
    }


    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnCommunityZanPeopleAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                HnUserHomeActivity.luncher(mActivity, mData.get(position).getUser_id());
            }
        });


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data_community_zan));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    private void initListener() {

        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);

        mAdapter.getLoadMoreModule().setPreLoadNumber(15);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                mCommunityBiz.getCommunityZanPeople(mPage, mPostsId);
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
        if (mCommunityBiz.Commnunity_ZanPeopleList.equals(type)) {
            showSuccessView();
            HnCommunityZanPeopleModel model = (HnCommunityZanPeopleModel) obj;
            if (model == null || model.getD() == null || model.getD().getItems() == null) {
                setEmpty();
            } else {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getItems());
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();

                }
                HnUiUtils.setRefreshMode(mAdapter, mPage, 80, mData.size());
                setEmpty();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCommunityBiz == null) return;
        closeRefresh(mRefresh);
        refreshComplete();
        showSuccessView();

        if (mCommunityBiz.Commnunity_ZanPeopleList.equals(type)) {
            HnToastUtils.showToastShort(msg);
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 80, mData.size());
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


    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
    }
}
