package com.yuyin.live.ui.setting.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.HnBaseApplication;

import com.hn.library.RoutePath;
import com.hn.library.Router;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.SwitchButton;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnConfigModel;
import com.hn.library.im.TCLoginMgr;
import com.reslibrarytwo.model.HnLoginModel;
import com.yuyin.live.BuildConfig;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebFirstActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.bindphone.activity.HnHavePhoneActivity;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.ui.teenagers.activity.HnTeenagersNotOpenHintActivity;
import com.yuyin.live.biz.HnEditBiz;
import com.yuyin.live.ui.home.dailog.HnUploadAppDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.permission.TxMessagePermissionSettingActivity;
import com.yuyin.live.ui.permission.TxNotificationPermissionSetActivity;
import com.yuyin.live.utils.HnCacheDealUtils;

import org.greenrobot.eventbus.EventBus;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;


/**
 */

public class HnSettingActivity extends BaseActivity implements BaseRequestStateListener, SwitchButton.OnCheckedChangeListener {
    @BindView(R.id.mTvPhone)
    TextView mTvPhone;
    @BindView(R.id.mTvRealName)
    TextView mTvRealName;
    @BindView(R.id.mTvClearCache)
    TextView mTvClearCache;

    @BindView(R.id.mIvShowRank)
    SwitchButton mIvShowRank;
    @BindView(R.id.mIvShowRoom)
    SwitchButton mIvShowRoom;
    @BindView(R.id.mIvInRoom)
    SwitchButton mIvInRoom;
    @BindView(R.id.mIvLookHome)
    SwitchButton mIvLookHome;
    @BindView(R.id.mTvUpdata)
    TextView mTvUpdata;

    @BindView(R.id.mTvSayHello)
    TextView mTvSayHello;
    @BindView(R.id.mSbSayHello)
    SwitchButton mSbSayHello;
    @BindView(R.id.viewSayHello)
    View viewSayHello;
    @BindView(R.id.llSayHello)
    LinearLayout llSayHello;

    private HnEditBiz mEditBiz;

    private HnCacheDealUtils mHnCacheDealUtils;


    @BindView(R.id.tvUserPolicy)
    TextView tvUserPolicy;
    @BindView(R.id.tvPolicy)
    TextView tvPolicy;
    @BindView(R.id.tvSDK)
    TextView tvSDK;
    @BindView(R.id.tvCollectUserInfo)
    TextView tvCollectUserInfo;

    @BindView(R.id.mTvPassword)
    TextView mTvPassword;

    @BindView(R.id.mIvChat)
    SwitchButton mIvChat;

    @Override
    public int getContentViewId() {
        return R.layout.activity_setting;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        setTitle(R.string.setting);
        setShowBack(true);
        mEditBiz = new HnEditBiz(this);
        mEditBiz.setListener(this);
        mHnCacheDealUtils = new HnCacheDealUtils(this);

        if (viewSayHello != null && llSayHello != null){
            ExtKt.visible(viewSayHello,HnUserControl.getInstance().haveSkill());
            ExtKt.visible(llSayHello,HnUserControl.getInstance().haveSkill());
        }

        if (tvUserPolicy != null) {
            ExtKt.onClick(tvUserPolicy, 1000, textView -> {
                HnWebFirstActivity.luncher(this, HnUiUtils.getString(R.string.user_register_rule), HnUrl.REGISTER_AGREEMENT, HnWebActivity.Rule);
                return null;
            });
        }
        if (tvPolicy != null) {
            ExtKt.onClick(tvPolicy, 1000, textView -> {
                HnWebFirstActivity.luncher(this, HnUiUtils.getString(R.string.private_rule_title), HnUrl.PRIVACY_AGREEMENT, HnWebActivity.Rule);
                return null;
            });
        }

        if (tvSDK != null) {
            ExtKt.onClick(tvSDK, 1000, textView -> {
                HnWebFirstActivity.luncher(this, HnUiUtils.getString(R.string.third_party_sdk_collect), HnUrl.THIRD_PARTY_SDK_COLLECT_AGREEMENT, HnWebActivity.Rule);
                return null;
            });
        }
        if (tvCollectUserInfo != null) {
            ExtKt.onClick(tvCollectUserInfo, 1000, textView -> {
                HnWebFirstActivity.luncher(this, HnUiUtils.getString(R.string.user_info_list_collect), HnUrl.USER_INFO_LIST_COLLECT_AGREEMENT, HnWebActivity.Rule);
//                HnUserInfoCollectActivity.launch(this);
                return null;
            });
        }
//        test();
    }

    private void test() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void getInitData() {
        getAppCache();

        setState();
        mTvUpdata.setText(HnUtils.getVersionName(this));

        mIvInRoom.setOnCheckedChangeListener(this);

        mSbSayHello.setOnCheckedChangeListener(this);
        mIvShowRank.setOnCheckedChangeListener(this);
        mIvShowRoom.setOnCheckedChangeListener(this);
        mIvLookHome.setOnCheckedChangeListener(this);
        mIvChat.setOnCheckedChangeListener(this);

        if (mTvSayHello != null){
            ExtKt.onClick(mTvSayHello, 1000, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    HnEditSayHelloActivity.Companion.actionStart(HnSettingActivity.this);
                    return null;
                }
            });
        }
    }


    @Override
    protected void onResume() {
        super.onResume();
        setState();
    }

    private void setState() {
        if (HnUserControl.getInstance().isHavePhone() && HnUserControl.getInstance().getPhone().length() > 7) {
            StringBuilder sb = new StringBuilder(HnUserControl.getInstance().getPhone());
            sb.replace(3, 7, "****");
            mTvPhone.setText(sb.toString());
        }

        //'Y(审核通过)', 'N(没有提交)', 'C(审核中)', 'R(被拒绝)'
        HnLoginModel.DBean userInfo = HnUserControl.getInstance().getUserInfo();
        if (userInfo == null) {
            mTvRealName.setText(R.string.uncertificated);

            mSbSayHello.setChecked(false);
            mIvShowRank.setChecked(false);
            mIvShowRoom.setChecked(false);
            mIvInRoom.setChecked(false);
            mIvLookHome.setChecked(false);
            mIvChat.setChecked(false);
            mTvSayHello.setText("");
            mTvPassword.setText("");
        } else {
            if ("Y".equals(userInfo.getUser_certification_flg())) {
                mTvRealName.setText(R.string.authenticated);
            } else if ("R".equals(userInfo.getUser_certification_flg())) {
                mTvRealName.setText(R.string.no_pass);
            } else if ("C".equals(userInfo.getUser_certification_flg())) {
                mTvRealName.setText(R.string.under_review);
            } else {
                mTvRealName.setText(R.string.uncertificated);
            }


            if ("Y".equals(userInfo.getSay_hi_open_flg())){
                mSbSayHello.setChecked(true);
            }else {
                mSbSayHello.setChecked(false);
            }

            if (!TextUtils.isEmpty(userInfo.getSay_hi_content())){
//                mTvSayHello.setText(HnUserControl.getInstance().getUserInfo().getSay_hi_content());
                mTvSayHello.setText("");
            }else {
                mTvSayHello.setText("");
            }

            if ("Y".equals(userInfo.getUser_rank_show_flg())) {
                mIvShowRank.setChecked(true);
            } else {
                mIvShowRank.setChecked(false);
            }

            if ("Y".equals(userInfo.getUser_enter_room_show_flg())) {
                mIvShowRoom.setChecked(true);
            } else {
                mIvShowRoom.setChecked(false);
            }
            if ("Y".equals(userInfo.getUser_enter_room_info_show_flg())) {
                mIvInRoom.setChecked(true);
            } else {
                mIvInRoom.setChecked(false);
            }
            if ("Y".equals(userInfo.getUser_scan_profile_notice_flg())) {
                mIvLookHome.setChecked(true);
            } else {
                mIvLookHome.setChecked(false);
            }

            if ("Y".equals(userInfo.getUser_get_stranger_msg_flg())) {
                mIvChat.setChecked(true);
            } else {
                mIvChat.setChecked(false);
            }

            if ("Y".equals(userInfo.getHas_password())) {
                mTvPassword.setText("已设置");
            } else {
                mTvPassword.setText("未设置");
            }
        }

    }

    /**
     * 获取App的缓存大小
     */
    public void getAppCache() {
        Observable.create(new ObservableOnSubscribe<String>() {
            @Override
            public void subscribe(ObservableEmitter<String> e) throws Exception {
                HnLogUtils.e("","HnSettingActivity：threadName:" + Thread.currentThread().getName());
                String value = cacheSize();
                if (TextUtils.isEmpty(value)){
                    value = "";
                }
                e.onNext(value);
                e.onComplete();
            }
        })
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(result -> {
                    HnLogUtils.e("","HnSettingActivity：threadName:" + Thread.currentThread().getName());
                    if (mTvClearCache != null) mTvClearCache.setText(result);
                });
    }

    /**
     * 计算缓存
     */
    public String cacheSize() {
        if (isFinishing() || mHnCacheDealUtils == null) return "0M";
        return mHnCacheDealUtils.getCacheSize();
    }

    @OnClick({R.id.mTvPhone, R.id.mTvRealName, R.id.mTvBlackList, R.id.mTvClearMsg, R.id.mTvClearCache,
            R.id.mTvAbout, R.id.mTvTeenager,R.id.mTvPassword,R.id.mTvPermissionSet,R.id.mTvNoticePermissionSet,
            R.id.mTvUpdata, R.id.mTvLogout, R.id.mRlCancelAccount,R.id.mTvPermissionOpen, R.id.accountList})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.accountList:
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    CommDialog.newInstance(HnSettingActivity.this).setClickListen(new CommDialog.OneSelDialog() {
                                @Override
                                public void sureClick() {

                                }
                            })
                            .setContent(HnUiUtils.getString(R.string.please_exit_room)).show();
                    return;
                }
                Router.Companion.openScene(this, RoutePath.accountList, null);
                break;
            case R.id.mTvPermissionOpen:
               openActivity( TxMessagePermissionSettingActivity.class);
                break;
            case R.id.mTvNoticePermissionSet:
                openActivity(TxNotificationPermissionSetActivity.class);
                break;
            case R.id.mTvPermissionSet:
                openActivity(HnPermissionSetActivity.class);
                break;
            case R.id.mTvPassword:
                if (HnUserControl.getInstance().havePassword()){
                    openActivity(HnUserSettingPwdUpdateActivity.class);
                }else {
                    openActivity(HnUserSettingPwdSettingActivity.class);
                }
                break;
            case R.id.mTvTeenager:
                HnTeenagersNotOpenHintActivity.luncher(this, "Y".equals(HnUserControl.getInstance().getUserInfo().getUser_teenagers_flg()) ? false : true);
                break;
            case R.id.mRlCancelAccount:
                openActivity(HnCancelAccountActivity.class);
                break;
            case R.id.mTvPhone:
                if (HnUserControl.getInstance().isHavePhone()) {
                    openActivity(HnHavePhoneActivity.class);
                } else {
                    HnBindPhoneHintActivity.luncher(this, "-1", true);
                }
                break;
            case R.id.mTvRealName:
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                        "R".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                        "C".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg())) {
                    openActivity(HnRealNameStateActivity.class);
                } else {
                    openActivity(HnRealNameActivity.class);
                }
                break;
            case R.id.mTvBlackList:
                openActivity(HnBlackListActivity.class);
                break;
            case R.id.mTvClearMsg:
                CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {
                    }

                    @Override
                    public void rightClick() {
                        EventBus.getDefault().post(new EventBusBean(-1, HnConstants.EventBus.Msg_Clear_UnRead, "delete"));
                    }
                })
                        .setContent(HnUiUtils.getString(R.string.sure_clear_private_msg)).showDialog();

                break;
            case R.id.mTvClearCache:
                cleanCache();
                break;

            case R.id.mTvAbout:
                openActivity(HnAboutUsActivity.class);
                break;
            case R.id.mTvUpdata:
                HnAppConfigUtil.getConfig();
                HnAppConfigUtil.setOnConfigListener(new HnAppConfigUtil.OnConfigListener() {
                    @Override
                    public void onSuccess() {
                        if (isFinishing()) return;
                        HnAppConfigUtil.removeOnConfigListener();

                        showUpdataAppDialog(HnAppConfigUtil.getmConfihBean());
                    }

                    @Override
                    public void onError(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnAppConfigUtil.removeOnConfigListener();

                       HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.now_version_is_new));
                    }
                });


                break;
            case R.id.mTvLogout:
                if ( Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    CommDialog.newInstance(HnSettingActivity.this).setClickListen(new CommDialog.OneSelDialog() {
                        @Override
                        public void sureClick() {

                        }
                    })
                            .setContent(HnUiUtils.getString(R.string.please_exit_room)).show();
                    return;
                }
                if (HnUserControl.getInstance().isTouristUser()) {
                    CommDialog.newInstance(HnSettingActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {
                            mEditBiz.logout();
                            showDoing("", null);
                        }

                        @Override
                        public void rightClick() {
                            HnBindPhoneHintActivity.luncher(HnSettingActivity.this, "-1", true);
                        }
                    }).setRightText(HnUiUtils.getString(R.string.to_bind_phone))
                            .setLeftText("确定退出").setCancleShow(true)
                            .setContent(String.format("当前为游客模式登录，请绑定手机号以防账号丢失，账号内的%1$s，%2$s，%3$s可能无法找回！",
                                    HnAppConfigUtil.getCoinName(), HnAppConfigUtil.getDiamondName(), HnAppConfigUtil.getDotName())).show();
                    return;
                }

                if (isFinishing()) {
                    return;
                }
                CommDialog.newInstance(HnSettingActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {
                    }

                    @Override
                    public void rightClick() {
                        mEditBiz.logout();
                        showDoing("", null);

                    }
                })
                        .setContent(HnUiUtils.getString(R.string.sure_logiut)).show();
                break;
        }
    }

    private void showUpdataAppDialog(HnConfigModel.DBean mDBean) {

        if (mDBean != null && mDBean.getVersion() != null) {
            try {
                if (mDBean.getVersion().getApp_version_code() > 0) {
                    if (BuildConfig.VERSION_CODE < mDBean.getVersion().getApp_version_code()) {
                        if (isFinishing()) return;
                        HnUploadAppDialog mHnUploadAppDialog = HnUploadAppDialog.newInstance(mDBean.getVersion().getApp_version_download_url(),
                                mDBean.getVersion().getApp_version_name(),
                                mDBean.getVersion().getApp_version_is_force(),
                                mDBean.getVersion().getApp_version_content());
                        mHnUploadAppDialog.show(getFragmentManager(), "HnUploadAppDialog");
                    } else {
                      HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.now_version_is_new));
                    }
                } else {
                  HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.now_version_is_new));
                }
            } catch (Exception e) {
            }
        } else {
          HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.now_version_is_new));
        }
    }

    /**
     * 清除缓存
     */
    public void cleanCache() {
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {
            }

            @Override
            public void rightClick() {
                if (mHnCacheDealUtils != null) mHnCacheDealUtils.clearCache();
                if (mTvClearCache != null) mTvClearCache.setText("0M");
                setTipDialog(HnUiUtils.getString(R.string.clear_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            }
        })
                .setContent(HnUiUtils.getString(R.string.sure_clear_cache)).showDialog();

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String flg, Object obj) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (mEditBiz.EditSayHiFlg.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_get_stranger_msg_flg(flg);

        } else if (mEditBiz.EditSayHelloFlg.equals(type)){
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setSay_hi_open_flg(flg);
            mSbSayHello.setEnabled(true);
        } else if (mEditBiz.EditRankFlg.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_rank_show_flg(flg);
            mIvShowRank.setEnabled(true);
        } else if (mEditBiz.EditRoomFlg.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_enter_room_show_flg(flg);
            mIvShowRoom.setEnabled(true);
        } else if (mEditBiz.EditRoomInFlg.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_enter_room_info_show_flg(flg);
            mIvInRoom.setEnabled(true);
        } else if (mEditBiz.EditLookUserHomeFlg.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_scan_profile_notice_flg(flg);
            mIvLookHome.setEnabled(true);
        }
        else if (mEditBiz.EditStrangeMessageFlg.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_get_stranger_msg_flg(flg);
            mIvChat.setEnabled(true);
        } else if (mEditBiz.LOGOUT.equals(type)) {

            TCLoginMgr.getInstance().imLogout();
            HnConstants.clearCacheData();
            openActivity(HnLoginActivity.class);
            HnAppManager.getInstance().finishActivity(HnMainActivity.class);

            finish();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (mEditBiz.EditSayHiFlg.equals(type) || mEditBiz.EditRankFlg.equals(type)
                || mEditBiz.EditRoomFlg.equals(type) || mEditBiz.EditRoomInFlg.equals(type)
                || mEditBiz.EditLookUserHomeFlg.equals(type) || mEditBiz.EditSayHelloFlg.equals(type)) {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
            mIvInRoom.setEnabled(true);
            mIvShowRoom.setEnabled(true);
            mIvShowRank.setEnabled(true);
            mSbSayHello.setEnabled(true);
            mIvLookHome.setEnabled(true);
            mIvChat.setEnabled(true);
            if (mEditBiz.EditRankFlg.equals(type)) {
                mIvShowRank.setOnCheckedChangeListener(null);
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_rank_show_flg())) {
                    mIvShowRank.setChecked(true);
                } else {
                    mIvShowRank.setChecked(false);
                }
                mIvShowRank.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (mIvShowRank != null)
                            mIvShowRank.setOnCheckedChangeListener(HnSettingActivity.this);
                    }
                }, 1000);
            }
            if (mEditBiz.EditRoomInFlg.equals(type)) {
                mIvInRoom.setOnCheckedChangeListener(null);
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_enter_room_info_show_flg())) {
                    mIvInRoom.setChecked(true);
                } else {
                    mIvInRoom.setChecked(false);
                }
                mIvInRoom.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (mIvInRoom != null)
                            mIvInRoom.setOnCheckedChangeListener(HnSettingActivity.this);
                    }
                }, 1000);
            } else if (mEditBiz.EditSayHiFlg.equals(type)) {

            } else if (mEditBiz.EditSayHelloFlg.equals(type)) {
                mSbSayHello.setOnCheckedChangeListener(null);
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getSay_hi_open_flg())) {
                    mSbSayHello.setChecked(true);
                } else {
                    mSbSayHello.setChecked(false);
                }
                mSbSayHello.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (mSbSayHello != null)
                            mSbSayHello.setOnCheckedChangeListener(HnSettingActivity.this);
                    }
                }, 1000);
            } else if (mEditBiz.EditLookUserHomeFlg.equals(type)) {
                mIvLookHome.setOnCheckedChangeListener(null);
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_scan_profile_notice_flg())) {
                    mIvLookHome.setChecked(true);
                } else {
                    mIvLookHome.setChecked(false);
                }
                mIvLookHome.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (mIvLookHome != null)
                            mIvLookHome.setOnCheckedChangeListener(HnSettingActivity.this);
                    }
                }, 1000);
            }else if (mEditBiz.EditStrangeMessageFlg.equals(type)) {
                mIvChat.setOnCheckedChangeListener(null);
                if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_get_stranger_msg_flg())) {
                    mIvChat.setChecked(true);
                } else {
                    mIvChat.setChecked(false);
                }
                mIvChat.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (mIvChat != null)
                            mIvChat.setOnCheckedChangeListener(HnSettingActivity.this);
                    }
                }, 1000);
            }
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnLogUtils.e("","HnSettingActivity，onDestroy");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && data != null) {
            if (mTvSayHello != null) {
                String intro = data.getStringExtra("intro");
                if (HnUserControl.getInstance().getUserInfo() != null){
                    HnUserControl.getInstance().getUserInfo().setSay_hi_content(intro);
//                    mTvSayHello.setText( HnUserControl.getInstance().getUserInfo().getSay_hi_content() + "");
                    mTvSayHello.setText("");
                }
            }
        }
    }

    @Override
    public void onCheckedChanged(SwitchButton view, boolean isChecked) {
        switch (view.getId()) {

            case R.id.mSbSayHello:
                if (HnUserControl.getInstance().getUserInfo() == null || "N".equals(HnUserControl.getInstance().getUserInfo().getSay_hi_open_flg())) {
                    mSbSayHello.setEnabled(false);
                    mEditBiz.editUserSayHelloFlg("Y");
                } else if ("Y".equals(HnUserControl.getInstance().getUserInfo().getSay_hi_open_flg())) {
                    mSbSayHello.setEnabled(false);
                    mEditBiz.editUserSayHelloFlg("N");
                }

                break;

            case R.id.mIvShowRank:
                if (HnUserControl.getInstance().getUserInfo() == null || "N".equals(HnUserControl.getInstance().getUserInfo().getUser_rank_show_flg())) {
                    mIvShowRank.setEnabled(false);
                    mEditBiz.editUserRankFlg("Y");
                } else if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_rank_show_flg())) {
                    mIvShowRank.setEnabled(false);
                    mEditBiz.editUserRankFlg("N");
                }
                break;
            case R.id.mIvShowRoom:
                if (HnUserControl.getInstance().getUserInfo() == null || "N".equals(HnUserControl.getInstance().getUserInfo().getUser_enter_room_show_flg())) {
                    mIvShowRoom.setEnabled(false);
                    mEditBiz.editUserRoomFlg("Y");
                } else if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_enter_room_show_flg())) {
                    mIvShowRoom.setEnabled(false);
                    mEditBiz.editUserRoomFlg("N");
                }
                break;
            case R.id.mIvInRoom:
                if (HnUserControl.getInstance().getUserInfo() == null || "N".equals(HnUserControl.getInstance().getUserInfo().getUser_enter_room_info_show_flg())) {
                    mIvInRoom.setEnabled(false);
                    mEditBiz.editUserRoomInFlg("Y");
                } else if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_enter_room_info_show_flg())) {
                    mIvInRoom.setEnabled(false);
                    mEditBiz.editUserRoomInFlg("N");
                }
                break;
            case R.id.mIvLookHome:
                if (HnUserControl.getInstance().getUserInfo() == null || "N".equals(HnUserControl.getInstance().getUserInfo().getUser_scan_profile_notice_flg())) {
                    mIvLookHome.setEnabled(false);
                    mEditBiz.editUserLookUserHomeFlg("Y");
                } else if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_scan_profile_notice_flg())) {
                    mIvLookHome.setEnabled(false);
                    mEditBiz.editUserLookUserHomeFlg("N");
                }
                break;
            case R.id.mIvChat:
                if (HnUserControl.getInstance().getUserInfo() == null || "N".equals(HnUserControl.getInstance().getUserInfo().getUser_get_stranger_msg_flg())) {
                    mIvChat.setEnabled(false);
                    mEditBiz.editStrangeMessageFlg("Y");
                } else if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_get_stranger_msg_flg())) {
                    mIvChat.setEnabled(false);
                    mEditBiz.editStrangeMessageFlg("N");
                }
                break;
        }
    }
}
