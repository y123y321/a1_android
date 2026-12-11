package com.yuyin.live.ui.search.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;


import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.event.HnSearchEvent;
import com.reslibrarytwo.model.HnSearchResultUserModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.search.adapter.HnSearchResultUserAdapter;
import com.yuyin.live.biz.HnUserBiz;
import com.yuyin.live.utils.HnHawkUtil;
import com.hn.library.ext.ExtKt;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSearchUserFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;


    private String mSearchUserKey;
    private int mPage = 1;
    private View mEmptyLayout;
    private HnSearchResultUserAdapter mUserAdapter;
    private List<HnSearchResultUserModel.DBean.ListBean> mUserData = new ArrayList<>();

    private HnUserBiz mUserBiz;
    private boolean mWaitSearch = false;

    @BindView(R.id.mRlHistory)
    RelativeLayout mRlHistory;
    @BindView(R.id.mFlowTag)
    HnMeaRecyclerView mFlowTag;
    private List<String> mHistoryData = new ArrayList<>();
    private CommRecyclerAdapter mHistoryAdapter;
    @BindView(R.id.mIvDelete)
    ImageView mIvDelete;

    public static HnSearchUserFragment getInstance() {
        HnSearchUserFragment f = new HnSearchUserFragment();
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
        mSearchUserKey = getArguments().getString("id");
        mUserBiz = new HnUserBiz(mActivity);
        mUserBiz.setListener(this);
        initListener();
        initHistoryRv();
    }

    private void initHistoryRv() {
        mHistoryAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mHistoryData.size()) return;
                holder.setTextViewText(R.id.mTvHistory, mHistoryData.get(position));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_search_history;
            }

            @Override
            public int getItemCount() {
                return mHistoryData.size();
            }
        };
        mFlowTag.setAdapter(mHistoryAdapter);
        mFlowTag.setLayoutManager(new FlowLayoutManager());
        mHistoryAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mHistoryData.size()) return;
                mSearchUserKey = mHistoryData.get(position);
                getSearchData();
            }
        });

        if (mIvDelete != null) {
            ExtKt.onClick(mIvDelete, 1000, imageView -> {
                HnHawkUtil.remove(HnHawkUtil.SearchHistoryUser);
                mHistoryData.clear();
                mHistoryAdapter.notifyDataSetChanged();
                mRlHistory.setVisibility(View.GONE);
                return null;
            });
        }
    }


    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getSearchData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mUserAdapter = new HnSearchResultUserAdapter(mUserData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_search));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mUserAdapter);

//        mUserAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
//        mUserAdapter.getLoadMoreModule().setPreLoadNumber(6);
//        mUserAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
////            mPage += 1;
////            getSearchData();
//        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getSearchData();
            }
        });
        mUserAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mUserData.size()) return;
            HnUserHomeActivity.luncher(mActivity, mUserData.get(position).getUser_id());
        });
    }

    @Override
    public void fetchData() {
        mPage = 1;
//        getSearchData();
        getHistoryData();
    }

    private void getHistoryData() {
        mHistoryData.clear();
        if (HnHawkUtil.get(HnHawkUtil.SearchHistoryUser) != null) {
            mHistoryData.addAll(HnHawkUtil.get(HnHawkUtil.SearchHistoryUser));
        }
        mHistoryAdapter.notifyDataSetChanged();
        mRlHistory.setVisibility(mHistoryData.size() == 0 ? View.GONE : View.VISIBLE);
    }

    private void getSearchData() {
        mWaitSearch = false;
        if (mUserAdapter != null) mUserAdapter.setKeyword(mSearchUserKey);
        if (mUserBiz != null) {
            mUserBiz.searchUserData(mSearchUserKey, mPage);
        }
        if (!mHistoryData.contains(mSearchUserKey)) {
            mHistoryData.add(mSearchUserKey);
        }
        HnHawkUtil.insertHistoryUser(HnHawkUtil.SearchHistoryUser, mSearchUserKey);
        if (mRlHistory != null) {
            mRlHistory.setVisibility(mHistoryData.size() == 0 ? View.GONE : View.VISIBLE);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void searchKey(HnSearchEvent event) {
        if (!TextUtils.isEmpty(event.getKey())) {
            mSearchUserKey = event.getKey();
            mWaitSearch = true;
            if (0 == event.getPosition()) {
                mPage = 1;
                getSearchData();
            }
        }
    }

    public void searchUser(HnSearchEvent event) {
        if (!TextUtils.isEmpty(event.getKey())) {
            mSearchUserKey = event.getKey();
            mWaitSearch = true;
            if (0 == event.getPosition()) {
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


    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mUserBiz == null || getActivity() == null) return;
        if (mUserBiz.UserList.equals(type)) {
            refreshFinish();
            HnSearchResultUserModel model = (HnSearchResultUserModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mUserData.clear();
                mUserData.addAll(model.getD().getList());
                mUserAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mUserAdapter, mPage, 20, mUserData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mUserBiz == null || getActivity() == null) return;
        if (mUserBiz.UserList.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mUserAdapter, mPage, 20, mUserData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mUserData == null || mUserData.size() < 1) {
            if (mUserAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mUserAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

}
