package com.yuyin.live.ui.community.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.view.View;
import android.widget.RelativeLayout;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.BaseResponseModel;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebFirstActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.community.fragment.HnCommunityFollowFragment;
import com.reslibrarytwo.bean.HnTabCateBean;

import com.lzy.okgo.OkGo;
import com.videolibrary.jzvd.*;
import com.yuyin.live.ui.community.fragment.HnCommunityChildFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 社区
 * 动态广场首页
 */

public class HnCommunityActivity extends BaseActivity {

    @BindView(R.id.home_viewpager)
    ViewPager mHomeViewpager;

    @BindView(R.id.mLlHint)
    RelativeLayout mLlHint;

    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    public static void actionStart(Activity activity, int position) {
        activity.startActivity(new Intent(activity, HnCommunityActivity.class)
                .putExtra("position", position));
    }

    @Override
    public int getContentViewId() {
        return R.layout.bbs_fragment_community;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(true);
        setShowBack(true);
        setTitle(R.string.community_plaza);
        setToolLineVisibility(false);

        mTitles.clear();
        HnTabCateBean newVideo = new HnTabCateBean(HnCommunityBiz.CommunityNew, "最新","");
        mTitles.add(newVideo);
        HnTabCateBean hotVideo = new HnTabCateBean(HnCommunityBiz.CommunitySelection, "热荐","");
        mTitles.add(hotVideo);
        HnTabCateBean fouceVideo = new HnTabCateBean(HnCommunityBiz.CommunityFollow, "关注","");
        mTitles.add(fouceVideo);

        mFragments.clear();
        mFragments.add(HnCommunityChildFragment.getInstance());
        mFragments.add(HnCommunityChildFragment.getInstance());
        mFragments.add(HnCommunityFollowFragment.getInstance());


        mHomeViewpager.setOffscreenPageLimit(mTitles.size());
        mHomeViewpager.setAdapter(new PagerAdapter(getSupportFragmentManager(), mFragments, mTitles));

        mSlidTab.setViewPager(mHomeViewpager);

        int position = getIntent().getIntExtra("position",0);

        mSlidTab.setCurrentTab(position);
        mHomeViewpager.setCurrentItem(position);
        setCheckTitle(position);
        mHomeViewpager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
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


        if (!HnPrefUtils.getBoolean(HnConstants.Setting.COMMUNITY_HINT_CLOSE, false)) {
            if (mLlHint != null) mLlHint.setVisibility(View.VISIBLE);
        } else {
            if (mLlHint != null) mLlHint.setVisibility(View.GONE);
        }

    }
    private void setCheckTitle(int position) {
        if (isFinishing()|| mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextStateBold(position, true, mSlidTab);
                } else {
                    setTabTextStateBold(i, false, mSlidTab);
                }
            }
        } catch (Exception e) {
        }
    }
    @Override
    public void getInitData() {
    }



    @Override
    public void onPause() {
        super.onPause();
        Jzvd.releaseAllVideos();

    }


    @OnClick({R.id.mIvClose, R.id.mLlHint,R.id.mIvPublish})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.mIvPublish:
                getCommunityPublishPermission(false);
                break;
            case R.id.mLlHint:
                HnWebFirstActivity.luncher(this, "社区规则", HnUrl.USER_APP_POSTS, HnWebActivity.Rule);
                break;
            case R.id.mIvClose:
                HnPrefUtils.setBoolean(HnConstants.Setting.COMMUNITY_HINT_CLOSE, true);
                if (mLlHint != null) mLlHint.setVisibility(View.GONE);
                break;

        }
    }


    class PagerAdapter extends FragmentPagerAdapter {

        private List<HnViewPagerBaseFragment> mFragments;
        private List<HnTabCateBean> mTitles;

        public PagerAdapter(FragmentManager fm, List<HnViewPagerBaseFragment> mFragments, List<HnTabCateBean> mTitles) {
            super(fm);
            this.mFragments = mFragments;
            this.mTitles = mTitles;
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mTitles.get(position).getName();
        }

        @Override
        public Fragment getItem(int position) {
            Fragment fragment = mFragments.get(position);
            Bundle bundle = new Bundle();
            bundle.putString("type", mTitles.get(position).getType());
            bundle.putString("id", mTitles.get(position).getId());
            fragment.setArguments(bundle);
            return fragment;
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (Jzvd.backPress()) {
            return;
        }
        Jzvd.releaseAllVideos();
    }

    @Override
    protected void onStop() {
        super.onStop();
        done();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        Jzvd.releaseAllVideos();
    }


    /**
     * 动态发布权限
     */
    public synchronized void getCommunityPublishPermission(boolean isVoice) {
        showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_CHECKRULE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if (isVoice) {
                            openActivity(HnVoicePublishActivty.class);
                        } else {
                            openActivity(HnCommunityPublishActivity.class);
                        }

                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (isFinishing()) return;
                        done();
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(HnCommunityActivity.this);
                        } else {
                            HnToastUtils.showCenterToast( msg);
                        }

                    }
                });

    }

}
