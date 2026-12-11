package com.yuyin.live.ui.home.activity;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.widget.AppCompatTextView;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.fragment.HnSkillGoldChildFragment;

public class HnSkillGoldActivity extends BaseActivity {

    private HnSkillGoldChildFragment mFragment;
    private AppCompatTextView mTvTitleName;

    public static void launch(Activity activity, int pos) {
        Intent intent = new Intent(activity, HnSkillGoldActivity.class);
        intent.putExtra("pos", pos);
        activity.startActivity(intent);
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_live_room_list;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        mTvTitleName = findViewById(R.id.mTvTitleName);
        mTvTitleName.setText("萌新");

        int pos = getIntent().getIntExtra("pos", 3);

        if (mFragment == null) {
            mFragment = HnSkillGoldChildFragment.Companion.newInstance(pos);
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.mFrameLayout, mFragment).commitAllowingStateLoss();
        // 手动触发 Fragment 的数据加载
        mFragment.setUserVisibleHint(true);
        mFragment.fetchData();

        initlistener();
    }
    public void initlistener(){
        findViewById(R.id.mIvFinish).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
    @Override
    public void getInitData() {

    }
}