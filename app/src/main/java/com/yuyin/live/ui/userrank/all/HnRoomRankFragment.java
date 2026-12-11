package com.yuyin.live.ui.userrank.all;

import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SegmentTabLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.ui.userrank.HnRankBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnRoomRankFragment extends HnViewPagerBaseFragment {
    @BindView(R.id.mSlidTab)
    SegmentTabLayout mSlidTab;
    @BindView(R.id.mVp)
    ViewPager mVp;
    private List<HnViewPagerBaseFragment> mFragments;
    private String[] mTitles = {};

    private String mRoomId;
    private boolean mIsRich = false;
    private String rankType;

    public static HnRoomRankFragment newInstance(String roomId,String rankType) {
        HnRoomRankFragment fragment = new HnRoomRankFragment();
        Bundle bundle = new Bundle();
//        bundle.putString("type", rankType); //榜单类型
//        Log.e("---mRoomId1","  "+rankType);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_rank;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        int position = getArguments().getInt("position", 0);
        if (position == 0) mIsRich = false;
        else mIsRich = true;

        mRoomId = getArguments().getString("id");
        rankType = getArguments().getString("rankType");

        Log.e("---mRoomId",mRoomId+"  "+rankType);


        mFragments = new ArrayList<>();

        if(!TextUtils.isEmpty(mRoomId)&& !"0".equals(mRoomId)){
            mFragments.add(HnRoomPartyRankChildFragment.newInstance(rankType));
            mFragments.add(HnRoomPartyRankChildFragment.newInstance(rankType));
            mFragments.add(HnRoomPartyRankChildFragment.newInstance(rankType));
            mTitles= new String[]{HnUiUtils.getString(R.string.day_rank), "昨日",
                    HnUiUtils.getString(R.string.week_rank),"上周"};
            mFragments.add(HnRoomPartyRankChildFragment.newInstance(rankType));
        }else {
            mFragments.add(HnRoomRankChildFragment.newInstance(rankType));
            mFragments.add(HnRoomRankChildFragment.newInstance(rankType));
            mFragments.add(HnRoomRankChildFragment.newInstance(rankType));
            mTitles= new String[]{HnUiUtils.getString(R.string.day_rank), "昨日",
                    HnUiUtils.getString(R.string.week_rank)};
        }

        mSlidTab.setTabData(mTitles, null, null);
        mVp.setOffscreenPageLimit(mTitles.length);
        mVp.setAdapter(new PagerAdapter(getChildFragmentManager()));

        mSlidTab.setCurrentTab(0);
        mVp.setCurrentItem(0);
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                mVp.setCurrentItem(position);
            }

            @Override
            public void onTabReselect(int position) {
            }
        });
        mVp.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                mSlidTab.setCurrentTab(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    @Override
    public void fetchData() {

    }


    private void setCheckTitle(int position) {
        if (mActivity.isFinishing() || mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.length; i++) {
                if (i == position) {
                    updateTabTextUi(position, true);
                } else {
                    updateTabTextUi(i, false);
                }
            }
        } catch (Exception e) {
            HnLogUtils.e(e.getMessage().toString());
        }
    }
    protected void updateTabTextUi(int position, boolean isCheck) {
        if (mSlidTab == null) return;
        try {
            TextView titleView = mSlidTab.getTitleView(position);
            titleView.setTextSize(11);
            titleView.setTextColor(Color.parseColor("#FFFFFF"));
//            if(isCheck){
//                titleView.setBackgroundResource(R.drawable.icon_rank_chose);
//            }else {
//                titleView.setBackground(null);
//            }
//            titleView.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/YouSheBiaoTiYuan.otf"));
        } catch (Exception e) {
        }
    }


    class PagerAdapter extends FragmentPagerAdapter {


        public PagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public int getCount() {
            return mTitles.length;
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mTitles[position];
        }

        @Override
        public Fragment getItem(int position) {
            Fragment fragment = mFragments.get(position);
            Bundle bundle = new Bundle();
            bundle.putString("roomId", mRoomId);
            bundle.putString("rankType", rankType);
            switch (position){
                case 0:
                    bundle.putString("type", HnRankBiz.RANK_MODEL_DAY  );
                    break;
                case 1:
                    bundle.putString("type", HnRankBiz.RANK_MODEL_YESTER );
                    break;
                case 2:
                    bundle.putString("type", HnRankBiz.RANK_MODEL_WEEK  );

                    break;
                case 3:
                    bundle.putString("type", HnRankBiz.RANK_MODEL_LASKWEEK  );
                    break;
            }
            bundle.putBoolean("isRich", mIsRich);
            fragment.setArguments(bundle);
            return fragment;
        }
    }
}
