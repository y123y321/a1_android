package com.yuyin.live.ui.userrank.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnDimenUtil;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.userrank.HnRankBiz;
import com.yuyin.live.ui.userrank.all.HnRoomRankFragment;
import com.yuyin.live.ui.userrank.all.HnRankPartyLoveFragment;
import com.yuyin.live.ui.userrank.all.HnRankPartyLuckFragment;
import com.yuyin.live.ui.userrank.partyorlive.HnRankPartyPkFragment;
import com.yuyin.live.widget.NoScrollViewPager;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 玩柚排行榜
 */
public class HnRankPartyActivity extends BaseActivity {
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mSlidTitleTab)
    SlidingTabLayout mSlidTitleTab;
    @BindView(R.id.mViewPager)
    NoScrollViewPager mViewPager;
    @BindView(R.id.mTvQuestions)
    ImageView mTvQuestions;

    @BindView(R.id.mIvBg)
    FrescoImageView mIvBg;
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    public static void luncher(Activity activity, boolean isParty) {
        activity.startActivity(new Intent(activity, HnRankPartyActivity.class).putExtra("isParty", isParty));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_party_or_live_rank;
    }



    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        addRelateStatusBar(mViewTop);
        setImmersionStatue();

//        mTitles.add(new HnTabCateBean(HnRankBiz.RANK_HOUR, "玩柚榜"));
//        mTitles.add(new HnTabCateBean(HnRankBiz.RANK_WEEKLY, "玩柚热度榜"));
//        mTitles.add(new HnTabCateBean(HnRankBiz.RANK_WEEKLY, "PK周榜"));

//        mFragments.add(HnRankPartyHourFragment.newInstance());
//        mFragments.add(HnRankPartyHotFragment.newInstance());
//        mFragments.add(HnRankPartyPkFragment.newInstance());


        HnTabCateBean hotVideo = new HnTabCateBean("0", "魅力榜",0);
        mTitles.add(hotVideo);
        HnTabCateBean fouceVideo = new HnTabCateBean("1", "财富榜",1);
        mTitles.add(fouceVideo);
        mFragments.add(HnRoomRankFragment.newInstance("0","0"));
        mFragments.add(HnRoomRankFragment.newInstance("0","1"));

        HnTabCateBean loveBean = new HnTabCateBean("0", "真爱榜");
        mTitles.add(loveBean);
        mFragments.add(HnRankPartyLoveFragment.newInstance("0"));

        HnTabCateBean luckBean = new HnTabCateBean("0", "幸运榜");
        mTitles.add(luckBean);
        mFragments.add(HnRankPartyLuckFragment.newInstance("0"));

        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new PagerAdapter(getSupportFragmentManager()));

        mSlidTitleTab.setViewPager(mViewPager);


        mSlidTitleTab.setCurrentTab(0);
        mViewPager.setCurrentItem(0);
        setCheckTitle(0);
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) mIvBg.getLayoutParams();
        params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
        params.height = HnDimenUtil.dp2px(HnRankPartyActivity.this, 450);
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
//                if (position == mFragments.size() - 1) {
//                    if (mTvQuestions != null) mTvQuestions.setVisibility(View.VISIBLE);
//                } else {
//                    if (mTvQuestions != null) mTvQuestions.setVisibility(View.GONE);
//                }
                mIvBg.setLayoutParams(params);
                if(position == 0){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_bg_hot);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRankPartyActivity.this, 450);
                }else if(position == 1){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_bg);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRankPartyActivity.this, 450);
                }else if(position == 2){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_love_bg);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRankPartyActivity.this, 450);
                }else if(position == 3){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_love_bg);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRankPartyActivity.this, 450);
                }
                mIvBg.setLayoutParams(params);
//
//                if(position == 0){
//                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_bg_hot);
//                }else if(position == 1){
//                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_bg);
//                }else if(position == 2){
//                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_love_bg);
//                }
//                else if(position == 3){
//                    mIvBg.setBackgroundResource(R.drawable.icon_rank_bg_shouhu);
//                }
            }


            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
        if (mTvQuestions != null) {
            ExtKt.onClick(mTvQuestions, 1000, imageView -> {
                try {
                    ((HnRankPartyPkFragment) mFragments.get(2)).showQuestionDialog();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return null;
            });
        }
    }

    private void setCheckTitle(int position) {
        if (isFinishing() || mSlidTitleTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextState(position, true, mSlidTitleTab);
                } else {
                    setTabTextState(i, false, mSlidTitleTab);
                }
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void getInitData() {

    }

    @OnClick(R.id.mIvBack)
    public void onViewClicked() {
        finish();
    }

    class PagerAdapter extends FragmentPagerAdapter {


        public PagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public int getCount() {
            return mTitles.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mTitles.get(position).getName();
        }

        @Override
        public Fragment getItem(int position) {
            Fragment fragment = mFragments.get(position);
            Bundle bundle = new Bundle();
            bundle.putString("roomId", "0");
            // HnRoomRankFragment historically reads the room id from "id".
            bundle.putString("id", "0");
            bundle.putInt("position", mTitles.get(position).getPos());
            bundle.putString("type", position == 0 ? HnRankBiz.RANK_HOUR : "weekly_list");
            bundle.putBoolean("isParty", true);
            fragment.setArguments(bundle);
            return fragment;
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

    }

    @Override
    protected void onResume() {
        super.onResume();

    }

    public void setScrollEnable(boolean enable) {
        if (mViewPager != null) {
            mViewPager.setNoScroll(enable);
        }
    }
}
