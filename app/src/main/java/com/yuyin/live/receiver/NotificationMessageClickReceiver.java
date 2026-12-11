package com.yuyin.live.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

import com.hn.library.config.HnConstants;
import com.hn.library.manager.HnAppManager;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.yuyin.live.HnApplication;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.skill.activity.HnOrderMessageNewActivity;


/**
 */

public class NotificationMessageClickReceiver extends BroadcastReceiver {


    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals(HnConstants.Setting.CHAT_MESSAGE_ACTION)) {
            //注意保证自定义标识的唯一性，这是用来做判断的

            Intent intent_msg;
            if (HnAppManager.getInstance().isExit()) {
                //AppManager这是工具类，用来储存每次打开的activity类的，稍后会给出
                //app没有完全退出
                if(HnConstants.EventBus.Send_Pri_Msg.equals(intent.getStringExtra("type"))){
                    HnChatFriendMsgBean body = (HnChatFriendMsgBean) intent.getSerializableExtra(HnConstants.Setting.CHAT_MESSAGE_BEAN);
                    intent_msg = new Intent(context, HnChatActivity.class);
                    intent_msg.putExtra("bean", body);
                    intent_msg.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
                    context.startActivity(intent_msg);
                }else if(HnConstants.RoomImMsg.User_Order_Demand.equals(intent.getStringExtra("type"))){
                    intent_msg = new Intent(context, HnOrderMessageNewActivity.class);
                    intent_msg.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
                    context.startActivity(intent_msg);
                }
            } else {
                //app已经完全退出
                PackageManager packageManager = HnApplication.getContext().getPackageManager();
                Intent it = packageManager.getLaunchIntentForPackage(HnApplication.getContext().getPackageName());
                context.startActivity(it);

            }

        }
    }
}
