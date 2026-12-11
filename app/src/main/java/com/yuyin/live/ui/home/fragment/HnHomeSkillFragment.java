package com.yuyin.live.ui.home.fragment;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnLogUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.ui.search.activity.HnSearchActivity;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillSelectDialog;
import com.yuyin.live.ui.skill.fragment.HnSkillChildFragment;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 首页-开黑
 */
public class HnHomeSkillFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mLoadLayout)
    HnLoadingLayout mLoadLayout;

    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.scroll_layout)
    ScrollableViewPagerLayout mScrollableViewPagerLayout;
    @BindView(R.id.mIvSearch)
    View mIvSearch;

    private HnSkillBiz mSkillBiz;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_skill;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        initListener();
        mIvSearch.setOnClickListener(view -> {
            HnSearchActivity.actionStart(mActivity);
        });
    }

    @Override
    public void fetchData() {
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        //获取房间分类数据
        HnSkillAllCateModel.DBean model = Hawk.get(HnConstants.Setting.Home_Skill_Cate, null);
        if (model != null && model.getList() != null && !model.getList().isEmpty()) {
            initFragments(model.getList());
            mSkillBiz.getSkillCateAll(false, false);
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        } else {
            mSkillBiz.getSkillCateAll(false, true);
        }

    }

    private List<HnSkillChildFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    private void initFragments(List<HnSkillAllCateModel.DBean.ListBean> data) {
        mFragments.clear();
        mTitles.clear();
        //推荐列单独加
        mTitles.add(new HnTabCateBean("-1", "热门"));
        mFragments.add(HnSkillChildFragment.newInstance("-1"));
        if (data != null&&!data.isEmpty()) {
            for (int i = 0; i < data.size(); i++) {
                mTitles.add(new HnTabCateBean(data.get(i).getSkill_id(), data.get(i).getSkill_name()));
                mFragments.add(HnSkillChildFragment.newInstance(data.get(i).getSkill_id()));
            }
        }
        if (mActivity == null || getActivity() == null) return;
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new HnScrollViewPagerAdapter(getChildFragmentManager(), mFragments, mTitles));
        mSlidTab.setViewPager(mViewPager);

        mViewPager.setCurrentItem(0);
        setCheckTitle(0);
        mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mFragments.get(0));
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);

    }

    private String mSelectLv = "0", mSelectSex = HnConstants.ALLSEX, mSelectOther = HnConstants.ALLSEX;

    public void showSkillSelectDialog() {

        HnSkillSelectDialog.newInstance(mSelectSex, mSelectLv, mSelectOther).setZySkillSelectListener(new HnSkillSelectDialog.ZySkillSelectListener() {
            @Override
            public void sureClick(String gender, String lv, String other) {
                mSelectLv = lv;
                mSelectSex = gender;
                mSelectOther = other;
                if (mFragments.size() == 0) return;
                mFragments.get(mViewPager.getCurrentItem()).updateData(gender, lv, other);
            }
        }).show(getFragmentManager(), "skillSelect");
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing()) return;
        if (mSkillBiz.SkillCateAll.equals(type)) {

            HnSkillAllCateModel model = (HnSkillAllCateModel) obj;
            if (model.getD().getList() != null && model.getD().getList().size() > 0) {
                Hawk.put(HnConstants.Setting.Home_Skill_Cate, model.getD());

                if ("Y".equals(response)) {
                    initFragments(model.getD().getList());
                }
            } else {
                if ("Y".equals(response)) {
                    initFragments(null);
                }
            }

        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing()) return;
        if (mSkillBiz.SkillCateAll.equals(type)) {
            if ("Y".equals(msg)) {
                initFragments(null);
            }
        }

    }


    private void setCheckTitle(int position) {
        if (mActivity.isFinishing() || mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    updateTabTextUi(position, true);
                } else {
                    updateTabTextUi(i, false);
                }
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) stopPlayingVoice();
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) stopPlayingVoice();
    }

    public void stopPlayingVoice() {
        if (mFragments.isEmpty()) return;
        for (HnViewPagerBaseFragment f : mFragments) {
            if (f instanceof HnSkillChildFragment) {
                ((HnSkillChildFragment) f).stopPlayingVoice();
            }
        }
    }

    protected void updateTabTextUi(int position, boolean isCheck) {
        if (mSlidTab == null) return;
        try {
            TextView titleView = mSlidTab.getTitleView(position);
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));

            if(isCheck){
                titleView.setBackgroundResource(R.drawable.icon_tab_indicator2);
            }else {
                titleView.setBackgroundResource(R.drawable.icon_tab_indicator3);
            }
        } catch (Exception e) {
        }
    }

    private float mScrollFactor;//头部滑动距离
    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                if (mFragments.size() > mViewPager.getCurrentItem()) {
                    mFragments.get(mViewPager.getCurrentItem()).pullToRefresh();
                }
                RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList();
            }

            @Override
            public boolean checkCanDoRefresh(PtrFrameLayout frame, View content, View header) {
                if (mScrollableViewPagerLayout.isCanPullToRefresh()) {
                    return PtrDefaultHandler.checkContentCanBePulledDown(frame, content, header);
                }
                return false;
            }
        });
        mScrollableViewPagerLayout.setOnScrollListener((currentY, maxY) -> {
            mScrollFactor = 10 * currentY * 0.1f / maxY;
        });
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mFragments.get(position));
                if (mScrollFactor < 1 && position < mFragments.size()) {
                    mFragments.get(position).gotoTop();
                }
                setCheckTitle(position);
                mSelectLv = "0";
                mSelectSex = HnConstants.ALLSEX;
                mSelectOther = HnConstants.ALLSEX;
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    public void refreshComplete() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }
}
