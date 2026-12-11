package com.yuyin.live.ui.user.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.activity.HnEditHeadTitleActivity;

@Route(path = "/main/HnGetUserHeadActivity", group = "app")
public class HnGetUserHeadActivity extends AppCompatActivity implements View.OnClickListener {
    private ImageView mIvAnim;
    private FrescoImageView mIvHeadTitle;

    public static void luncher(Activity activity,String headTitle){
        activity.startActivity(new Intent(activity,HnGetUserHeadActivity.class).putExtra("headTitle",headTitle));
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_get_head_title);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);

        mIvAnim=findViewById(R.id.mIvAnim);
        mIvHeadTitle=findViewById(R.id.mIvHeadTitle);
        findViewById(R.id.mTvToSetting).setOnClickListener(this);
        findViewById(R.id.mTvClose).setOnClickListener(this);
        findViewById(R.id.mRlClick).setOnClickListener(this);

       FrescoExtKt.setControllerHeadWear(mIvHeadTitle,getIntent().getStringExtra("headTitle"));

        RotateAnimation anim = new RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setFillAfter(true); // 设置保持动画最后的状态
        anim.setDuration(2500); // 设置动画时间
        anim.setRepeatCount(-1);
        anim.setInterpolator(new LinearInterpolator()); // 设置插入器
        mIvAnim.startAnimation(anim);
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mIvAnim != null) mIvAnim.clearAnimation();
        HnAppManager.getInstance().finishActivity(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mRlClick:
            case R.id.mTvClose:
                finish();
                break;
            case R.id.mTvToSetting:
                startActivity(new Intent(this, HnEditHeadTitleActivity.class));
                finish();
                break;


        }
    }
}
