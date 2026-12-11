package com.yuyin.live.ui.bindphone.activity;

import android.os.Bundle;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.control.HnUserControl;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 已绑定的手机号
 */

public class HnHavePhoneActivity extends BaseActivity {
    @BindView(R.id.mTvPhone)
    TextView mTvPhone;

    @Override
    public int getContentViewId() {
        return R.layout.activity_have_phone;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setTitle("已绑定手机号");
        setShowBack(true);

    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (HnUserControl.getInstance().isHavePhone() && HnUserControl.getInstance().getPhone().length() > 7) {
            StringBuilder sb = new StringBuilder(HnUserControl.getInstance().getPhone());
            sb.replace(3, 7, "****");
            mTvPhone.setText(sb.toString());
        }
    }

    @OnClick(R.id.mTvChange)
    public void onViewClicked() {
        openActivity(HnVerifyBindPhoneActivity.class);
    }
}
