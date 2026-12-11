package com.hn.library.im;

import android.content.Context;

import com.hn.library.config.NetConstant;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMReceiveMessageOptInfo;
import com.tencent.imsdk.v2.V2TIMSDKConfig;
import com.tencent.imsdk.v2.V2TIMSDKListener;
import com.tencent.imsdk.v2.V2TIMUserFullInfo;
import com.tencent.imsdk.v2.V2TIMUserStatus;

import java.util.List;

/**
 *
 */

public class HnImInit {
    public static final int ERROR_CODE_SDK_NOT_INIT = 6013;

    private static boolean sSdkAvailable = false;
    private static boolean sListenerAdded = false;

    public static synchronized boolean start(Context context) {
        if (context == null) {
            sSdkAvailable = false;
            return false;
        }
        if (sSdkAvailable) {
            return true;
        }

        //初始化 SDK 基本配置NetConstant.getTencentImAppid()
        V2TIMSDKConfig config = new V2TIMSDKConfig();
                        // 是否在控制台打印Log?
        config .setLogLevel(V2TIMSDKConfig.V2TIM_LOG_INFO) ;   // Log输出级别（debug级别会很多）

        if (!sListenerAdded) {
            V2TIMManager.getInstance().addIMSDKListener(new V2TIMSDKListener() {
                @Override
                public void onConnecting() {
                    super.onConnecting();
                }

                @Override
                public void onConnectSuccess() {
                    super.onConnectSuccess();
                }

                @Override
                public void onConnectFailed(int code, String error) {
                    super.onConnectFailed(code, error);
                    TCLoginMgr.getInstance().checkCacheAndLogin();
                }

                @Override
                public void onKickedOffline() {
                    super.onKickedOffline();
                }

                @Override
                public void onUserSigExpired() {
                    super.onUserSigExpired();
                    TCLoginMgr.getInstance().checkCacheAndLogin();
                }

                @Override
                public void onSelfInfoUpdated(V2TIMUserFullInfo info) {
                    super.onSelfInfoUpdated(info);
                }

                @Override
                public void onUserStatusChanged(List<V2TIMUserStatus> userStatusList) {
                    super.onUserStatusChanged(userStatusList);
                }

                @Override
                public void onUserInfoChanged(List<V2TIMUserFullInfo> userInfoList) {
                    super.onUserInfoChanged(userInfoList);
                }

                @Override
                public void onAllReceiveMessageOptChanged(V2TIMReceiveMessageOptInfo receiveMessageOptInfo) {
                    super.onAllReceiveMessageOptChanged(receiveMessageOptInfo);
                }

                @Override
                public void onExperimentalNotify(String key, Object param) {
                    super.onExperimentalNotify(key, param);
                }
            });
            sListenerAdded = true;
        }
        try {
            sSdkAvailable = V2TIMManager.getInstance().initSDK(context.getApplicationContext(), NetConstant.getTencentImAppid(), config);
        } catch (Throwable e) {
            sSdkAvailable = false;
        }
        return sSdkAvailable;
    }

    public static boolean ensureStarted(Context context) {
        if (sSdkAvailable) {
            return true;
        }
        return start(context);
    }

    public static boolean isSdkAvailable() {
        return sSdkAvailable;
    }

    public static String getSdkUnavailableMessage() {
        return "聊天服务初始化失败，请重试";
    }
}
