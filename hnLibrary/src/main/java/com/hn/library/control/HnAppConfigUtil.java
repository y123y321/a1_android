package com.hn.library.control;

import android.text.TextUtils;

import com.google.gson.Gson;
import com.hn.library.R;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnOpenInstallModel;
import com.reslibrarytwo.model.HnUploadPhotoModel;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnConfigModel;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnPrefUtils;
import com.lzy.okgo.OkGo;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：获取配置
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnAppConfigUtil {

    private static Gson mGson;
    private static HnConfigModel.DBean mConfihBean;
    private static HnOpenInstallModel mOpenInstallBean;
    private static HnUploadPhotoModel.DBean mUploadBean;

    public static HnOpenInstallModel getmOpenInstallBean() {
        return mOpenInstallBean;
    }

    public static void setmOpenInstallBean(HnOpenInstallModel mOpenInstallBean) {
        HnAppConfigUtil.mOpenInstallBean = mOpenInstallBean;
    }

    public static HnConfigModel.DBean getmConfihBean() {
        return getAppConfig();
    }

    public static void setmConfihBean(HnConfigModel.DBean mConfihBean) {
        HnAppConfigUtil.mConfihBean = mConfihBean;
    }

    public static void getConfig() {
        OkGo.<HnConfigModel>post(NetConstant.setHttpUrl(HnUrl.USER_APP_CONFIG))
                .execute(new JsonCallback<HnConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnConfigModel model, String response) {
                        if (model.getC() == 0) {
                            if (mGson == null) mGson = new Gson();
                            HnPrefUtils.setString(HnConstants.Setting.USER_CONFIG_MSG, mGson.toJson(model));
                            setmConfihBean(model.getD());
                            if (mListener != null) {
                                mListener.onSuccess();
                            }
                        } else {
                            String config = HnPrefUtils.getString(HnConstants.Setting.USER_CONFIG_MSG, "");
                            if (!TextUtils.isEmpty(config)) {
                                Gson g = new Gson();
                                HnConfigModel hnConfigModel = g.fromJson(config, HnConfigModel.class);
                                setmConfihBean(hnConfigModel.getD());
                            } else {
                                setmConfihBean(setDefult());
                            }
                            if (mListener != null) {
                                mListener.onError(model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        String config = HnPrefUtils.getString(HnConstants.Setting.USER_CONFIG_MSG, "");
                        if (!TextUtils.isEmpty(config)) {
                            Gson g = new Gson();
                            HnConfigModel hnConfigModel = g.fromJson(config, HnConfigModel.class);
                            setmConfihBean(hnConfigModel.getD());

                        } else {
                            setmConfihBean(setDefult());
                        }
                        if (mListener != null) {
                            mListener.onError(code, msg);
                        }
                    }
                });
    }

    private static HnConfigModel.DBean setDefult() {
        HnConfigModel.DBean bean = new HnConfigModel.DBean();
        bean.setCoin_name(HnUiUtils.getString(R.string.def_coin_name));
        bean.setDot_name(HnUiUtils.getString(R.string.def_dot_name));
        bean.setTechnician_coin_name(HnUiUtils.getString(R.string.def_diamond_name));
//        bean.setWechat_model(HnConstants.Setting.RECHARGE_WEB);
//        bean.setAlipay_model(HnConstants.Setting.RECHARGE_APP);
        bean.setWithdraw_min_money("100");
        bean.setUser_change_nickname_interval_day("7");
        bean.setCan_show_public_super("Y");
        return bean;
    }

    /**
     * 是否审核中
     * true 进行屏蔽
     *
     * @return
     */
    public static boolean isMarket() {

        return mConfihBean != null && "Y".equals(mConfihBean.getExamine_flg());
    }

    public static boolean isActivityTab() {

        return mConfihBean != null && "Y".equals(mConfihBean.getShow_activity_tab());
    }
    public static boolean isCanChowPublicSuper() {

        return (mConfihBean != null && "Y".equals(mConfihBean.getCan_show_public_super()));

    }
    public static String getCustomerServiceUrl() {
        if (mConfihBean != null && !TextUtils.isEmpty(mConfihBean.getCustomer_service_url())
                && mConfihBean.getCustomer_service_url().startsWith("http")) {
            return mConfihBean.getCustomer_service_url();
        }
        return "";
    }

    public static String getAppName() {
        String appName = getAppConfig().getApp_name();
        if (appName == null || appName.trim().isEmpty()) {
            return HnUiUtils.getString(R.string.app_name);
        }
        return appName.trim();
    }

    /**
     * 金币名称
     *
     * @return
     */
    public static String getCoinName() {
        if (mConfihBean == null || TextUtils.isEmpty(mConfihBean.getCoin_name())) {
            return HnUiUtils.getString(R.string.def_coin_name);
        }
        return mConfihBean.getCoin_name();
    }

    /**
     * 钻石名称
     *
     * @return
     */
    public static String getDiamondName() {
        if (mConfihBean == null || TextUtils.isEmpty(mConfihBean.getTechnician_coin_name())) {
            return HnUiUtils.getString(R.string.def_coin_name);
        }
        return mConfihBean.getTechnician_coin_name();
    }

    /**
     * 收益名称
     *
     * @return
     */
    public static String getDotName() {
        if (mConfihBean == null || TextUtils.isEmpty(mConfihBean.getDot_name())) {
            return HnUiUtils.getString(R.string.def_dot_name);
        }
        return mConfihBean.getDot_name();
    }

    public static int getRedpacketRate() {
        if (mConfihBean == null) {
            return 0;
        }
        return mConfihBean.getRedpacket_rate();
    }
    public static int getPrivateRedpacketRate() {
        if (mConfihBean == null) {
            return 0;
        }
        return mConfihBean.getPrivate_redpacket_rate();
    }
    public static boolean getOpenlive() {
        if (mConfihBean == null) {
            return false;
        }
        return "Y".equals(mConfihBean.getShow_live_stream());
    }


    public static boolean getMallTreasureOpen() {
        if (mConfihBean == null) {
            return false;
        }
        return "Y".equals(mConfihBean.getMall_treasure_open());
    }

    public static void setOnConfigListener(OnConfigListener listener) {
        mListener = listener;
    }

    public static void removeOnConfigListener() {
        mListener = null;
    }

    private static OnConfigListener mListener;

    /**
     * 配置信息
     */
    public interface OnConfigListener {
        void onSuccess();

        void onError(int errCode, String msg);
    }

    /**
     * @return
     */
    private static HnConfigModel.DBean getAppConfig() {
        if (mConfihBean == null) {
            String config = HnPrefUtils.getString(HnConstants.Setting.USER_CONFIG_MSG, "");
            if (!TextUtils.isEmpty(config)) {
                Gson gson = new Gson();
                HnConfigModel model = gson.fromJson(config, HnConfigModel.class);
                if (model != null && model.getD() != null) {
                    mConfihBean = model.getD();
                } else {
                    mConfihBean = setDefult();
                }
            } else {
                mConfihBean = setDefult();
            }
        }
        return mConfihBean;
    }


    //###################################################       腾讯上传配置 #########################################################
    public static void getUploadConfig() {
        OkGo.<HnUploadPhotoModel>post(NetConstant.FILE_UPLOAD_API_TEN)
                .execute(new JsonCallback<HnUploadPhotoModel>() {
                    @Override
                    public void onRequestSuccess(HnUploadPhotoModel model, String response) {
                        if (model.getD() != null) {
                            mUploadBean = model.getD();
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                    }
                });
    }

    public static void setUploadConfig(HnUploadPhotoModel model) {
        if (model != null && model.getD() != null) {
            mUploadBean = model.getD();
        }
    }

    public static String getTencentConfig(String type) {
        String config = "";
        if (NetConstant.IMAGE_CDN_PATH.equals(type)) {
            if (mUploadBean == null || mUploadBean.getConfig() == null || TextUtils.isEmpty(mUploadBean.getConfig().getImage_cdn())) {
                return NetConstant.IMAGE_CDN_PATH;
            } else {
                return mUploadBean.getConfig().getImage_cdn();
            }
        } else if (NetConstant.TENCENT_APPID.equals(type)) {
            if (mUploadBean == null || mUploadBean.getConfig() == null || TextUtils.isEmpty(mUploadBean.getConfig().getAppId())) {
                return NetConstant.TENCENT_APPID;
            } else {
                return mUploadBean.getConfig().getAppId();
            }
        } else if (NetConstant.TENCENT_BUCKET.equals(type)) {
            if (mUploadBean == null || mUploadBean.getConfig() == null || TextUtils.isEmpty(mUploadBean.getConfig().getBucket())) {
                return NetConstant.TENCENT_BUCKET;
            } else {
                return mUploadBean.getConfig().getBucket();
            }
        }else if (NetConstant.TENCENT_REGION.equals(type)){
            if (mUploadBean == null || mUploadBean.getConfig() == null || TextUtils.isEmpty(mUploadBean.getConfig().getRegion())) {
                return NetConstant.TENCENT_REGION;
            } else {
                return mUploadBean.getConfig().getRegion();
            }
        }
        return config;
    }

    public static HnUploadPhotoModel.DBean getTencentConfig() {
        return mUploadBean;
    }


    public static void activeDevice(String code) {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.ACTIVITY_DEVICE, false)) return;
        HnPrefUtils.setBoolean(HnConstants.Setting.ACTIVITY_DEVICE, true);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_APP_ACTIVEDEVICE))
                .params("invite_code", code)
                .params(HnConstants.KEY_DEVICE_ID, HnUserControl.getInstance().getSmAntiFraudDeviceId())
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        HnPrefUtils.setBoolean(HnConstants.Setting.ACTIVITY_DEVICE, true);
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        HnPrefUtils.setBoolean(HnConstants.Setting.ACTIVITY_DEVICE, false);
                    }
                });
    }


    //###################################################       启动广告配置 #########################################################

    /**
     * 更新地理位置
     *
     * @param city
     * @param province
     * @param address
     */
    public static void updateUserLocation(String city, String province, String address) {
        if (TextUtils.isEmpty(city)) return;
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_UPDATEUSERLOCATION))
                .params("province", province)
                .params("city", city)
                .params("zone", address)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {

                    }
                });
    }

    public static String getFansGroupLevelConfig() {
        if (mConfihBean != null) {
            return mConfihBean.getFans_group_privilege_level();
        }
        return "";
    }
}
