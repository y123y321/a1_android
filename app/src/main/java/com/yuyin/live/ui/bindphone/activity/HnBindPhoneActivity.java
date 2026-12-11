package com.yuyin.live.ui.bindphone.activity;

import static com.yuyin.live.ui.login.activity.HnLoginSuccessEventKt.finishLoginActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnPrefUtils;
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
import com.yuyin.live.ui.login.activity.HnFirstEditMessageActivity;
import com.yuyin.live.ui.login.activity.HnLocalPhoneUtil;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.ui.login.activity.HnVerifyCodeActivity;
import com.yuyin.live.biz.HnLoginBiz;
import com.yuyin.live.widget.HnButtonTextWatcher;

import butterknife.BindView;
import butterknife.OnClick;


/**
 */
@Route(path = "/main/HnBindPhoneActivity", group = "app")
public class HnBindPhoneActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mEtPhone)
    HnEditText mEtPhone;
    @BindView(R.id.mBtnSendCode)
    TextView mBtnSendCode;
    @BindView(R.id.mTvSkip)
    TextView mTvSkip;
    @BindView(R.id.mLlClick)
    RelativeLayout mLlClick;


    private EditText[] mEts;
    private HnButtonTextWatcher mWatcher;

    private boolean mIsFirst = true, isLogin = false;
    private String mChangeFlg="";
    private String registerFlg;


    private boolean isThirdPartyRegi;
    private String open_id;
    private String auth_access_token;
    private String category;
    private HnLoginBiz mHnLoginBiz;

    public static void luncher(Activity activity, boolean isFirst, String changeFlg, String registerFlg) {
        activity.startActivity(new Intent(activity, HnBindPhoneActivity.class)
                .putExtra("isFirst", isFirst)
                .putExtra("changeFlg", changeFlg)
                .putExtra("registerFlg", registerFlg)
                .putExtra("isLogin", false));
    }

    public static void luncher(Activity activity, boolean isFirst, String changeFlg) {
        luncher(activity, isFirst, changeFlg, false);
    }

    public static void luncher(Activity activity, boolean isFirst, String changeFlg, boolean isLogin) {
        activity.startActivity(new Intent(activity, HnBindPhoneActivity.class).putExtra("isFirst", isFirst)
                .putExtra("changeFlg", changeFlg).putExtra("isLogin", isLogin));
    }

    /**
     * 第三方注册
     *
     * @param activity
     * @param isThirdPartyRegi
     * @param open_id
     * @param auth_access_token
     * @param category
     */
    public static void luncher(Activity activity, boolean isThirdPartyRegi, String open_id, String auth_access_token, String category) {
        activity.startActivity(new Intent(activity, HnBindPhoneActivity.class)
                .putExtra("isThirdPartyRegi", isThirdPartyRegi)
                .putExtra("open_id", open_id)
                .putExtra("auth_access_token", auth_access_token)
                .putExtra("category", category)
        );
    }


    @Override
    public int getContentViewId() {
        return R.layout.activity_bind_phone;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setShowTitleBar(true);
        setTitle(R.string.bind_phone);
        mIsFirst = getIntent().getBooleanExtra("isFirst", true);
        isLogin = getIntent().getBooleanExtra("isLogin", false);
        mChangeFlg = getIntent().getStringExtra("changeFlg");
        registerFlg = getIntent().getStringExtra("registerFlg");

        isThirdPartyRegi = getIntent().getBooleanExtra("isThirdPartyRegi", false);
        open_id = getIntent().getStringExtra("open_id");
        auth_access_token = getIntent().getStringExtra("auth_access_token");
        category = getIntent().getStringExtra("category");


        mTvSkip.setVisibility(isLogin ? View.VISIBLE : View.GONE);
        mHnLoginBiz = new HnLoginBiz(this);
        mHnLoginBiz.setLoginListener(this);
        setListener();
        ChatUiUtils.saveKeyboardHeight(this);
        mLlClick.setOnTouchListener((view, motionEvent) -> {
            HnSystemUtils.hideSoftInput(mEtPhone);
            return false;
        });


    }

    @Override
    public void getInitData() {

    }

    /**
     * 对控件设置监听  当用户输入数据时，才可提交
     */
    private void setListener() {
        mEts = new EditText[]{mEtPhone};
        mWatcher = new HnButtonTextWatcher(mBtnSendCode, mEts);
        mEtPhone.addTextChangedListener(mWatcher);
    }

    @OnClick({R.id.mBtnSendCode, R.id.mTvSkip})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSkip:
                startMainActivity();
                break;
            case R.id.mBtnSendCode:
                if (TextUtils.isEmpty(mEtPhone.getText().toString().trim())) {
                   HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.log_input_phone));
                    return;
                }
                if (!HnRegexUtils.isMobileExact(mEtPhone.getText().toString().trim()) || !mEtPhone.getText().toString().trim().startsWith("1")) {
                   HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.log_input_okphone));
                    return;
                }
                if (!HnUiUtils.isSurePhoneLogin(mEtPhone.getText().toString().trim())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true));
                    return;
                }
                showDoing("", null);
                if (isThirdPartyRegi) {
                    thirdPartyRegisterSendSMS(mEtPhone.getText().toString().trim());
                } else {
                    sendSMS(mEtPhone.getText().toString().trim());
                }
                break;
        }
    }

    private void thirdPartyRegisterSendSMS(String phone) {
        HnHashMap param = new HnHashMap();
        param.put("phone", phone);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.THIRD_PARTY_VERIFY_CODE_REGISTER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        HnVerifyCodeActivity.Companion.actionStart(HnBindPhoneActivity.this, mEtPhone.getText().toString(),
                                true, open_id, auth_access_token, category);
                       HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.send_sms_success_notice_receive));
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (isFinishing()) return;
                        done();
                       HnToastUtils.showCenterToast(  msg);
                    }
                });
    }

    /**
     * @param phone//手机号
     */
    private void sendSMS(String phone) {

        HnHashMap mParam = new HnHashMap();
        mParam.put("phone", phone);//用户名

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_VERIFYCODE_BINDPHONE))
                .params(mParam)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if(TextUtils.isEmpty(mChangeFlg))mChangeFlg="";
                        HnVerifyCodeActivity.Companion.actionStart(HnBindPhoneActivity.this, mEtPhone.getText().toString(),mChangeFlg);
                       HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.send_sms_success_notice_receive));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                       HnToastUtils.showCenterToast(  msg);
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
                        setTipDialog(HnUiUtils.getString(R.string.bind_phone_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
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
                        setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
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
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_BIND_PHONE))
                .params(mParam)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        HnUserControl.getInstance().setTouristUser(false);
                        HnUserControl.getInstance().getUserInfo().setUser_phone(phone);
                        if ("Y".equals(registerFlg)) {
                            if (0 == HnUserControl.getInstance().getUserSex()) {
                                HnFirstEditMessageActivity.luncher(HnBindPhoneActivity.this, true);
                            } else {
                                openActivity(HnMainActivity.class);
                                finishLoginActivity();
                            }
                        } else {
                            setTipDialog(HnUiUtils.getString(R.string.bind_phone_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                                @Override
                                public void onTipDisMiss() {
                                    if (isFinishing()) return;
                                    if (isLogin) {
                                        startMainActivity();
                                    } else {
                                        openActivity(HnHavePhoneActivity.class);
                                        HnAppManager.getInstance().finishActivity();
                                    }

                                }
                            });
                        }


                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        if (isLogin) {
                            HnToastUtils.showToastShort(msg);
                            startMainActivity();
                        } else {
                            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
                        }

                    }
                });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (isLogin) {
            HnAppManager.getInstance().finishActivity(HnLoginActivity.class);
            openActivity(HnMainActivity.class);
        } else {
            HnSystemUtils.hideInput(this);
        }
    }

    private void startMainActivity() {
        HnAppManager.getInstance().finishActivity(HnLoginActivity.class);
        openActivity(HnMainActivity.class);
        HnSystemUtils.hideInput(this);
        finish();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing()) return;
        done();
        if (mHnLoginBiz.ThirdPartyRegister.equals(type)) {
           HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.send_sms_success_notice_receive));
        } else if (mHnLoginBiz.LoginThirdParty.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null
                    && HnUserControl.getInstance().getUserInfo().getTim() != null
                    && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTim().getSign())) {
                loginTcIm();
            } else {
                CommDialog.newInstance(this).setClickListen(new CommDialog.OneSelDialog() {
                    @Override
                    public void sureClick() {
                    }
                }).setContent(HnUiUtils.getString(R.string.im_login_error_again)).show();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing()) return;
        done();
        if (mHnLoginBiz.ThirdPartyRegister.equals(type)) {
           HnToastUtils.showCenterToast(  msg);
        } else if (mHnLoginBiz.LoginThirdParty.equals(type)) {
            if (450 == code) {
                HnToastUtils.showCenterToast("请求超时，请重新登录");
                //HnLocalPhoneUtil.getInstance().prefetchNumber(this, false);
            } else {
                CommDialog.newInstance(this).setClickListen(new CommDialog.OneSelDialog() {
                    @Override
                    public void sureClick() {
                    }
                }).setContent(msg).show();
            }
        }
    }

    /**
     * 登录腾讯云通信
     */
    private void loginTcIm() {
        if (isFinishing()) return;
        HnPrefUtils.setString(NetConstant.User.USER_IMSIG, HnUserControl.getInstance().getUserInfo().getTim().getSign());
        mEtPhone.setText("");
        if (0 == HnUserControl.getInstance().getUserSex()) {
            HnFirstEditMessageActivity.luncher(this, true);
        } else {
            HnLocalPhoneUtil.getInstance().removeLocalPhoneListener();
            openActivity(HnMainActivity.class);
            finish();
            finishLoginActivity();
        }
    }
}
