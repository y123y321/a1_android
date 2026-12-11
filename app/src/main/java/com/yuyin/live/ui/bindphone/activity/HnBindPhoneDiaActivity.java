package com.yuyin.live.ui.bindphone.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.alibaba.android.arouter.facade.annotation.Route;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseLoadingDialog;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnRegexUtils;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.ui.login.activity.HnVerifyCodeDiaActivity;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 */
@Route(path = "/main/HnBindPhoneActivity", group = "app")
public class HnBindPhoneDiaActivity extends AppCompatActivity {
    @BindView(R.id.mEtPhone)
    HnEditText mEtPhone;
    @BindView(R.id.mBtnSendCode)
    TextView mBtnSendCode;
    @BindView(R.id.mTvSkip)
    TextView mTvSkip;

    @BindView(R.id.mRlClick)
    RelativeLayout mRlClick;


    private boolean mIsFirst = true, isLogin = false, isFromMainAct = false;
    private String mChangeFlg;

    public static void luncher(Activity activity, boolean isFirst, String changeFlg) {
        luncher(activity, isFirst, changeFlg, false, false);
    }

    public static void luncher(Activity activity, boolean isFirst, String changeFlg, boolean isLogin, boolean isFromMainAct) {
        activity.startActivity(new Intent(activity, HnBindPhoneDiaActivity.class).putExtra("isFirst", isFirst)
                .putExtra("changeFlg", changeFlg).putExtra("isLogin", isLogin)
                .putExtra("isFromMainAct", isFromMainAct));
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dia_bind_phone);
        ButterKnife.bind(this);

        mIsFirst = getIntent().getBooleanExtra("isFirst", true);
        isLogin = getIntent().getBooleanExtra("isLogin", false);
        isFromMainAct = getIntent().getBooleanExtra("isFromMainAct", false);
        mChangeFlg = getIntent().getStringExtra("changeFlg");
        //mTvSkip.setVisibility(isLogin ? View.VISIBLE : View.GONE);

        ChatUiUtils.saveKeyboardHeight(this);

        mRlClick.setOnTouchListener((view, motionEvent) -> {
            HnSystemUtils.hideSoftInput(mEtPhone);
            return false;
        });
    }

    @OnClick({R.id.mBtnSendCode, R.id.mTvSkip, R.id.mBtnOtherLogin, R.id.mIvBack})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvBack:
                finish();
                break;
            case R.id.mBtnOtherLogin:
                CommDialog.newInstance(this).setClickTwoListener(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        HnAppManager.getInstance().finishActivity(HnMainActivity.class);
                        openActivity(HnLoginActivity.class);
                        finish();
                    }
                }).setContent("是否返回登录页，切换其他登录方式").showDialog();
                break;
            case R.id.mTvSkip:
                startMainActivity();
                break;
            case R.id.mBtnSendCode:
                if (TextUtils.isEmpty(mEtPhone.getText().toString().trim())) {
                    HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.log_input_phone));
                    return;
                }
                if (!HnRegexUtils.isMobileExact(mEtPhone.getText().toString().trim())) {
                    HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.log_input_okphone));
                    return;
                }
                if (!HnUiUtils.isSurePhoneLogin(mEtPhone.getText().toString().trim())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true));
                    return;
                }
/*                Intent intent = new Intent(this, HsVerifyCodeDiaActivity.class);
                intent.putExtra("param_phone_num", mEtPhone.getText().toString());
                intent.putExtra("isFirst", mIsFirst);
                intent.putExtra("changeFlg", mChangeFlg);
                intent.putExtra("isLogin", isLogin);
                intent.putExtra("isFromMainAct", isFromMainAct);
                startActivityForResult(intent, 1);*/
                sendSMS(mEtPhone.getText().toString().trim());
                break;

        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            finish();
        }
    }

    /**
     * @param phone 手机号
     */
    private void sendSMS(String phone) {
        BaseLoadingDialog.getInstance().showDoing(this, "", null);
        HnHashMap mParam = new HnHashMap();
        mParam.put("phone", phone);//用户名
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_VERIFYCODE_BINDPHONE))
                .params(mParam)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        BaseLoadingDialog.getInstance().done();
                        Intent intent = new Intent(HnBindPhoneDiaActivity.this, HnVerifyCodeDiaActivity.class);
                        intent.putExtra("param_phone_num", mEtPhone.getText().toString());
                        intent.putExtra("isFirst", mIsFirst);
                        intent.putExtra("changeFlg", mChangeFlg);
                        intent.putExtra("isLogin", isLogin);
                        intent.putExtra("isFromMainAct", isFromMainAct);
                        startActivityForResult(intent, 1);
                        HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.send_sms_success_notice_receive));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        BaseLoadingDialog.getInstance().done();
                        HnToastUtils.showCenterToast( msg);
                    }
                });
    }

    /**
     * 更换手机号
     */
    private void changePhone(String phone, String code) {

        HnHashMap mParam = new HnHashMap();
        mParam.put("phone", phone);//用户名
        mParam.put("code", code);//用户名
        mParam.put("check_flg", mChangeFlg);//用户名
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_BIND_CHANGEPHONE))
                .params(mParam)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        HnUserControl.getInstance().setTouristUser(false);
                        HnUserControl.getInstance().getUserInfo().setUser_phone(response);
                        HnTipDialog mTipDialog = new HnTipDialog.Builder(HnBindPhoneDiaActivity.this)
                                .setIconType(HnTipDialog.Builder.ICON_TYPE_SUCCESS)
                                .setTipWord(HnUiUtils.getString(R.string.bind_phone_success))
                                .create();
                        showAndDismissTipDialog(mTipDialog, new BaseActivity.OnTipDismissListener() {
                            @Override
                            public void onTipDisMiss() {
                                if (isFinishing()) return;
                                HnAppManager.getInstance().finishActivity(HnVerifyBindPhoneActivity.class);
                                openActivity(HnHavePhoneActivity.class);
                                HnAppManager.getInstance().finishActivity();
                            }
                        });
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnTipDialog mTipDialog = new HnTipDialog.Builder(HnBindPhoneDiaActivity.this)
                                .setIconType(HnTipDialog.Builder.ICON_TYPE_FAIL)
                                .setTipWord(msg)
                                .create();
                        showAndDismissTipDialog(mTipDialog, null);
                    }
                });

    }

    /**
     * 绑定手机号
     */
    private void bindPhone(String phone, String code) {

        HnHashMap mParam = new HnHashMap();
        mParam.put("phone", phone);//用户名
        mParam.put("code", code);//用户名
        mParam.put("businessid", NetConstant.BUSINESS_ID);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_BIND_PHONE))
                .params(mParam)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        HnUserControl.getInstance().setTouristUser(false);
                        HnUserControl.getInstance().getUserInfo().setUser_phone(phone);

                        HnTipDialog mTipDialog = new HnTipDialog.Builder(HnBindPhoneDiaActivity.this)
                                .setIconType(HnTipDialog.Builder.ICON_TYPE_SUCCESS)
                                .setTipWord(HnUiUtils.getString(R.string.bind_phone_success))
                                .create();
                        showAndDismissTipDialog(mTipDialog, () -> {
                            if (isFinishing()) return;
                            if (isLogin) {
                                startMainActivity();
                            } else {
                                openActivity(HnHavePhoneActivity.class);
                                HnAppManager.getInstance().finishActivity();
                            }
                        });
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        if (isLogin) {
                            HnToastUtils.showToastShort(msg);
                            startMainActivity();
                        } else {
                            HnTipDialog mTipDialog = new HnTipDialog.Builder(HnBindPhoneDiaActivity.this)
                                    .setIconType(HnTipDialog.Builder.ICON_TYPE_FAIL)
                                    .setTipWord(msg)
                                    .create();
                            showAndDismissTipDialog(mTipDialog, null);
                        }

                    }
                });

    }


    protected synchronized void showAndDismissTipDialog(final HnTipDialog mTipDialog, final BaseActivity.OnTipDismissListener tipDismissListener) {
        if (mTipDialog != null) mTipDialog.show();
        if (mTvSkip != null) mTvSkip.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!isFinishing() && mTipDialog != null && mTvSkip != null) {
                    mTipDialog.dismiss();
                    if (tipDismissListener != null) tipDismissListener.onTipDisMiss();
                }
            }
        }, 1500);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) return true;
        return super.onKeyDown(keyCode, event);
    }

    /*    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (isLogin) {
            HnAppManager.getInstance().finishActivity(HsLoginActivity.class);
            openActivity(HsMainActivity.class);
//            HnAppManager.getInstance().finishAllActivity();
        }
    }*/

    private void startMainActivity() {
        HnAppManager.getInstance().finishActivity(HnLoginActivity.class);
        openActivity(HnMainActivity.class);
        finish();
    }

    public void openActivity(Class<?> pClass) {
        Intent itent = new Intent();
        itent.setClass(this, pClass);
        startActivity(itent);
    }
}
