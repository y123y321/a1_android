package com.yuyin.live.ui.userrank.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.userrank.partyorlive.HnRankLiveFragment;
import com.yuyin.live.ui.web.HnWebActivity;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.live.biz.HnLiveRankBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnRankLiveActivity extends BaseActivity {

    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mSlidTitleTab)
    SlidingTabLayout mSlidTitleTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;

    @BindView(R.id.mTvQuestions)
    ImageView mTvQuestions;
    @BindView(R.id.mIvBg)
    ImageView mIvBg;


    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private boolean mIsParty = true;

    public static void luncher(Activity activity, boolean isParty) {
        activity.startActivity(new Intent(activity, HnRankLiveActivity.class).putExtra("isParty", isParty));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_party_or_live_rank;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mIsParty && mFragments.size() >= 1) {
            ((HnRankLiveFragment) mFragments.get(0)).closeHeartBeatObservable();
            ((HnRankLiveFragment) mFragments.get(1)).closeHeartBeatObservable();
        }
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        addRelateStatusBar(mViewTop);
        setImmersionStatue();

        mIsParty = getIntent().getBooleanExtra("isParty", true);

        mTitles.add(new HnTabCateBean(HnLiveRankBiz.THIS_WEEK, mIsParty ? getString(R.string.party_hourly_rank, HnAppConfigUtil.getAppName()) : "直播间周榜"));
        mTitles.add(new HnTabCateBean(HnLiveRankBiz.THIS_MONTH, mIsParty ? getString(R.string.party_popularity_rank, HnAppConfigUtil.getAppName()) : "直播间月榜"));

        mFragments.add(HnRankLiveFragment.newInstance());
        mFragments.add(HnRankLiveFragment.newInstance());

        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new PagerAdapter(getSupportFragmentManager()));

        mSlidTitleTab.setViewPager(mViewPager);


        mSlidTitleTab.setCurrentTab(0);
        mViewPager.setCurrentItem(0);
        setCheckTitle(0);
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });

        if (mTvQuestions != null) {
            ExtKt.onClick(mTvQuestions, 1000, new Function1<ImageView, Unit>() {
                @Override
                public Unit invoke(ImageView imageView) {
                    if (mFragments.size() > 1 &&
                            mViewPager.getCurrentItem() >= 0 &&
                            !TextUtils.isEmpty(((HnRankLiveFragment) mFragments.get(mViewPager.getCurrentItem())).getRuleUrl())) {
                        HnWebActivity.luncher(HnRankLiveActivity.this, "", ((HnRankLiveFragment) mFragments.get(mViewPager.getCurrentItem())).getRuleUrl(), "");
                    }
                    return null;
                }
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
            bundle.putString("type", position == 0 ? HnLiveRankBiz.THIS_WEEK : HnLiveRankBiz.THIS_MONTH);
            bundle.putBoolean("isParty", mIsParty);
            fragment.setArguments(bundle);
            return fragment;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

    }

    @Override
    protected void onPause() {
        super.onPause();

    }
}
