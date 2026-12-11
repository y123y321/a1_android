package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.ui.skill.fragment.HnSkillLogDownFragment;
import com.yuyin.live.track.HnTracking;

import java.util.ArrayList;
import java.util.List;

import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;

/**
 */

public class HnSkillOrderLogActivity extends BaseActivity {


    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    private boolean mIsReceivingOrder = false;//是否接单记录

    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();

    public static void luncher(Activity activity, boolean isReceiving) {
        activity.startActivity(new Intent(activity, HnSkillOrderLogActivity.class)
                .putExtra("isReceiving", isReceiving));
    }

    public static void actionStart(Activity activity, boolean isReceiving,String trackConst) {
        activity.startActivity(new Intent(activity, HnSkillOrderLogActivity.class)
                .putExtra("isReceiving", isReceiving)
                .putExtra("trackConst",trackConst));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_order_log;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        mIsReceivingOrder = getIntent().getBooleanExtra("isReceiving", false);
        setTitle(mIsReceivingOrder ? R.string.order_receiving_log : R.string.order_down_log);
        setShowBack(true);

        String trackConst = getIntent().getStringExtra("trackConst");
        if (!TextUtils.isEmpty(trackConst)){
            HnTracking.INSTANCE.onPageStart(trackConst,HnTracking.INSTANCE.getRandomStr());
        }
    }


    @Override
    public void getInitData() {
        mTitles.clear();
        mFragments.clear();
        if(mIsReceivingOrder){
            // 1=待接单 2=已接单 3=陪伴中 4=已结束
            mTitles.add(new HnTabCateBean("-1","全部", "0"));
            mTitles.add(new HnTabCateBean("1","待接单", "0"));
            mTitles.add(new HnTabCateBean("2","已接单", "0"));
            mTitles.add(new HnTabCateBean("3","陪伴中", "0"));
            mTitles.add(new HnTabCateBean("5","已结束", "0"));
            for (HnTabCateBean bean: mTitles   ) {
                mFragments.add(HnSkillLogDownFragment.newInstance());
            }
        }else {
            //全部不传   0=待支付 1=待接单 2=待陪伴 3=陪伴中 4=待确认 5=已完成
            mTitles.add(new HnTabCateBean("-1","全部", "1"));
            mTitles.add(new HnTabCateBean("0","待付款", "1"));
            mTitles.add(new HnTabCateBean("1","待接单", "1"));
            mTitles.add(new HnTabCateBean("2","待陪伴", "1"));
            mTitles.add(new HnTabCateBean("3","陪伴中", "1"));
            mTitles.add(new HnTabCateBean("4","待确认", "1"));
            mTitles.add(new HnTabCateBean("5","已结束", "1"));
            for (HnTabCateBean bean: mTitles) {
                mFragments.add(HnSkillLogDownFragment.newInstance());
            }
        }
        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter(new HnTabPagerLazyAdapter(getSupportFragmentManager(),mFragments,mTitles));
        mSlidTab.setViewPager(mViewPager);
        mSlidTab.setCurrentTab(0);
        mSlidTab.updateTabSelection(0);
    }
}
