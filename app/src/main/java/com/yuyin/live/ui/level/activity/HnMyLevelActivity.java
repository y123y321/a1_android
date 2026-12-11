package com.yuyin.live.ui.level.activity;

import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.hn.library.ext.ExtKt;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 财富等级
 */

public class HnMyLevelActivity extends BaseActivity  {

    @BindView(R.id.ivBack)
    ImageView ivBack;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_level;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        setShowTitleBar(false);
        setSwipeBackEnable(true);

        if (ivBack !=null){
            ExtKt.onClick(ivBack,1000, imageView -> {
                finish();
                return null;
            });
        }

        mTitles.add(new HnTabCateBean("","魅力等级"));
        mTitles.add(new HnTabCateBean("","财富等级"));
        mFragments.add(new HnMyCharmActivity());
        mFragments.add(new HnMyRichActivity());

        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) { }
            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) { }
        });

        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(0);
        setCheckTitle(0);

    }

    private void setCheckTitle(int position) {
        if (mSlidTab == null) return;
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
        if (titleView != null) {
            titleView.setTextSize(isCheck ? 20 : 14);
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
        }
    }

    @Override
    public void getInitData() {

    }
}
