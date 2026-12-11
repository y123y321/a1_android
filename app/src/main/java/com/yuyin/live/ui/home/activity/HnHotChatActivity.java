package com.yuyin.live.ui.home.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.fragment.HnHotChatFragment;


public class HnHotChatActivity extends BaseActivity {


    private HnHotChatFragment hnHotChatFragment;

    public static void lunch(Activity activity) {
        activity.startActivity(new Intent(activity, HnHotChatActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_hot_chat_zy;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle("热聊大厅");

        if (hnHotChatFragment == null) {
            hnHotChatFragment = HnHotChatFragment.newInstance("home", "isFromMessage");
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.mFrameLayout, hnHotChatFragment).commitAllowingStateLoss();

    }

    @Override
    public void getInitData() {

    }
}
