package com.yuyin.live.ui.login.activity;

import static com.yuyin.live.ui.login.activity.HnLoginSuccessEventKt.finishLoginActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.fm.openinstall.OpenInstall;
import com.fm.openinstall.listener.AppInstallAdapter;
import com.fm.openinstall.model.AppData;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnOpenInstallModel;
import com.umeng.analytics.MobclickAgent;
import com.hn.library.im.TCLoginMgr;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.biz.HnLoginBiz;

import org.json.JSONArray;
import org.json.JSONObject;

import butterknife.BindView;
import butterknife.OnClick;


public class HnLoginTouristActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvLogin)
    TextView mTvLogin;
    @BindView(R.id.ivBoy)
    FrescoImageView ivBoy;
    @BindView(R.id.ivGirl)
    FrescoImageView ivGirl;

    private HnLoginBiz mHnLoginBiz;

    private int sex = 0;//0:unset  1:boy  2:girl

    private String mBoySelectHead = "https://weijun-1256805436.cos.ap-chongqing.myqcloud.com/icon_default_header_boy_check.png";
    private String mGirlSelectHead = "https://weijun-1256805436.cos.ap-chongqing.myqcloud.com/icon_default_header_girl_check.png";

    @Override
    public int getContentViewId() {
        return R.layout.activity_tourist_login;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        mHnLoginBiz = new HnLoginBiz(this);
        setImmersionStatue();
        mHnLoginBiz.setLoginListener(this);
        HnConstants.clearCacheData();
        mTvLogin.setSelected(false);
        mTvLogin.setText(getString(R.string.tourist_enter_app, HnAppConfigUtil.getAppName()));

        FrescoExtKt.setControllerDefRes(ivGirl,R.drawable.icon_default_header_girl_uncheck);
        FrescoExtKt.setControllerDefRes(ivBoy,R.drawable.icon_default_header_boy_uncheck);

        getOpenInstall();
    }


    private void getOpenInstall() {
        //每次都获取
        OpenInstall.getInstall(new AppInstallAdapter() {
            @Override
            public void onInstall(AppData appData) {
                try {
                    //获取渠道数据
                    String channelCode = appData.getChannel();
                    //获取个性化安装数据
                    String bindData = appData.getData();
                    if (!TextUtils.isEmpty(bindData)) {
                        HnOpenInstallModel model = new HnOpenInstallModel();

                        if (!TextUtils.isEmpty(channelCode)) {
                            model.setChannelCode(channelCode);
                        }

                        JSONObject jsonObject = new JSONObject(bindData);
                        String type = jsonObject.optString("type");
                        String extra = jsonObject.optString("extra");
                        model.setType(type);
                        model.setExtra(extra);

                        String invite_code;
                        try {
                            JSONArray array = jsonObject.getJSONArray("invite_code");
                            invite_code = (String) array.get(0);
                        }catch (Exception e){
                            invite_code = jsonObject.optString("invite_code");
                        }
                        model.setInvite_code(invite_code);

                        HnAppConfigUtil.setmOpenInstallBean(model);
                    } else if (!TextUtils.isEmpty(channelCode)) {
                        HnOpenInstallModel model = new HnOpenInstallModel();
                        model.setChannelCode(channelCode);
                        HnAppConfigUtil.setmOpenInstallBean(model);
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }

                if (HnPrefUtils.getBoolean(HnConstants.Setting.ACTIVITY_DEVICE, false))
                    return;
                String code = null;
                if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
                    code = HnAppConfigUtil.getmOpenInstallBean().getInvite_code();
                } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
                    code = HnAppConfigUtil.getmOpenInstallBean().getChannelCode();
                }else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
                    code = HnUiUtils.getAppMetaData();
                }
                HnAppConfigUtil.activeDevice(code);
            }
        });
    }

    @Override
    public void getInitData() {
        /**
         * 退出IM
         */
        TCLoginMgr.getInstance().imLogout();
        MobclickAgent.onProfileSignOff();
        /**
         * 退出极光
         */
    }


    @OnClick({R.id.mTvLogin, R.id.mIvFinish, R.id.mTvLoginOther, R.id.mTvLoginRule,
            R.id.mTvPrivateRule,R.id.ivBoy,R.id.ivGirl})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.ivBoy:
                FrescoExtKt.setControllerDefUrl(ivBoy,mBoySelectHead);
                FrescoExtKt.setControllerDefRes(ivGirl,R.drawable.icon_default_header_girl_uncheck);
                sex = 1;
                mTvLogin.setSelected(true);
                break;
            case R.id.ivGirl:
                FrescoExtKt.setControllerDefUrl(ivGirl,mGirlSelectHead);
                FrescoExtKt.setControllerDefRes(ivBoy,R.drawable.icon_default_header_boy_uncheck);
                sex = 2;
                mTvLogin.setSelected(true);
                break;
            case R.id.mTvLogin:
                if (sex == 0){
                    HnToastUtils.showBottomToast("“忘记选择你的性别了哦”");
                    return;
                }
                checkPermission();
                break;
            case R.id.mTvLoginOther:
            case R.id.mIvFinish:
                openActivity(HnLoginActivity.class);
                break;
            case R.id.mTvLoginRule:
                HnWebActivity.luncher(this, HnUiUtils.getString(R.string.user_register_rule), HnUrl.REGISTER_AGREEMENT, HnWebActivity.Rule);
                break;
            case R.id.mTvPrivateRule:
                HnWebActivity.luncher(this, HnUiUtils.getString(R.string.private_rule_title), HnUrl.PRIVACY_AGREEMENT, HnWebActivity.Rule);
                break;
        }
    }

    private void checkPermission() {
        showDoing("", null);
        if (isFinishing()) return;
        if (sex == 0){
            done();
            HnToastUtils.showBottomToast("“忘记选择你的性别了哦”");
            return;
        }
        if (mHnLoginBiz != null) {
            mHnLoginBiz.executeTouristLogin(sex == 1 ? HnConstants.BOY : HnConstants.GIRL);
        } else {
            done();
        }
    }

    @Override
    public void requesting() {
        if (mTvLogin != null) mTvLogin.setEnabled(false);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mHnLoginBiz == null) return;
        done();
        if (mTvLogin != null) mTvLogin.setEnabled(true);
        if (mHnLoginBiz.LoginApp.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null
                    && HnUserControl.getInstance().getUserInfo().getTim() != null
                    && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTim().getSign())) {
                HnUserControl.getInstance().setTouristUser(true);
                loginTcIm();
            } else {
                CommDialog.newInstance(this).setClickListen(() -> {

                }).setContent(HnUiUtils.getString(R.string.login)).setContent(HnUiUtils.getString(R.string.im_login_error_again)).show();
            }

        }
    }

    /**
     * 登录腾讯云通信
     */
    private void loginTcIm() {
        if (isFinishing()) return;
        HnPrefUtils.setString(NetConstant.User.USER_IMSIG, HnUserControl.getInstance().getUserInfo().getTim().getSign());
        if (0 == HnUserControl.getInstance().getUserSex()) {
            HnFirstEditMessageActivity.luncher(this, true);
        } else {
            openActivity(HnMainActivity.class);
            finishLoginActivity();
        }

    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mHnLoginBiz == null) return;
        done();
        if (mTvLogin != null) mTvLogin.setEnabled(true);
        if (mHnLoginBiz.LoginApp.equals(type)) {
            CommDialog.newInstance(this).setClickListen(new CommDialog.OneSelDialog() {
                @Override
                public void sureClick() {

                }
            }).setContent(msg).show();
        }
    }
}
