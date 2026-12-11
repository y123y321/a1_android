package com.yuyin.live.ui.skill.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderEditTimeDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderEditWeekDialog;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnSkillOrderSettingActivity extends BaseActivity {
    @BindView(R.id.mTvTime)
    TextView mTvTime;
    @BindView(R.id.mTvWeek)
    TextView mTvWeek;

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_order_setting;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.order_receiving_set);
        setShowBack(true);
    }

    @Override
    public void getInitData() {

    }


    @OnClick({R.id.mTvTime, R.id.mTvWeek})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvTime:
                HnSkillOrderEditTimeDialog.newInstance().setOnEditTimeItemClickListener(new HnSkillOrderEditTimeDialog.OnEditTimeItemClickListener() {
                    @Override
                    public void sureClick(String time) {
                        HnToastUtils.showToastShort(time);

                    }
                }).show(getSupportFragmentManager(),"orderTime");
                break;
            case R.id.mTvWeek:
                HnSkillOrderEditWeekDialog.newInstance().setOnEditWeekItemClickListener(new HnSkillOrderEditWeekDialog.OnEditWeekItemClickListener() {
                    @Override
                    public void sureClick(String week) {

                    }
                }).show(getSupportFragmentManager(),"orderWeek");
                break;
        }
    }
}
