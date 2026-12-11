package com.yuyin.live.ui.skillauth.activity;

import android.os.Bundle;
import android.widget.RelativeLayout;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.manager.HnAppManager;
import com.yuyin.live.R;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import butterknife.BindView;
import butterknife.OnClick;

public class HnSkillAuthStateActivity extends BaseActivity {
    @BindView(R.id.mTvState)
    SuperTextView mTvState;
    @BindView(R.id.mRlApplySkill)
    RelativeLayout mRlApplySkill;

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_auth_state;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.skill_manage);

//        if(HnUserControl.getInstance().haveSkill()){
//            mRlApplySkill.setVisibility(View.GONE);
//        }else {
//            mRlApplySkill.setVisibility(View.VISIBLE);
//        }

        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getSKILL_APPLY_UNDER_REVIEW(),HnTracking.INSTANCE.getRandomStr());

        HnAppManager.getInstance().finishActivity(HnWebQuestionActivity.class);
//        HnAppManager.getInstance().finishActivity(HnSkillAuthSkillIntroActivity.class);
        HnAppManager.getInstance().finishActivity(HnSkillAuthInputMessageActivity.class);
    }

    @Override
    public void getInitData() {

    }



    @OnClick(R.id.mTvState)
    public void onViewClicked() {
    }
}
