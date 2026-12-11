package com.yuyin.live.ui.userrank.partyorlive;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.HnPartyPkRankRoomModel;
import com.reslibrarytwo.model.HnRankPkWeekModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userrank.adapter.HnRankPartyPkAdapter;
import com.yuyin.live.ui.userrank.dialog.HnPkRuleDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.widget.HnBannerPkingHolderView;
import com.yuyin.live.widget.NoScrollRecyclerView;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnRankPartyPkFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    NoScrollRecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mSpring;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;
    private HnRankPartyPkAdapter mAdapter;
    private int mPage = 1;

    private ConvenientBanner mBanner;
    private RelativeLayout rlEmptyPkRoom;
    private LinearLayout llEmptyView;
    private List<HnPartyPkRankRoomModel.DBean.ListBean> mBannerData = new ArrayList<>();

    private HnRankBiz mBiz;
    private String mQuestionUrl;

    public static HnRankPartyPkFragment newInstance() {
        HnRankPartyPkFragment fragment = new HnRankPartyPkFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rank_party_pk;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mBiz = new HnRankBiz(mActivity);
        mBiz.setListener(this);
        initRv();
        initRefresh();
    }

    private void initRv() {
        mAdapter = new HnRankPartyPkAdapter();
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                fetchData();
            }
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (mActivity == null || mAdapter == null || position >= mAdapter.getData().size())
                    return;
                switch (view.getId()) {
                    case R.id.rlRootView:
                        HnRoomEnterActivity.luncher(mActivity, mAdapter.getData().get(position).getRoom_id(), false, "", "");
                        break;
                    case R.id.ivHostHead:
                        HnUserHomeActivity.luncher(mActivity, mAdapter.getData().get(position).getUser_id());
                        break;
                }
            }
        });
        View headerView = LayoutInflater.from(mActivity).inflate(R.layout.header_room_pk, null);
        if (headerView != null) {
            mBanner = headerView.findViewById(R.id.mBanner);
            rlEmptyPkRoom = headerView.findViewById(R.id.rlEmptyPkRoom);
            llEmptyView = headerView.findViewById(R.id.llEmptyView);
            mAdapter.addHeaderView(headerView);
        }
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);
    }

    private void initRefresh() {
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText("还没有人上榜哦~");
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            mPage = 1;
            fetchData();
        });
        mSpring.disableWhenHorizontalMove(true);
        mSpring.setMode(PtrFrameLayout.Mode.REFRESH);
        mSpring.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
    }

    protected void refreshFinish() {
        if (mSpring != null) {
            mSpring.refreshComplete();
        }
    }

    @Override
    public void fetchData() {
        mBiz.getPkingRoom();
        mBiz.getPkWeekRankData(mPage);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mBiz == null) return;
        refreshFinish();
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (HnRankBiz.ROOMPKING.equals(type)) {
            HnPartyPkRankRoomModel model = (HnPartyPkRankRoomModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                return;
            }
            if (mBannerData.size() > 0) {
                mBannerData.clear();
            }
            mBannerData.addAll(model.getD().getList());
            mQuestionUrl = model.getD().getRule_url();
//            if (mBannerData.size() <= 0){
//                for (int i = 0;i < 2;i++){
//                    HnPartyPkRankRoomModel.DBean.ListBean bean = new HnPartyPkRankRoomModel.DBean.ListBean();
//                    bean.setRoom_id("109");
//                    bean.setRoom_name("丽水的鱼蛋粉的房间");
//                    bean.setRoom_cover("https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg");
//                    bean.setAccept_room_id("166");
//                    bean.setAccept_room_name("413的房间");
//                    bean.setAccept_room_cover("https://tiantong-1259630769.image.myqcloud.com/static/sex1.png");
//                    bean.setAccept_total_room_pk_value("88");
//                    mBannerData.add(bean);
//                    HnPartyPkRankRoomModel.DBean.ListBean bean2 = new HnPartyPkRankRoomModel.DBean.ListBean();
//                    bean2.setRoom_id("108");
//                    bean2.setRoom_name("六盘水的正明斋糕点的房间");
//                    bean2.setRoom_cover("https://tiantong-1259630769.image.myqcloud.com/image/20201120/1605860906126269.png");
//                    bean2.setAccept_room_id("230");
//                    bean2.setAccept_room_name("278的房间");
//                    bean2.setAccept_room_cover("https://tiantong-1259630769.image.myqcloud.com/static/sex1.png");
//                    bean2.setAccept_total_room_pk_value("96");
//                    mBannerData.add(bean2);
//                }
//            }
            setBanner();
        } else if (HnRankBiz.ROOMPKWEEK.equals(type)) {
            if (mActivity == null) return;
            refreshFinish();
            HnRankPkWeekModel model = (HnRankPkWeekModel) obj;
            if (model.getD() == null || model.getD().getList() == null || model.getD().getList() == null) {
                setEmpty();
                return;
            }
            if (mPage == 1) {
                mAdapter.getData().clear();
            }
            if (mAdapter != null) {
                mAdapter.getData().addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
            }
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        }

    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mBiz == null) return;
        refreshFinish();
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        HnToastUtils.showCenterToast(msg);
        setEmpty();
    }

    protected void setEmpty() {
        if (mAdapter != null && llEmptyView != null) {
            ExtKt.visible(llEmptyView, mAdapter.getData().size() <= 0);
        }
    }

    private void setBanner() {
        if (rlEmptyPkRoom == null || mBanner == null) return;
        if (mBannerData.size() == 0) {
            ExtKt.visible(rlEmptyPkRoom, true);
            ExtKt.visible(mBanner, false);
            return;
        }
        ExtKt.visible(rlEmptyPkRoom, false);
        ExtKt.visible(mBanner, true);
        if (mBannerData.size() < 2) {
            mBanner.stopTurning();
        } else {
            mBanner.startTurning();
        }

        mBanner.setPages(new CBViewHolderCreator() {
            @Override
            public HnBannerPkingHolderView createHolder(View itemView) {
                return new HnBannerPkingHolderView(mActivity, itemView);
            }

            @Override
            public int getLayoutId() {
                return R.layout.banner_layout_party_pking_rank;
            }
        }, mBannerData)
                .setPageIndicatorAlign(ConvenientBanner.PageIndicatorAlign.CENTER_HORIZONTAL, HnDimenUtil.dp2px(mActivity, 8))
                .setPageIndicator(new int[]{com.hn.library.R.drawable.indicator_normal, com.hn.library.R.drawable.indicator_selected})
                .setOnItemClickListener(position -> {
                    if (mActivity.isFinishing()) return;
                    if (ConvenientBanner.NO_IMAGE.equals(mBannerData.get(position)))
                        return;
                })
//                .setOnActionListener(new ConvenientBanner.OnActionListener() {
//                    @Override
//                    public void onActionDown() {
//                        if (mActivity != null && mActivity instanceof HnRankPartyActivity){
//                            ((HnRankPartyActivity) mActivity).setScrollEnable(true);
//                        }
//                        if (mRecycler != null){
//                            mRecycler.setNoScroll(true);
//                        }
//                    }
//
//                    @Override
//                    public void onActionUp() {
//                        if (mActivity != null && mActivity instanceof HnRankPartyActivity){
//                            ((HnRankPartyActivity) mActivity).setScrollEnable(false);
//                        }
//                        if (mRecycler != null){
//                            mRecycler.setNoScroll(false);
//                        }
//
//                    }
//                })
        ;
    }

   public void showQuestionDialog() {
        if (!TextUtils.isEmpty(mQuestionUrl)) {
            HnPkRuleDialog.newInstance(mQuestionUrl).show(getChildFragmentManager(), "");
        }
    }
}