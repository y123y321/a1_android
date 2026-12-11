package com.yuyin.live.ui.eggfrenzy.fragment;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnEggRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnEggBiz;
import com.yuyin.live.ui.eggfrenzy.adapter.HnEggRankAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 类描述：礼物每个选项的viewPager 通过适配器填充recycler->每一个礼物
 */
public class HnEggRankFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnEggRankModel.DBean.RankBean> mData = new ArrayList<>();
    private List<HnEggRankModel.DBean.RankBean> mHeadData = new ArrayList<>();
    private HnEggRankAdapter mAdapter;
    private View mEmptyLayout;
    private View mHeadView;
    private ViewHolder mHeadHolder;
    private HnEggBiz mEggBiz;
    private boolean isDayRank = true;

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        isDayRank = getArguments().getBoolean("isDay");
        mEggBiz = new HnEggBiz(mActivity);
        mEggBiz.setListener(this);
        initListener();
    }

    public static HnEggRankFragment newInstance(boolean isDay) {
        Bundle bundle = new Bundle();
        HnEggRankFragment fragment = new HnEggRankFragment();
        bundle.putBoolean("isDay", isDay);
        fragment.setArguments(bundle);
        return fragment;
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            fetchData();
        });

        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                fetchData();
            }
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnEggRankAdapter(mData);

        mHeadView = mActivity.getLayoutInflater().inflate(R.layout.layout_egg_rank_head, null);
        if (mHeadView != null) mHeadHolder = new ViewHolder(mHeadView);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_rank));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(0);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mAdapter.getLoadMoreModule().loadMoreEnd(false);
        });

        mAdapter.addHeaderView(mHeadView);
        mHeadHolder.mIvImgOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mHeadData.size() > 0 && !"N".equals(mHeadData.get(0).getUser_rank_show_flg())) {
                    HnUserHomeActivity.luncher(mActivity, mHeadData.get(0).getUser_id());
                }
            }
        });
        mHeadHolder.mIvImgTwo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mHeadData.size() > 1 && !"N".equals(mHeadData.get(1).getUser_rank_show_flg())) {
                    HnUserHomeActivity.luncher(mActivity, mHeadData.get(1).getUser_id());
                }
            }
        });
        mHeadHolder.mIvImgThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mHeadData.size() > 2 && !"N".equals(mHeadData.get(2).getUser_rank_show_flg())) {
                    HnUserHomeActivity.luncher(mActivity, mHeadData.get(2).getUser_id());
                }
            }
        });
    }


    @Override
    public void fetchData() {
        if (mEggBiz != null) mEggBiz.getEggsRank(isDayRank);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mEggBiz == null) return;
        if (mEggBiz.UserEggRank.equals(type)) {
            refreshFinish();
            HnEggRankModel model = (HnEggRankModel) obj;
            if (model == null || model.getD() == null || model.getD().getRank() == null) {
                showEmptyView();
            } else {
                mData.clear();
                mHeadData.clear();
                if (model.getD().getRank().size() > 3) {
                    mHeadData.addAll(model.getD().getRank().subList(0, 3));
                    mData.addAll(model.getD().getRank().subList(3, model.getD().getRank().size()));
                    mAdapter.setThreeCoin(mHeadData.get(2).getTotal_coin_int());
                } else {
                    mHeadData.addAll(model.getD().getRank());
                }
                setHeadMessage();
                mAdapter.notifyDataSetChanged();

                showEmptyView();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mEggBiz == null) return;
        if (mEggBiz.UserEggRank.equals(type)) {
            refreshFinish();
            showEmptyView();
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mHeadData.size() < 1 && mData.size() < 1) {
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
    public void onDestroy() {
        super.onDestroy();

    }

    private void setHeadMessage() {
        if (mHeadView == null || mActivity == null) return;
        if (mHeadHolder == null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }


        if (mHeadData == null || mHeadData.size() < 1) {
            mHeadHolder.mLlRankOne.setVisibility(View.GONE);
            mHeadHolder.mLlRankTwo.setVisibility(View.GONE);
            mHeadHolder.mLlRankThree.setVisibility(View.GONE);
        } else {
            if (getActivity() == null || mActivity == null) return;
            if (mHeadData.size() == 1) {
                mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);

                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgOne,mHeadData.get(0).getUser_avatar());
                mHeadHolder.mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));


            } else if (mHeadData.size() == 2) {
                mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);
                //no1
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgOne,mHeadData.get(0).getUser_avatar());
                mHeadHolder.mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));

                //no2
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgTwo,mHeadData.get(1).getUser_avatar());
                mHeadHolder.mTvNameTwo.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));

            } else if (mHeadData.size() == 3) {
                mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);
                //no1
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgOne,mHeadData.get(0).getUser_avatar());
                mHeadHolder.mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));

                //no2
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgTwo,mHeadData.get(1).getUser_avatar());
                mHeadHolder.mTvNameTwo.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                //no3
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgThree,mHeadData.get(2).getUser_avatar());
                mHeadHolder.mTvNameThree.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(2).getUser_nickname(), mHeadData.get(2).getUser_colorful_nickname()));

            }
        }
    }


    static class ViewHolder {
        @BindView(R.id.mIvImgTwo)
        FrescoImageView mIvImgTwo;
        @BindView(R.id.mTvNameTwo)
        TextView mTvNameTwo;
        @BindView(R.id.mLlRankTwo)
        RelativeLayout mLlRankTwo;
        @BindView(R.id.mIvImgOne)
        FrescoImageView mIvImgOne;
        @BindView(R.id.mTvNameOne)
        TextView mTvNameOne;
        @BindView(R.id.mLlRankOne)
        RelativeLayout mLlRankOne;
        @BindView(R.id.mIvImgThree)
        FrescoImageView mIvImgThree;
        @BindView(R.id.mTvNameThree)
        TextView mTvNameThree;
        @BindView(R.id.mLlRankThree)
        RelativeLayout mLlRankThree;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }
}
