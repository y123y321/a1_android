package com.yuyin.live.ui.community.activity;

import android.content.Intent;
import android.os.Bundle;

import androidx.viewpager.widget.ViewPager;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.appcompat.widget.AppCompatTextView;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.hn.library.HnBaseApplication;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnCommunityTagDetailModel;
import com.videolibrary.jzvd.Jzvd;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.community.fragment.HnCommunityChildFragment;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import butterknife.BindView;
import butterknife.OnClick;

public class HnCommunityTipActivity extends BaseActivity {

    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mTvNum)
    TextView mTvNum;
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mTvUserName)
    AppCompatTextView mTvUserName;
    @BindView(R.id.mTvTipFirst)
    TextView mTvTipFirst;
    @BindView(R.id.mRlHead)
    RelativeLayout mRlHead;
    @BindView(R.id.mIvBg)
    FrescoImageView mIvBg;
    @BindView(R.id.mTvJoin)
    TextView mTvJoin;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    private String mTipId;
    private HnCommunityTagDetailModel.DBean.ListBean mBean;
    private Random mRandom;

    private ViewPropertyAnimatorCompat mViewAnim;

    public static void luncher(BaseActivity activity, String tipId, String tapName) {
        if (activity == null) return;
        activity.showDoing("", null);
        OkGo.<HnCommunityTagDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_TAG_DETAIL))
                .params("tag_id", tipId)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityTagDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityTagDetailModel model, String response) {
                        if (activity == null) return;
                        activity.done();
                        if (model.getD() == null || model.getD().getList() == null) {
                            return;
                        }
                        activity.startActivity(new Intent(activity, HnCommunityTipActivity.class)
                                .putExtra("tipId", tipId)
                                .putExtra("tagName", tapName)
                                .putExtra("bean", model.getD().getList()));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (activity == null) return;
                        activity.done();
                        HnToastUtils.showCenterToast(msg);
                    }
                });


    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_community_tip;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        mTipId = getIntent().getStringExtra("tipId");
        mBean = getIntent().getParcelableExtra("bean");
        addRelateStatusBar(mViewTop);
        initTab();
        initListener();

    }

    private void initTab() {
        mTitles.clear();
        mFragments.clear();
        HnTabCateBean hotTip = new HnTabCateBean(HnCommunityBiz.CommunityTipHot, "热荐", mTipId);
        mTitles.add(hotTip);
        HnTabCateBean newTip = new HnTabCateBean(HnCommunityBiz.CommunityTipNew, "最新", mTipId);
        mTitles.add(newTip);
        mFragments.add(HnCommunityChildFragment.getInstance());
        mFragments.add(HnCommunityChildFragment.getInstance());


        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles));

        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(1);
        mSlidTab.setCurrentTab(1);
        setCheckTitle(1);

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
        if (isFinishing() || mSlidTab == null) return;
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
        if (mRandom == null) mRandom = new Random();
        if (mBean == null) return;
        if (TextUtils.isEmpty(mBean.getShort_posts_tag_img())) {
            mTvTipFirst.setVisibility(View.VISIBLE);
            mTvTipFirst.setText(mBean.getShort_posts_tag_text().substring(0, 1));
            switch (mRandom.nextInt(4)) {
                case 0:
                    FrescoExtKt.setControllerDefRes(mIvImg, R.drawable.icon_community_tip_def1);
                    FrescoExtKt.setControllerBlurRes(mIvBg, R.drawable.icon_community_tip_defbg1,8,100);
                    break;
                case 1:
                    FrescoExtKt.setControllerDefRes(mIvImg, R.drawable.icon_community_tip_def2);
                    FrescoExtKt.setControllerBlurRes(mIvBg, R.drawable.icon_community_tip_defbg2,8,100);
                    break;
                case 2:
                    FrescoExtKt.setControllerDefRes(mIvImg, R.drawable.icon_community_tip_def3);
                    FrescoExtKt.setControllerBlurRes(mIvBg, R.drawable.icon_community_tip_defbg3,8,100);
                    break;
                case 3:
                    FrescoExtKt.setControllerDefRes(mIvImg, R.drawable.icon_community_tip_def4);
                    FrescoExtKt.setControllerBlurRes(mIvBg, R.drawable.icon_community_tip_defbg4,8,100);
                    break;
            }
        } else {
            mTvTipFirst.setVisibility(View.GONE);
            FrescoExtKt.setControllerDefUrl(mIvImg, mBean.getShort_posts_tag_img());
            FrescoExtKt.setControllerBlur(mIvBg,mBean.getShort_posts_tag_bg(),4,8);
        }
        mTvTitle.setText(mBean.getShort_posts_tag_text());
        mTvNum.setText(String.format(getString(R.string.tip_num_content_only),String.valueOf(mBean.getShort_posts_num())));

    }


    @OnClick({R.id.mTvJoin, R.id.mIvBack})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvJoin:
                getCommunityPublishPermission(false);

                break;
            case R.id.mIvBack:
                finish();
                break;
        }

    }




    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_TOPIC(),random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        Jzvd.releaseAllVideos();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_DISCOVERY_TOPIC(),random);
    }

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
                            startActivity(new Intent(HnCommunityTipActivity.this, HnCommunityPublishActivity.class)
                                    .putExtra("tagName", getIntent().getStringExtra("tagName")));
                        }

                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (isFinishing()) return;
                        done();
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(HnCommunityTipActivity.this);
                        } else {
                            HnToastUtils.showCenterToast(  msg);
                        }

                    }
                });

    }
}
