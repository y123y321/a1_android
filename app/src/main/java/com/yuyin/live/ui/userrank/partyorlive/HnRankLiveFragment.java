package com.yuyin.live.ui.userrank.partyorlive;

import com.hn.library.utils.HnColorfulNicknameUtil;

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
import com.reslibrarytwo.model.HnLiveAnchorRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.live.biz.HnLiveRankBiz;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.ui.userrank.activity.PreviousPeriodRankActivity;
import com.yuyin.live.ui.userrank.adapter.HnRankLiveNewAdapter;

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
 */

public class HnRankLiveFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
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

    private HnRankLiveNewAdapter mAdapter;
    private List<HnLiveAnchorRankModel.DBean.ListBean> mHeadData = new ArrayList<>();


    private ViewHolder mHeadHolder;
    private View mHeadView;

    private HnLiveRankBiz mRankBiz;
    private String mRankType = HnLiveRankBiz.THIS_WEEK;
    private int mPage = 1;

    private Disposable disposable;
    private String ruleUrl;

    public String getRuleUrl() {
        return ruleUrl;
    }

    public static HnRankLiveFragment newInstance() {
        HnRankLiveFragment fragment = new HnRankLiveFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rank_party_or_live;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRankType = getArguments().getString("type", HnLiveRankBiz.THIS_WEEK);
        rlLastRank.setVisibility(View.GONE);
        rlLastRank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PreviousPeriodRankActivity.actionStart(mActivity);
            }
        });

        mRankBiz = new HnLiveRankBiz(mActivity);
        mRankBiz.setListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText(R.string.now_no_party_or_live_rank);

        //适配器
        mAdapter = new HnRankLiveNewAdapter(false, new ArrayList<>());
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
                if ("0".equals(mHeadData.get(0).getRoom_id())) {
                    HnUserHomeActivity.luncher(getActivity(), mHeadData.get(0).getUser_id());
                } else {
                    HnRoomEnterActivity.luncher(getActivity(), mHeadData.get(0).getRoom_id(), false, "0", null);
                }
            }
        });
        mHeadHolder.mIvImgOne.setOnClickListener(view -> {
            if (mHeadData.size() > 0) {
                if ("0".equals(mHeadData.get(0).getRoom_id())) {
                    HnUserHomeActivity.luncher(getActivity(), mHeadData.get(0).getUser_id());
                } else {
                    HnRoomEnterActivity.luncher(getActivity(), mHeadData.get(0).getRoom_id(), false, "0", null);
                }
            }
        });

        mHeadHolder.mTvGoTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1) {
                if ("0".equals(mHeadData.get(1).getRoom_id())) {
                    HnUserHomeActivity.luncher(getActivity(), mHeadData.get(1).getUser_id());
                } else {
                    HnRoomEnterActivity.luncher(getActivity(), mHeadData.get(1).getRoom_id(), false, "0", null);
                }
            }
        });
        mHeadHolder.mIvImgTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1) {
                if ("0".equals(mHeadData.get(1).getRoom_id())) {
                    HnUserHomeActivity.luncher(getActivity(), mHeadData.get(1).getUser_id());
                } else {
                    HnRoomEnterActivity.luncher(getActivity(), mHeadData.get(1).getRoom_id(), false, "0", null);
                }
            }
        });
        mHeadHolder.mTvGoThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2) {
                if ("0".equals(mHeadData.get(2).getRoom_id())) {
                    HnUserHomeActivity.luncher(getActivity(), mHeadData.get(2).getUser_id());
                } else {
                    HnRoomEnterActivity.luncher(getActivity(), mHeadData.get(2).getRoom_id(), false, "0", null);
                }
            }
        });
        mHeadHolder.mIvImgThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2) {
                if ("0".equals(mHeadData.get(2).getRoom_id())) {
                    HnUserHomeActivity.luncher(getActivity(), mHeadData.get(2).getUser_id());
                } else {
                    HnRoomEnterActivity.luncher(getActivity(), mHeadData.get(2).getRoom_id(), false, "0", null);
                }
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
                        HnUserHomeActivity.luncher(mActivity, mAdapter.getData().get(position).getUser_id());
                        break;
                    case R.id.mTvGo:
                        if ("0".equals(mAdapter.getData().get(position).getRoom_id())) {
                            HnUserHomeActivity.luncher(getActivity(), mAdapter.getData().get(position).getUser_id());
                        } else {
                            HnRoomEnterActivity.luncher(getActivity(), mAdapter.getData().get(position).getRoom_id(), false, "0", null);
                        }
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
        if (mRankBiz != null) {
            mRankBiz.getAnchorRankList(mRankType);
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
        if (mRankBiz.LiveAnchorRank.equals(type)) {
            refreshFinish();
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            HnLiveAnchorRankModel model = (HnLiveAnchorRankModel) obj;
            if (model.getD() == null || model.getD().getList() == null || model.getD().getList() == null) {
                setEmpty();
                return;
            }
            ruleUrl = model.getD().getRule_url();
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

            setHeadMessage();
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        }
    }

    public void startHeartBeat(long end_time) {
        final long[] time = {end_time - System.currentTimeMillis() / 1000};
        closeHeartBeatObservable();
        if (disposable != null) disposable.dispose();
        disposable = Observable.interval(0, 1, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (mActivity.isFinishing()) return;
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

    public void closeHeartBeatObservable() {
        if (disposable != null) {
            disposable.dispose();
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
            if (mHeadData.size() < 1 && mAdapter.getData().size() < 1) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            } else {
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            }
            if (mHeadHolder == null) return;
            if (mAdapter.getData().size() < 1) {
                if (mHeadData.size() == 0) {
                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgOne, R.drawable.icon_leave_for_wait);
                    mHeadHolder.mTvNameOne.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumOne.setText("—");
                    mHeadHolder.mTvGoOne.setVisibility(View.GONE);

                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgTwo, R.drawable.icon_leave_for_wait);
                    mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumTwo.setText("—");
                    mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgThree, R.drawable.icon_leave_for_wait);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                if (mHeadData.size() == 1) {
                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgTwo, R.drawable.icon_leave_for_wait);
                    mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumTwo.setText("—");
                    mHeadHolder.mTvGoTwo.setVisibility(View.GONE);

                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgThree, R.drawable.icon_leave_for_wait);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                if (mHeadData.size() == 2) {
                    FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgThree, R.drawable.icon_leave_for_wait);
                    mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                    mHeadHolder.mTvNumThree.setText("—");
                    mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                }

                mHeadHolder.mTvEmpty.setVisibility(View.VISIBLE);
            } else {
                mHeadHolder.mTvEmpty.setVisibility(View.GONE);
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

            mHeadHolder.mTvGoOne.setText(R.string.living_in_room);
            mHeadHolder.mTvGoTwo.setText(R.string.living_in_room);
            mHeadHolder.mTvGoThree.setText(R.string.living_in_room);

            if (mHeadData.size() > 0) {
                FrescoExtKt.setControllerDefUrlNoPlace(  mHeadHolder.mIvImgOne, mHeadData.get(0).getUser_avatar());
                mHeadHolder.mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mHeadHolder.mTvNumOne.setText(mHeadData.get(0).getTotal_score());
                if (!"0".equals(mHeadData.get(0).getRoom_id())) {
                    mHeadHolder.mTvGoOne.setText(R.string.living_in_room);
                    mHeadHolder.mLlGIFOne.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFOne, R.drawable.gif_icon_home_user_inroom);

                } else {
                    mHeadHolder.mTvGoOne.setText(R.string.living_not_in_room);
                    mHeadHolder.mLlGIFOne.setVisibility(View.GONE);
                }
            }else {
                FrescoExtKt.setControllerDefRes(mHeadHolder.mIvImgOne, R.drawable.icon_leave_for_wait);
                mHeadHolder.mTvNameOne.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumOne.setText("—");
                mHeadHolder.mTvGoOne.setVisibility(View.GONE);
                mHeadHolder.mLlGIFOne.setVisibility(View.VISIBLE);

            }
            if (mHeadData.size() > 1) {
                FrescoExtKt.setControllerDefUrlNoPlace(  mHeadHolder.mIvImgTwo, mHeadData.get(1).getUser_avatar());
                mHeadHolder.mTvNameTwo.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getTotal_score());
                if (!"0".equals(mHeadData.get(1).getRoom_id())) {
                    mHeadHolder.mTvGoTwo.setText(R.string.living_in_room);
                    mHeadHolder.mLlGIFTwo.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFTwo, R.drawable.gif_icon_home_user_inroom);

                } else {
                    mHeadHolder.mTvGoTwo.setText(R.string.living_not_in_room);
                    mHeadHolder.mLlGIFTwo.setVisibility(View.GONE);
                }

            } else {
                FrescoExtKt.setControllerDefRes(mHeadHolder.mIvImgTwo, R.drawable.icon_leave_for_wait);
                mHeadHolder.mTvNameTwo.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumTwo.setText("—");
                mHeadHolder.mTvGoTwo.setVisibility(View.GONE);
                mHeadHolder.mLlGIFTwo.setVisibility(View.VISIBLE);

            }
            if (mHeadData.size() > 2) {
                FrescoExtKt.setControllerDefUrlNoPlace( mHeadHolder.mIvImgThree, mHeadData.get(2).getUser_avatar());
                mHeadHolder.mTvNameThree.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(2).getUser_nickname(), mHeadData.get(2).getUser_colorful_nickname()));
                mHeadHolder.mTvNumThree.setText(mHeadData.get(2).getTotal_score());
                if (!"0".equals(mHeadData.get(2).getRoom_id())) {
                    mHeadHolder.mTvGoThree.setText(R.string.living_in_room);
                    mHeadHolder.mLlGIFThree.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerDefRes(mHeadHolder.mIvGIFThree, R.drawable.gif_icon_home_user_inroom);

                } else {
                    mHeadHolder.mTvGoThree.setText(R.string.living_not_in_room);
                    mHeadHolder.mLlGIFThree.setVisibility(View.GONE);
                }
            } else {
                FrescoExtKt.setControllerDefRes( mHeadHolder.mIvImgThree, R.drawable.icon_leave_for_wait);
                mHeadHolder.mTvNameThree.setText(R.string.wait_you_to_rank);
                mHeadHolder.mTvNumThree.setText("—");
                mHeadHolder.mTvGoThree.setVisibility(View.GONE);
                mHeadHolder.mLlGIFThree.setVisibility(View.GONE);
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
