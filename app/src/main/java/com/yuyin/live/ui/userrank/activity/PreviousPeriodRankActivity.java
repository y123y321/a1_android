package com.yuyin.live.ui.userrank.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnRankPartyOrLiveModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.adapter.HnRankPartyOrLiveAdapter;
import com.yuyin.live.ui.userrank.partyorlive.HnRankLiveFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class PreviousPeriodRankActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;

    @BindView(R.id.rlLastRank)
    RelativeLayout rlLastRank;
    @BindView(R.id.tvLastTime)
    TextView tvLastTime;


    private HnRankPartyOrLiveAdapter mAdapter;
    private List<HnRankPartyOrLiveModel.DBean.ListBean> mHeadData = new ArrayList<>();


    private ViewHolder mHeadHolder;
    private View mHeadView;

    private HnRankBiz mRankBiz;
    private int mPage = 1;

    public static void actionStart(Activity activity) {
        activity.startActivity(new Intent(activity, PreviousPeriodRankActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_previousperiod_rank;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        ((TextView) findViewById(R.id.tvPreviousRankTitle)).setText(getString(R.string.party_previous_hourly_rank, HnAppConfigUtil.getAppName()));
        setShowTitleBar(false);
        setSwipeBackEnable(true);
        setImmersionStatue();

        mRankBiz = new HnRankBiz(PreviousPeriodRankActivity.this);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText(R.string.now_no_party_or_live_rank);

        //适配器
        mAdapter = new HnRankPartyOrLiveAdapter(true, new ArrayList<>());
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                getInitData();
            }
        });

        mRecycler.setLayoutManager(new HnLinearLayoutManager(PreviousPeriodRankActivity.this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        mHeadView = getLayoutInflater().inflate(R.layout.layout_rank_partyor_live_head, null);
        if (mHeadView != null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }
        mHeadHolder.mTvGoOne.setOnClickListener(view -> {
            if (mHeadData.size() > 0) {
                HnRoomEnterActivity.luncher(PreviousPeriodRankActivity.this, mHeadData.get(0).getRoom_id(), false, "0", null);
            }
        });
        mHeadHolder.mIvImgOne.setOnClickListener(view -> {
            if (mHeadData.size() > 0) {
                HnUserHomeActivity.luncher(PreviousPeriodRankActivity.this, mHeadData.get(0).getUser_id());
            }
        });

        mHeadHolder.mTvGoTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1) {
                HnRoomEnterActivity.luncher(PreviousPeriodRankActivity.this, mHeadData.get(1).getRoom_id(), false, "0", null);
            }
        });
        mHeadHolder.mIvImgTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1) {
                HnUserHomeActivity.luncher(PreviousPeriodRankActivity.this, mHeadData.get(1).getUser_id());
            }
        });
        mHeadHolder.mTvGoThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2) {
                HnRoomEnterActivity.luncher(PreviousPeriodRankActivity.this, mHeadData.get(2).getRoom_id(), false, "0", null);
            }
        });
        mHeadHolder.mIvImgThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2) {
                HnUserHomeActivity.luncher(PreviousPeriodRankActivity.this, mHeadData.get(2).getUser_id());
            }
        });
        mAdapter.addHeaderView(mHeadView);
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getData().size()) return;
                switch (view.getId()) {
                    case R.id.mIvImage:
                        break;
                    case R.id.mTvGo:
                        HnRoomEnterActivity.luncher(PreviousPeriodRankActivity.this, mAdapter.getData().get(position).getRoom_id(), false, "0", null);
                        break;
                }
            }
        });

        //错误重新加载
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            mPage = 1;
            getInitData();
        });
        mSpring.setMode(PtrFrameLayout.Mode.REFRESH);
        mSpring.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mPage = 1;
                getInitData();
            }
        });
    }

    @Override
    public void getInitData() {
        mRankBiz.getLastRankPartyData(mPage);
    }

    protected void setEmpty() {
        if (mAdapter == null || mLoadingLayout == null) return;
        if (mHeadData.size() < 1 && mAdapter.getData().size() < 1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        } else {
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        }
        if (mHeadHolder == null) return;
        if (mAdapter.getData().size() < 1) {
            mHeadHolder.mTvEmpty.setVisibility(View.VISIBLE);
        } else {
            mHeadHolder.mTvEmpty.setVisibility(View.GONE);
        }
        setNetwork(mLoadingLayout);
    }

    private void setHeadMessage() {
        if (mHeadView == null) return;
        if (mHeadHolder == null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }

        if (mHeadData == null || mHeadData.size() < 1) {
            mHeadHolder.mLlRankOne.setVisibility(View.GONE);
            mHeadHolder.mLlRankTwo.setVisibility(View.GONE);
            mHeadHolder.mLlRankThree.setVisibility(View.GONE);
        } else {
            mHeadHolder.mLlRankOne.setVisibility(View.VISIBLE);
            mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
            mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);

            mHeadHolder.mTvGoOne.setText(R.string.go_to_room);
            mHeadHolder.mTvGoTwo.setText(R.string.go_to_room);
            mHeadHolder.mTvGoThree.setText(R.string.go_to_room);

            if (mHeadData.size() > 0) {
                FrescoConfig.getGlideGifControllerMin(this, mHeadHolder.mIvImgOne, mHeadData.get(0).getRoom_cover(), 14);
                mHeadHolder.mTvNameOne.setText(mHeadData.get(0).getRoom_name());
                mHeadHolder.mTvNumOne.setText(mHeadData.get(0).getParty_price());
            }
            if (mHeadData.size() > 1) {
                FrescoConfig.getGlideGifControllerMin(this, mHeadHolder.mIvImgTwo, mHeadData.get(1).getRoom_cover(), 14);
                mHeadHolder.mTvNameTwo.setText(mHeadData.get(1).getRoom_name());
                mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getParty_price());
            } else {
                FrescoConfig.getGlideGifController(this, mHeadHolder.mIvImgTwo, R.drawable.logo, 14);
                mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumTwo.setText("—");
                mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

            }
            if (mHeadData.size() > 2) {
                FrescoConfig.getGlideGifControllerMin(this, mHeadHolder.mIvImgThree, mHeadData.get(2).getRoom_cover(), 14);
                mHeadHolder.mTvNameThree.setText(mHeadData.get(2).getRoom_name());
                mHeadHolder.mTvNumThree.setText(mHeadData.get(2).getParty_price());
            } else {
                FrescoConfig.getGlideGifController(this, mHeadHolder.mIvImgThree, R.drawable.logo, 14);
                mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumThree.setText("—");
                mHeadHolder.mTvGoThree.setVisibility(View.GONE);
            }

        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (HnRankBiz.RankPartyLastData.equals(type)) {
            refreshFinish();
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            HnRankPartyOrLiveModel model = (HnRankPartyOrLiveModel) obj;
            if (model.getD() == null || model.getD().getList() == null || model.getD().getList() == null) {
                setEmpty();
                return;
            }
            if (mPage == 1) {
                mHeadData.clear();
                mAdapter.getData().clear();
                if (model.getD().getList().size() > 3) {
                    mHeadData.addAll(model.getD().getList().subList(0, 3));
                    mAdapter.getData().addAll(model.getD().getList().subList(3, model.getD().getList().size()));
                } else {
                    mHeadData.addAll(model.getD().getList());
                }
            } else {
                mAdapter.getData().addAll(model.getD().getList().subList(3, model.getD().getList().size()));
            }

            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }

            String hourFromSecond = DateUtils.getHourFromSecond(model.getD().getEnd_time() * 1000);
            if (!TextUtils.isEmpty(hourFromSecond)) {
                try {
                    int i = Integer.parseInt(hourFromSecond);
                    tvLastTime.setText("上一时间段：" + (i - 1) + "点-" + i + "点");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            setHeadMessage();
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        refreshFinish();
        HnToastUtils.showToastShort(msg);
        setEmpty();
    }

    @OnClick({R.id.ivBack})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ivBack:
                finish();
                break;
        }
    }

    protected void refreshFinish() {
        if (mSpring != null) mSpring.refreshComplete();
    }

    static class ViewHolder {

        @BindView(R.id.mIvImgTwo)
        FrescoImageView mIvImgTwo;
        @BindView(R.id.mTvNameTwo)
        TextView mTvNameTwo;
        @BindView(R.id.mTvGoTwo)
        TextView mTvGoTwo;


        @BindView(R.id.mIvImgOne)
        FrescoImageView mIvImgOne;
        @BindView(R.id.mTvNameOne)
        TextView mTvNameOne;
        @BindView(R.id.mTvGoOne)
        TextView mTvGoOne;


        @BindView(R.id.mIvImgThree)
        FrescoImageView mIvImgThree;
        @BindView(R.id.mTvNameThree)
        TextView mTvNameThree;
        @BindView(R.id.mTvGoThree)
        TextView mTvGoThree;


        @BindView(R.id.mTvNumTwo)
        HnSkinTextView mTvNumTwo;
        @BindView(R.id.mTvNumOne)
        HnSkinTextView mTvNumOne;
        @BindView(R.id.mTvNumThree)
        HnSkinTextView mTvNumThree;


        @BindView(R.id.mLlRankTwo)
        LinearLayout mLlRankTwo;
        @BindView(R.id.mLlRankOne)
        LinearLayout mLlRankOne;
        @BindView(R.id.mLlRankThree)
        LinearLayout mLlRankThree;

        @BindView(R.id.mLlGIFOne)
        LinearLayout mLlGIFOne;
        @BindView(R.id.mLlGIFTwo)
        LinearLayout mLlGIFTwo;
        @BindView(R.id.mLlGIFThree)
        LinearLayout mLlGIFThree;

        @BindView(R.id.mTvEmpty)
        TextView mTvEmpty;

        @BindView(R.id.mIvGIFOne)
        FrescoImageView mIvGIFOne;
        @BindView(R.id.mIvGIFTwo)
        FrescoImageView mIvGIFTwo;
        @BindView(R.id.mIvGIFThree)
        FrescoImageView mIvGIFThree;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }
}
