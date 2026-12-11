package com.yuyin.live.ui.setting.activity;

import android.os.Bundle;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.login.activity.HnLoginActivity;

/**
 */

public class HnCancelAccountSuccessActivity extends BaseActivity {
    @Override
    public int getContentViewId() {
        return R.layout.activity_cancel_account_success;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        ((TextView) findViewById(R.id.tvCancelAccountThanks)).setText(getString(R.string.cancel_account_success_thanks, HnAppConfigUtil.getAppName()));
        setTitle(R.string.cancel_account);
        setShowBack(true);
    }

    @Override
    public void getInitData() {

    }

    @Override
    public void onBackPressed() {
        openActivity(HnLoginActivity.class);
    }
}
