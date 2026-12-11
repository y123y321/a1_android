package com.yuyin.live.ui.home.fragment;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnLiveRoomCategoryModel;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.search.activity.HnSearchActivity;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.ui.mine.dailog.HnHomeRoomBottomDialog;
import com.yuyin.live.live.LiveRoomStartSetMessageActivity;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomSetMessageActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 电台（个播）
 */
public class HnHomeLiveFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.sliding_tab_layout)
    SlidingTabLayout mSlidingTabLayout;

    @BindView(R.id.mLoadLayout)
    HnLoadingLayout mLoadLayout;

    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.scroll_layout)
    ScrollableViewPagerLayout mScrollableViewPagerLayout;
    @BindView(R.id.mIvSearch)
    View mIvSearch;

    private List<HnLiveRoomChildFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();


    private HnHomeBiz mHomeBiz;


    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_live;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        initListener();

        mIvSearch.setOnClickListener(view -> {
            HnSearchActivity.actionStart(mActivity);
        });
    }

    private void initFragments(List<HnLiveRoomCategoryModel.DBean.ListBean> list) {
        mFragments.clear();
        mTitles.clear();
        if(list!=null) {
            for (int i = 0; i < list.size(); i++) {
                mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_CATEGORY, list.get(i).getCategory_name(), list.get(i).getCategory_id()));
                mFragments.add(HnLiveRoomChildFragment.newInstance(list.get(i).getCategory_id(), TtRoomConstans.ROOM_LIST_TYPE_CATEGORY));
            }
        }
        if (mActivity == null || getActivity() == null) return;
        HnScrollViewPagerAdapter adapter = new HnScrollViewPagerAdapter(getChildFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidingTabLayout.setViewPager(mViewPager);

        if (!mFragments.isEmpty()){
            mViewPager.setCurrentItem(0);
            setCheckTitle(0);
            mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mFragments.get(0));
        }
        isInitFinish = true;
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
    }

    private void setCheckTitle(int position) {
        if (mActivity == null || mSlidingTabLayout == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextStateTitle(position, true, mSlidingTabLayout);
                } else {
                    setTabTextStateTitle(i, false, mSlidingTabLayout);
                }
            }
        } catch (Exception e) {
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        try {
            TextView titleView = mSlidTab.getTitleView(position);
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));

        } catch (Exception e) {
        }
    }

    @Override
    public void fetchData() {
        HnLiveRoomCategoryModel.DBean model = Hawk.get(HnConstants.Setting.Home_Live_Cate, null);
        if (model != null && model.getList() != null && !model.getList().isEmpty()) {
            initFragments(model.getList());
            mHomeBiz.getLiveRoomCategory(false);
        } else {
            mHomeBiz.getLiveRoomCategory(true);
        }

    }

    @Override
    public void requesting() {
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing()) return;
        if (mHomeBiz.LiveRoom_Category.equals(type)) {
            HnLiveRoomCategoryModel model = (HnLiveRoomCategoryModel) obj;
            if (model.getD() != null && model.getD().getList() != null
                    && !model.getD().getList().isEmpty()) {
                if ("Y".equals(response)) initFragments(model.getD().getList());
                Hawk.put(HnConstants.Setting.Home_Live_Cate, model.getD());
            } else {
                if ("Y".equals(response)) initFragments(null);
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing()) return;
        if (mHomeBiz.LiveRoom_Category.equals(type)) {
            if ("Y".equals(msg)) initFragments(null);
        }
    }


    private void showBottomDialog() {
        if (!HnUserControl.getInstance().isUserHaveOrganization()) {
            if (HnUserControl.getInstance().isHavePhone()) {
                LiveRoomStartSetMessageActivity.luncher(mActivity, "");
            } else {
                HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.create_room_need_bind_phone));
            }
        } else {
            HnHomeRoomBottomDialog.newInstance()
                    .setOnItemClickListener(new HnHomeRoomBottomDialog.OnItemClickListener() {
                        @Override
                        public void onMyLiveRoomClick() {
                            if (HnUserControl.getInstance().isHavePhone()) {
                                LiveRoomStartSetMessageActivity.luncher(mActivity, HnUserControl.getInstance().getOwnerLiveRoomId());
                            } else {
                                HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.create_room_need_bind_phone));
                            }

                        }

                        @Override
                        public void onPartyRoomClick() {
                            if (HnUserControl.getInstance().isHavePhone()) {
                                if ("0".equals(HnUserControl.getInstance().getUserRoomId())) {
                                    HnRoomSetMessageActivity.luncher(mActivity, "");
                                } else {
                                    HnRoomEnterActivity.luncher(mActivity, HnUserControl.getInstance().getUserRoomId(), false, HnUserControl.getInstance().getUserId(), null);
                                }
                            } else {
                                HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.create_room_need_bind_phone));
                            }
                        }
                    })
                    .show(getFragmentManager(), "bottomPop");
        }

    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        HnLogUtils.e(HnHomeLiveFragment.class.getSimpleName(), "setUserVisibleHint：" + isVisibleToUser);
        if (isVisibleToUser) {
            pageResume();
        } else {
            pagePause();
        }
    }

    private boolean isInitFinish = false;

    private int recyclerCount = 0;
    private HnHomeLiveFragment.MyHandler mHandler = new HnHomeLiveFragment.MyHandler(this);

    private static class MyHandler extends Handler {
        private final WeakReference<HnHomeLiveFragment> reference;

        MyHandler(HnHomeLiveFragment fragment) {
            reference = new WeakReference<>(fragment);
        }
    }

    public void pageResume() {
        random = HnTracking.INSTANCE.getRandomStr();
//        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_LIVE_HS(), random);
        pageChildResume();
    }

    public void pagePause() {
//        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_LIVE_HS(), random);
        if (mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            ((HnLiveRoomChildFragment) mFragments.get(mViewPager.getCurrentItem())).pagePause();
        }
    }

    public void pageChildResume() {
        if (isInitFinish && mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            ((HnLiveRoomChildFragment) mFragments.get(mViewPager.getCurrentItem())).pageResume();
        } else {
            if (recyclerCount <= 3) {
                mHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        recyclerCount++;
                        pageChildResume();
                    }
                }, 500);
            }
        }
    }


    public void showGuide() {
        if (mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            // ((HsLiveRoomChildFragment)mFragments.get(mViewPager.getCurrentItem())).showGuide();
        }
    }

    private float mScrollFactor;//头部滑动距离
    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                if (mFragments.size() > mViewPager.getCurrentItem()) {
                    mFragments.get(mViewPager.getCurrentItem()).pullToRefresh();
                }
                RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
            }

            @Override
            public boolean checkCanDoRefresh(PtrFrameLayout frame, View content, View header) {
                if (mScrollableViewPagerLayout.isCanPullToRefresh()) {
                    return PtrDefaultHandler.checkContentCanBePulledDown(frame, content, header);
                }
                return false;
            }
        });
        mScrollableViewPagerLayout.setOnScrollListener((currentY, maxY) -> {
            mScrollFactor = 10 * currentY * 0.1f / maxY;
        });
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mFragments.get(position));
                if (mScrollFactor < 1 && position < mFragments.size()) {
                    mFragments.get(position).gotoTop();
                }
                setCheckTitle(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    public void refreshComplete() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }
}
