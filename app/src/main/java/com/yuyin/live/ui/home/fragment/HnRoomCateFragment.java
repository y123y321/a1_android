package com.yuyin.live.ui.home.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.userguide.newbieguide.NewbieGuide;
import com.hn.library.userguide.newbieguide.core.Controller;
import com.hn.library.userguide.newbieguide.listener.OnGuideChangedListener;
import com.hn.library.userguide.newbieguide.model.GuideHighLight;
import com.hn.library.userguide.newbieguide.model.GuidePage;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.orhanobut.hawk.Hawk;


import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.ui.home.adapter.HnHomeCateRoomAdapter;
import com.yuyin.live.ui.home.adapter.HnHomePartyRecommendAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.main.HnHomeNewPartyFragment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import butterknife.BindView;

/**
 * 首页玩柚聊天室列表
 */
public class HnRoomCateFragment extends BaseScollFragment implements BaseRequestStateListener {


    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnHomeCateRoomAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnHomeBiz mHomeBiz;
    private String mType, mTypeId;

    public static HnRoomCateFragment newInstance(String id, String type) {
        Bundle bundle = new Bundle();
        HnRoomCateFragment fragment = new HnRoomCateFragment();
        bundle.putString("id", id);
        bundle.putString("type", type);
        fragment.setArguments(bundle);
        return fragment;
    }

    private Map<String, String> getTabBgMap() {
        if (getParentFragment() != null) {
            if(getParentFragment() instanceof HnHomeNewPartyFragment){
                return ((HnHomeNewPartyFragment) getParentFragment()).getTagBgMap();
            }

        }
        return new HashMap<>();
    }

    private Map<String, String> getTabNameMap() {
        if (getParentFragment() != null) {
            if(getParentFragment() instanceof HnHomeNewPartyFragment){
                return ((HnHomeNewPartyFragment) getParentFragment()).getTagTextMap();
            }

        }
        return new HashMap<>();
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mType = getArguments().getString("type");
        mTypeId = getArguments().getString("id");

        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);

        initListener();
    }

    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        if(getParentFragment() instanceof HnHomePartyFragment){
            mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        }
        if(getParentFragment() instanceof HnHomeNewPartyFragment){
            mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        }
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) mRecycler.getLayoutParams();
        int i = HnUtils.dip2px(getContext(), 7);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        mRecycler.setLayoutParams(layoutParams);

        mRecycler.setHasFixedSize(true);
//        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity));
//        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
        mRecycler.setLayoutManager(new StaggeredGridLayoutManager(1, StaggeredGridLayoutManager.VERTICAL));
        mAdapter = new HnHomeCateRoomAdapter(new ArrayList<>());


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
//        mLoadLayout.setHintTextColor(Color.WHITE);
        mLoadLayout.setEmptyImage(R.drawable.icon_def_empty).setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });


        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mAdapter.getDefItemCount()) return;

            HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(), mAdapter.getItem(position).getRoom_id(),
                    "Y".equals(mAdapter.getItem(position).getRoom_auth_flg()),
                    mAdapter.getItem(position).getRoom_user_id(), null);

        });
        mAdapter.setOnRvClickListener(new HnHomeCateRoomAdapter.OnRvClickListener() {
            @Override
            public void onClick(int position) {
                if (position >= mAdapter.getDefItemCount() || position < 0) return;
                HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(), mAdapter.getItem(position).getRoom_id(),
                        "Y".equals(mAdapter.getItem(position).getRoom_auth_flg()),
                        mAdapter.getItem(position).getRoom_user_id(), null);
            }
        });
        mAdapter.setTabBgMap(getTabBgMap());
        mAdapter.setTabNameMap(getTabNameMap());
//        initHeaderView();
    }

//    private void initHeaderView() {
//        if (mActivity == null) return;
//        if (mHeaderView == null) {
//            mHeaderView = LayoutInflater.from(mActivity).inflate(R.layout.header_layout_party_home_recommend, null);
//            rvRecommend = mHeaderView.findViewById(R.id.rvRecommend);
//            mAdapter.addHeaderView(mHeaderView);
//
//
//            mRecommendAdapter = new HnHomePartyRecommendAdapter(getTabBgMap());
//            rvRecommend.setLayoutManager(new GridLayoutManager(mActivity, 3) {
//                @Override
//                public boolean canScrollHorizontally() {
//                    return false;
//                }
//
//                @Override
//                public boolean canScrollVertically() {
//                    return false;
//                }
//            });
//            mRecommendAdapter.setOnItemClickListener(new OnItemClickListener() {
//                @Override
//                public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                    if (mRecommendAdapter == null || position >= mRecommendAdapter.getData().size() || mActivity == null)
//                        return;
//                    HnRoomEnterActivity.actionStart(mActivity,
//                            HnTrackingConstant.Companion.getENTER_ROOM_PARTY_LIST(),
//                            mRecommendAdapter.getData().get(position).getRoom_id(),
//                            "Y".equals(mRecommendAdapter.getData().get(position).getRoom_auth_flg()),
//                            mRecommendAdapter.getData().get(position).getRoom_user_id(), null);
//                }
//            });
//            rvRecommend.setAdapter(mRecommendAdapter);
//
//        }
//    }

    @Override
    public void fetchData() {
        if (mHomeBiz != null) {
            mHomeBiz.getRoomListData(mType, mTypeId, mPage, false);
        }
        RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            refreshFinish();

            HnHomeCateRoomModel model = (HnHomeCateRoomModel) obj;

            int times_remove = 0;//移除次数
            if (model.getD() != null) {
                if (model.getD().getList() != null && !model.getD().getList().isEmpty()) {
                    if (model.getD().getRecommend_list() != null && !model.getD().getRecommend_list().isEmpty()) {
                        HnHomeCateRoomModel.DBean.ListBean bean;
                        HnHomeCateRoomModel.DBean.ListBean recommendBean;
                        for (int i = model.getD().getList().size() - 1; i >= 0; i--) {
                            if (times_remove >= model.getD().getRecommend_list().size()) break;
                            bean = model.getD().getList().get(i);
                            for (int j = 0; j < model.getD().getRecommend_list().size(); j++) {
                                recommendBean = model.getD().getRecommend_list().get(j);
                                if (bean != null && !TextUtils.isEmpty(bean.getRoom_id())) {
                                    if (bean.getRoom_id().equals(recommendBean.getRoom_id())) {
                                        model.getD().getList().remove(i);
                                        times_remove++;
                                    }
                                }
                            }
                        }
                    }
                    if (mPage == 1) {
                        mAdapter.setList(model.getD().getList());
                    } else {
                        mAdapter.addData(model.getD().getList());
                    }
                } else if (mPage == 1) {
                    mAdapter.setList(null);
                }
            } else {
                if (mPage == 1) {
                    mAdapter.setList(null);
                }
            }
            showEmptyView();
            if ((20 - times_remove) < 16 || model.getD().getList() == null
                    || model.getD().getList().size()<6) {
                mAdapter.getLoadMoreModule().loadMoreEnd(false);
            } else {
                mAdapter.getLoadMoreModule().loadMoreComplete();
            }

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            refreshFinish();
            showEmptyView();
            mAdapter.getLoadMoreModule().loadMoreComplete();
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);

        if (mAdapter != null && mAdapter.getDefItemCount() < 1 && mEmptyLayout != null) {
            if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
            mAdapter.setEmptyView(mEmptyLayout);
        }
        setNetwork(mLoadLayout);


    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
        refreshComplete();
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onResume() {
        super.onResume();
        Glide.with(this).resumeRequests();
    }

    @Override
    public void onPause() {
        super.onPause();
        Glide.with(this).pauseRequests();
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if (mRecycler != null && mAdapter != null && mAdapter.getDefItemCount() > 0)
            mRecycler.scrollToPosition(0);
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            pageResume();
        } else {
            pagePause();
        }
    }

    public void pageResume() {
        if (TextUtils.isEmpty(mTypeId)) {
            return;
        }
    }

    public void pagePause() {
        if (TextUtils.isEmpty(mTypeId)) {
            return;
        }

    }

    @Override
    public void pullToRefresh() {
        mPage = 1;
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (getParentFragment() != null && this.getParentFragment() instanceof HnHomePartyFragment) {
//            ((HnHomePartyFragment) (this.getParentFragment())).refreshComplete();
        }
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }
}
