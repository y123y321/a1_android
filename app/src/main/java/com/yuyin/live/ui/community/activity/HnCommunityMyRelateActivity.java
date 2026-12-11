package com.yuyin.live.ui.community.activity;

import android.os.Bundle;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnLogUtils;
import com.rance.chatui.util.MediaManager;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.community.fragment.HnCommunityCollectFragment;
import com.yuyin.live.ui.community.fragment.HnCommunityFollowFragment;
import com.yuyin.live.ui.community.fragment.HnCommunityMyCommentFragment;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.videolibrary.jzvd.Jzvd;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 与我相关的动态
 */

public class HnCommunityMyRelateActivity extends BaseActivity {

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;

    private List<HnViewPagerBaseFragment> mFragments;
    private List<HnTabCateBean  > mTitles = new ArrayList<>();


    private int position = 0;

    @Override
    public int getContentViewId() {
        return R.layout.bbs_activity_community_my_relate;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setShowTitleBar(false);
        setTab();
    }


    private void setTab() {
        //fragment集合
        mFragments = new ArrayList<>();

        HnTabCateBean   sendCommunity = new HnTabCateBean  (HnCommunityBiz.CommunityMine, "发帖");
        mTitles.add(sendCommunity);
        HnTabCateBean   commentCommunity = new HnTabCateBean  ("-2", "评论");
        mTitles.add(commentCommunity);
        HnTabCateBean   likeCommunity = new HnTabCateBean  (HnCommunityBiz.CommunityLike, "点赞");
        mTitles.add(likeCommunity);
        HnTabCateBean   collectCommunity = new HnTabCateBean  (HnCommunityBiz.CommunityCollect, "收藏");
        mTitles.add(collectCommunity);

        mFragments.add(HnCommunityFollowFragment.getInstance());
        mFragments.add(HnCommunityMyCommentFragment.getInstance());
        mFragments.add(HnCommunityFollowFragment.getInstance());
        mFragments.add(HnCommunityCollectFragment.getInstance());

        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter(new PagerAdapter(getSupportFragmentManager(), mFragments, mTitles));

        mSlidTab.setViewPager(mViewPager);

        position = getIntent().getIntExtra("position", 0);

        setCheckTitle(position);
        mSlidTab.setCurrentTab(position);
        mViewPager.setCurrentItem(position);
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
                Jzvd.releaseAllVideos();
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

    }

    private void setCheckTitle(int position) {
        if (isFinishing() || isDestroyed() || mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextStateTitle(position, true, mSlidTab);
                } else {
                    setTabTextStateTitle(i, false, mSlidTab);
                }
            }
        } catch (Exception e) {
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        if (titleView != null) titleView.setTextSize(isCheck ? 16 : 14);
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_COMMUNITY(),random);
    }

    @Override
    public void onPause() {
        super.onPause();
        Jzvd.releaseAllVideos();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_COMMUNITY(),random);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        Jzvd.releaseAllVideos();
    }

    @OnClick(R.id.mIvLeft)
    public void onViewClicked() {
        finish();
    }


    class PagerAdapter extends FragmentPagerAdapter {

        private List<HnViewPagerBaseFragment> mFragments;
        private List<HnTabCateBean  > mTitles;

        public PagerAdapter(FragmentManager fm, List<HnViewPagerBaseFragment> mFragments, List<HnTabCateBean  > mTitles) {
            super(fm);
            this.mFragments = mFragments;
            this.mTitles = mTitles;
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mTitles.get(position).getName();
        }

        @Override
        public Fragment getItem(int position) {
            Fragment fragment = mFragments.get(position);
            Bundle bundle = new Bundle();
            bundle.putString("cateId", mTitles.get(position).getId() + "");
            bundle.putString("cateName", mTitles.get(position).getName() + "");
            fragment.setArguments(bundle);
            return fragment;
        }
    }

    @Override
    public void onBackPressed() {
        if (Jzvd.backPress()) {
            return;
        }
        super.onBackPressed();
    }
}
