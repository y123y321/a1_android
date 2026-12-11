package com.yuyin.live.ui.setting.activity;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.core.app.ActivityCompat;

import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.aliyunface.api.ZIMCallback;
import com.aliyun.aliyunface.api.ZIMFacade;
import com.aliyun.aliyunface.api.ZIMFacadeBuilder;
import com.aliyun.aliyunface.api.ZIMResponse;
import com.control.TxPictureSelectControl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.tab.CommonTabLayout;
import com.hn.library.tab.entity.TabEntity;
import com.hn.library.tab.listener.CustomTabEntity;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnEditText;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnAliMetaInfoModel;
import com.reslibrarytwo.model.HnAliResultModel;
import com.reslibrarytwo.model.HnRealNameAliMsgModel;
import com.reslibrarytwo.model.HnTencentUserInfoModel;
//import com.webank.facelight.api.WbCloudFaceContant;
//import com.webank.facelight.api.WbCloudFaceVerifySdk;
//import com.webank.facelight.api.listeners.WbCloudFaceVerifyLoginListener;
//import com.webank.facelight.api.listeners.WbCloudFaceVerifyResultListener;
//import com.webank.facelight.api.result.WbFaceError;
//import com.webank.facelight.api.result.WbFaceVerifyResult;
//import com.webank.facelight.process.FaceVerifyStatus;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.HnApplication;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.skillauth.activity.HnSkillAuthChooseSkillActivity;

import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/**
 */
@Route(path = "/main/HnRealNameActivity", group = "app")
public class HnRealNameActivity extends BaseActivity {
    private final String FrontImage = "FrontImage";
    private final String ReverseImage = "ReverseImage";
    private final String HandImage = "HandImage";
    private String mUploadType;

    @BindView(R.id.mEtName)
    HnEditText mEtName;
    @BindView(R.id.mEtCard)
    HnEditText mEtCard;
    @BindView(R.id.mIvFront)
    FrescoImageView mIvFront;
    @BindView(R.id.mIvReverse)
    FrescoImageView mIvReverse;
    @BindView(R.id.mIvHand)
    FrescoImageView mIvHand;
    @BindView(R.id.mIvHandHint)
    FrescoImageView mIvHandHint;
    @BindView(R.id.mTvRule)
    TextView mTvRule;
    @BindView(R.id.mCbAgree)
    CheckBox mCbAgree;

    @BindView(R.id.mSlidTab)
    CommonTabLayout mSlidTab;
    @BindView(R.id.mLlImage)
    LinearLayout mLlImage;
    @BindView(R.id.mSpaceEmpty)
    Space mSpaceEmpty;
    @BindView(R.id.llRealNameHead)
    LinearLayout llRealNameHead;
    @BindView(R.id.mTvCommit)
    TextView mTvCommit;

    private String mFrontUrl, mReverseUrl, mHandUrl;
    private ArrayList<CustomTabEntity> mTabEntities = new ArrayList<>();
    private boolean mSelectZfb = true;
    private String mVerifyBizCode;
    private boolean mWaitForResult = false;
    private String mOrderId, mCertifyId;
    private boolean mApplySkill = false;

    public static void luncher(Context activity, boolean applySkill) {
        activity.startActivity(new Intent(activity, HnRealNameActivity.class).putExtra("applySkill", applySkill));
    }

    public static void actionStart(Context activity, boolean applySkill, String trackConst) {
        activity.startActivity(
                new Intent(activity, HnRealNameActivity.class)
                        .putExtra("applySkill", applySkill)
                        .putExtra("trackConst", trackConst)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_real_name;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        ((TextView) findViewById(R.id.tvRealNameRemark)).setText(getString(R.string.realname_remark, HnAppConfigUtil.getAppName()));
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        mApplySkill = getIntent().getBooleanExtra("applySkill", false);

        setTitle(R.string.real_name_authentication);

        if (mApplySkill && !TextUtils.isEmpty(getIntent().getStringExtra("trackConst"))) {
            HnTracking.INSTANCE.onPageStart(getIntent().getStringExtra("trackConst"), HnTracking.INSTANCE.getRandomStr());
        }

        setShowBack(true);
        FrescoExtKt.setControllerDefRes(mIvHandHint, R.drawable.icon_realname_type);
        ChatUiUtils.saveKeyboardHeight(this);

        mTabEntities.add(new TabEntity("快捷认证"));
        mTabEntities.add(new TabEntity("人工认证"));
        mSlidTab.setTabData(mTabEntities);

        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                mSelectZfb = position == 0;
                setRealNameChange();
            }

            @Override
            public void onTabReselect(int position) {
                mSelectZfb = position == 0;
                setRealNameChange();
            }
        });
        setRealNameChange();
    }


    private void setRealNameChange() {
        try {
            if (mSelectZfb) {
                mLlImage.setVisibility(View.GONE);
                mSpaceEmpty.setVisibility(View.VISIBLE);
                llRealNameHead.setVisibility(View.VISIBLE);
                mTvCommit.setText("同意授权并继续");
                for (int i = 0; i < mTabEntities.size(); i++) {
                    if (i == 0) {
                        setTabTextStateTitle(0, true);
                    } else {
                        setTabTextStateTitle(i, false);
                    }
                }

            } else {
                mTvCommit.setText("提交");
                mLlImage.setVisibility(View.VISIBLE);
                mSpaceEmpty.setVisibility(View.GONE);
                llRealNameHead.setVisibility(View.GONE);
                for (int i = 0; i < mTabEntities.size(); i++) {
                    if (i == 1) {
                        setTabTextStateTitle(1, true);
                    } else {
                        setTabTextStateTitle(i, false);
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        titleView.setTextSize(isCheck ? 16 : 14);
        titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
    }

    @Override
    public void getInitData() {
        HnUpLoadPhotoControl.setUpStutaListener(new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(final String key, Object token, int type) {
                if (isFinishing()) return;
                done();
                if (FrontImage.equals(mUploadType)) {
                    mFrontUrl = key;
                    FrescoExtKt.setControllerDefUrl(mIvFront, key);
                    mIvFront.setVisibility(View.VISIBLE);
                } else if (ReverseImage.equals(mUploadType)) {
                    mReverseUrl = key;
                    FrescoExtKt.setControllerDefUrl(mIvReverse, key);
                    mIvReverse.setVisibility(View.VISIBLE);
                } else if (HandImage.equals(mUploadType)) {
                    mHandUrl = key;
                    FrescoExtKt.setControllerDefUrl(mIvHand, key);
                    mIvHand.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg) {
                if (isFinishing()) return;
                HnToastUtils.showCenterToast(msg);
                done();
            }
        });

    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }


    @OnClick({R.id.mRlFront, R.id.mRlReverse, R.id.mRlHand, R.id.mTvCommit, R.id.mTvRule})
    public void onViewClicked(View view) {
        switch (view.getId()) {

            case R.id.mTvRule:
                HnWebActivity.luncher(this, "实名认证协议", HnUrl.RULE_REALNAME, HnWebActivity.Rule);
                break;
            case R.id.mRlFront:
                mUploadType = FrontImage;
                checkPermission();
                break;
            case R.id.mRlReverse:
                mUploadType = ReverseImage;
                checkPermission();
                break;
            case R.id.mRlHand:
                mUploadType = HandImage;
                checkPermission();
                break;
            case R.id.mTvCommit:
                if (mEtCard == null) {
                    return;
                }
                if (!mCbAgree.isChecked()) {
                    HnToastUtils.showCenterToast(R.string.please_agree_real_name_rule);
                    return;
                }
                if (TextUtils.isEmpty(mEtName.getText().toString().trim())) {
                    HnToastUtils.showCenterToast(R.string.please_input_your_real_name);
                    return;
                }
                if (TextUtils.isEmpty(mEtCard.getText().toString().trim())) {
                    HnToastUtils.showCenterToast(R.string.please_input_your_card_id);
                    return;
                }
                if (mEtCard.getText().toString().trim().length() != 15
                        && mEtCard.getText().toString().trim().length() != 18) {
                    HnToastUtils.showCenterToast("请填写15位或者18位的身份证号码~");
                    return;
                }
                if (mSelectZfb) {
                    if (!showCanClickTouch()) return;
//                    if (!HnIsInstallThirdAppUtil.checkAliPayInstalled(this)) {
//                        HnToastUtils.showCenterToast( "请先安装支付宝客户端");
//                        return;
//                    }

                    getAliMetaInfo(mEtName.getText().toString().trim(), mEtCard.getText().toString().trim());
//                    getTencentUserInfo(mEtCard.getText().toString().trim(),mEtName.getText().toString().trim());
                    return;
                }
                if (TextUtils.isEmpty(mFrontUrl) || TextUtils.isEmpty(mReverseUrl)) {
                    HnToastUtils.showCenterToast(R.string.upload_card_image);
                    return;
                }
                if (TextUtils.isEmpty(mHandUrl)) {
                    HnToastUtils.showCenterToast(R.string.upload_hand_card_image);
                    return;
                }
                applyRealName(mEtName.getText().toString().trim(), mEtCard.getText().toString().trim(), mFrontUrl, mReverseUrl, mHandUrl);
                break;
        }
    }

    private void checkRealNamePermission() {
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.LOLLIPOP) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                initPermissions();
            } else {

            }
        }
    }

    private void initPermissions() {
        RxPermissions rxPermissions = new RxPermissions(this);
        rxPermissions.request(
                Manifest.permission.CAMERA,
                Manifest.permission.WRITE_EXTERNAL_STORAGE)
                .subscribe(new Consumer<Boolean>() {
                    @Override
                    public void accept(Boolean aBoolean) throws Exception {
                        if (aBoolean) {

                        }
                    }
                });
    }

    private void checkPermission() {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                TxPictureSelectControl.getInstance().selectPictureImage(HnRealNameActivity.this, false, true, true, false,
                        new OnResultCallbackSingleListener() {
                            @Override
                            public void onResult(LocalMedia result) {
                                if (!TextUtils.isEmpty(result.getCompressPath())) {
                                    showDoing("", null);

                                    HnUpLoadPhotoControl.getTenSign(result.getCompressPath(), HnUpLoadPhotoControl.UploadImage);
                                }
                            }

                            @Override
                            public void onCancel() {

                            }
                        });

            }

            @Override
            public void onDenied(String message) {
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnRealNameActivity.this, message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);
    }



    public void applyRealName(String realname, String number, String front_img, String back_img, String user_img) {
        HnHashMap param = new HnHashMap();
        param.put("realname", realname);
        param.put("number", number);
        param.put("front_img", front_img);
        param.put("back_img", back_img);
        param.put("user_img", user_img);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_ADDCENTIFICATION))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        setTipDialog(HnUiUtils.getString(R.string.apply_success_please_wait), HnTipDialog.Builder.ICON_TYPE_SUCCESS,
                                () -> {
                                    applySuccessToNextActivity();
                                });
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);

                    }
                });
    }

    public void uploadTencentPassInfo() {
        showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.REAL_NAME_TENCENT_INFO_RESULT))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
//                        HnLogUtils.e("","腾讯云刷脸认证：uploadTencentPassInfo 认证成功！" );
                        HnToastUtils.showCenterToast("腾讯实名认证：认证成功！");
                        order_id = "";
                        applySuccessToNextActivityNew();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
//                        HnLogUtils.e("","腾讯云刷脸认证：uploadTencentPassInfo error：" + msg );
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    private void applySuccessToNextActivityNew() {
        if (isFinishing()) return;
        if (HnUserControl.getInstance().getUserInfo() != null) {
            HnUserControl.getInstance().getUserInfo().setUser_certification_flg("Y");
        }
        if (mApplySkill) {
            HnSkillAuthChooseSkillActivity.actionStart(this, HnTrackingConstant.Companion.getSKILL_APPLY_SELECT_SKILLS());
        } else {
            openActivity(HnRealNameStateActivity.class);
        }
        finish();
    }

    private Bundle getDefaultFaceConfig() {
        Bundle bundle = new Bundle();
//        bundle.putBoolean(WbCloudFaceContant.SHOW_SUCCESS_PAGE, true);//是否展示刷脸成功页面，默认不展示
//        bundle.putBoolean(WbCloudFaceContant.SHOW_FAIL_PAGE, true);//是否展示刷脸失败页面，默认不展示
//        //颜色设置,sdk内置黑色和白色两种模式，默认黑色
//        //如果客户想定制自己的皮肤，可以传入WbCloudFaceContant.CUSTOM模式,此时可以配置ui里各种元素的色值
//        //定制详情参考app/res/colors.xml文件里各个参数
//        bundle.putString(WbCloudFaceContant.COLOR_MODE, WbCloudFaceContant.WHITE);
//        bundle.putBoolean(WbCloudFaceContant.VIDEO_UPLOAD, false);//是否需要录制上传视频 默认需要
//        bundle.putBoolean(WbCloudFaceContant.IS_DETECT_CLOSE_EYES, true);//是否开启闭眼检测，默认不开启
//        bundle.putBoolean(WbCloudFaceContant.PLAY_VOICE, true);//是否播放提示音，默认播放
//        //设置选择的比对类型  默认为公安网纹图片对比
//        //公安网纹图片比对 WbCloudFaceContant.ID_CRAD
//        //仅活体检测  WbCloudFaceContant.NONE
//        //默认公安网纹图片比对
//        bundle.putString(WbCloudFaceContant.COMPARE_TYPE, WbCloudFaceContant.ID_CARD);
//        //sdk log开关，默认关闭，debug调试sdk问题的时候可以打开
//        //【特别注意】上线前请务必关闭sdk log开关！！！
//        bundle.putBoolean(WbCloudFaceContant.IS_ENABLE_LOG, false);
        return bundle;
    }

    private void getAliMetaInfo(String realname, String number) {
        try {
            showDoing("", null);
            if (!HnApplication.aliFaceInitStatus) {
                ZIMFacade.install(this);
                HnApplication.aliFaceInitStatus = true;
            }
            String metaInfos = ZIMFacade.getMetaInfos(this);
            OkGo.<HnAliMetaInfoModel>post(NetConstant.setHttpUrl(HnUrl.ALI_CERTIFYCATION_INIT))
                    .params("realname", realname)
                    .params("number", number)
                    .params("mate_info", metaInfos)
                    .isMultipart(true)
                    .execute(new JsonCallback<HnAliMetaInfoModel>() {
                        @Override
                        public void onRequestSuccess(HnAliMetaInfoModel model, String response) {
                            if (isFinishing()) return;
                            done();
                            if (model != null && model.getD() != null) {
                                Observable.just(model.getD())
                                        .subscribeOn(Schedulers.io())
                                        .observeOn(Schedulers.io())
                                        .subscribe(aVoid -> {
                                            if (isFinishing()) return;
                                            try {
                                                ZIMFacade zimFacade = ZIMFacadeBuilder.create(HnRealNameActivity.this);
                                                zimFacade.verify(model.getD().getCertify_id(), true, new ZIMCallback() {
                                                    @Override
                                                    public boolean response(ZIMResponse response) {
                                                        if (isFinishing()) return true;
                                                        setAliResultSuccess(model.getD().getCertify_id(), model.getD().getOrder_id());
//                                                if (null != response && 1000 == response.code) {
//
//                                                    // 认证成功
//                                                } else {
//                                                    // 认证失败
//                                                    HnToastUtils.showCenterToast("快捷认证失败，请使用人工认证");
//                                                }
                                                        return true;
                                                    }
                                                });
                                            }catch (Exception e){
                                                e.printStackTrace();
                                            }
                                        });

                            } else {
                                HnToastUtils.showCenterToast("快捷认证失败，请使用人工认证");
                            }
                        }

                        @Override
                        public void onRequestFailure(int errCode, String msg) {
                            if (isFinishing()) return;
                            done();
                            HnToastUtils.showCenterToast(msg);
                            order_id = "";
                        }
                    });
        } catch (Exception e) {
            done();
        }

    }

    private void setAliResultSuccess(String certify_id, String order_id) {
        OkGo.<HnAliResultModel>post(NetConstant.setHttpUrl(HnUrl.ALI_CERTIFYCATION_RESULT))
                .params("order_id", order_id)
                .params("certify_id", certify_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnAliResultModel>() {
                    @Override
                    public void onRequestSuccess(HnAliResultModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if (model != null && model.getD() != null) {
                            if ("Y".equals(model.getD().getCheck_flg())) {
                                applySuccessToNextActivityNew();
                            }
                            if (!TextUtils.isEmpty(model.getM())) {
                                HnToastUtils.showBottomToast(model.getM());
                            }
                        } else {
                            HnToastUtils.showCenterToast("快捷认证失败，请使用人工认证");
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    private String order_id;

    public void getTencentUserInfo(String id_card, String name) {
        showDoing("", null);
        OkGo.<HnTencentUserInfoModel>post(NetConstant.setHttpUrl(HnUrl.REAL_NAME_TENCENT_INFO))
                .params("id_card", id_card)
                .params("name", name)
                .isMultipart(true)
                .execute(new JsonCallback<HnTencentUserInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnTencentUserInfoModel model, String response) {
                        if (isFinishing()) return;
                        if (model.getD() != null) {
                            order_id = model.getD().getAgreementNo();
                            Bundle data = getDefaultFaceConfig();
//                            WbCloudFaceVerifySdk.InputData inputData = new WbCloudFaceVerifySdk.InputData(
//                                    model.getD().getFaceId(),
//                                    order_id,
//                                    model.getD().getOpenApiAppId(),
//                                    "1.0.0",
//                                    model.getD().getOpenApiNonce(),
//                                    HnUserControl.getInstance().getUserId(),
//                                    model.getD().getOpenApiSign(),
//                                    FaceVerifyStatus.Mode.GRADE,
//                                    model.getD().getKeyLicence());
//                            data.putSerializable(WbCloudFaceContant.INPUT_DATA, inputData);
                            HnLogUtils.e("", "腾讯云刷脸认证：HnTencentUserInfoModel：\n" + model.toString());
                            startCloudFaceVerify(data);
                        } else {
                            HnToastUtils.showCenterToast("快捷认证失败，请使用人工认证");
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showCenterToast(msg);
                        order_id = "";
                    }
                });
    }

    private void startCloudFaceVerify(Bundle data) {
//        WbCloudFaceVerifySdk.getInstance().initSdk(this, data, new WbCloudFaceVerifyLoginListener() {
//            @Override
//            public void onLoginSuccess() {
//                //登录sdk成功
//                HnLogUtils.e("","腾讯云刷脸认证：onLoginSuccess：\n");
//                done();
//                //拉起刷脸页面
//                WbCloudFaceVerifySdk.getInstance().startWbFaceVerifySdk(HnRealNameActivity.this, new WbCloudFaceVerifyResultListener() {
//                    @Override
//                    public void onFinish(WbFaceVerifyResult result) {
//                        //得到刷脸结果
//                        if (result != null){
//                            if (result.isSuccess()) {
////                                HnToastUtils.showBottomToast("认证成功");
//                                uploadTencentPassInfo();
//                            }else {
//                                WbFaceError error = result.getError();
//                                if (error != null) {
////                                    HnLogUtils.e(TAG, "腾讯云刷脸认证：刷脸失败！domain=" + error.getDomain() + " ;code= " + error.getCode()
////                                            + " ;desc=" + error.getDesc() + ";reason=" + error.getReason());
////                                    if (error.getDomain().equals(WbFaceError.WBFaceErrorDomainCompareServer)) {
////                                        HnLogUtils.e(TAG, "腾讯云刷脸认证：对比失败，liveRate=" + result.getLiveRate() +
////                                                "; similarity=" + result.getSimilarity());
////                                    }
//                                    HnToastUtils.showBottomToast( "认证失败!" + error.getDesc());
//                                } else {
//                                    HnToastUtils.showBottomToast("认证失败，请重试或使用人工认证");
////                                    HnLogUtils.e("","腾讯云刷脸认证：sdk返回error为空！：\n");
//                                }
//                            }
//                        }else {
//                            HnToastUtils.showBottomToast("认证失败，请重试或使用人工认证");
////                            HnLogUtils.e("","腾讯云刷脸认证：sdk返回结果为空！：\n");
//                        }
//                    }
//                });
//
//            }
//
//            @Override
//            public void onLoginFailed(WbFaceError wbFaceError) {
//                done();
//                if (wbFaceError != null){
////                    HnLogUtils.e("","腾讯云刷脸认证：onLoginFailed：\ncode：" + wbFaceError.getCode() + "，desc：" + wbFaceError.getDesc() + ",reason：" + wbFaceError.getReason() + ",domain：" + wbFaceError.getDomain());
//                    HnToastUtils.showBottomToast("code：" + wbFaceError.getCode() + "，desc：" + wbFaceError.getDesc());
//                }
//                order_id = "";
//            }
//        });
    }

    public void getAliRealNameMessage(String realname, String number) {
        showDoing("", null);
        OkGo.<HnRealNameAliMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_ALIUSERCERTIFICATIONINIT))
                .params("realname", realname)
                .params("number", number)
                .isMultipart(true)
                .execute(new JsonCallback<HnRealNameAliMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRealNameAliMsgModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if (model.getD() != null) {
                            mOrderId = model.getD().getOrder_id();
                            mCertifyId = model.getD().getCertify_id();

                        } else {
                            HnToastUtils.showCenterToast("快捷认证失败，请使用人工认证");
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showCenterToast(msg);

                    }
                });
    }


    public void getAliRealNameResult(String order_id, String certify_id) {
        showDoing("", null);
        OkGo.<HnRealNameAliMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_ALIUSERCERTIFICATIONRESULT))
                .params("order_id", order_id)
                .params("certify_id", certify_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRealNameAliMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRealNameAliMsgModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if ("Y".equals(model.getD().getCheck_flg())) {
                            setTipDialog(HnUiUtils.getString(R.string.apply_success_please_wait), HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> {
                                applySuccessToNextActivity();
                            });
                        } else {
                            setTipDialog("认证失败", HnTipDialog.Builder.ICON_TYPE_FAIL);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);

                    }
                });
    }

    @Deprecated
    private void applySuccessToNextActivity() {
        if (isFinishing()) return;
        if (HnUserControl.getInstance().getUserInfo() != null) {
            HnUserControl.getInstance().getUserInfo().setUser_certification_flg("C");
        }
        if (mApplySkill) {
            HnSkillAuthChooseSkillActivity.actionStart(this, HnTrackingConstant.Companion.getSKILL_APPLY_SELECT_SKILLS());
        } else {
            openActivity(HnRealNameStateActivity.class);
        }
        finish();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        queryCertifyResult(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mWaitForResult) {
            mWaitForResult = false;
        }
    }

    /**
     * 业务方查询结果
     *
     * @param intent
     */
    protected void queryCertifyResult(Intent intent) {
        if (intent == null) return;
        Uri data = intent.getData();
        if (data == null) return;
        // 如果有很多场景会通过schema调用到当前页面，建议在传给认证回跳的schema中，增加参数识别出需要查询认证结果的场景
        String param = data.getQueryParameter("type");
        //type=realname
        if ("realname".equals(param)) {
            // 查询认证结果
            mWaitForResult = false;
            //查询结果
            if (!TextUtils.isEmpty(mOrderId) && !TextUtils.isEmpty(mCertifyId)) {
                getAliRealNameResult(mOrderId, mCertifyId);
                mOrderId = null;
                mCertifyId = null;
            }

        }
    }

}
