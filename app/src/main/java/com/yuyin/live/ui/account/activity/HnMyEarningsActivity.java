package com.yuyin.live.ui.account.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnMyEarningsActivity extends BaseActivity {
    @BindView(R.id.mTvAllEarning)
    TextView mTvAllEarning;
    @BindView(R.id.mTvGiftEarning)
    TextView mTvGiftEarning;
    @BindView(R.id.mTvSeoEarning)
    TextView mTvSeoEarning;

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_earnings;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(String.format(HnUiUtils.getString(R.string.mine_my_money), HnAppConfigUtil.getDotName()));
        setShowBack(true);


    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mTvAllEarning != null)
            mTvAllEarning.setText("¥ " + ((Double.parseDouble(HnUserControl.getInstance().getUserDot()) + Double.parseDouble(HnUserControl.getInstance().getUserCash()))));
        if (mTvGiftEarning != null)
            mTvGiftEarning.setText(HnUserControl.getInstance().getUserDot() + HnAppConfigUtil.getDotName());
        if (mTvSeoEarning != null)
            mTvSeoEarning.setText(HnUserControl.getInstance().getUserCash() + HnAppConfigUtil.getDotName());
    }

    @Override
    public void getInitData() {

    }

    @OnClick({R.id.mLlGiftEarning, R.id.mLlSeoEarning, R.id.mLlWithdrawLog})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mLlGiftEarning:
                openActivity(HnGiftEarningsActivity.class);
                break;
            case R.id.mLlSeoEarning:
                openActivity(HnInviteEarningsActivity.class);
                break;
            case R.id.mLlWithdrawLog:
                openActivity(HnWithdrawLogActivity.class);
                break;
        }
    }
}
