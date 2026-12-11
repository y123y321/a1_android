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
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.event.HnSearchEvent;
import com.reslibrarytwo.model.HnSearchResultRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.search.adapter.HnSearchResultRoomAdapter;
import com.yuyin.live.biz.HnHomeBiz;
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

public class HnSearchRoomFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;


    private String mSearchRoomKey;
    private int mPage = 1;
    private View mEmptyLayout;
    private HnSearchResultRoomAdapter mRoomAdapter;
    private List<HnSearchResultRoomModel.DBean.ListBean> mRoomData = new ArrayList<>();

    private HnHomeBiz mHomeBiz;
    private boolean mWaitSearch = false;


    @BindView(R.id.mRlHistory)
    RelativeLayout mRlHistory;
    @BindView(R.id.mFlowTag)
    RecyclerView mFlowTag;
    private List<String> mHistoryData = new ArrayList<>();
    private CommRecyclerAdapter mHistoryAdapter;
    @BindView(R.id.mIvDelete)
    ImageView mIvDelete;

    public static HnSearchRoomFragment getInstance() {
        HnSearchRoomFragment f = new HnSearchRoomFragment();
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
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        initListener();
        mSearchRoomKey = getArguments().getString("id");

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
                mSearchRoomKey = mHistoryData.get(position);
                getSearchData();
            }
        });

        if (mIvDelete != null) {
            ExtKt.onClick(mIvDelete, 1000, imageView -> {
                HnHawkUtil.remove(HnHawkUtil.SearchHistoryRoom);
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
        mRoomAdapter = new HnSearchResultRoomAdapter(mRoomData);
        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_search));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mRoomAdapter);

//        mRoomAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
//        mRoomAdapter.getLoadMoreModule().setPreLoadNumber(6);
//        mRoomAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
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
    }

    @Override
    public void fetchData() {
        mPage = 1;
//        getSearchData();
        getHistoryData();
    }

    private void getHistoryData() {
        mHistoryData.clear();
        if (HnHawkUtil.get(HnHawkUtil.SearchHistoryRoom) != null) {
            mHistoryData.addAll(HnHawkUtil.get(HnHawkUtil.SearchHistoryRoom));
        }
        mHistoryAdapter.notifyDataSetChanged();
        mRlHistory.setVisibility(mHistoryData.size() == 0 ? View.GONE : View.VISIBLE);
    }

    private void getSearchData() {
        mWaitSearch = false;
        if (mRoomAdapter != null) mRoomAdapter.setKeyword(mSearchRoomKey);
        if (mHomeBiz != null) {
            mHomeBiz.searchRoomData(mSearchRoomKey, mPage);
        }
        if (!mHistoryData.contains(mSearchRoomKey)) {
            mHistoryData.add(mSearchRoomKey);
        }
        HnHawkUtil.insertHistoryRoom(HnHawkUtil.SearchHistoryRoom, mSearchRoomKey);
        if (mRlHistory != null) {
            mRlHistory.setVisibility(mHistoryData.size() == 0 ? View.GONE : View.VISIBLE);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void searchKey(HnSearchEvent event) {
        if (!TextUtils.isEmpty(event.getKey())) {
            mSearchRoomKey = event.getKey();
            mWaitSearch = true;
            if (1 == event.getPosition()) {
                mPage = 1;
                getSearchData();
            }
        }
    }

    public void searchRoom(HnSearchEvent event) {
        if (!TextUtils.isEmpty(event.getKey())) {
            mSearchRoomKey = event.getKey();
            mWaitSearch = true;
            if (1 == event.getPosition()) {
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
        if (mHomeBiz == null || getActivity() == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            refreshFinish();
            HnSearchResultRoomModel model = (HnSearchResultRoomModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mRoomData.clear();
                mRoomData.addAll(model.getD().getList());
                mRoomAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mRoomAdapter, mPage, 20, mRoomData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mHomeBiz == null || getActivity() == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mRoomAdapter, mPage, 20, mRoomData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mRoomData == null || mRoomData.size() < 1) {
            if (mRoomAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mRoomAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

}
