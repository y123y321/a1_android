package com.yuyin.live.ui.main;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.videolibrary.jzvd.Jzvd;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.community.activity.HnCommunityPublishActivity;
import com.yuyin.live.ui.community.fragment.HnCommunityTipFragment;
import com.yuyin.live.ui.community.fragment.HnCommunityChildFragment;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnCommunityBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 首页发现
 */
public class HnMainDiscoverFragment extends HnViewPagerBaseFragment  {


    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;


    @BindView(R.id.mSlPublish)
    ImageView mSlPublish;
    @BindView(R.id.viewStatus)
    View viewStatus;



    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();


    public static HnMainDiscoverFragment newInstance() {
        HnMainDiscoverFragment fragment = new HnMainDiscoverFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_home_discover_new;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mActivity.addRelateStatusBar(viewStatus);
    }


    private void initTab() {
        mTitles.clear();
        mFragments.clear();
        mTitles.add(new HnTabCateBean(HnCommunityBiz.CommunitySelection, "热门", ""));
        mTitles.add(new HnTabCateBean(HnCommunityBiz.CommunityNew, "最新", ""));
        mTitles.add(new HnTabCateBean("", "话题", ""));

        mFragments.add(HnCommunityChildFragment.getInstance());
        mFragments.add(HnCommunityChildFragment.getInstance());
        mFragments.add(HnCommunityTipFragment.getInstance());
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new HnTabPagerLazyAdapter(getChildFragmentManager(),mFragments,mTitles));
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(0);
        mSlidTab.setCurrentTab(0);
        setCheckTitle(0);
    }


    private void initListener() {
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
    }


    private void setCheckTitle(int position) {
        if (mActivity == null || mSlidTab == null) return;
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
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
            titleView.setTextSize(isCheck ? 16 : 14);
        }

    }


    @Override
    public void onDestroy() {
        super.onDestroy();
    }


    @Override
    public void fetchData() {
        initTab();
        initListener();

    }



    @OnClick({R.id.mSlPublish})
    public void onViewClicked(View view) {
        switch (view.getId()) {

            case R.id.mSlPublish:
                getCommunityPublishPermission();
                break;
        }
    }







    /**
     * 动态发布权限
     */
    public synchronized void getCommunityPublishPermission() {
        mActivity.showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_CHECKRULE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (mActivity.isFinishing()) return;
                        mActivity.done();
                        openActivity(HnCommunityPublishActivity.class);

                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (mActivity.isFinishing()) return;
                        mActivity.done();
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(mActivity);
                        } else {
                            HnToastUtils.showCenterToast(msg);
                        }

                    }
                });
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
        } else {
            MediaManager.pause();
            MediaManager.release();
            Jzvd.releaseAllVideos();
        }
    }
}
