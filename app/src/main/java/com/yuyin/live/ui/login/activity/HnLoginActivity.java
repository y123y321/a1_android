package com.yuyin.live.ui.login.activity;


import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;


import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.fm.openinstall.OpenInstall;
import com.fm.openinstall.listener.AppInstallAdapter;
import com.fm.openinstall.model.AppData;
import com.hn.library.HnBaseApplication;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.HnStatusBarCompat;
import com.hn.library.utils.HnKeyboardUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnRegexUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.HnSendVerifyCodeButton;
import com.hn.library.view.edit.HnEditText;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.widget.EmotionInputDetector;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnOpenInstallModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebFirstActivity;
import com.yuyin.live.ui.web.HnWebServiceActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneActivity;
import com.yuyin.live.biz.HnLoginBiz;
import com.hn.library.config.HnUrl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.control.HnUserControl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.im.TCLoginMgr;
import com.umeng.analytics.MobclickAgent;
import com.yuyin.live.room.TtZegoInit;


import org.json.JSONArray;
import org.json.JSONObject;


import butterknife.BindView;
import butterknife.OnClick;

import static com.yuyin.live.ui.login.activity.HnLoginSuccessEventKt.finishLoginActivity;


/**
 * 类描述：登录
 * 修改备注：
 * Version:  1.0.0
 * ：在登录页面断网，按钮不能点击
 */
@Route(path = "/main/HnLoginActivity", group = "app")
public class HnLoginActivity extends BaseActivity implements BaseRequestStateListener {

    /**
     * 接口返回登录状态失效
     */
    public static final String LOGIN_FAILURE = "isMulLogin";

    @BindView(R.id.et_phone)
    HnEditText mEtPhone;
    @BindView(R.id.tv_login)
    TextView mTvLogin;

    @BindView(R.id.mRlRoot)
    RelativeLayout mRlRoot;

    @BindView(R.id.mTvHint)
    TextView mTvHint;

    @BindView(R.id.mBtnSendCode)
    HnSendVerifyCodeButton mBtnSendCode;
  /*  @BindView(R.id.tvAccountLogin)
    TextView tvAccountLogin;*/

    @BindView(R.id.et_pwd)
    HnEditText mEtPwd;

    @BindView(R.id.cbLoginAgree)
    CheckBox cbLoginAgree;

    private HnLoginBiz mHnLoginBiz;
    private boolean isAddAccount;

    /**
     * 登录失效
     *
     * @param activity
     * @param isLoginFailure
     */
    public static void luncher(Activity activity, boolean isLoginFailure, String msg) {
        activity.startActivity(new Intent(activity, HnLoginActivity.class).putExtra(LOGIN_FAILURE, isLoginFailure).putExtra("msg", msg));
    }


    @Override
    public int getContentViewId() {
        return R.layout.activity_login;
    }


    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        TtZegoInit.getInstance().destroyZGEngine();
        aaa();
//        cbLoginAgree.setButtonDrawable(R.drawable.selector_checkbox_login_zy);
        cbLoginAgree.setChecked(false);
    }

    private void aaa() {
//        HnLogUtils.e("消息分配", "aaa");

        isAddAccount = getIntent().getBooleanExtra("addAccount", false);
//        HnAppManager.getInstance().finishActivity(HnMainActivity.class);
        if (!isAddAccount) {
            HnAppManager.getInstance().finishOthersActivity(HnLoginActivity.class);
        }
        setImmersionStatue();
//        HnStatusBarCompat.changeToLightStatusBar(this);
        setShowTitleBar(false);
        setSwipeBackEnable(false);
        setShowBack(false);
        if (!isAddAccount){
            HnConstants.clearCacheData();
        } else {
            View backIv = findViewById(R.id.backIv);
            backIv.setVisibility(View.VISIBLE);
            backIv.setOnClickListener(v -> onBackPressed());
            String phone = getIntent().getStringExtra("phone");
            if (phone != null) {
                mEtPhone.setText(phone);
            }
        }
        initData();
        mRlRoot.setOnTouchListener((v, event) -> {
            mTvHint.clearAnimation();
            mTvHint.setVisibility(View.GONE);
            HnUtils.hideSoftInputFrom(mEtPhone, HnLoginActivity.this);
            HnUtils.hideSoftInputFrom(mEtPwd, HnLoginActivity.this);
            return false;
        });

        if (getIntent().getBooleanExtra(LOGIN_FAILURE, false)) {
            mHnLoginBiz.executeExit(getIntent().getStringExtra("msg"));
        }

/*        if (tvAccountLogin != null) {
            ExtKt.onClick(tvAccountLogin, 1000, textView -> {
                doAccountClick();
                return null;
            });
        }*/

        mEtPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
//                if (mBtnSendCode != null)
//                    mBtnSendCode.setEnble(!TextUtils.isEmpty(editable.toString().trim()));
                if (TextUtils.isEmpty(editable.toString().trim()) || editable.length() < 1) {
                    if (mEtPwd != null) mEtPwd.setText("");
                }
            }
        });
    }

    private void doAccountClick() {
//        if (!cbLoginAgree.isChecked()) {
//            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.log_input_cb));
//        } else {
            HnLoginByPwdActivity.Companion.actionStart(this);
//        }
    }

    @Override
    public void getInitData() {
        getOpenInstall();
        HnAppConfigUtil.getConfig();
    }

    private void getOpenInstall() {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.ACTIVITY_DEVICE, false))
            return;
        mTvLogin.postDelayed(new Runnable() {
            @Override
            public void run() {
                HnAppConfigUtil.activeDevice(HnUiUtils.getAppMetaData());
            }
        },2000);

        //每次都获取
//        OpenInstall.getInstall(new AppInstallAdapter() {
//            @Override
//            public void onInstall(AppData appData) {
//                try {
//                    //获取渠道数据
//                    String channelCode = appData.getChannel();
//                    //获取个性化安装数据
//                    String bindData = appData.getData();
//                    if (!TextUtils.isEmpty(bindData)) {
//                        HnOpenInstallModel model = new HnOpenInstallModel();
//
//                        if (!TextUtils.isEmpty(channelCode)) {
//                            model.setChannelCode(channelCode);
//                        }
//
//                        JSONObject jsonObject = new JSONObject(bindData);
//                        String type = jsonObject.optString("type");
//                        String extra = jsonObject.optString("extra");
//                        model.setType(type);
//                        model.setExtra(extra);
//
//                        String invite_code;
//                        try {
//                            JSONArray array = jsonObject.getJSONArray("invite_code");
//                            invite_code = (String) array.get(0);
//                        } catch (Exception e) {
//                            invite_code = jsonObject.optString("invite_code");
//                        }
//                        model.setInvite_code(invite_code);
//
//                        HnAppConfigUtil.setmOpenInstallBean(model);
//                    } else if (!TextUtils.isEmpty(channelCode)) {
//                        HnOpenInstallModel model = new HnOpenInstallModel();
//                        model.setChannelCode(channelCode);
//                        HnAppConfigUtil.setmOpenInstallBean(model);
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//
//                if (HnPrefUtils.getBoolean(HnConstants.Setting.ACTIVITY_DEVICE, false))
//                    return;
//                String code = null;
//                if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
//                    code = HnAppConfigUtil.getmOpenInstallBean().getInvite_code();
//                } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
//                    code = HnAppConfigUtil.getmOpenInstallBean().getChannelCode();
//                } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
//                    code = HnUiUtils.getAppMetaData();
//                }
//                HnAppConfigUtil.activeDevice(code);
//
//            }
//        });
    }


    private void showHintAnim() {
        if (!Hawk.contains("loginTouristHint")) {
            Hawk.put("loginTouristHint", true);
            mTvHint.setVisibility(View.VISIBLE);
            Animation mAnimation = AnimationUtils.loadAnimation(HnLoginActivity.this, R.anim.shark_y3);
            mAnimation.setRepeatCount(Animation.INFINITE);
            mTvHint.setAnimation(mAnimation);
        }
    }

    /**
     * 初始化数据
     */
    private void initData() {

        //初始化登录业务逻辑类
        mHnLoginBiz = new HnLoginBiz(this);
        mHnLoginBiz.setLoginListener(this);

        /**
         * 退出IM
         */
        try {
            TCLoginMgr.getInstance().imLogout();
        } catch (Exception ignored) {
        }
        MobclickAgent.onProfileSignOff();
        /**
         * 退出极光
         */
        //push_close
//        PushRegisterSet.deleteAlias(this, HnPrefUtils.getString(PushConstants.PUSH_ALIAS, ""));
//        PushRegisterSet.deleteTopic(this);


        new HnKeyboardUtil(this).setOnKeyboardChangeListener(new HnKeyboardUtil.KeyboardChangeListener() {
            @Override
            public void onKeyboardShow(int keyboardHight) {
                if (mTvHint != null && mTvHint.getVisibility() == View.VISIBLE) {
                    mTvHint.clearAnimation();
                    mTvHint.setVisibility(View.GONE);
                }
                if (keyboardHight > 550) {
                    EmotionInputDetector.setSoftInputHeight(keyboardHight);
                }
            }

            @Override
            public void onKeyboardHide() {

            }
        });
    }


    @OnClick({R.id.mBtnSendCode, R.id.mTvLoginRule, R.id.mTvPrivateRule, R.id.tv_login, R.id.mIvAccount,
            R.id.pwdLogin})
    public void onClick(View view) {
        mTvHint.clearAnimation();
        mTvHint.setVisibility(View.GONE);
        HnUtils.hideSoftInputFrom(mEtPhone, this);
        HnUtils.hideSoftInputFrom(mEtPwd, this);
        switch (view.getId()) {
//                if (!cbLoginAgree.isChecked()) { //登录协议
//                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.log_input_cb));
//                    return;
//                }
//                mHnLoginBiz.checkAndroidId();
            case R.id.pwdLogin:
                doAccountClick();
                break;
            case R.id.tv_login:
                if (!cbLoginAgree.isChecked()) { //登录协议
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.log_input_cb));
                    return;
                }
                doLogin();
                break;

            case R.id.mBtnSendCode: //发送验证码
                doSendCode();
                break;
            case R.id.mTvLoginRule:  //条款声明
                HnWebFirstActivity.luncher(this, HnUiUtils.getString(R.string.user_register_rule), HnUrl.REGISTER_AGREEMENT, HnWebActivity.Rule);
                break;
            case R.id.mTvPrivateRule:
                HnWebFirstActivity.luncher(this, HnUiUtils.getString(R.string.private_rule_title), HnUrl.PRIVACY_AGREEMENT, HnWebActivity.Rule);
                break;
            case R.id.mIvAccount:
                doAccountClick();
                break;

        }
    }

    private void doLogin() {
        if (TextUtils.isEmpty(mEtPhone.getText().toString().trim())) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account));
            return;
        }
        if (!HnRegexUtils.isMobileExact(mEtPhone.getText().toString().trim())) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true));
            return;
        }
        if (!HnUiUtils.isSurePhoneLogin(mEtPhone.getText().toString().trim())) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true));
            return;
        }
        if (TextUtils.isEmpty(mEtPwd.getText().toString().trim())) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.log_input_yzm));
            return;
        }
        mTvLogin.setEnabled(false);

        checkPerission(mEtPhone.getText().toString().trim(), mEtPwd.getText().toString().trim(), HnLoginBiz.PhoneYzm);
    }

    private void doSendCode() {
        if (TextUtils.isEmpty(mEtPhone.getText().toString().trim())) {
            HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.log_input_phone));
            return;
        }
        if (!HnRegexUtils.isMobileExact(mEtPhone.getText().toString().trim())) {
            HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.log_input_okphone));
            return;
        }
        if (!HnUiUtils.isSurePhoneLogin(mEtPhone.getText().toString().trim())) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true));
            return;
        }
        if (mBtnSendCode.getIsStart()) return;
        mBtnSendCode.setEnble(false);
        mHnLoginBiz.sendSMS(mEtPhone.getText().toString().trim());
    }

    /**
     * 请求开始
     */
    @Override
    public void requesting() {
        showLoadDoing();
    }

    private synchronized void showLoadDoing() {
        if (isFinishing()) return;
        setLoginBtnEnabled(false);
        showDoing(HnUiUtils.getString(R.string.loading), new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialogInterface) {
                if (isFinishing()) return;
                setLoginBtnEnabled(true);
                if (mBtnSendCode != null) mBtnSendCode.setEnble(true);
            }
        });
    }

    private synchronized void setLoginBtnEnabled(boolean enabled) {
        if (mTvLogin != null) {
            mTvLogin.setEnabled(enabled);
        }
    }

    /**
     * 请求成功
     *
     * @param type
     * @param response
     * @param obj
     */
    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mHnLoginBiz == null) return;
        done();
        setLoginBtnEnabled(true);
        if (mHnLoginBiz.LoginApp.equals(type)) {
            HnLoginModel model = (HnLoginModel) obj;
            if (model != null && model.getD() != null) {
                if (model.getD().getAccount_list() == null || model.getD().getAccount_list().isEmpty()) {
                    if (HnUserControl.getInstance().getUserInfo() != null
                            && HnUserControl.getInstance().getUserInfo().getTim() != null
                            && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTim().getSign())) {
                        if (HnLoginBiz.PhoneId.equals(response)) {
                            HnUserControl.getInstance().setTouristUser(true);
                        }
                        loginTcIm();
                    } else {
                        CommDialog.newInstance(this).setClickListen(new CommDialog.OneSelDialog() {
                            @Override
                            public void sureClick() {

                            }
                        }).setContent(HnUiUtils.getString(R.string.im_login_error_again)).show();
                    }
                } else {
                    HnMultiAccountActivity.Companion.start(this, model.getD().getAccount_list(), model.getD().getUser_account(), model.getD().getUser_pwd(), response);
                }
            }
        } else if (mHnLoginBiz.LoginSendSms.equals(type)) {
            if (mBtnSendCode != null) {
                mBtnSendCode.setEnble(true);
                mBtnSendCode.startCountDownTimer();
            }
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.send_sms_success_notice_receive));
        } else if (mHnLoginBiz.LoginCheck.equals(type)) {
            try {
                HnStringModel model = (HnStringModel) obj;
                if ("Y".equals(model.getD().getExists_flg())) {
                    checkPerission("", "", HnLoginBiz.PhoneId);
                } else {
                    openActivity(HnLoginTouristActivity.class);
                }
            } catch (Exception e) {
                e.printStackTrace();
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
        mEtPwd.setText("");
        if (isAddAccount) {
            HnAppManager.getInstance().finishOthersActivity(HnLoginActivity.class);
        }

        if (HnUserControl.getInstance().isHavePhone()) {
            if (0 == HnUserControl.getInstance().getUserSex()) {
                HnFirstEditMessageActivity.luncher(this, true);
            } else {
                openActivity(HnMainActivity.class);
                finishLoginActivity();
            }
        } else {
            HnBindPhoneActivity.luncher(this, true, null, "Y");
        }
    }

    /**
     * 请求失败
     *
     * @param type
     * @param code
     * @param msg
     */
    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mHnLoginBiz == null) return;
        done();
        setLoginBtnEnabled(true);
        if (mBtnSendCode != null) {
            mBtnSendCode.setEnble(true);
        }
        if (mHnLoginBiz.LoginApp.equals(type)) {
            if (450 == code) {
                HnToastUtils.showCenterToast("请求超时，请重新登录");
                return;
            }
        } else if (mHnLoginBiz.LoginSendSms.equals(type)) {
            if (mTvLogin != null) {
                mTvLogin.setClickable(true);
            }
            if (mEtPhone != null) {
                mEtPhone.setEnabled(true);
            }
        }
        if (HnServiceErrorUtil.USER_FORBID == code) {

            CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                @Override
                public void leftClick() {
                    HnWebServiceActivity.luncher(HnLoginActivity.this, "在线客服", HnAppConfigUtil.getCustomerServiceUrl(), HnWebActivity.Help);

                }

                @Override
                public void rightClick() {
                }
            }).setContent(msg).setLeftText((R.string.link_service)).setRightText(R.string.i_know).show();
        }else {
            CommDialog.newInstance(this).setClickListen(new CommDialog.OneSelDialog() {
                @Override
                public void sureClick() {
                }
            }).setContent(msg).show();
        }
    }


    @Override
    public void onBackPressed() {
        HnAppManager.getInstance().finishActivity(HnLoginActivity.class);
        if (!isAddAccount) {
            HnAppManager.getInstance().exit();
        }
    }

    private void checkPerission(final String mPhoneStr, final String mPasswordStr, final String type) {
        if (isFinishing()) return;
        done();
        if (mHnLoginBiz != null) {
            if (HnLoginBiz.PhoneId.equals(type)) {
                mHnLoginBiz.executeTouristLogin(HnConstants.UNSET);
            } else {
                mHnLoginBiz.executeLogin(mPhoneStr, mPasswordStr, type, "");
            }
        } else {
            setLoginBtnEnabled(true);
        }
    }
}
