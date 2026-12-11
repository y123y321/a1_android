package com.yuyin.live.ui.search.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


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
import com.reslibrarytwo.event.HnSearchEvent;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.search.adapter.HnSearchSkillAdapter;
import com.yuyin.live.biz.HnSkillBiz;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSearchSkillFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;


    private String mSearchKey;
    private int mPage = 1;
    private View mEmptyLayout;
    private HnSearchSkillAdapter mAdapter;
    private List<HnSkillUserListModel.DBean.ListBean> mUserData = new ArrayList<>();

    private HnSkillBiz mSkillBiz;
    private boolean mWaitSearch = false;

    public static HnSearchSkillFragment getInstance() {
        HnSearchSkillFragment f = new HnSearchSkillFragment();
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
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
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
        mAdapter = new HnSearchSkillAdapter(mUserData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_search));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);

        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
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
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mUserData.size()) return;
            HnUserHomeActivity.luncher(mActivity, mUserData.get(position).getUser_id());
        });
    }

    @Override
    public void fetchData() {
        mPage = 1;
        getSearchData();
    }

    private void getSearchData() {
        mWaitSearch = false;
        if (mAdapter != null) mAdapter.setKeyword(mSearchKey);
        if (mSkillBiz != null)
            mSkillBiz.getSearchSkill(mSearchKey, mPage);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void searchKey(HnSearchEvent event) {
        if (!TextUtils.isEmpty(event.getKey())) {
            mSearchKey = event.getKey();
            mWaitSearch = true;
            if (2 == event.getPosition()) {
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
        if (mAdapter != null) mAdapter.setPlayingStop();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }


    @Override
    public void requesting() {
 /*  HnHawkUtil.remove(HnHawkUtil.SearchHistory);
                ((HnSearchResultActivity) getActivity()).clearHistory();*/
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mSkillBiz == null || getActivity() == null) return;
        if (mSkillBiz.SkillSearch.equals(type)) {
            refreshFinish();
            HnSkillUserListModel model = (HnSkillUserListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mUserData.clear();
                mUserData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mUserData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mSkillBiz == null || getActivity() == null) return;
        if (mSkillBiz.SkillSearch.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mUserData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mUserData == null || mUserData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mAdapter != null) mAdapter.setPlayingStop();
    }
}
