package com.yuyin.live.ui.account.activity;

import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnAccountBiz;
import com.yuyin.live.ui.mine.fragment.HnEarningFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 礼物收益
 */

public class HnGiftEarningsActivity extends BaseActivity {
    @BindView(R.id.mTvAllEarningName)
    HnSkinTextView mTvAllEarningName;
    @BindView(R.id.mTvEarning)
    TextView mTvEarning;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mTvSettlement)
    TextView mTvSettlement;
    @BindView(R.id.mTvDot)
    TextView mTvDot;
    @BindView(R.id.mTvWithdraw)
    TextView mTvWithdraw;

    private List<BaseScollFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_earning_gift;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.gift_earning);
        setShowBack(true);
//        setShowSubTitle(!HnAppConfigUtil.isMarket());
        mSubtitle.setText(R.string.seo_earning);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(HnInviteEarningsActivity.class);
            }
        });
        mTvAllEarningName.setText(HnUiUtils.getString(R.string.accumulative_total) + HnAppConfigUtil.getDotName());
        mTvAllEarningName.setRightDrawable(R.drawable.icon_my_earning_hint);
        if(HnAppConfigUtil.isMarket()){
            mTvWithdraw.setVisibility(View.GONE);
        }
        if (HnUserControl.getInstance().isAnchor() || HnUserControl.getInstance().isUserHaveOrganization()) {
            mTvWithdraw.setVisibility(View.VISIBLE);
        }else {
            mTvWithdraw.setVisibility(View.GONE);
        }
    }

    private void initTab() {
        if (isFinishing()) return;
        mTitles.clear();
//        HnTabCateBean cateOne = new HnTabCateBean("1", "结算中", "1");
//        mTitles.add(cateOne);
        HnTabCateBean cateTwo = new HnTabCateBean("2", "可用" + HnAppConfigUtil.getDotName(), "2");
        mTitles.add(cateTwo);
//        mFragments.add(HnEarningFragment.newInstance());
        mFragments.add(HnEarningFragment.newInstance());
        HnScrollViewPagerAdapter adapter = new HnScrollViewPagerAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(0);
        mSlidTab.setCurrentTab(0);
    }


    @Override
    protected void onResume() {
        super.onResume();
        if (HnUserControl.getInstance().getUserInfo() != null) {
            if (mTvEarning != null)
                mTvEarning.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserInfo().getUser_total_dot()));
            if (mTvSettlement != null)
                mTvSettlement.setText("结算中：" + HnUtils.setTwoPoint(HnUserControl.getInstance().getUserInfo().getUser_frozen_dot()));
            if (mTvDot != null)
                mTvDot.setText(String.format("可用%1$s：%2$s", HnAppConfigUtil.getDotName()
                        , HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDot())));
        }
    }

    @Override
    public void getInitData() {
        initTab();
    }


    @OnClick({R.id.mTvWithdraw, R.id.mTvExchange, R.id.mTvAllEarningName})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvAllEarningName:
                HnWebActivity.luncher(HnGiftEarningsActivity.this, "钱包说明", HnUrl.RULE_EXCHANGE, HnWebActivity.Rule);
                break;
            case R.id.mTvExchange:
                openActivity(HnExchangeSelectActivity.class);
                break;
            case R.id.mTvWithdraw:
                HnWithDrawActivity.luncher(this, HnUserControl.getInstance().getUserDot(), HnAccountBiz.ACCOUNT_DOT);
                break;
        }


    }


}
