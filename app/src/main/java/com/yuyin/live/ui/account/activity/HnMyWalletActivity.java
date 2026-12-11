package com.yuyin.live.ui.account.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.biz.HnAccountBiz;
import com.yuyin.live.ui.account.dailog.HnExchangeCoinDialog;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnMyWalletActivity extends BaseActivity {
    @BindView(R.id.mTvCoinName)
    TextView mTvCoinName;
    @BindView(R.id.mTvCoin)
    TextView mTvCoin;
    @BindView(R.id.mTvDiamondName)
    TextView mTvDiamondName;
    @BindView(R.id.mTvDiamond)
    TextView mTvDiamond;
    @BindView(R.id.mTvDotName)
    TextView mTvDotName;
    @BindView(R.id.mTvDot)
    TextView mTvDot;
    @BindView(R.id.mTvSettlement)
    TextView mTvSettlement;
    @BindView(R.id.tvCanUseDot)
    TextView tvCanUseDot;
    @BindView(R.id.tvCanGetDot)
    TextView tvCanGetDot;


    @BindView(R.id.tvCanUserDot)
    TextView tvCanUserDot;
    @BindView(R.id.tvNotCanUseDot)
    TextView tvNotCanUseDot;
    @BindView(R.id.tvCanGetDotText)
    TextView tvCanGetDotText;

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_wallet;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.my_wallet);
        setShowBack(true);

        setSubLeftDrawable(R.drawable.icon_huobi_shuoming);
        setShowSubTitle(true);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnWebActivity.luncher(HnMyWalletActivity.this, "钱包说明", HnUrl.RULE_EXCHANGE, HnWebActivity.Rule);
            }
        });

        mTvCoinName.setText(String.format(getString(R.string.mine_my_coin), HnAppConfigUtil.getCoinName()));
        mTvDiamondName.setText(String.format(getString(R.string.mine_my_coin), HnAppConfigUtil.getDiamondName()));
        mTvDotName.setText(String.format(getString(R.string.mine_my_coin), HnAppConfigUtil.getDotName()));
        tvCanUserDot.setText(String.format(getString(R.string.can_use_dot), HnAppConfigUtil.getDotName()));
        tvNotCanUseDot.setText(String.format(getString(R.string.not_can_use_dot), HnAppConfigUtil.getDotName()));
        tvCanGetDotText.setText(String.format(getString(R.string.can_change_dot), HnAppConfigUtil.getDotName()));
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mTvCoin != null){
            mTvCoin.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserCoin()));
        }
        if (mTvDot != null){
            mTvDot.setText(HnUtils.setTwoPoint(Double.parseDouble(HnUserControl.getInstance().getUserDot()) + Double.parseDouble(HnUserControl.getInstance().getUserCash()) + ""));
        }
        if (mTvDiamond != null) {
            mTvDiamond.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDiamond()));
        }
        if (tvCanUseDot != null){
            tvCanUseDot.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDot()));
        }
        if (tvCanGetDot != null){
            tvCanGetDot.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDot()));
        }
        if (HnUserControl.getInstance().getUserInfo() != null){
            if (mTvSettlement != null){
                mTvSettlement.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserInfo().getUser_frozen_dot()));
            }
        }



        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_WALLECT(),random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_WALLECT(),random);
    }

    @OnClick({R.id.mTvRechargeCoin, R.id.mTvRechargeDiamond, R.id.mRlDot, R.id.mTvChange,R.id.llDotTop,R.id.tvChange})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvRechargeCoin:
                HnRechargeCoinActivity.luncher(this);
                break;
            case R.id.mTvRechargeDiamond:
                openActivity(HnRechargeDiamondActivity.class);
                break;
            case R.id.llDotTop:
                openActivity(HnGiftEarningsActivity.class);
                break;
            case R.id.mTvChange:
                openActivity(HnExchangeSelectActivity.class);
                break;
            case R.id.tvChange:
                HnExchangeCoinDialog
                        .newInstance(HnAccountBiz.ACCOUNT_DOT)
                        .show(getSupportFragmentManager(),"");
//                HnExchangeCoinActivity.luncher(HnMyWalletActivity.this, HnAccountBiz.ACCOUNT_DOT);
                break;
        }
    }
}
