package com.yuyin.live.biz;

import android.text.TextUtils;

import androidx.core.util.Consumer;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.CachedAccount;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.checkEmulator.HnEmulatorCheckUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.dialog.CommDialog;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.R;
import com.hn.library.config.HnUrl;
import com.reslibrarytwo.model.HnLoginModel;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.control.HnUserControl;
import com.hn.library.control.HnAppConfigUtil;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;

import java.util.List;
import com.umeng.analytics.MobclickAgent;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

/**
 * 类描述：业务逻辑类，用于处理登录界面的网络请求以及业务逻辑
 * 创建时间：2017/9/1 16:55
 * 修改人：Administrator
 * 修改时间：2017/9/1 16:55
 * 修改备注：
 * Version:  1.0.0
 */
public class HnLoginBiz {

    public final String LoginByAccount = "LoginByAccount";
    public final String LoginApp = "LoginApp";
    public final String LoginSendSms = "LoginSendSms";
    public final String LoginCheck = "LoginCheck";
    public final String LoginThirdParty = "LoginThirdParty";//第三方登录
    public final String ThirdPartyRegister = "ThirdPartyRegister";//第三方注册

    public final static String QQ = "qq";
//    public final static String WX = "weixin";
    public final static String WX = "wx";
    public final static String SINA = "sina";
    public final static String PhoneYzm = "phone";
    public final static String PhoneLocal = "phoneLocal";
    public final static String PhoneId = "phoneId";


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnLoginBiz(BaseActivity context) {
        this.context = context;
    }

    public HnLoginBiz() {
    }

    public void setLoginListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * @param phone//手机号
     */
    public void sendSMS(String phone) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap mParam = new HnHashMap();
        mParam.put("phone", phone);//用户名
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.VERIFY_CODE_REGISTER))
                .params(mParam)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LoginSendSms, phone, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(LoginSendSms, code, msg);
                        }
                    }
                });
    }

    public void checkAndroidId() {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_REGISTER_CHECKEXIST))
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LoginCheck, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(LoginCheck, code, msg);
                        }
                    }
                });
    }

    /**
     * 第三方注册下发注册验证码
     * @param phone
     */
    public void thirdPartyRegisterSendSMS(String phone) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("phone", phone);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.THIRD_PARTY_VERIFY_CODE_REGISTER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ThirdPartyRegister,"",model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(ThirdPartyRegister,code,msg);
                        }
                    }
                });

    }


    /**
     * 执行登陆网络请求   适合第三方登录
     *
     * @param open_id
     * @param auth_access_token
     * @param category          登录类型,qq或wx
     * @param phone             手机号码，绑定手机时必传
     * @param code              验证码，绑定手机时必传
     */

    public void thirdPartyLogin(String open_id, String auth_access_token, String category, String phone, String code) {
        if (listener != null) {
            listener.requesting();
        }
//        HnConstants.clearCacheData();
        HnHashMap param = new HnHashMap();
        if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getInvite_code());
        } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getChannelCode());
        } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
            param.put("invite_code", HnUiUtils.getAppMetaData());
        }

        /**
         * 检查是否模拟器运行
         */
        if (HnEmulatorCheckUtil.getSingleInstance().readSysProperty(context)) {
            HnPrefUtils.setBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, true);
            param.put("device_no", HnUtils.getUniqueid());
        } else {
            param.put("device_no", HnUtils.getUniqueid());
        }

        param.put("open_id", open_id);
        param.put("auth_access_token", auth_access_token);
        param.put("category", category);

        if (!TextUtils.isEmpty(phone)) {
            param.put("phone", phone);
        }

        if (!TextUtils.isEmpty(code)) {
            param.put("code", code);
        }
        //push_close
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""))) {
//            param.put("push_platform", HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""));
//        } else {
//            param.put("push_platform", PushRegisterSet.getSupportPushPlatform(context));
//        }
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""))) {
//            param.put("push_token", HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""));
//        }

        param.put(HnConstants.KEY_DEVICE_ID, HnUserControl.getInstance().getSmAntiFraudDeviceId());

        OkGo.<HnLoginModel>post(NetConstant.setHttpUrl(HnUrl.LOGIN_THIRD_PARTY))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnLoginModel>() {
                    @Override
                    public void onRequestSuccess(HnLoginModel model, String response) {
                        if (model != null && model.getD() != null) {
                            //说明第三方账号注册过并绑定了手机号
                            if (!TextUtils.isEmpty(model.getD().getUser_phone())) {
                                HnWriteLogSDCard.writeLog("第三方登录Success", "uid=" + HnUserControl.getInstance().getUserId(), null);
                                HnUserControl.getInstance().setUserInfo(model.getD());
                                if (!TextUtils.isEmpty(model.getD().getUser_id())) {
                                    HnConstants.setUserData(model);
                                    MobclickAgent.onProfileSignIn(category, model.getD().getUser_id());
                                    if (listener != null) {
                                        listener.requestSuccess(LoginThirdParty, category, model);
                                    }
                                } else {
                                    if (listener != null) {
                                        listener.requestFail(LoginThirdParty, model.getC(), model.getM());
                                    }
                                }
                            } else {
                                if (listener != null) {
                                    listener.requestSuccess(LoginThirdParty, "thirdPartyRegister", model);
                                }
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        HnWriteLogSDCard.writeLog("第三方登录Failure", "code=" + code + ",msg=" + msg, null);
                        if (listener != null) {
                            listener.requestFail(LoginThirdParty, code, msg);
                        }
                    }
                });
    }

    /**
     * 执行登陆网络请求   适合手机号
     */
    public void executeLogin(final String account, final String codeOrOpenid, final String type, String token) {
        if (listener != null) {
            listener.requesting();
        }
//        HnConstants.clearCacheData();
        HnHashMap param = new HnHashMap();

        if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getInvite_code());
        } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getChannelCode());
        } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
            param.put("invite_code", HnUiUtils.getAppMetaData());
        }
        /**
         * 检查是否模拟器运行
         */
        if (HnEmulatorCheckUtil.getSingleInstance().readSysProperty(context)) {
            HnPrefUtils.setBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, true);
            param.put("device_no", HnUtils.getUniqueid());
        } else {
            param.put("device_no", HnUtils.getUniqueid());
        }

        String url = HnUrl.LOGIN;
        if (QQ.equals(type)) {
            url = HnUrl.LOGIN_QQ;
            param.put("open_id", account);
            param.put("auth_access_token", codeOrOpenid);

        } else if (WX.equals(type)) {
            url = HnUrl.LOGIN_WX;
            param.put("open_id", account);
            param.put("auth_access_token", codeOrOpenid);
        } else if (SINA.equals(type)) {
            url = HnUrl.LOGIN_SINA;
            param.put("open_id", account);
            param.put("auth_access_token", codeOrOpenid);
        } else if (PhoneLocal.equals(type)) {
            url = HnUrl.LOGIN_LOCAL;
            param.put("token", account);
            param.put("accessToken", codeOrOpenid);
            param.put("more_account", "Y");
            param.put("businessid", NetConstant.BUSINESS_ID);
        } else {
            url = HnUrl.LOGIN;
            param.put("phone", account);
            param.put("code", codeOrOpenid);
            param.put("more_account", "Y");
        }  //push_close
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""))) {
//            param.put("push_platform", HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""));
//        } else {
//            param.put("push_platform", PushRegisterSet.getSupportPushPlatform(context));
//        }
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""))) {
//            param.put("push_token", HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""));
//        }

        if (!TextUtils.isEmpty(token)) {
            param.put("fast_login_token", token);
        }

        param.put(HnConstants.KEY_DEVICE_ID, HnUserControl.getInstance().getSmAntiFraudDeviceId());
        OkGo.<HnLoginModel>post(NetConstant.setHttpUrl(url))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnLoginModel>() {
                    @Override
                    public void onRequestSuccess(HnLoginModel model, String response) {
                        if (model != null && model.getD() != null) {
                            if (model.getD().getAccount_list() == null || model.getD().getAccount_list().isEmpty()) {
                                HnUserControl.getInstance().setUserInfo(model.getD());
                                HnWriteLogSDCard.writeLog("登录Success", "uid=" + HnUserControl.getInstance().getUserId(), null);
                                if (PhoneLocal.equals(type)) {
                                    HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getLOGIN_SUCCESS(), HnTracking.INSTANCE.getRandomStr());
                                }
                                if (model.getD() != null && model.getD().getUser_id() != null) {
                                    HnConstants.setUserData(model);
                                    if ("phone".equals(type)) {
                                        //当用户使用自有账号登录时，可以这样统计：
                                        MobclickAgent.onProfileSignIn(model.getD().getUser_id());
                                    } else {
                                        MobclickAgent.onProfileSignIn(type, model.getD().getUser_id());
                                    }
                                    if (listener != null) {
                                        listener.requestSuccess(LoginApp, type, model);
                                    }
                                } else {
                                    if (listener != null) {
                                        listener.requestFail(LoginApp, model.getC(), model.getM());
                                    }
                                }
                            } else {
                                if (listener != null) {
                                    model.getD().setUser_account(account);
                                    model.getD().setUser_pwd(codeOrOpenid);
                                    listener.requestSuccess(LoginApp, type, model);
                                }
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        HnWriteLogSDCard.writeLog("登录Failure", "code=" + code + ",msg=" + msg, null);
                        if (PhoneLocal.equals(type)) {
                            HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getLOGIN_FAILED(), HnTracking.INSTANCE.getRandomStr());
                        }
                        if (listener != null) {
                            listener.requestFail(LoginApp, code, msg);
                        }
                    }
                });
    }

    public void executeTouristLogin(final String sex) {
        if (listener != null) {
            listener.requesting();
        }
//        HnConstants.clearCacheData();
        HnHashMap param = new HnHashMap();

        if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getInvite_code());
        } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getChannelCode());
        } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
            param.put("invite_code", HnUiUtils.getAppMetaData());
        }
        /**
         * 检查是否模拟器运行
         */
        if (HnEmulatorCheckUtil.getSingleInstance().readSysProperty(context)) {
            HnPrefUtils.setBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, true);
            param.put("device_no", HnUtils.getUniqueid());
        } else {
            param.put("device_no", HnUtils.getUniqueid());
        }
        param.put("gender", sex);
        //push_close
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""))) {
//            param.put("push_platform", HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""));
//        } else {
//            param.put("push_platform", PushRegisterSet.getSupportPushPlatform(context));
//        }
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""))) {
//            param.put("push_token", HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""));
//        }

        param.put(HnConstants.KEY_DEVICE_ID, HnUserControl.getInstance().getSmAntiFraudDeviceId());

        OkGo.<HnLoginModel>post(NetConstant.setHttpUrl(HnUrl.LOGIN_TOURIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnLoginModel>() {
                    @Override
                    public void onRequestSuccess(HnLoginModel model, String response) {
                        HnUserControl.getInstance().setUserInfo(model.getD());
                        HnWriteLogSDCard.writeLog("登录Success", "uid=" + HnUserControl.getInstance().getUserId(), null);
                        if (model.getD() != null && model.getD().getUser_id() != null) {
                            HnConstants.setUserData(model);
                            MobclickAgent.onProfileSignIn("tourist", model.getD().getUser_id());
                            if (listener != null) {
                                listener.requestSuccess(LoginApp, HnLoginBiz.PhoneId, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(LoginApp, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        HnWriteLogSDCard.writeLog("登录Failure", "code=" + code + ",msg=" + msg, null);
                        if (listener != null) {
                            listener.requestFail(LoginApp, code, msg);
                        }
                    }
                });
    }

    /**
     * 退出清数据
     */
    public void executeExit(String msg) {
        HnConstants.clearCacheData();
        HnWriteLogSDCard.writeLog("登录被迫下线", "msg=" + msg, null);

        CommDialog.newInstance(context).setClickListen(() -> {
        })
                .setContent(TextUtils.isEmpty(msg) ? HnUiUtils.getString(R.string.login_failure_again_login) : msg)
                .setCanceledOnOutside(true).showDialog();
    }

    /**
     * 登录并重置密码
     */
    public void loginResetPwd(String account, String password, String code) {
        HnHashMap param = new HnHashMap();
        param.put("phone", account);
        param.put("password", password);
        param.put("code", code);
        param.put("more_account", "Y");

        sendLoginRequest(param, NetConstant.setHttpUrl(HnUrl.LOGIN_RESET_PWD), dBean -> {
            dBean.setUser_account(account);
            dBean.setUser_pwd(password);
        }, null);
    }

    public void loginByAccountNew(String account, String password) {
        HnHashMap param = new HnHashMap();
        param.put("phone", account);
        param.put("password", password);
        param.put("more_account", "Y");

        sendLoginRequest(param, NetConstant.setHttpUrl(HnUrl.ACCOUNT_LOGIN_NEW), dBean -> {
            dBean.setUser_account(account);
            dBean.setUser_pwd(password);
        }, null);
    }

    public void selectPasswordAccount(HnLoginModel.DBean.AccountListBean target, String account, String password) {
        Runnable fastLogin = () -> loginByAccount(account, password, target.getToken());
        List<CachedAccount> accounts = Hawk.get(NetConstant.User.CACHED_ACCOUNT_LIST);
        if (accounts != null) {
            for (CachedAccount cached : accounts) {
                String keyId = cached.getToken();
                if (cached.getId().equals(target.getUser_id()) && keyId != null
                        && keyId.matches("[a-f0-9]{32}")) {
                    HnHashMap parameters = new HnHashMap();
                    parameters.put("key_id", keyId);
                    sendLoginRequest(parameters, NetConstant.setHttpUrl(HnUrl.ACCOUNT_SWITCH), null, fastLogin);
                    return;
                }
            }
        }
        fastLogin.run();
    }

    private void sendLoginRequest(HnHashMap param, String url, Consumer<HnLoginModel.DBean> onMultiAccount,
                                  Runnable onSwitchExpired) {
        if (listener != null) {
            listener.requesting();
        }
//        HnConstants.clearCacheData();

        if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getInvite_code());
        } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getChannelCode());
        } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
            param.put("invite_code", HnUiUtils.getAppMetaData());
        }
        /**
         * 检查是否模拟器运行
         */
        if (HnEmulatorCheckUtil.getSingleInstance().readSysProperty(context)) {
            HnPrefUtils.setBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, true);
            param.put("device_no", HnUtils.getUniqueid());
        } else {
            param.put("device_no", HnUtils.getUniqueid());
        }

        param.put(HnConstants.KEY_DEVICE_ID, HnUserControl.getInstance().getSmAntiFraudDeviceId());
        OkGo.<HnLoginModel>post(url)
                .params(param)
                .execute(new JsonCallback<HnLoginModel>() {
                    @Override
                    public void onRequestSuccess(HnLoginModel model, String response) {
                        if (model.getD() != null) {
                            if (model.getD().getAccount_list() == null || model.getD().getAccount_list().isEmpty()) {
                                if (model.getD().getUser_id() == null) {
                                    listener.requestFail(LoginByAccount, model.getC(), model.getM());
                                    return;
                                }
                                HnUserControl.getInstance().setUserInfo(model.getD());
                                HnConstants.setUserData(model);
                                MobclickAgent.onProfileSignIn(model.getD().getUser_id());
                            } else {
                                if (onMultiAccount != null) onMultiAccount.accept(model.getD());
                            }
                            if (listener != null) {
                                listener.requestSuccess(LoginByAccount, "", model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(LoginByAccount, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (code == 10104 && onSwitchExpired != null) {
                            onSwitchExpired.run();
                        } else if (listener != null) {
                            listener.requestFail(LoginByAccount, code, msg);
                        }
                    }
                });
    }

    /**
     * 账号密码登录
     */
    public void loginByAccount(String account, String password, String token) {
        if (listener != null) {
            listener.requesting();
        }
//        HnConstants.clearCacheData();
        HnHashMap param = new HnHashMap();
        param.put("more_account", "Y");
        if (!TextUtils.isEmpty(token)) {
            param.put("fast_login_token", token);
        }
        param.put("account", account);
        param.put("password", password);

        if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getInvite_code());
        } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
            param.put("invite_code", HnAppConfigUtil.getmOpenInstallBean().getChannelCode());
        } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
            param.put("invite_code", HnUiUtils.getAppMetaData());
        }
        /**
         * 检查是否模拟器运行
         */
        if (HnEmulatorCheckUtil.getSingleInstance().readSysProperty(context)) {
            HnPrefUtils.setBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, true);
            param.put("device_no", HnUtils.getUniqueid());
        } else {
            param.put("device_no", HnUtils.getUniqueid());
        }
        //push_close
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""))) {
//            param.put("push_platform", HnPrefUtils.getString(PushConstants.PUSH_PLATFORM, ""));
//        } else {
//            param.put("push_platform", PushRegisterSet.getSupportPushPlatform(context));
//        }
//        if (!TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""))) {
//            param.put("push_token", HnPrefUtils.getString(PushConstants.PUSH_REGISTID_OR_TOKEN, ""));
//        }
        param.put(HnConstants.KEY_DEVICE_ID,HnUserControl.getInstance().getSmAntiFraudDeviceId());

        OkGo.<HnLoginModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_LOGIN))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnLoginModel>() {
                    @Override
                    public void onRequestSuccess(HnLoginModel model, String response) {
                        if (model != null && model.getD() != null) {
                            if (model.getD().getAccount_list() == null || model.getD().getAccount_list().isEmpty()) {
                                if ("10082".equals(model.getD().getError_code())) {
                                    if (listener != null) {
                                        listener.requestSuccess(LoginByAccount, "", model);
                                    }
                                } else {
                                    HnUserControl.getInstance().setUserInfo(model.getD());
                                    HnWriteLogSDCard.writeLog("登录Success", "uid=" + HnUserControl.getInstance().getUserId(), null);
                                    if (model.getD() != null && model.getD().getUser_id() != null) {
                                        HnConstants.setUserData(model);
                                        MobclickAgent.onProfileSignIn(model.getD().getUser_id());
                                        if (listener != null) {
                                            listener.requestSuccess(LoginByAccount, "", model);
                                        }
                                    } else {
                                        if (listener != null) {
                                            listener.requestFail(LoginByAccount, model.getC(), model.getM());
                                        }
                                    }
                                }
                            } else {
                                if (listener != null) {
                                    model.getD().setUser_account(account);
                                    model.getD().setUser_pwd(password);
                                    listener.requestSuccess(LoginByAccount, "", model);
                                }
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        HnWriteLogSDCard.writeLog("登录Failure", "code=" + code + ",msg=" + msg, null);
                        if (listener != null) {
                            listener.requestFail(LoginByAccount, code, msg);
                        }
                    }
                });
    }

}
