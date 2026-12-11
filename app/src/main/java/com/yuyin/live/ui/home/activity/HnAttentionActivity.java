package com.yuyin.live.ui.home.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.home.fragment.HnHomeAttentionFragment;


public class HnAttentionActivity extends BaseActivity {


    private HnHomeAttentionFragment mHnHomeAttentionFragment;

    public static void lunch(Activity activity) {
        activity.startActivity(new Intent(activity, HnAttentionActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_message_attention;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle("关注");

        if (mHnHomeAttentionFragment == null) {
            mHnHomeAttentionFragment = HnHomeAttentionFragment.newInstance("isFromMessage");
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.mFrameLayout, mHnHomeAttentionFragment).commitAllowingStateLoss();

    }

    @Override
    public void getInitData() {

    }
}
