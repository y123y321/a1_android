package com.yuyin.live.ui.chat.activity;

import android.app.Activity;
import android.os.Bundle;

import com.hn.library.manager.HnAppManager;

public class HnCallTranslateFinishActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HnAppManager.getInstance().finishActivity(HnCallVoiceActivity.class);
        finish();
    }
}
