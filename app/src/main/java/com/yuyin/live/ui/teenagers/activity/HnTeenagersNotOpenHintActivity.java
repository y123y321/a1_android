package com.yuyin.live.ui.teenagers.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 青少年模式未开启
 */

public class HnTeenagersNotOpenHintActivity extends BaseActivity {


    @BindView(R.id.mIv)
    ImageView mIv;
    @BindView(R.id.mTv)
    TextView mTv;
    @BindView(R.id.mTvOpen)
    SuperTextView mTvOpen;
    @BindView(R.id.ll_not_open_container)
    LinearLayout mNotOpenContainer;
    @BindView(R.id.ll_open_container)
    LinearLayout mOpenContainer;

    private boolean mOpen = true;

    public static void luncher(Activity activity, boolean open) {
        activity.startActivity(new Intent(activity, HnTeenagersNotOpenHintActivity.class).putExtra("open", open));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_teenagers_notopen_hint;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        String appName = HnAppConfigUtil.getAppName();
        ((TextView) findViewById(R.id.tvTeenagersRuleThree)).setText(getString(R.string.teenagers_rule_3, appName));
        ((TextView) findViewById(R.id.tvTeenagersRuleSix)).setText(getString(R.string.teenagers_rule_6, appName));
        ((TextView) findViewById(R.id.mTvTeenagersRule)).setText(getString(R.string.teenagers_protection_plan_link, appName));
        setTitle(R.string.teenager_model);
        setShowBack(true);
        mOpen = getIntent().getBooleanExtra("open", true);
        if (!mOpen) {
            mNotOpenContainer.setVisibility(View.GONE);
            mOpenContainer.setVisibility(View.VISIBLE);
            mTv.setText(R.string.teenagers_model_have_open);
            mTvOpen.setText(R.string.close_teenagers_model);
        } else {
            mNotOpenContainer.setVisibility(View.VISIBLE);
            mOpenContainer.setVisibility(View.GONE);
            mTv.setText(R.string.teenagers_model_not_open);
            mTvOpen.setText(R.string.open_teenagers_model);
        }

    }

    @Override
    public void getInitData() {

    }


    @OnClick({R.id.mTvTeenagersRule, R.id.mTvOpen})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvTeenagersRule:
                HnWebActivity.luncher(this, getString(R.string.teenagers_protection_plan, HnAppConfigUtil.getAppName()), HnUrl.TEENAGERS_RULE, "regist");
                break;
            case R.id.mTvOpen:
                HnTeenagersPwdActivity.luncher(this, mOpen);
                break;
        }
    }

}
