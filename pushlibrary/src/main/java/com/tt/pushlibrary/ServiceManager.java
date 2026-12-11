package com.tt.pushlibrary;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;

import com.alibaba.android.arouter.launcher.ARouter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMOfflinePushToken;
import com.tt.pushlibrary.bean.PushDataBean;


public class ServiceManager {


    /**
     * 发送消息到接收服务
     *
     * @param context
     */
    @SuppressLint("WrongConstant")
    public static void sendPushDataToService(final Context context, String  content, final String platform) {
        ARouter.getInstance().build("/main/HnNotifyPushActivity", "app").withString("data",content).withFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP).navigation();


    }

    public static void registSuccessIdOrToken(String registId, final String platform, boolean success) {
        if (success) {
            HnPrefUtils.setString(PushConstants.PUSH_REGISTID_OR_TOKEN, registId);
            HnPrefUtils.setString(PushConstants.PUSH_PLATFORM, platform);

            if (!TextUtils.isEmpty(HnUserControl.getInstance().getUserId())) {
                PushRegisterSet.setAlias(HnUiUtils.getContext(), HnUserControl.getInstance().getUserId());
                PushRegisterSet.setTopic(HnUiUtils.getContext());
            }

            updataToken(platform, registId);
        } else {
        }

    }

    public static void updataToken(String platform, String registId) {
        if(TextUtils.isEmpty(platform)||TextUtils.isEmpty(registId))return;
        if (!PushConstants.PushPlatform.PLATFORM_JPSUH.equals(platform)) {
            TIMOfflinePushToken param = null;
            switch (platform) {
                case PushConstants.PushPlatform.PLATFORM_FLYME:
                    param = new TIMOfflinePushToken(PushConstants.PUSH_BUZID_MEIZU, registId);
                    break;
                case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                    param = new TIMOfflinePushToken(PushConstants.PUSH_BUZID_HW, registId);
                    break;
                case PushConstants.PushPlatform.PLATFORM_OPPO:
                    param = new TIMOfflinePushToken(PushConstants.PUSH_BUZID_OPPO, registId);
                    break;
                case PushConstants.PushPlatform.PLATFORM_VIVO:
                    param = new TIMOfflinePushToken(PushConstants.PUSH_BUZID_VIVO, registId);
                    break;
                case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                    param = new TIMOfflinePushToken(PushConstants.PUSH_BUZID_XIAOMI, registId);
                    break;
            }
            TIMManager.getInstance().setOfflinePushToken(param, new TIMCallBack() {
                @Override
                public void onError(int code, String desc) {
                    String a="";
                }

                @Override
                public void onSuccess() {
                    String a="";
                }
            });
        }

        if (!TextUtils.isEmpty(HnPrefUtils.getString(NetConstant.User.TOKEN, ""))) {
            HnHashMap map = new HnHashMap();
            map.put("push_platform", platform);
            map.put("push_token", registId);
            OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_SAVEPUSHTOKEN))
                    .params(map)
                    .isMultipart(true)
                    .execute(new JsonCallback<BaseResponseModel>() {
                        @Override
                        public void onRequestSuccess(BaseResponseModel model, String response) {
                            String a="";
                        }

                        @Override
                        public void onRequestFailure(int code, String msg) {
                            String a="";
                        }
                    });
        }
    }

}
