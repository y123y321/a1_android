package com.yuyin.live.ui.mall.activity;

import android.graphics.Typeface;
import android.os.Bundle;

import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.glide.GlideCircleTransform;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.view.HnHeadWearContainerView;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.mall.fragment.HnGoodNumberFragment;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireScoreFragment;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireTitleFragment;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTreasureFragment;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class HnPersonalityMallActivity extends BaseActivity {
    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;
    @BindView(R.id.mIvHeadWear)
    HnHeadWearContainerView mIvHeadWear;
    @BindView(R.id.mSVGASpeak)
    SVGAImageView mSVGASpeak;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    //    @BindView(R.id.mTabLayout)
//    TabLayout mTabLayout;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;

    private final int NUM = 10;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();


    @Override
    public int getContentViewId() {
        return R.layout.activity_personality_mall;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setShowSubTitle(true);
        setTitle("装饰商城");
        setShowBack(true);
        if (mSubtitle != null) {
            mSubtitle.setText("我的装扮");
            ExtKt.onClick(mSubtitle, 1000, appCompatTextView -> {
//                HnMyDressUpActivity.luncher(this,false);
                HnMyDressUpNewActivity.Companion.actionStart(this, false);
                return null;
            });
        }

        initSlideTab();
    }

    private void initSlideTab() {
        mTitles.clear();
        mFragments.clear();
        if(HnAppConfigUtil.getMallTreasureOpen()){
            mTitles.add(new HnTabCateBean("", "宝箱", ""));
            mFragments.add(HnPersonalityTreasureFragment.newInstance());
        }


        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityFrame, "个性头饰", ""));
        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityFrame));

        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalitySoundWave, "发言光波", ""));
        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalitySoundWave));

        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityHeadTitle, "头衔",""));
        mFragments.add(HnPersonalityTireTitleFragment.newInstance(HnPersonalityTireFragment.PersonalityHeadTitle));
        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityMount, "座驾", ""));
        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityMount));
//        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.HostSeat, "主持头饰",""));
//        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.HostSeat));
        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityEntranceEffects, "入场特效", ""));
        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityEntranceEffects));
//        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityHome, "主页特效",""));
//        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityHome));
        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityBubble, "炫彩气泡", ""));
        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityBubble));

        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityName_Color, "彩色昵称", ""));
        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityName_Color));

//        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityUserIntimacy, "关系加速卡", ""));
//        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityUserIntimacy));
//
//        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.PersonalityRoomHot, "房间热度值卡", ""));
//        mFragments.add(HnPersonalityTireFragment.newInstance(HnPersonalityTireFragment.PersonalityRoomHot));

//        mTitles.add(new HnTabCateBean(HnPersonalityTireFragment.Score, "积分兑换", ""));
//        mFragments.add(HnPersonalityTireScoreFragment.newInstance(HnPersonalityTireFragment.Score));
//
//        mTitles.add(new HnTabCateBean(HnGoodNumberFragment.PersonalityUser, "个人靓号", ""));
//        mFragments.add(HnGoodNumberFragment.newInstance(HnGoodNumberFragment.PersonalityUser));
//        mTitles.add(new HnTabCateBean(HnGoodNumberFragment.PersonalityRoom, "房间靓号", ""));
//        mFragments.add(HnGoodNumberFragment.newInstance(HnGoodNumberFragment.PersonalityRoom));

//        mTitles.add(new HnTabCateBean(HnMallPartyRoomFragment.Score, "玩柚牌照", ""));
//        mFragments.add(HnMallPartyRoomFragment.newInstance(HnMallPartyRoomFragment.Score));

        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(0);
        mSlidTab.setCurrentTab(0);
        setCheckTitle(0);
    }

    private void setCheckTitle(int position) {
        if (isFinishing() || mSlidTab == null) return;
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
            titleView.setTextSize(isCheck ? 14 : 14);
            if (isCheck) {
                titleView.setTypeface(Typeface.defaultFromStyle(Typeface.BOLD));
            } else {
                titleView.setTypeface(Typeface.defaultFromStyle(Typeface.NORMAL));
            }
        }
    }

    @Override
    public void getInitData() {
        HnAppConfigUtil.getConfig();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mIvHead != null) {
            Glide.with(this)
                    .load(NetConstant.setImageUriMid(HnUserControl.getInstance().getUserAvatar()))
                    .placeholder(R.drawable.icon_def_head_max)
                    .error(R.drawable.icon_def_head_max)
                    .transform(new GlideCircleTransform(this))
                    .into(mIvHead);
        }
//            FrescoExtKt.setControllerDefUrl(mIvHead, HnUserControl.getInstance().getUserAvatar());
//        setUserFrame();

        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_PERSONALITY_MALL(), random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_PERSONALITY_MALL(), random);
    }

    public void setUserFrame() {
        if (mIvHeadWear != null)
            if (HnUserControl.getInstance().getUserInfo() != null) {
                if (
                        !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_frame_source())
                                || !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_frame_source())
                ) {
                    mIvHeadWear.setVisibility(View.VISIBLE);
                    mIvHeadWear.loadUrl(HnUserControl.getInstance().getUserInfo().getUser_frame_source(), HnUserControl.getInstance().getUserInfo().getUser_avatar_frame_svga());
                } else {
                    mIvHeadWear.setVisibility(View.GONE);
                    mIvHeadWear.clearFrescoUrl();
                }
            } else {
                mIvHeadWear.setVisibility(View.GONE);
                mIvHeadWear.clearFrescoUrl();
            }

    }

    public void updatePreviewWear(String frame,String svga) {
        if (mSVGASpeak == null || mIvHeadWear == null) return;
        if (mIvHeadWear.getVisibility() != View.VISIBLE) {
            ExtKt.visible(mIvHeadWear, true);
        }
        if (mSVGASpeak.getVisibility() != View.GONE) {
            ExtKt.visible(mSVGASpeak, false);
        }
        mIvHeadWear.loadUrl(frame, svga);

    }

    public void updatePreviewMagic(String frame) {
        if (mSVGASpeak == null || mIvHeadWear == null) return;
        if (mIvHeadWear.getVisibility() != View.GONE) {
            ExtKt.visible(mIvHeadWear, false);
        }
        if (mSVGASpeak.getVisibility() != View.VISIBLE) {
            ExtKt.visible(mSVGASpeak, true);
        }
        if (TextUtils.isEmpty(frame)) {
            SVGAUtilKt.loadSVGAFromAssets(mSVGASpeak, "def_speak_halo.svga", new Function1<SVGAVideoEntity, Unit>() {
                @Override
                public Unit invoke(SVGAVideoEntity videoItem) {
                    if (mSVGASpeak != null) {
                        mSVGASpeak.setVideoItem(videoItem);
                        mSVGASpeak.stepToFrame(0, true);
                    }
                    return null;
                }
            }, () -> null);
        } else {
            SVGAUtilKt.loadSVGAFromUrl(mSVGASpeak, frame, new Function1<SVGAVideoEntity, Unit>() {
                @Override
                public Unit invoke(SVGAVideoEntity videoItem) {
                    if (mSVGASpeak != null) {
                        mSVGASpeak.setVideoItem(videoItem);
                        mSVGASpeak.stepToFrame(0, true);
                    }
                    return null;
                }
            }, () -> null);
        }
    }
}
