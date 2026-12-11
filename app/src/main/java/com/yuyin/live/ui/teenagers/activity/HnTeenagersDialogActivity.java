package com.yuyin.live.ui.teenagers.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.yuyin.live.R;


/**
 * 项目名称：青少年模式禁止使用弹窗
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public class HnTeenagersDialogActivity extends AppCompatActivity implements View.OnClickListener {
    private TextView mTvContent;
    private TextView mTvDes;
    private RelativeLayout mRlNeedRelieve;
    private RelativeLayout mRlNeedClose;

    private boolean mNeedClose = false;

    public static void luncher(Activity activity, boolean needClose, String msg, boolean isTimeLimit) {
        activity.startActivity(new Intent(activity, HnTeenagersDialogActivity.class)
                .putExtra("needClose", needClose)
                .putExtra("msg", msg)
                .putExtra("isTimeLimit", isTimeLimit)
        );
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teennagers_dialog);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        mTvContent = findViewById(R.id.mTvContent);
        mRlNeedRelieve = findViewById(R.id.mRlNeedRelieve);
        mRlNeedClose = findViewById(R.id.mRlNeedClose);
        mTvDes = findViewById(R.id.tv_des);
        findViewById(R.id.mTvLeft).setOnClickListener(this);
        findViewById(R.id.mTvRight).setOnClickListener(this);
        findViewById(R.id.mTvPwd).setOnClickListener(this);
        findViewById(R.id.mQuitApp).setOnClickListener(this);

        mNeedClose = getIntent().getBooleanExtra("needClose", false);
        if (!TextUtils.isEmpty(getIntent().getStringExtra("msg"))) {
            mTvContent.setText(getIntent().getStringExtra("msg"));
        }
        if (mNeedClose) {
            boolean isTimeLimit = getIntent().getBooleanExtra("isTimeLimit", false);
            mTvDes.setText(getString(isTimeLimit ? R.string.teenagers_minute_limit_tips : R.string.teenagers_time_limit_tips, HnAppConfigUtil.getAppName()));
            mRlNeedClose.setVisibility(View.VISIBLE);
            mRlNeedRelieve.setVisibility(View.GONE);
        } else {
            mRlNeedRelieve.setVisibility(View.VISIBLE);
            mRlNeedClose.setVisibility(View.GONE);
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnAppManager.getInstance().finishActivity(this);
    }

    @Override
    public void onBackPressed() {
        if (mNeedClose) {

        } else {
            super.onBackPressed();
        }

    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            //我知道了
            case R.id.mTvRight:
                finish();
                break;
            //解除青少年模式按钮
            case R.id.mTvLeft:
                HnTeenagersNotOpenHintActivity.luncher(this, false);
                break;
            //输入监护密码
            case R.id.mTvPwd:
                HnTeenagersPwdActivity.luncher(this, false);
                break;
            //退出App
            case R.id.mQuitApp:
                HnAppManager.getInstance().exit();
                break;
        }
    }
}