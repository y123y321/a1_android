package com.yuyin.live.ui.userrank.all;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SegmentTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.view.nicespinner.NiceSpinner;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import butterknife.BindView;

/**
 * 真爱榜下的喜爱榜、真爱榜和挚爱榜分页容器。
 */
public class HnRankPartyLoveFragment extends HnViewPagerBaseFragment {
    private static final String DAY_TODAY = "0";
    private static final String DAY_YESTERDAY = "1";

    @BindView(R.id.mSlidTab)
    SegmentTabLayout mSlidTab;
    @BindView(R.id.mVp)
    ViewPager mVp;
    @BindView(R.id.mSpinnerDay)
    NiceSpinner mSpinnerDay;

    private final List<HnRoomRankLoveFragment> mFragments = new ArrayList<>();
    private String mRoomId;
    private String mDay = DAY_TODAY;

    public static HnRankPartyLoveFragment newInstance(String roomId) {
        HnRankPartyLoveFragment fragment = new HnRankPartyLoveFragment();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rank_party_love;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            mRoomId = arguments.getString("roomId", arguments.getString("id", "0"));
        }
        if (mRoomId == null) {
            mRoomId = "0";
        }

        String[] titles = {"浅遇", "倾心", "挚爱"};
        String[] levels = {
                HnRoomRankLoveFragment.LEVEL_LIKE,
                HnRoomRankLoveFragment.LEVEL_TRUE_LOVE,
                HnRoomRankLoveFragment.LEVEL_DEEP_LOVE
        };
        for (int i = 0; i < titles.length; i++) {
            mFragments.add(HnRoomRankLoveFragment.newInstance(mRoomId, levels[i], mDay));
        }

        mSlidTab.setTabData(titles, null, null);
        mVp.setOffscreenPageLimit(mFragments.size());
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

        mSpinnerDay.attachDataSource(Arrays.asList("今日", "昨日"));
        mSpinnerDay.setTintColor(R.color.white);
        mSpinnerDay.setDropDownVerticalOffset(mSpinnerDay.dp2px(getContext(), 5));
        mSpinnerDay.setOnSpinnerItemSelectedListener((parent, view, position, id) -> {
            mDay = position == 0 ? DAY_TODAY : DAY_YESTERDAY;
            for (HnRoomRankLoveFragment fragment : mFragments) {
                fragment.setDay(mDay);
            }
        });
    }

    @Override
    public void fetchData() {
        // 数据由子 Fragment 在可见时按需加载。
    }

    private class PagerAdapter extends FragmentPagerAdapter {
        PagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

        @Override
        public Fragment getItem(int position) {
            return mFragments.get(position);
        }
    }
}
