package com.yuyin.live.ui.search.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.HnSearchEvent;
import com.reslibrarytwo.model.HnSearchModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.activity.HnCommunityTipActivity;
import com.yuyin.live.ui.search.adapter.HnSearchTipAdapter;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSearchTipFragment extends HnViewPagerBaseFragment {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;


    private String mSearchKey;
    private int mPage = 1;
    private View mEmptyLayout;
    private HnSearchTipAdapter mTipAdapter;
    private List<HnSearchModel.DBean.PostsBean> mUserData = new ArrayList<>();

    private boolean mWaitSearch = false;

    public static HnSearchTipFragment getInstance() {
        HnSearchTipFragment f = new HnSearchTipFragment();
        return f;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_search;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mSearchKey = getArguments().getString("id");
        initListener();

    }


    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getSearchData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mTipAdapter = new HnSearchTipAdapter(mUserData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_search));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mTipAdapter);

        mTipAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mTipAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mTipAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getSearchData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getSearchData();
            }
        });
        mTipAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mUserData.size()) return;
            HnCommunityTipActivity.luncher(mActivity, mUserData.get(position).getShort_posts_tag_id(), mUserData.get(position).getShort_posts_tag_text());
        });
    }

    @Override
    public void fetchData() {
        mPage = 1;
        getSearchData();
    }

    private void getSearchData() {
        mWaitSearch = false;
        if (mTipAdapter != null) mTipAdapter.setKeyword(mSearchKey);
        getSearch();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void searchKey(HnSearchEvent event) {
        if (!TextUtils.isEmpty(event.getKey())) {
            mSearchKey = event.getKey();
            mWaitSearch = true;
            if (4 == event.getPosition()) {
                mPage = 1;
                getSearchData();
            }
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && mWaitSearch) {
            mPage = 1;
            getSearchData();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }


    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mUserData == null || mUserData.size() < 1) {
            if (mTipAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mTipAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    private void getSearch() {
        OkGo.<HnSearchModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_SEARCH))
                .params("type", "4")
                .params("keyword", mSearchKey)
                .params("page", mPage + "")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnSearchModel>() {
                    @Override
                    public void onRequestSuccess(HnSearchModel model, String response) {
                        if (getActivity() == null) return;
                        refreshFinish();
                        if (model == null || model.getD() == null || model.getD().getPosts() == null) {
                            showEmptyView();
                        } else {
                            refreshFinish();
                            if (model == null || model.getD() == null || model.getD().getPosts() == null) {
                                showEmptyView();
                            } else {
                                if (mPage == 1) mUserData.clear();
                                mUserData.addAll(model.getD().getPosts());
                                mTipAdapter.notifyDataSetChanged();
                                showEmptyView();
                            }
                            HnUiUtils.setRefreshMode(mTipAdapter, mPage, 20, mUserData.size());


                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast( msg);
                        refreshFinish();
                        showEmptyView();
                        HnUiUtils.setRefreshMode(mTipAdapter, mPage, 20, mUserData.size());
                    }
                });
    }
}
