package com.yuyin.live.live.fragment;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import com.reslibrarytwo.model.HnRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.live.biz.HnLiveRankBiz;
import com.yuyin.live.live.adapter.HnLiveRoomRankAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnLiveRoomRankFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mLoadingLayout;


    private HnLiveRoomRankAdapter mAdapter;
    private List<HnRankModel.DBean.RankBean> mData = new ArrayList<>();

    private String mRoomId, mRankType = HnLiveRankBiz.LIVE_RANK_DAY;

    private HnLiveRankBiz mRankBiz;

    private View mEmptyView;

    private boolean isHost;

    public static HnLiveRoomRankFragment newInstance(String roomId, String category, boolean isHost) {
        HnLiveRoomRankFragment fragment = new HnLiveRoomRankFragment();
        Bundle bundle = new Bundle();
        bundle.putString("roomId",roomId);
        bundle.putString("category",category);
        bundle.putBoolean("isHost",isHost);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_live_room_rank;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRankType = getArguments().getString("category", HnLiveRankBiz.LIVE_RANK_DAY);
        isHost = getArguments().getBoolean("isHost");

        mRankBiz = new HnLiveRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);

        mEmptyView = mActivity.getLayoutInflater().inflate(R.layout.empty_data_layout, null);
        HnLoadingLayout m1 = mEmptyView.findViewById(R.id.mLoading);
        mEmptyView.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
        m1.setEmptyText("虚位以待，给主播赠送礼物\n就有机会上榜哦~");
        m1.setStatus(HnLoadingLayout.Empty);

        mAdapter = new HnLiveRoomRankAdapter(mData);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            if ("-999".equals(mData.get(position).getUser_id())) return;
            if (!"N".equals(mData.get(position).getUser_rank_show_flg())) {
                if (!isHost){
                    HnUserHomeActivity.luncher(mActivity, mData.get(position).getUser_id());
                }
            }
        });
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            fetchData();
        });
        mSpring.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                fetchData();
            }
        });
    }

    @Override
    public void fetchData() {
        mRankBiz.getLiveRoomRankList(mRoomId, mRankType);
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
        if (mRankBiz.LiveRoomRank.equals(type)) {
            if (mActivity == null) return;
            refreshFinish();
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            HnRankModel model = (HnRankModel) obj;
            if (model.getD() == null || model.getD().getRank() == null || model.getD().getRank() == null) {
                setEmpty();
                return;
            }

            mData.clear();
            if (model.getD() == null) {
                return;
            }
            if (model.getD().getRank() != null){
                if (model.getD().getRank().size() == 0){
                    setEmpty();
                    return;
                }else {
                    mData.addAll(model.getD().getRank());
                }
            }
            if (mAdapter != null){
                mAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        refreshFinish();
        HnToastUtils.showToastShort(msg);
        setEmpty();
    }

    protected void setEmpty() {
        if (isAdded()) {
            if (mActivity == null) return;
            if (mAdapter == null || mLoadingLayout == null) return;
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            setNetwork(mLoadingLayout);
            showLiveEmptyView();
        }
    }

    private synchronized void showLiveEmptyView() {
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyView != null) {
                if (mEmptyView.getParent() != null) {
                    ((ViewGroup) (mEmptyView.getParent())).removeView(mEmptyView);
                }
                mAdapter.setEmptyView(mEmptyView);
            }
        }
    }
}
