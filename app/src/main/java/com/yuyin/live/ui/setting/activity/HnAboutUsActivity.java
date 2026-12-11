package com.yuyin.live.ui.setting.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.fresco.FrescoImageView;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.model.HnAboutUsModel;
import com.hn.library.im.HnImInit;
import com.hn.library.im.TCLoginMgr;
import com.yuramax.module_debug.CacheWindowManager;
import com.yuramax.module_debug.PushWindowManager;
import com.yuramax.module_debug.TrackWindowManager;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.biz.HnEditBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.utils.HnUserUtil;
import com.zzhoujay.richtext.RichText;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
//import io.noties.markwon.Markwon;
//import io.noties.markwon.image.ImagesPlugin;
//import io.noties.markwon.image.glide.GlideImagesPlugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class HnAboutUsActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvVersions)
    TextView mTvVersions;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mIvQcode)
    FrescoImageView mIvQcode;
    @BindView(R.id.mTvQcodeHint)
    TextView mTvQcodeHint;
    @BindView(R.id.mTvPhone)
    TextView mTvPhone;
    @BindView(R.id.mTvQQ)
    TextView mTvQQ;
    @BindView(R.id.mTvWx)
    TextView mTvWx;
    @BindView(R.id.mTvEmail)
    TextView mTvEmail;
    @BindView(R.id.mTvCopyRight)
    TextView mTvCopyRight;
    @BindView(R.id.mTvCompany)
    TextView mTvCompany;
    @BindView(R.id.mIvLogo)
    FrescoImageView mIvLogo;

    @BindView(R.id.llTest)
    LinearLayout llTest;
    @BindView(R.id.mTvLogWindow)
    TextView mTvLogWindow;
    @BindView(R.id.mTvChangeUrl)
    TextView mTvChangeUrl;
    @BindView(R.id.mTvTrack)
    TextView mTvTrack;
    @BindView(R.id.llTest2)
    LinearLayout llTest2;
    @BindView(R.id.mTvCacheWindow)
    TextView mTvCacheWindow;


    @BindView(R.id.tvPlatform)
    TextView tvPlatform;

    private HnAboutUsModel.DBean mBean;

    private List<Integer> mClickList = new ArrayList<>();

    private HnEditBiz mEditBiz;


    private Html.ImageGetter imageGetter;

    @Override
    public int getContentViewId() {
        return R.layout.activity_about_us;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.about_us);
        setShowBack(true);
        setMainColorTitleBar();
        ((TextView) findViewById(R.id.mTvAppName)).setText(HnAppConfigUtil.getAppName());
        mTvVersions.setText(HnUtils.getVersionName(this));
        FrescoExtKt.setControllerDefRes(mIvLogo,R.drawable.logo);

        initListener();
//        initTest();
    }

    private void initListener() {

        if (tvPlatform != null) {
            ExtKt.onClick(tvPlatform, 1000, textView -> {
                if (HnUserControl.getInstance().getUserInfo() != null && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getAgreement_url())) {
                    HnWebActivity.luncher(this, "协议中心", HnUserControl.getInstance().getUserInfo().getAgreement_url(), HnWebActivity.Rule);
                }
                return null;
            });
        }
    }

//    private void initTest() {
//        if (mTvChangeUrl == null) return;
//        if (NetConstant.SERVER_IS_TEST){
//            mTvChangeUrl.setText("当前：测试环境");
//        }else {
//            if (NetConstant.BASE_API_SERVER.contains("v2")) {
//                mTvChangeUrl.setText("当前：线上测试环境");
//            } else {
//                mTvChangeUrl.setText("当前：正式环境");
//            }
//        }
//        if (HnUserControl.getInstance().isLogDebug()){
//            mEditBiz = new HnEditBiz(this);
//            mEditBiz.setListener(this);
//            ExtKt.visible(llTest,true);
//            ExtKt.visible(llTest2,true);
//            ExtKt.onClick(mTvLogWindow, 1000, new Function1<TextView, Unit>() {
//                @Override
//                public Unit invoke(TextView textView) {
//                    PushWindowManager.showDebugWindow(HnAboutUsActivity.this);
//                    return null;
//                }
//            });
//            ExtKt.onClick(mTvTrack, 1000, new Function1<TextView, Unit>() {
//                @Override
//                public Unit invoke(TextView textView) {
//                    TrackWindowManager.showDebugWindow(HnAboutUsActivity.this);
//                    return null;
//                }
//            });
//            ExtKt.onClick(mTvChangeUrl, 1000, new Function1<TextView, Unit>() {
//                @Override
//                public Unit invoke(TextView textView) {
//                    if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
//                        CommDialog.newInstance(HnAboutUsActivity.this).setClickListen(new CommDialog.OneSelDialog() {
//                            @Override
//                            public void sureClick() {
//
//                            }
//                        })
//                                .setContent(HnUiUtils.getString(R.string.please_exit_room)).show();
//                        return null;
//                    }
//                    if (HnUserControl.getInstance().isTouristUser()) {
//                        CommDialog.newInstance(HnAboutUsActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
//                            @Override
//                            public void leftClick() {
//                                mEditBiz.logout();
//                                showDoing("", null);
//                            }
//
//                            @Override
//                            public void rightClick() {
//                                HnBindPhoneHintActivity.luncher(HnAboutUsActivity.this, "-1", true);
//                            }
//                        }).setRightText(HnUiUtils.getString(R.string.to_bind_phone))
//                                .setLeftText("确定退出").setCancleShow(true)
//                                .setContent(String.format("当前为游客模式登录，请绑定手机号以防账号丢失，账号内的%1$s，%2$s，%3$s可能无法找回！",
//                                        HnAppConfigUtil.getCoinName(), HnAppConfigUtil.getDiamondName(), HnAppConfigUtil.getDotName())).show();
//                        return null;
//                    }
//                    mEditBiz.logout();
//                    showDoing("", null);
//                    return null;
//                }
//            });
//            ExtKt.onClick(mTvCacheWindow, 1000, new Function1<TextView, Unit>() {
//                @Override
//                public Unit invoke(TextView textView) {
//                    CacheWindowManager.showDebugWindow(HnAboutUsActivity.this);
//                    return null;
//                }
//            });
//        }else {
//            ExtKt.visible(llTest,false);
//            ExtKt.visible(llTest2,false);
//        }
//    }

    @Override
    public void getInitData() {
        getMessage();
    }

    /**
     */
    private void getMessage() {
        OkGo.<HnAboutUsModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_ABOUTUS))
                .execute(new JsonCallback<HnAboutUsModel>() {
                    @Override
                    public void onRequestSuccess(HnAboutUsModel model, String response) {
                        if (isFinishing()) return;
                        setMessage(model.getD());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast( msg);
                    }
                });
    }

    private void setMessage(HnAboutUsModel.DBean message) {
        if (message == null) {
            mTvQcodeHint.setVisibility(View.GONE);
            mIvQcode.setVisibility(View.GONE);
            return;
        }
        mBean = message;
        if (TextUtils.isEmpty(message.getQrcode_image())) {
            mTvQcodeHint.setVisibility(View.GONE);
            mIvQcode.setVisibility(View.GONE);
        } else {
            mTvQcodeHint.setVisibility(View.VISIBLE);
            mIvQcode.setVisibility(View.VISIBLE);
        }

        mTvHint.setText(message.getSlogan());
        FrescoExtKt.setControllerDefUrl(mIvQcode, message.getQrcode_image());
        mTvQcodeHint.setText(message.getQrcode_remark());
        mTvPhone.setText(message.getService_phone());
        mTvQQ.setText(message.getService_qq());
        mTvWx.setText(message.getService_wechat());
        mTvEmail.setText(message.getService_email());

        mTvCopyRight.setText(message.getCopyright_first());
        mTvCompany.setText(message.getCopyright_second());

    }


    @OnClick({R.id.mTvPhone, R.id.mTvQQ, R.id.mTvWx, R.id.mTvEmail,R.id.mTvVersions})
    public void onViewClicked(View view) {
        if (mBean == null) return;
        switch (view.getId()) {

            case R.id.mTvPhone:
                if (!TextUtils.isEmpty(mBean.getService_phone())) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + mBean.getService_phone()));
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                    } catch (Exception e) {
                    }
                }
                break;
            case R.id.mTvQQ:

                if (!TextUtils.isEmpty(mBean.getService_qq())) {
                    HnUserUtil.copy(mBean.getService_qq(), this);
                }

                break;
            case R.id.mTvWx:
                if (!TextUtils.isEmpty(mBean.getService_wechat())) {
                    HnUserUtil.copy(mBean.getService_wechat(), this);
                }
                break;
            case R.id.mTvEmail:
                if (!TextUtils.isEmpty(mBean.getService_email())) {
                    HnUserUtil.copy(mBean.getService_email(), this);
                }
                break;
            case R.id.mTvVersions:
                if (mClickList != null){
                    if (mClickList.size() > 20){
                        boolean aBoolean = HnPrefUtils.getBoolean(HnConstants.Setting.IS_TEST_SERER, false);
                        HnPrefUtils.setBoolean(HnConstants.Setting.IS_TEST_SERER,!aBoolean);
                        if (!aBoolean){
                            HnToastUtils.showCenterToast("已切换到测试服");
                        }else {
                            HnToastUtils.showCenterToast("已切换到正式服");
                        }
                    }else {
                        mClickList.add(0);
                    }
                }
                break;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        done();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mEditBiz == null) return;
        if (mEditBiz.LOGOUT.equals(type)) {
            HnAppManager.getInstance().finishActivity(HnSettingActivity.class);
            HnAppManager.getInstance().finishActivity(HnMainActivity.class);
            done();
            HnToastUtils.showCenterToast("退出登录成功");
            TCLoginMgr.getInstance().imLogout();
            HnConstants.clearCacheData();
            NetConstant.SERVER_IS_TEST = !NetConstant.SERVER_IS_TEST;
            Hawk.put(HnConstants.SysDevInfo.SYS_DEV_INFO,NetConstant.SERVER_IS_TEST);

            HnImInit.start(HnAboutUsActivity.this.getApplicationContext());
            openActivity(HnLoginActivity.class);
            finish();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        HnToastUtils.showCenterToast(msg);
    }
}
