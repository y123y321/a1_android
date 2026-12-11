package com.yuyin.live.ui.skill.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.tab.SlidingTabLayout;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.skill.fragment.HnSkillDataFragment;
import com.yuyin.live.ui.skill.fragment.HnSkillIntroFragment;
import com.yuyin.live.ui.skill.fragment.HnSkillSettingFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSkillManagerSettingActivity extends BaseActivity{
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;

    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<BaseScollFragment> mFragments = new ArrayList<>();
    private boolean isHeartbeatSkill = false;

    public static void actionStart(BaseActivity activity, String skillName, String url, String technician_id, boolean isHeartbeatSkill) {
        activity.startActivity(
                new Intent(activity, HnSkillManagerSettingActivity.class)
                        .putExtra("skillName", skillName)
                        .putExtra("technician_id", technician_id)
                        .putExtra("url", url)
                        .putExtra("isHeartbeatSkill", isHeartbeatSkill)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_manager_setting;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(getIntent().getStringExtra("skillName"));
        setMainColorTitleBar();
        setShowBack(true);

        isHeartbeatSkill = getIntent().getBooleanExtra("isHeartbeatSkill", false);

        mTitles.clear();
        mFragments.clear();

        mTitles.add(new HnTabCateBean(HnCommunityBiz.CommunitySelection, "项目学习", getIntent().getStringExtra("url")));
        if (!isHeartbeatSkill)
            mTitles.add(new HnTabCateBean(HnCommunityBiz.CommunityNew, "项目价格", getIntent().getStringExtra("technician_id")));
        mTitles.add(new HnTabCateBean(HnCommunityBiz.CommunityNew, "项目资料", getIntent().getStringExtra("technician_id")));

        mFragments.add(HnSkillIntroFragment.getInstance());
        if (!isHeartbeatSkill)
            mFragments.add(HnSkillSettingFragment.getInstance());
        mFragments.add(HnSkillDataFragment.getInstance());
        HnScrollViewPagerAdapter adapter = new HnScrollViewPagerAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) { }
            @Override
            public void onPageSelected(int position) {
                try {
                    if (position != 2){
                        ((HnSkillDataFragment)mFragments.get(2)).hideKeyBord();
                    }
                }catch (Exception e){}

            }
            @Override
            public void onPageScrollStateChanged(int state) { }
        });
        mSlidTab.setViewPager(mViewPager);
        try {
            mViewPager.setCurrentItem(0);
            mSlidTab.setCurrentTab(0);
            mSlidTab.getTitleView(0).setTypeface(Typeface.defaultFromStyle(Typeface.BOLD));
        }catch (Exception e){}
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mFragments != null
                && mFragments.size() > 1
                && mViewPager != null
                && mViewPager.getCurrentItem() < mFragments.size()){
            if (mFragments.get(1) instanceof HnSkillSettingFragment && mFragments.get(1).isAdded()){
                ((HnSkillSettingFragment) mFragments.get(1)).getData();
            }
            addEditView();
        }
    }

    public void addEditView(){
        if (mFragments != null && mFragments.size() > 2 && mFragments.get(2).isAdded()){
            ((HnSkillDataFragment)mFragments.get(2)).addEditView();
        }
    }

    public void removeEditView(){
        if (mFragments != null && mFragments.size() > 2){
            ((HnSkillDataFragment)mFragments.get(2)).removeEditView();
        }
    }
}
