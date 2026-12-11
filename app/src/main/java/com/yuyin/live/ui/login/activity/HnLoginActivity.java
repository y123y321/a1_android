package com.yuyin.live.ui.login.activity;


import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.core.content.ContextCompat;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.ImageView;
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
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnKeyboardUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnRegexUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.HnSendVerifyCodeButton;
import com.hn.library.view.edit.HnEditText;
import com.netease.nis.quicklogin.helper.UnifyUiConfig;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.widget.EmotionInputDetector;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnOpenInstallModel;
import com.reslibrarytwo.model.HnStringModel;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.socialize.UMShareConfig;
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
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.task.InitUMTask;


import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Map;

import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

import static com.hn.library.utils.HnUtils.checkConnectionOk;
import static com.yuyin.live.ui.login.activity.HnLoginSuccessEventKt.finishLoginActivity;


/**
 * 类描述：登录
 * 修改备注：
 * Version:  1.0.0
 * ：在登录页面断网，按钮不能点击
 */
@Route(path = "/main/HnLoginActivity", group = "app")
public class HnLoginActivity extends BaseActivity implements BaseRequestStateListener {

    private static final String TAG = HnLoginActivity.class.getSimpleName();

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

    private ShareAction mShareAction;
    private UMShareAPI mUMShareAPI;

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
        if (HnLocalPhoneUtil.getInstance().getmQuickLogin() == null) {
            HnLocalPhoneUtil.getInstance().initQuickLogin(this);
        }
        HnLocalPhoneUtil.getInstance().getmQuickLogin().setUnifyUiConfig(getUiConfig());
        setInitLocalPhone();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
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
        init();
    }

    private void init() {
        if (checkConnectionOk(HnBaseApplication.getContext())) {
            try {
                showLoadDoing(false);
                if (isFinishing()) return;
                HnLocalPhoneUtil.getInstance().prefetchNumber(HnLoginActivity.this, false);
            } catch (Exception e) {
                done();
                setLoginBtnEnabled(true);
            }
        }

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
            R.id.mIvQq, R.id.mIvSina, R.id.mIvWx, R.id.pwdLogin/*, R.id.tvLoginHelp*/})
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
            case R.id.mIvWx:
                thirdLogin(SHARE_MEDIA.WEIXIN, "请先安装微信再登录");
                break;
            case R.id.mIvQq:
                thirdLogin(SHARE_MEDIA.QQ, "请先安装QQ再登录");
                break;
            case R.id.mIvSina:
                thirdLogin(SHARE_MEDIA.SINA, "请先安装微博再登录");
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

    private void doThirdLogin(SHARE_MEDIA media, String msg) {
        try {
            if (!UMConfigure.getInitStatus()) {
                HnLogUtils.e(TAG, "UM init uncomplete");
                InitUMTask.initUM();
                return;
            }
            if (mUMShareAPI == null) {
                mUMShareAPI = UMShareAPI.get(this);
                mShareAction = new ShareAction(this);
                UMShareConfig config = new UMShareConfig();
                config.isNeedAuthOnGetUserInfo(true);
                UMShareAPI.get(this).setShareConfig(config);
            }

            if (SHARE_MEDIA.QQ.equals(media)) {
                mUMShareAPI.deleteOauth(this, SHARE_MEDIA.QQ, null);
            } else {
                mUMShareAPI.deleteOauth(this, SHARE_MEDIA.WEIXIN, null);
            }

//            if (mUMShareAPI.isInstall(HnLoginActivity.this, media)) {
            mUMShareAPI.getPlatformInfo(HnLoginActivity.this, media, umAuthListener);
//            } else {
//                HnToastUtils.showToastShort(msg);
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void thirdLogin(SHARE_MEDIA media, String msg) {
        if (!cbLoginAgree.isChecked()) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.log_input_cb));
        } else {
            doThirdLogin(media, msg);
        }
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

    private synchronized void showLoadDoing(boolean isCancel) {
        if (isFinishing()) return;
        setLoginBtnEnabled(false);
        showDoing(HnUiUtils.getString(R.string.loading), isCancel, new DialogInterface.OnCancelListener() {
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
        } else if (mHnLoginBiz.LoginThirdParty.equals(type)) {
            HnLoginModel model = (HnLoginModel) obj;
            if (model != null && model.getD() != null) {
                if ("thirdPartyRegister".equals(response)) {
                    //没有注册过
                    HnBindPhoneActivity.luncher(this, true, openid, access_token, category);
                } else {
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
                HnLocalPhoneUtil.getInstance().removeLocalPhoneListener();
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
                HnLocalPhoneUtil.getInstance().prefetchNumber(this, false);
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
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public void onBackPressed() {
        HnAppManager.getInstance().finishActivity(HnLoginActivity.class);
        if (!isAddAccount) {
            HnAppManager.getInstance().exit();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
//        UMShareAPI.get(this).release();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void thirdLogin(EventBusBean bean) {
        if (HnConstants.EventBus.Login_Third.equals(bean.getType())) {
            HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
            mRlRoot.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (isFinishing()) return;
                    if (1 == bean.getPos()) {
                        thirdLogin(SHARE_MEDIA.QQ, "请先安装QQ再登录");
                    } else if (2 == bean.getPos()) {
                        thirdLogin(SHARE_MEDIA.WEIXIN, "请先安装微信再登录");
                    } else if (3 == bean.getPos()) {
                        doAccountClick();
                    }
                }
            }, 300);

        }
    }

    /**
     * 登录回调
     **/
    private String openid = "";
    private String access_token = "";
    private String category = "";

    private UMAuthListener umAuthListener = new UMAuthListener() {
        @Override
        public void onStart(SHARE_MEDIA share_media) {
            showLoadDoing();
        }

        @Override
        public void onComplete(SHARE_MEDIA platform, int action, Map<String, String> data) {
            if (isFinishing()) return;
            HnLogUtils.e(TAG, "UMAuthListener onComplete");
            openid = data.get("openid");
            access_token = data.get("access_token");
            if (platform == SHARE_MEDIA.QQ) {
                category = HnLoginBiz.QQ;
                thirdPartyLogin(data.get("openid"), data.get("access_token"), HnLoginBiz.QQ);
            } else if (platform == SHARE_MEDIA.WEIXIN) {
                category = HnLoginBiz.WX;
                thirdPartyLogin(data.get("openid"), data.get("access_token"), HnLoginBiz.WX);
            } else if (platform == SHARE_MEDIA.SINA) {
                category = HnLoginBiz.SINA;
                thirdPartyLogin(data.get("uid"), data.get("access_token"), HnLoginBiz.SINA);
            }
        }

        @Override
        public void onError(SHARE_MEDIA platform, int action, Throwable t) {
            HnLogUtils.e(TAG, "UMAuthListener onError：" + t.getMessage());
            if (isFinishing()) return;
            setLoginBtnEnabled(true);
            HnToastUtils.showToastShort("授权失败");
            done();
        }

        @Override
        public void onCancel(SHARE_MEDIA platform, int action) {
            HnLogUtils.e(TAG, "UMAuthListener onCancel");
            if (isFinishing()) return;
            setLoginBtnEnabled(true);
            HnToastUtils.showToastShort("登录取消");
            done();
        }
    };

    private void thirdPartyLogin(final String open_id, final String auth_access_token, final String type) {
        done();
        if (mHnLoginBiz != null) {
            mHnLoginBiz.thirdPartyLogin(open_id, auth_access_token, type, "", "");
        } else {
            setLoginBtnEnabled(true);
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


    private synchronized void setInitLocalPhone() {
        HnLogUtils.e("消息分配", "setInitLocalPhone");
        HnLocalPhoneUtil.getInstance().setLocalPhoneListener(new HnLocalPhoneListener() {
            @Override
            public void prefetchMobileNumberSuccess(String number, boolean isPrefetch) {
                if (isFinishing()) return;
                done();
                setLoginBtnEnabled(true);
                HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getLOGIN_NUMBER(), HnTracking.INSTANCE.getRandomStr());
                if (!isPrefetch) {
                    HnLocalPhoneUtil.getInstance().getmQuickLogin().setUnifyUiConfig(getUiConfig());
                    HnLocalPhoneUtil.getInstance().doOnePass(HnLoginActivity.this);
                }
                HnLogUtils.e("消息分配", "prefetchMobileNumberSuccess");
            }

            @Override
            public void prefetchMobileNumberFail(String msg, boolean isPrefetch) {
                if (isFinishing()) return;
                done();
                setLoginBtnEnabled(true);
                if (isPrefetch) {
                } else {
//                    HnToastUtils.showCenterToast(msg);
                }
                HnLogUtils.e("消息分配", "prefetchMobileNumberFail");
            }

            @Override
            public void doOnePassSuccess(String YDToken, String accessCode) {
                if (isFinishing()) return;
                setLoginBtnEnabled(true);
                done();
                HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getLOGIN_SUCCESS_SDK(), HnTracking.INSTANCE.getRandomStr());
                HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
                checkPerission(YDToken, accessCode, HnLoginBiz.PhoneLocal);
                HnLogUtils.e("消息分配", "doOnePassSuccess");
            }

            @Override
            public void doOnePassFail(String msg) {
                if (isFinishing()) return;
                HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
                done();
                HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getLOGIN_FAILED_SDK(), HnTracking.INSTANCE.getRandomStr());
                setLoginBtnEnabled(true);
                HnToastUtils.showCenterToast(msg);
                HnLogUtils.e("消息分配", "doOnePassFail");
            }

            @Override
            public void doOnePassCancel(String msg) {
                if (isFinishing()) return;
                done();
                setLoginBtnEnabled(true);
                HnLogUtils.e("消息分配", "doOnePassCancel");
                HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
            }
        });
    }

    private UnifyUiConfig getUiConfig() {
        int logoWidth = HnDimenUtil.px2dip(this, HnSystemUtils.getScreenW(this)) - 60;
        int logoHeight = (int) (logoWidth * 0.641);

        RelativeLayout otherLoginRel = (RelativeLayout) LayoutInflater.from(this).inflate(R.layout.custom_otherphone_login, null);
        RelativeLayout.LayoutParams layoutParamsOther = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        layoutParamsOther.setMargins(0, HnDimenUtil.dp2px(this, 155), 0, 0);
        layoutParamsOther.addRule(RelativeLayout.CENTER_HORIZONTAL);
        otherLoginRel.setLayoutParams(layoutParamsOther);
        otherLoginRel.findViewById(R.id.mTvLogin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
            }
        });
        RelativeLayout otherLoginRel3 = (RelativeLayout) LayoutInflater.from(this).inflate(R.layout.custom_otherlogin_bg, null);
        RelativeLayout.LayoutParams layoutParamsOther3 = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        otherLoginRel3.setLayoutParams(layoutParamsOther3);
        TextView tvQuestion = otherLoginRel3.findViewById(R.id.tvQuestion);
        if (tvQuestion != null) {
            ExtKt.onClick(tvQuestion, 1000, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    try {
//                        String url = NetConstant.getOnlineServerUrl();
//                        if (!TextUtils.isEmpty(url)) {
//                            HnWebActivity.luncher(HnLoginActivity.this, "", url, HnWebActivity.Help);
//                        }
                    } catch (Exception e) {
                    }
                    return null;
                }
            });
        }

        RelativeLayout otherLoginRel2 = (RelativeLayout) LayoutInflater.from(this).inflate(R.layout.custom_otherlogin_login, null);
        RelativeLayout.LayoutParams layoutParamsOther2 = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        layoutParamsOther2.setMargins(0, 0, 0, HnDimenUtil.dp2px(this, 80));
        layoutParamsOther2.addRule(RelativeLayout.CENTER_HORIZONTAL);
        layoutParamsOther2.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);
        otherLoginRel2.setLayoutParams(layoutParamsOther2);
        otherLoginRel2.findViewById(R.id.mIvOneWx).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    EventBus.getDefault().post(new EventBusBean(2, HnConstants.EventBus.Login_Third, ""));
//                    HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
                } catch (Exception e) {
                }
            }
        });
        otherLoginRel2.findViewById(R.id.mIvOneQq).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Login_Third, ""));
//                    HnLocalPhoneUtil.getInstance().getmQuickLogin().quitActivity();
                } catch (Exception e) {
                }
            }
        });

        otherLoginRel2.findViewById(R.id.mIvAccount).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    EventBus.getDefault().post(new EventBusBean(3, HnConstants.EventBus.Login_Third, ""));
                } catch (Exception e) {
                }
            }
        });

        ImageView ivPopPolicyHint = otherLoginRel2.findViewById(R.id.ivPopPolicyHint);

        UnifyUiConfig.Builder builder = new UnifyUiConfig.Builder()
                .setLandscape(false)
                //背景
                .setBackgroundImage("onekey_bg"/*"zy_login_one_pass_bg"*/)
                // 状态栏
//                .setStatusBarColor(android.R.color.transparent)
                .setStatusBarDarkColor(true)
                // 设置导航栏
                .setHideNavigation(false)
                .setNavigationTitle(" ")
                .setNavigationBackIconHeight(1)
                .setNavigationBackIconWidth(1)
                .setNavigationIcon(" ")
                .setNavigationHeight(logoHeight)

                // 设置logo
                .setHideLogo(true)
                .setLogoHeight(100)
                .setLogoWidth(100)
                .setLogoIconName("logo")
                //手机掩码
                .setMaskNumberColor(ContextCompat.getColor(this, R.color.comm_text_color_black))
                .setMaskNumberSize(24)
                .setMaskNumberTypeface(Typeface.defaultFromStyle(Typeface.BOLD))
                .setMaskNumberTopYOffset(1)
                // 认证品牌
                .setSloganSize(12)
                .setSloganColor(ContextCompat.getColor(this, R.color.comm_text_color_black_s))
                .setSloganTopYOffset(70)
                .setSloganBottomYOffset(10)
                // 登录按钮
                .setLoginBtnText("本机号码一键登录")
                .setLoginBtnTextColor(ContextCompat.getColor(this, R.color.comm_text_color_white))
                .setLoginBtnBackgroundRes("zy_shape_login_back")
                .setLoginBtnWidth(276)
                .setLoginBtnHeight(50)
                .setLoginBtnTextSize(16)
                .setLoginBtnTopYOffset(80)
                // 隐私栏
                .setPrivacyTextStart("我已详细阅读并同意")
                .setProtocolText(HnUiUtils.getString(R.string.log_pro))
                .setProtocolLink(HnUrl.REGISTER_AGREEMENT)
                .setProtocol2Text(HnUiUtils.getString(R.string.private_rule))
                .setProtocol2Link(HnUrl.PRIVACY_AGREEMENT)
                .setPrivacyTextEnd("且授权使用本机号码登录")
                .setPrivacyTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_mes))
                .setPrivacyProtocolColor(ContextCompat.getColor(this, R.color.tab_color_unselect))
//                .setPrivacyXOffset(0)
                .setPrivacyMarginLeft(20)
                .setPrivacyMarginRight(20)
                .setPrivacySize(12)
                .setPrivacyMarginRight(20)
                .setPrivacyBottomYOffset(40)
                .setPrivacyTextGravityCenter(true)
                .setCheckedImageName("zy_icon_button_check")
                .setUnCheckedImageName("zy_icon_button_un_check")
                .setCheckBoxGravity(Gravity.TOP)
                // 协议详情页导航栏
                .setProtocolPageNavTitle("天翼账号服务协议及隐私政策")
                .setProtocolPageNavColor(Color.WHITE)
                .setProtocolPageNavTitleSize(18)
                .setProtocolPageNavBackIcon("ic_login_one_back_black")
                .setProtocolPageNavHeight(50)
                // 自定义控件
                .addCustomView(otherLoginRel, "relative", UnifyUiConfig.POSITION_IN_BODY, null)
                .addCustomView(otherLoginRel2, "relative2", UnifyUiConfig.POSITION_IN_BODY, null)
                .addCustomView(otherLoginRel3, "relative3", UnifyUiConfig.POSITION_IN_TITLE_BAR, null);

        builder.setHidePrivacyCheckBox(false)
                .setPrivacyState(false);

        boolean hint = HnPrefUtils.getBoolean(HnConstants.Setting.ONE_PASS_HINT, false);
        if (ivPopPolicyHint != null) {
            if (hint) {
                ivPopPolicyHint.setVisibility(View.INVISIBLE);
            } else {
                ivPopPolicyHint.postDelayed(() -> {
                    ivPopPolicyHint.setVisibility(View.INVISIBLE);
                    HnPrefUtils.setBoolean(HnConstants.Setting.ONE_PASS_HINT, true);
                }, 2 * 1000);
            }
        }

        UnifyUiConfig uiConfig = builder.build(this);
        return uiConfig;
    }
}
