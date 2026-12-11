package com.hn.library.network;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;

import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;

import org.greenrobot.eventbus.EventBus;

public class NetBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        HnLogUtils.e("","NetBroadcastReceiver：NetBroadcastReceiver onReceive");
        // 如果相等的话就说明网络状态发生了变化  
        if (intent.getAction().equals(ConnectivityManager.CONNECTIVITY_ACTION)) {
            HnWriteLogSDCard.writeLog("网络变化","网络类型=" + HnNetworkUtils.getNetworkType(), null);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Network_Change_Hint, null));
        } else if (Intent.ACTION_SCREEN_ON.equals(intent.getAction())
                || Intent.ACTION_USER_PRESENT.equals(intent.getAction())
                || Intent.ACTION_SCREEN_OFF.equals(intent.getAction())) {
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Start_Service, null));
        }
    }

}
