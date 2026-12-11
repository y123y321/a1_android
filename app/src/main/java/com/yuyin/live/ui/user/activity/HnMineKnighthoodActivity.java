package com.yuyin.live.ui.user.activity;

import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnMyKnighthoodModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnUserBiz;
import com.yuyin.live.ui.mine.fragment.HnMineKnighthoodFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnMineKnighthoodActivity extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<ImageView> mTabIcons = new ArrayList<>();
    private HnMyKnighthoodModel.DBean mBean;
    private HnUserBiz mUserBiz;

    @Override
    public int getContentViewId() {
        return R.layout.activity_knighthood;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mUserBiz = new HnUserBiz(mActivity);
        mUserBiz.setListener(this);
    }

    @Override
    public void fetchData() {
        if (mUserBiz != null) {
            mUserBiz.getUserKnighthood();
        }
    }

    private void initTab() {
        if (mBean == null || mActivity == null || mActivity.isFinishing()) return;
        mTitles.clear();
        mFragments.clear();
        mTabIcons.clear();
        int pos = 0;
        for (int i = 0; i < mBean.getList().size(); i++) {
            HnMyKnighthoodModel.DBean.ListBean listBean = mBean.getList().get(i);
            HnTabCateBean tab = new HnTabCateBean(listBean.getNobility_level(), listBean.getNobility_name());
            mTitles.add(tab);
            mFragments.add(HnMineKnighthoodFragment.getInstance());

            if (mBean.getCurrent_nobility_level().equals(listBean.getNobility_level())) {
                pos = i;
            }
        }

        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter(new PagerLazyAdapter(getChildFragmentManager()));
        mSlidTab.setViewPager(mViewPager);

        // 设置Tab图标：选中用icon_knighthood_anim，未选中用icon_knighthood_fun_bg
        setupTabIcons();

        // 添加Tab切换监听器
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                updateTabIcons(position);
            }

            @Override
            public void onTabReselect(int position) {
            }
        });

        // 添加ViewPager滑动监听器，确保滑动时Tab同步切换
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                mSlidTab.setCurrentTab(position);
                updateTabIcons(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });

        mSlidTab.setCurrentTab(pos);
        mViewPager.setCurrentItem(pos);
    }

    private void setupTabIcons() {
        int tabCount = mSlidTab.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            View tabView = mSlidTab.getTabView(i);
            if (tabView != null) {
                // 隐藏原有的文本标题
                TextView tvTitle = tabView.findViewById(R.id.tv_tab_title);
                if (tvTitle != null) {
                    tvTitle.setVisibility(View.GONE);
                }

                // 创建并添加图标
                ImageView ivIcon = new ImageView(mActivity);
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.WRAP_CONTENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT);
                params.addRule(RelativeLayout.CENTER_IN_PARENT);
                // 设置右间距为8dp
                int margin = (int) (8 * getResources().getDisplayMetrics().density);
                params.setMargins(0, 0, margin, 0);
                ivIcon.setLayoutParams(params);
                ivIcon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);


                // 根据骑士等级获取图标资源
                int selectedDrawable = getTabIconResource(mBean.getList().get(i).getNobility_level(), true);
                int unselectedDrawable = getTabIconResource(mBean.getList().get(i).getNobility_level(), false);

                // 使用selector drawable处理选中/未选中状态
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{android.R.attr.state_selected}, mActivity.getResources().getDrawable(selectedDrawable));
//                stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, mActivity.getResources().getDrawable(selectedDrawable));
                stateListDrawable.addState(new int[]{}, mActivity.getResources().getDrawable(unselectedDrawable));
                ivIcon.setImageDrawable(stateListDrawable);

                // 添加到列表以便后续更新
                mTabIcons.add(ivIcon);

                // 设置初始状态
                ivIcon.setSelected(i == mSlidTab.getCurrentTab());

                // 添加到Tab视图（根布局是RelativeLayout）
                ((RelativeLayout) tabView).addView(ivIcon, 0);
            }
        }
    }

    private void updateTabIcons(int selectedPosition) {
        for (int i = 0; i < mTabIcons.size(); i++) {
            ImageView ivIcon = mTabIcons.get(i);
            if (ivIcon != null) {
                ivIcon.setSelected(i == selectedPosition);
            }
        }
    }

    private int getTabIconResource(String nobilityLevel, boolean isSelected) {
        String level = nobilityLevel == null ? "" : nobilityLevel.trim();
        if (level.length() == 0) {
            level = "1";
        }

        String resourceName = "icon_knighthood_" + level + (isSelected ? "" : "_n");
        int resId = getResources().getIdentifier(resourceName, "drawable", mActivity.getPackageName());
        if (resId != 0) {
            return resId;
        }
        return isSelected ? R.drawable.icon_knighthood_2 : R.drawable.icon_knighthood_2_n;
    }

    class PagerLazyAdapter extends FragmentPagerAdapter {


        public PagerLazyAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            if (mTitles != null || mTitles.size() > 0)
                return mTitles.get(position).getName();

            return super.getPageTitle(position);
        }

        @Override
        public Fragment getItem(int position) {
            HnViewPagerBaseFragment fragment = mFragments.get(position);
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("type", mTitles.get(position).getType());
            bundle.putParcelable("bean", mBean);
            fragment.setArguments(bundle);
            return fragment;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mUserBiz == null) return;
        if (mUserBiz.UserKnighthood.equals(type)) {
            HnMyKnighthoodModel model = (HnMyKnighthoodModel) obj;
            if (model.getD() != null && model.getD().getList() != null) {
                mBean = model.getD();
                initTab();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mUserBiz == null) return;
        HnToastUtils.showToastShort(msg);
    }
}
