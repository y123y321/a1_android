package com.yuyin.live.ui.userrank.partyorlive;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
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
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.adapter.HnRankPartyOrLiveAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.ButterKnife;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/**
 * 玩柚小时榜
 */

public class HnRankPartyHourFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;

    @BindView(R.id.rlLastRank)
    RelativeLayout rlLastRank;
    @BindView(R.id.tvTime)
    TextView tvTime;

    private HnRankPartyOrLiveAdapter mAdapter;
    private List<HnRankPartyOrLiveModel.DBean.ListBean> mHeadData = new ArrayList<>();


    private ViewHolder mHeadHolder;
    private View mHeadView;

    private HnRankBiz mRankBiz;
    private int mPage = 1;

    private Disposable disposable;

    public static HnRankPartyHourFragment newInstance() {
        HnRankPartyHourFragment fragment = new HnRankPartyHourFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rank_party_or_live;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
//        rlLastRank.setVisibility(View.VISIBLE);
        rlLastRank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                PreviousPeriodRankActivity.actionStart(mActivity);
            }
        });

        mRankBiz = new HnRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText(R.string.now_no_party_or_live_rank);

        //适配器
        mAdapter = new HnRankPartyOrLiveAdapter(true, new ArrayList<HnRankPartyOrLiveModel.DBean.ListBean>());
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                fetchData();
            }
        });

        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        mHeadView = getLayoutInflater().inflate(R.layout.layout_rank_partyor_live_head, null);
        if (mHeadView != null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }
        mHeadHolder.mTvGoOne.setOnClickListener(view -> {
            if (mHeadData.size() > 0) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(0).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mHeadData.get(0).getRoom_id(), false, "0", null);
            }
        });

        mHeadHolder.mTvGoTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(1).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mHeadData.get(1).getRoom_id(), false, "0", null);
            }
        });
        mHeadHolder.mTvGoThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2) {
//                HnRoomEnterActivity.luncher(getActivity(),mHeadData.get(2).getRoom_id(),false,"0",null);
                HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mHeadData.get(2).getRoom_id(), false, "0", null);
            }
        });
        mHeadHolder.mTvEmpty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mPage = 1;
                fetchData();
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
//                        HnRoomEnterActivity.luncher(getActivity(), mAdapter.getData().get(position).getRoom_id(),false,"0",null);
                        HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_PARTY_RANK(), mAdapter.getData().get(position).getRoom_id(), false, "0", null);
                        break;
                }
            }
        });

        //错误重新加载
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            mPage = 1;
            fetchData();
        });
        mSpring.setMode(PtrFrameLayout.Mode.REFRESH);
        mSpring.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
    }

    @Override
    public void fetchData() {
        mRankBiz.getRankPartyData(mPage, HnRankBiz.RANK_DAILY);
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
        refreshFinish();
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (HnRankBiz.RankPartyOrLiveData.equals(type) || HnRankBiz.RankPartyLastData.equals(type)) {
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
                    mAdapter.setThreeCoin(Long.parseLong(mHeadData.get(2).getParty_price()));
                } else {
                    mHeadData.addAll(model.getD().getList());
                }
            } else {
                mAdapter.getData().addAll(model.getD().getList().subList(3, model.getD().getList().size()));
            }

            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }
//            startHeartBeat(model.getD().getEnd_time());
        }

        setHeadMessage();
        setEmpty();
        HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
    }

    public void startHeartBeat(long end_time) {
        final long[] time = {end_time - System.currentTimeMillis() / 1000};
        closeHeartBeatObservable();
        if (disposable != null) disposable.dispose();
        disposable = Observable.interval(0, 1, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (mActivity == null || mActivity.isFinishing()) return;
                    time[0] = time[0] - 1;
                    if (tvTime != null) {
                        tvTime.setText("距离榜单结束：" + DateUtils.secondToTime(time[0]));
                    }
                    if (time[0] == 0) {
                        closeHeartBeatObservable();
                        fetchData();
                    }
                });

    }

    private void closeHeartBeatObservable() {
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        closeHeartBeatObservable();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        closeHeartBeatObservable();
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
            if (mHeadData.size() < 1 && mAdapter.getData().size() < 1) {
//                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            } else {
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            }
            if (mHeadHolder == null) return;
            if (mAdapter.getData().size() < 1) {
                if (mHeadData.size() == 0) {
                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgOne, R.drawable.logo);
                    mHeadHolder.mTvNameOne.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumOne.setText("—");
                    mHeadHolder.mTvGoOne.setVisibility(View.GONE);

                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvImgTwo, R.drawable.logo);
                    mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumTwo.setText("—");
                    mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgThree, R.drawable.logo);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                if (mHeadData.size() == 1) {
                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgTwo, R.drawable.logo);
                    mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumTwo.setText("—");
                    mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgThree, R.drawable.logo);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                if (mHeadData.size() == 2) {
                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvImgThree, R.drawable.logo);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                mHeadHolder.mTvEmpty.setVisibility(View.VISIBLE);
                mHeadHolder.mViewLine.setVisibility(View.GONE);

            } else {
                mHeadHolder.mTvEmpty.setVisibility(View.GONE);
                mHeadHolder.mViewLine.setVisibility(View.VISIBLE);
            }
            setNetwork(mLoadingLayout);
        }

    }

    private void setHeadMessage() {
        if (mHeadView == null || mActivity == null) return;
        if (mHeadHolder == null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }

        if (mHeadData == null || mHeadData.size() < 1) {

        } else {
            if (getActivity() == null || mActivity == null) return;
            mHeadHolder.mLlRankOne.setVisibility(View.VISIBLE);
            mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
            mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);

            mHeadHolder.mTvGoOne.setText(R.string.go_to_room);
            mHeadHolder.mTvGoTwo.setText(R.string.go_to_room);
            mHeadHolder.mTvGoThree.setText(R.string.go_to_room);

            if (mHeadData.size() > 0) {
                FrescoExtKt.setControllerDefUrl(mHeadHolder.mIvImgOne, mHeadData.get(0).getRoom_cover());
                mHeadHolder.mTvNameOne.setText(mHeadData.get(0).getRoom_name());
                mHeadHolder.mTvNumOne.setText("-");
//                mHeadHolder.mTvNumOne.setText(mHeadData.get(0).getParty_price());
                if ("Y".equals(mHeadData.get(0).getLive_status())) {
                    mHeadHolder.mLlGIFOne.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFOne, R.drawable.gif_icon_home_user_inroom);
                } else {
                    mHeadHolder.mLlGIFOne.setVisibility(View.GONE);
                }
            }else {
                FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgOne, R.drawable.logo );
                mHeadHolder.mTvNameOne.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumOne.setText("—");
                mHeadHolder.mTvGoOne.setVisibility(View.GONE);
                mHeadHolder.mLlGIFOne.setVisibility(View.GONE);

            }
            if (mHeadData.size() > 1) {
                FrescoExtKt.setControllerDefUrl( mHeadHolder.mIvImgTwo, mHeadData.get(1).getRoom_cover());
                mHeadHolder.mTvNameTwo.setText(mHeadData.get(1).getRoom_name());
//                mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getParty_price());
                mHeadHolder.mTvNumTwo.setText("距前1名"+(Long.parseLong(mHeadData.get(0).getParty_price())-Long.parseLong(mHeadData.get(1).getParty_price())) );

                if ("Y".equals(mHeadData.get(1).getLive_status())) {
                    mHeadHolder.mLlGIFTwo.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFTwo, R.drawable.gif_icon_home_user_inroom);

                } else {
                    mHeadHolder.mLlGIFTwo.setVisibility(View.GONE);
                }

            } else {
                FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgTwo, R.drawable.logo );
                mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumTwo.setText("—");
                mHeadHolder.mTvGoTwo.setVisibility(View.GONE);
                mHeadHolder.mLlGIFTwo.setVisibility(View.GONE);

            }
            if (mHeadData.size() > 2) {
                FrescoExtKt.setControllerDefUrl( mHeadHolder.mIvImgThree, mHeadData.get(2).getRoom_cover());
                mHeadHolder.mTvNameThree.setText(mHeadData.get(2).getRoom_name());
//                mHeadHolder.mTvNumThree.setText(mHeadData.get(2).getParty_price());
                mHeadHolder.mTvNumThree.setText("距前1名"+(Long.parseLong(mHeadData.get(1).getParty_price())-Long.parseLong(mHeadData.get(2).getParty_price())) );

                if ("Y".equals(mHeadData.get(2).getLive_status())) {
                    mHeadHolder.mLlGIFThree.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFThree, R.drawable.gif_icon_home_user_inroom);

                } else {
                    mHeadHolder.mLlGIFThree.setVisibility(View.GONE);
                }

            } else {
                FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgThree, R.drawable.logo);
                mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumThree.setText("—");
                mHeadHolder.mLlGIFThree.setVisibility(View.GONE);
                mHeadHolder.mTvGoThree.setVisibility(View.GONE);
            }

        }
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

        @BindView(R.id.mIvGIFOne)
        FrescoImageView mIvGIFOne;
        @BindView(R.id.mIvGIFTwo)
        FrescoImageView mIvGIFTwo;
        @BindView(R.id.mIvGIFThree)
        FrescoImageView mIvGIFThree;

        @BindView(R.id.mLlGIFOne)
        LinearLayout mLlGIFOne;
        @BindView(R.id.mLlGIFTwo)
        LinearLayout mLlGIFTwo;
        @BindView(R.id.mLlGIFThree)
        LinearLayout mLlGIFThree;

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

        @BindView(R.id.mTvEmpty)
        TextView mTvEmpty;
        @BindView(R.id.mViewLine)
        View mViewLine;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }

}
