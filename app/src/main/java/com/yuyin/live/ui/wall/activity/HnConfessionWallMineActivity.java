package com.yuyin.live.ui.wall.activity;

import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnWallBiz;
import com.yuyin.live.ui.wall.fragment.HnConfessionWallCateFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnConfessionWallMineActivity extends BaseActivity {
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    @Override
    public int getContentViewId() {
        return R.layout.activity_confession_wall_mine;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.my);
        initViewPager();
    }
    private void initViewPager() {


        mTitles.add(new HnTabCateBean(HnWallBiz.Wall_MySend, "我的表白",HnWallBiz.Wall_MySend));
        mTitles.add(new HnTabCateBean(HnWallBiz.Wall_MyGet, "收到的表白",HnWallBiz.Wall_MyGet));
        mFragments.add(HnConfessionWallCateFragment.newInstance());
        mFragments.add(HnConfessionWallCateFragment.newInstance());
        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter(new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles));

        mSlidTab.setViewPager(mViewPager);
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
            }

            @Override
            public void onTabReselect(int position) {
            }
        });



    }
    @Override
    public void getInitData() {

    }
}
