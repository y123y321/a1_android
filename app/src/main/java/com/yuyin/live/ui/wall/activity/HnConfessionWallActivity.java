package com.yuyin.live.ui.wall.activity;

import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.banner.convenientbanner.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.manager.HnAppManager;
import com.hn.library.tab.SlidingTabLayout;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnConfessionWallRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnWallBiz;
import com.yuyin.live.ui.wall.fragment.HnConfessionWallCateFragment;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.widget.HnBannerWallHolderView;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 表白墙
 */
public class HnConfessionWallActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mIvBannerImg)
    FrescoImageView mIvBannerImg;
    @BindView(R.id.mBanner)
    ConvenientBanner mBanner;
    private String ruleHref;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnConfessionWallRankModel.DBean.ListBean> mBannerData = new ArrayList<>();
    private HnWallBiz mWallBiz;

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_confession_wall;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
//        HnAppManager.getInstance().addActivity(this);
        setShowTitleBar(true);
        setShowBack(true);
        setTitle("表白墙");
        setSwipeBackEnable(true);

        FrescoExtKt.setControllerDefRes(mIvBannerImg, R.drawable.icon_wall_banner);
        mWallBiz = new HnWallBiz(this);
        mWallBiz.setListener(this);
    }

    @Override
    public void getInitData() {
        initTab();
        mWallBiz.getRank();
    }

    private void setBanner() {
        if (mBannerData.size() == 0) {
            mBanner.setVisibility(View.GONE);
            return;
        }
        mBanner.setVisibility(View.VISIBLE);
        if (mBannerData.size() < 2) {
            mBanner.stopTurning();
        } else {
            mBanner.startTurning();
        }

        mBanner.setPages(new CBViewHolderCreator() {
            @Override
            public HnBannerWallHolderView createHolder(View itemView) {
                return new HnBannerWallHolderView(itemView);
            }

            @Override
            public int getLayoutId() {
                return R.layout.banner_layout_wall;
            }
        }, mBannerData)
                .setPageIndicatorAlign(ConvenientBanner.PageIndicatorAlign.CENTER_HORIZONTAL, 0).setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                openActivity(HnConfessionWallRankActivity.class);
            }
        });
    }

    private void initTab() {
        mTitles.clear();
        HnTabCateBean hotWall = new HnTabCateBean(HnWallBiz.Wall_Hot, "最热", "0");
        mTitles.add(hotWall);
        HnTabCateBean newWall = new HnTabCateBean(HnWallBiz.Wall_New, "最新", "1");
        mTitles.add(newWall);

        mFragments.clear();
        mFragments.add(HnConfessionWallCateFragment.newInstance());
        mFragments.add(HnConfessionWallCateFragment.newInstance());
        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(0);
        mSlidTab.setCurrentTab(0);
        setCheckTitle(0);
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float v, int i1) {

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
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mWallBiz == null) return;
        if (mWallBiz.WallRank.equals(type)) {
            HnConfessionWallRankModel model = (HnConfessionWallRankModel) obj;
            if (model.getD().getList() != null) {
                for (int i=0;i<model.getD().getList().size();i++){
                    model.getD().getList().get(i).setRank(i+1);
                }
                mBannerData.clear();
                if (model.getD().getList().size() > 3) {
                    mBannerData.addAll(model.getD().getList().subList(0, 3));
                }else {
                    mBannerData.addAll(model.getD().getList());
                }
                setBanner();

            }
            if (model.getD() != null) {
                ruleHref = model.getD().getRule_href();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mWallBiz == null) return;
        if (mWallBiz.WallRank.equals(type)) {
            if (mBanner != null) mBanner.setVisibility(View.GONE);
        }
    }

    @OnClick({R.id.mIvBannerImg,R.id.mRlRank})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mRlRank:
                openActivity(HnConfessionWallRankActivity.class);
                break;
            case R.id.mIvBannerImg:
                if(TextUtils.isEmpty(ruleHref))return;
                HnWebActivity.luncher(this, "表白墙规则", ruleHref, HnWebActivity.Rule);
                break;
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if(mBanner!=null)mBanner.startTurning();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_WALL(),random);
    }

    @Override
    public void onPause() {
        super.onPause();
        if(mBanner!=null)mBanner.stopTurning();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_DISCOVERY_WALL(),random);
    }
}
