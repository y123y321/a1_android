package com.yuyin.live.ui.home.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.refresh.PtrHandler;
import com.hn.library.userguide.newbieguide.NewbieGuide;
import com.hn.library.userguide.newbieguide.core.Controller;
import com.hn.library.userguide.newbieguide.listener.OnGuideChangedListener;
import com.hn.library.userguide.newbieguide.model.GuideHighLight;
import com.hn.library.userguide.newbieguide.model.GuidePage;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.model.HnLiveRoomModel;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.ui.home.adapter.HnHomeLiveRoomAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 首页直播 聊天室列表
 */

public class HnLiveRoomChildFragment extends BaseScollFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnLiveRoomModel.DBean.ListBean> mData = new ArrayList<>();
    private HnHomeLiveRoomAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnHomeBiz mHomeBiz;
    private String mType, mTypeId;

    public static HnLiveRoomChildFragment newInstance(String id, String type) {
        Bundle bundle = new Bundle();
        HnLiveRoomChildFragment fragment = new HnLiveRoomChildFragment();
        bundle.putString("id", id);
        bundle.putString("type", type);
        fragment.setArguments(bundle);
        return fragment;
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
        if (mActivity != null) {
            ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) mRecycler.getLayoutParams();
            layoutParams.leftMargin = HnUtils.dip2px(mActivity, 6);
            layoutParams.rightMargin = HnUtils.dip2px(mActivity, 6);
            mRecycler.setLayoutParams(layoutParams);

//            mLoadLayout.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.shape_bg_main_gradient));
        }

        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        // 先设置 RecyclerView 的布局管理器和适配器
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
        mAdapter = new HnHomeLiveRoomAdapter(mData);
        mRecycler.setAdapter(mAdapter);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
//        mLoadLayout.setHintTextColor(Color.WHITE);
        mLoadLayout.setEmptyImage(R.drawable.icon_def_empty).setEmptyText("哎呀，还没有主播开播哦~");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        // 再设置下拉刷新（必须在 layoutManager 设置之后）
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }

            @Override
            public boolean checkCanDoRefresh(PtrFrameLayout frame, View content, View header) {
                // 只有当RecyclerView滚动到顶部时才能触发下拉刷新
                if (mRecycler != null) {
                    // 检查是否可以向上滚动
                    if (!mRecycler.canScrollVertically(-1)) {
                        return true;
                    }
                    // 使用layoutManager检查
                    RecyclerView.LayoutManager layoutManager = mRecycler.getLayoutManager();
                    if (layoutManager instanceof GridLayoutManager) {
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                        int firstVisiblePosition = gridLayoutManager.findFirstVisibleItemPosition();
                        if (firstVisiblePosition == 0) {
                            View firstVisibleView = gridLayoutManager.findViewByPosition(0);
                            if (firstVisibleView != null) {
                                return firstVisibleView.getTop() >= 0;
                            }
                            return true;
                        }
                    }
                }
                return false;
            }
        });
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            HnRoomEnterActivity.luncher(mActivity, mData.get(position).getRoom_id(), false, "", null);
        });

    }


    @Override
    public void fetchData() {
        if (mHomeBiz != null) {
            mHomeBiz.getLiveRoomList(mTypeId, mPage);
        }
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
        if (mHomeBiz.LiveRoom_List.equals(type)) {
            refreshFinish();

            HnLiveRoomModel model = (HnLiveRoomModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
            //showGuide();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mHomeBiz == null) return;
        HnToastUtils.showCenterToast(msg);
        if (mHomeBiz.LiveRoom_List.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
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
        if (mRecycler != null && mData != null && mData.size() > 0) mRecycler.scrollToPosition(0);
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

    public void showGuide() {
        if (mRecycler == null || mRecycler.getAdapter() == null || mRecycler.getAdapter().getItemCount() <= 0)
            return;
        if (Hawk.contains(HnConstants.GuideSetting.Guide_Home_Live)) return;
        mRecycler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mActivity == null) return;
                if (((HnMainActivity) mActivity).getCurrentVpPos() != 2) return;
                if (HnUtils.findFragmentByTag(mActivity)) return;
                if (((HnMainActivity) mActivity).isShowGuide()) return;
                Hawk.put(HnConstants.GuideSetting.Guide_Home_Live, true);
                try {
                    NewbieGuide.with(mActivity)
                            .setLabel("guideLive")
                            .alwaysShow(false)
                            .setOnGuideChangedListener(new OnGuideChangedListener() {
                                @Override
                                public void onShowed(Controller controller) {
                                    ((HnMainActivity) mActivity).setShowGuide(true);
                                }

                                @Override
                                public void onRemoved(Controller controller) {
                                    ((HnMainActivity) mActivity).setShowGuide(false);
                                }
                            })
                            .addGuidePage(
                                    GuidePage.newInstance()
                                            .setEverywhereCancelable(true)
                                            .addHighLight(mRecycler.getChildAt(0), GuideHighLight.Shape.ROUND_RECTANGLE, HnUtils.dip2px(mActivity, 4), HnUtils.dip2px(mActivity, 8))
                                            .setLayoutRes(R.layout.layout_guide_live)
                            )
                            .show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 500);
    }

    @Override
    public void pullToRefresh() {
        mPage = 1;
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (getParentFragment() != null && this.getParentFragment() instanceof HnHomeLiveFragment) {
            ((HnHomeLiveFragment) (this.getParentFragment())).refreshComplete();
        }
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }
}
