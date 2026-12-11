package com.yuyin.live.ui.login.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.manager.HnAppManager;
import com.hn.library.picker.date_picker.HnDatePickerDialog;
import com.hn.library.statusbar.HnStatusBarCompat;
import com.hn.library.utils.HnToastUtils;
import com.rance.chatui.util.ChatUiUtils;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneActivity;
import com.yuyin.live.biz.HnEditBiz;
import com.yuyin.live.utils.VivoNotifyUtils;


import butterknife.BindView;
import butterknife.OnClick;

/**
 * 首次登陆编辑信息
 */

public class HnFirstEditMessageActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mTvBirth)
    TextView mTvBirth;
    @BindView(R.id.mTvComplete)
    TextView mTvComplete;

    @BindView(R.id.boyLayout)
    LinearLayout boyLayout;

    @BindView(R.id.girlLayout)
    LinearLayout girlLayout;
    @BindView(R.id.ivBoySelected)
    ImageView ivBoySelected;
    @BindView(R.id.ivGirlSelected)
    ImageView ivGirlSelected;


    private HnEditBiz mEditBiz;
    private HnDatePickerDialog mDateDialog;

    private boolean isLogin=true;
    private int sex = 0;//0:unset   1:boy   2:girl

    public static void luncher(Activity activity, boolean isLogin) {
        activity.startActivity(new Intent(activity, HnFirstEditMessageActivity.class).putExtra("isLogin", isLogin));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_first_edit_message;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setImmersionStatue();
        isLogin=getIntent().getBooleanExtra("isLogin", true);
        HnStatusBarCompat.changeToLightStatusBar(HnFirstEditMessageActivity.this);
        mEditBiz = new HnEditBiz(this);
        mEditBiz.setListener(this);

        mTvComplete.setSelected(false);
        ivBoySelected.setVisibility(View.GONE);
        ivGirlSelected.setVisibility(View.GONE);

        ChatUiUtils.saveKeyboardHeight(this);
    }

    @Override
    public void getInitData() {

    }



    @OnClick({R.id.mTvBirth, R.id.mTvComplete,R.id.boyLayout,R.id.girlLayout,R.id.ivBackFinish})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.ivBackFinish:
                if(!isLogin){
                    openActivity(HnLoginActivity.class);
                }
                finish();
                break;
            case R.id.boyLayout:
                boyLayout.setSelected(true);
                girlLayout.setSelected(false);
                ivBoySelected.setVisibility(View.VISIBLE);
                ivGirlSelected.setVisibility(View.GONE);
                sex = 1;
                mTvComplete.setSelected(true);
                break;
            case R.id.girlLayout:
                boyLayout.setSelected(false);
                girlLayout.setSelected(true);
                ivBoySelected.setVisibility(View.GONE);
                ivGirlSelected.setVisibility(View.VISIBLE);
                sex = 2;
                mTvComplete.setSelected(true);
                break;
            case R.id.mTvBirth:
                showDateDialog();
                break;
            case R.id.mTvComplete:
                if (TextUtils.isEmpty(mTvBirth.getText().toString())){
                    HnToastUtils.showCenterToast("“填写一下生日吧”");
                    return;
                }
                if (sex == 0){
                    HnToastUtils.showCenterToast("“忘记选择你的性别了哦”");
                    return;
                }

                mEditBiz.editUserGender(sex == 1 ? HnConstants.BOY:HnConstants.GIRL);
                break;

        }
    }


    private void showDateDialog() {
        if (mDateDialog == null) {
            mDateDialog = new HnDatePickerDialog(this);
            mDateDialog.setBirthdayListener(new HnDatePickerDialog.OnDatePickListener() {
                @Override
                public void onClick(String year, String months, String day) {
                    if (TextUtils.isEmpty(year) || TextUtils.isEmpty(months) || TextUtils.isEmpty(day))
                        return;

                    int month = Integer.parseInt(months);
                    String mMonth = "01";
                    if (month < 10) mMonth = "0" + month;
                    else mMonth = month + "";
                    String birth = year + "-" + mMonth + "-" + day;
                    if (birth != null) mTvBirth.setText(birth);
                    if (mEditBiz != null)
                        mEditBiz.editUserBirth(birth);
                }
            });
        }
        mDateDialog.show();

    }




    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (mEditBiz.EditBirth.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_birth(response);
        } else if (HnEditBiz.EditName.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_nickname(response);
            VivoNotifyUtils.reportClick(this, VivoNotifyUtils.EVENT_REGISTER);

            if (HnUserControl.getInstance().isHavePhone()) {
                startMainActivity();
            } else {
                HnBindPhoneActivity.luncher(this, true, null, true);
            }


        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (HnEditBiz.EditName.equals(type)) {
            HnToastUtils.showCenterToast( msg);
        } else {
            HnToastUtils.showCenterToast( msg);
        }


    }

    private void startMainActivity() {
        HnAppManager.getInstance().finishActivity(HnLoginTouristActivity.class);
        HnAppManager.getInstance().finishActivity(HnLoginActivity.class);
        openActivity(HnMainActivity.class);
        finish();
    }
}
