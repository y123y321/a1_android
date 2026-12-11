package com.yuyin.live.ui.main;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnHomeRoomCateModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.ui.home.fragment.HnHomePartyFragment;
import com.yuyin.live.ui.home.fragment.HnHomeSkillFragment;
import com.yuyin.live.ui.home.fragment.HnLiveRoomChildFragment;
import com.yuyin.live.ui.home.fragment.HnRoomCateFragment;
import com.yuyin.live.ui.search.activity.HnSearchActivity;
import com.yuyin.live.ui.skill.fragment.HnSkillGoldChildFragment;
import com.yuyin.live.ui.tab.HnViewPagerAdapter;
import com.yuyin.live.ui.userrank.activity.HnRankLiveActivity;
import com.yuyin.live.ui.userrank.activity.HnRankPartyActivity;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 新的玩柚
 */
public class HnHomeNewPartyFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.sliding_tab_layout)
    SlidingTabLayout mSlidingTabLayout;
    @BindView(R.id.viewStatus)
    View mViewStatus;

    @BindView(R.id.titleSearch)
    View titleSearch;
    @BindView(R.id.titleRank)
    View titleRank;

    private List<Fragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    //id&背景
    private Map<String, String> mTagBgMap = new HashMap<>();
    //id&名称
    private Map<String, String> mTagTextMap = new HashMap<>();


    private HnHomeBiz mHomeBiz;


    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_new_party;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mActivity.addLinearStatusBar(mViewStatus);
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);

    }

    @OnClick({R.id.titleSearch, R.id.titleRank})
    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.titleSearch:
                HnSearchActivity.actionStart(mActivity);
                break;

            case R.id.titleRank:
                HnRankPartyActivity.luncher(mActivity, true);
                break;
        }
    }


    @Override
    public void fetchData() {

        mHomeBiz.getRoomCate(true);

    }

    @Override
    public void requesting() {
//        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing()) return;
        if (mHomeBiz.HomeRoomCate.equals(type)) {
            HnHomeRoomCateModel roomCateModel = (HnHomeRoomCateModel) obj;
            if (roomCateModel != null && roomCateModel.getD() != null
                    && roomCateModel.getD().getList() != null && !roomCateModel.getD().getList().isEmpty()) {

                Hawk.put(HnConstants.Setting.Home_Party_Cate, roomCateModel.getD());
                initTab(roomCateModel.getD().getList());
            } else {
                if ("Y".equals(response)) initTab(null);
            }
            //成功之后关闭进度加载
        }
    }

    @Override
    public void onResume() {
        RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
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
//            if ("Y".equals(msg)) initFragments(null);
        }else if (mHomeBiz.HomeRoomCate.equals(type)) {
            if ("Y".equals(msg)) initTab(null);
        }
    }



    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
//        HnLogUtils.e(HnHomeNewPartyFragment.class.getSimpleName(), "setUserVisibleHint：" + isVisibleToUser);
//        if (isVisibleToUser) {
//            pageResume();
//        } else {
//            pagePause();
//        }
    }

    private boolean isInitFinish = false;

    private int recyclerCount = 0;
    private MyHandler mHandler = new MyHandler(this);

    private static class MyHandler extends Handler {
        private final WeakReference<HnHomeNewPartyFragment> reference;

        MyHandler(HnHomeNewPartyFragment fragment) {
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
            ((HnRoomCateFragment) mFragments.get(mViewPager.getCurrentItem())).pagePause();
        }
    }

    public void pageChildResume() {
        if (isInitFinish && mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            ((HnRoomCateFragment) mFragments.get(mViewPager.getCurrentItem())).pageResume();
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

    /**
     * 初始化tab
     *
     * @param list 数据源
     */
    private void initTab(List<HnHomeRoomCateModel.DBean.ListBean> list) {
        if (mActivity == null || getActivity() == null) return;
//        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        mFragments.clear();
        mTitles.clear();
        //手动添加热门房间tab
        mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_HOT, "推荐", "-1"));
//        mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_CATEGORY, "开黑", "-2"));
        mFragments.add(new HnHomePartyFragment());

//        mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_HOT, "个播", "-1"));
//        mFragments.add(HnLiveRoomChildFragment.newInstance("0", TtRoomConstans.ROOM_LIST_TYPE_CATEGORY));
////        mFragments.add(new HnHomeSkillFragment());
//        if(HnUserControl.getInstance().haveSkill()){
//            mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_CATEGORY, "萌新", "-3"));
//            mFragments.add(HnSkillGoldChildFragment.Companion.newInstance(3));
//        }

        //添加其他tab
        if (list != null && list.size() > 0) {
            for (HnHomeRoomCateModel.DBean.ListBean bean : list) {
                mTagBgMap.put(bean.getParty_category_id(), bean.getParty_tag_bg());
                mTagTextMap.put(bean.getParty_category_id(), bean.getParty_name());
                mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_PART_CATEGORY, bean.getParty_name(), bean.getParty_category_id()));
                mFragments.add(HnRoomCateFragment.newInstance(bean.getParty_category_id(), TtRoomConstans.ROOM_LIST_TYPE_HOT));
            }
        }

        mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_HOT, "电台", "-1"));
        mFragments.add(HnLiveRoomChildFragment.newInstance("0", TtRoomConstans.ROOM_LIST_TYPE_CATEGORY));
        if(HnUserControl.getInstance().haveSkill()){
            mTitles.add(new HnTabCateBean(TtRoomConstans.ROOM_LIST_TYPE_CATEGORY, "萌新", "-3"));
            mFragments.add(HnSkillGoldChildFragment.Companion.newInstance(3));
        }


        mViewPager.setAdapter(new HnViewPagerAdapter(getChildFragmentManager(), mFragments, mTitles));
        mSlidingTabLayout.setViewPager(mViewPager);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setCurrentItem(0);
        selectedTab(0);
        isInitFinish = true;

        mSlidingTabLayout.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                selectedTab(position);
            }

            @Override
            public void onTabReselect(int position) {

            }
        });
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                selectedTab(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

    }

    /**
     * 选中指定的tab
     *
     * @param position 下标
     */
    private void selectedTab(int position) {
        if (mActivity == null || mSlidingTabLayout == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    updateTabTextUi(position, true);
                } else {
                    updateTabTextUi(i, false);
                }
            }
        } catch (Exception e) {
        }
    }


    /**
     * 更新tab文字样式
     *
     * @param position 下标
     * @param isCheck  是否选中
     */
    protected void updateTabTextUi(int position, boolean isCheck) {
        if (mSlidingTabLayout == null) return;
        try {
            TextView titleView = mSlidingTabLayout.getTitleView(position);
//            titleView.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/YouSheBiaoTiYuan.otf"));
            titleView.setTextColor(isCheck ? getResources().getColor(R.color.white) : getResources().getColor(R.color.main_tab) );
            titleView.setTextSize(isCheck ? 16 : 16);

        } catch (Exception e) {

        }
    }

    /**
     * 获取缓存的标签背景
     */
    public Map<String, String> getTagBgMap() {
        return mTagBgMap;
    }

    /**
     * 获取缓存的标签文字
     */
    public Map<String, String> getTagTextMap() {
        return mTagTextMap;
    }

    public void selectedTabByType(int position){
        mViewPager.setCurrentItem(position);
    }
}
