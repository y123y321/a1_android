package com.tt.pushlibrary.vivo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import com.tt.pushlibrary.PushConstants;
import com.tt.pushlibrary.ServiceManager;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.sdk.OpenClientPushMessageReceiver;


public class VivoPushReceiver extends OpenClientPushMessageReceiver {
    /**
     * TAG to Log
     */
    public static final String TAG = VivoPushReceiver.class.getSimpleName();

    @Override
    public void onNotificationMessageClicked(Context context, UPSNotificationMessage msg) {
        String customContentString = msg.getSkipContent();
        String notifyString = "通知点击 msgId " + msg.getMsgId() + " ;customContent=" + customContentString;
        Log.d(TAG, notifyString);
        ServiceManager.sendPushDataToService(context, msg.getSkipContent(), PushConstants.PushPlatform.PLATFORM_VIVO);
        // Demo更新界面展示代码，应用请在这里加入自己的处理逻辑
    }

    @Override
    public void onReceiveRegId(Context context, String regId) {
        if (!TextUtils.isEmpty(regId)) {
            ServiceManager.registSuccessIdOrToken(regId, PushConstants.PushPlatform.PLATFORM_VIVO, true);
        } else {
            ServiceManager.registSuccessIdOrToken(regId, PushConstants.PushPlatform.PLATFORM_VIVO, false);
        }
    }


}
