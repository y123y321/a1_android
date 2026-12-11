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
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnRoomRankLoveModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.adapter.HnRoomRankLoveAdapter;

import java.util.ArrayList;

import butterknife.BindView;

/**
 */

public class HnRoomRankLoveFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    public static final String LEVEL_LIKE = "lv1";
    public static final String LEVEL_TRUE_LOVE = "lv2";
    public static final String LEVEL_DEEP_LOVE = "lv3";

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mLoadingLayout;


    private HnRoomRankLoveAdapter mAdapter;

    private HnRankBiz mRankBiz;
    private String mRoomId;
    private String mDay = "0";
    private String mLevel = LEVEL_TRUE_LOVE;
    private int mPage = 1;
    private static final int PAGE_SIZE = 20;
    private boolean mLoadingMore;
    private boolean mHasMore = true;
    private View mEmptyLayout;

    public static HnRoomRankLoveFragment newInstance(String roomId) {
        return newInstance(roomId, LEVEL_TRUE_LOVE, "0");
    }

    public static HnRoomRankLoveFragment newInstance(String roomId, String level, String day) {
        HnRoomRankLoveFragment fragment = new HnRoomRankLoveFragment();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putString("level", level);
        bundle.putString("day", day);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_child_rank;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            mRoomId = arguments.getString("roomId", arguments.getString("id", "0"));
            mDay = arguments.getString("day", "0");
            mLevel = arguments.getString("level", LEVEL_TRUE_LOVE);
        }
        if (TextUtils.isEmpty(mRoomId)) {
            mRoomId = "0";
        }

        mRankBiz = new HnRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));

        //适配器
        mAdapter = new HnRoomRankLoveAdapter(new ArrayList<>());
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                requestNextPage();
            }
        });
        mRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (dy > 0 && !recyclerView.canScrollVertically(1)) {
                    requestNextPage();
                }
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getDefItemCount()) return;
                switch (view.getId()){
                    case R.id.mIvHeadLeft:
                        if (!"N".equals(mAdapter.getItem(position).getUser().getUser_rank_show_flg())) {
                            HnUserHomeActivity.luncher(mActivity, mAdapter.getItem(position).getUser().getUser_id());
                        }
                        break;
                    case R.id.mIvHeadRight:
                        if (!"N".equals(mAdapter.getItem(position).getGet_user().getUser_rank_show_flg())) {
                            HnUserHomeActivity.luncher(mActivity, mAdapter.getItem(position).getGet_user().getUser_id());
                        }
                        break;
                }
            }
        });
        //错误重新加载
        mLoadingLayout.setOnReloadListener(v -> {
            mPage = 1;
            mLoadingMore = false;
            mHasMore = true;
            fetchData();
        });
        mSpring.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                mLoadingMore = false;
                mHasMore = true;
                fetchData();
            }
        });
    }

    @Override
    public void fetchData() {
        mRankBiz.getRankLoveData(mRoomId, mDay, mLevel, mPage, PAGE_SIZE);
    }

    private void requestNextPage() {
        if (mLoadingMore || !mHasMore || mRankBiz == null || !isAdded()) {
            return;
        }
        mLoadingMore = true;
        mPage += 1;
        fetchData();
    }

    public void setDay(String day) {
        if (TextUtils.isEmpty(day) || TextUtils.equals(mDay, day)) {
            return;
        }
        mDay = day;
        mPage = 1;
        mLoadingMore = false;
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

    protected void refreshFinish() {
        if (mSpring != null) mSpring.refreshComplete();
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mRankBiz == null) return;
        if (mRankBiz.RankData.equals(type)) {
            refreshFinish();
            HnRoomRankLoveModel model = (HnRoomRankLoveModel) obj;
            if (model != null && model.getD() != null && model.getD().getRows() != null) {
                if (mPage == 1) {
                    mAdapter.setList(model.getD().getRows());
                } else {
                    mAdapter.addData(model.getD().getRows());
                }
                if (model.getD().getPagetotal() > 0) {
                    mHasMore = mPage < model.getD().getPagetotal();
                } else {
                    mHasMore = model.getD().getRows().size() >= PAGE_SIZE;
                }
            } else if (mPage > 1) {
                mHasMore = false;
            }
            mLoadingMore = false;
            showEmptyView();
            if (mHasMore) {
                mAdapter.getLoadMoreModule().loadMoreComplete();
            } else {
                mAdapter.getLoadMoreModule().loadMoreEnd(false);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        refreshFinish();
        mLoadingMore = false;
        if (mPage > 1) {
            mPage -= 1;
        }
        showEmptyView();
        mAdapter.getLoadMoreModule().loadMoreFail();
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mAdapter.getDefItemCount() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadingLayout);

    }


}
