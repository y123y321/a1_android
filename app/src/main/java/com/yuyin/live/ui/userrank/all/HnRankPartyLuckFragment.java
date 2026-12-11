package com.yuyin.live.ui.userrank.all;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.tab.SegmentTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnLuckRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.adapter.HnRankPartyLuckAdapter;

import java.util.ArrayList;

import butterknife.BindView;

/** 幸运榜。 */
public class HnRankPartyLuckFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    private static final String DAY_TODAY = "0";
    private static final String DAY_YESTERDAY = "1";

    @BindView(R.id.mSlidTab)
    SegmentTabLayout mSlidTab;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mLoadingLayout;

    private final ArrayList<HnLuckRankModel.DBean.ListBean> mData = new ArrayList<>();
    private HnRankPartyLuckAdapter mAdapter;
    private HnRankBiz mRankBiz;
    private String mRoomId = "0";
    private String mDay = DAY_TODAY;
    private static final int PAGE_SIZE = 20;
    private int mPage = 1;
    private boolean mLoadingMore;
    private boolean mHasMore = true;
    private View mEmptyLayout;

    public static HnRankPartyLuckFragment newInstance(String roomId) {
        HnRankPartyLuckFragment fragment = new HnRankPartyLuckFragment();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", TextUtils.isEmpty(roomId) ? "0" : roomId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rank_lucky;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            mRoomId = arguments.getString("roomId", "0");
        }
        if (TextUtils.isEmpty(mRoomId)) {
            mRoomId = "0";
        }

        mRankBiz = new HnRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.white));

        mAdapter = new HnRankPartyLuckAdapter(mData);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);
        mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.white));
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                requestNextPage();
            }
        });
        // 部分场景下列表没有触发 BaseQuickAdapter 的加载回调，滑到底部时兜底请求下一页。
        mRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (dy > 0 && !recyclerView.canScrollVertically(1)) {
                    requestNextPage();
                }
            }
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            String userId = mData.get(position).getDisplayUserId();
            if (!TextUtils.isEmpty(userId)) {
                HnUserHomeActivity.luncher(mActivity, userId);
            }
        });

        mEmptyLayout = LayoutInflater.from(mActivity).inflate(
                R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout emptyLoading = mEmptyLayout.findViewById(R.id.mLoading);
        emptyLoading.setEmptyText(getString(R.string.now_no_data));
        emptyLoading.setStatus(HnLoadingLayout.Empty);

        mLoadingLayout.setOnReloadListener(v -> {
            mPage = 1;
            mLoadingMore = true;
            mHasMore = true;
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            fetchData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                mLoadingMore = true;
                mHasMore = true;
                fetchData();
            }
        });

        mSlidTab.setTabData(new String[]{"今日", "昨日"}, null, null);
        mSlidTab.setCurrentTab(0);
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                setDay(position == 0 ? DAY_TODAY : DAY_YESTERDAY);
            }

            @Override
            public void onTabReselect(int position) {
            }
        });
    }

    @Override
    public void fetchData() {
        if (mRankBiz != null) {
            mRankBiz.getRankLuckData(mRoomId, mDay, mPage, PAGE_SIZE);
        }
    }

    private void requestNextPage() {
        if (mLoadingMore || !mHasMore || mRankBiz == null || !isAdded()) {
            return;
        }
        mLoadingMore = true;
        mPage += 1;
        fetchData();
    }

    private void setDay(String day) {
        if (TextUtils.equals(mDay, day)) return;
        mDay = day;
        mPage = 1;
        mLoadingMore = true;
        mHasMore = true;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("day", day);
        }
        if (mRankBiz != null && isAdded()) {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            fetchData();
        }
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mRankBiz == null || !mRankBiz.RankLuckData.equals(type)) return;
        if (mRefresh != null) mRefresh.refreshComplete();
        HnLuckRankModel model = (HnLuckRankModel) obj;
        if (mPage == 1) {
            mData.clear();
        }
        ArrayList<HnLuckRankModel.DBean.ListBean> items = new ArrayList<>();
        if (model != null && model.getD() != null) {
            items.addAll(model.getD().getItems());
            mData.addAll(items);
            if (model.getD().getPagetotal() > 0) {
                mHasMore = mPage < model.getD().getPagetotal();
            } else {
                mHasMore = items.size() >= PAGE_SIZE;
            }
        } else {
            mHasMore = false;
        }
        mLoadingMore = false;
        if (mPage == 1) {
            // setList 会同步刷新数据，并重置上一轮可能处于 End 状态的加载模块。
            mAdapter.setList(new ArrayList<>(mData));
        } else {
            mAdapter.addData(items);
        }
        showEmptyView();
        if (mHasMore) {
            mAdapter.getLoadMoreModule().loadMoreComplete();
        } else {
            mAdapter.getLoadMoreModule().loadMoreEnd(false);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mRankBiz == null || !mRankBiz.RankLuckData.equals(type)) return;
        if (mRefresh != null) mRefresh.refreshComplete();
        mLoadingMore = false;
        if (mPage > 1) {
            mPage -= 1;
        } else {
            mHasMore = false;
        }
        showEmptyView();
        if (mAdapter != null) {
            mAdapter.getLoadMoreModule().loadMoreFail();
        }
    }

    private void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mData.isEmpty()) {
            if (mEmptyLayout.getParent() instanceof ViewGroup) {
                ((ViewGroup) mEmptyLayout.getParent()).removeView(mEmptyLayout);
            }
            mAdapter.setEmptyView(mEmptyLayout);
        }
        setNetwork(mLoadingLayout);
    }
}
