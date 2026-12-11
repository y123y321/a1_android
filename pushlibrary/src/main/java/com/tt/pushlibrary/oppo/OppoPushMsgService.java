package com.tt.pushlibrary.oppo;

import android.content.Context;
import android.util.Log;

import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.service.DataMessageCallbackService;
import com.tencent.imsdk.log.QLog;
import com.tt.pushlibrary.PushConstants;
import com.tt.pushlibrary.ServiceManager;
import com.tt.pushlibrary.bean.MessageDataBean;
import com.tt.pushlibrary.bean.PushDataBean;

public class OppoPushMsgService extends DataMessageCallbackService {
    private final static String TAG = OppoPushMsgService.class.getSimpleName();

    /**
     * 透传消息处理，应用可以打开页面或者执行命令,如果应用不需要处理透传消息，则不需要重写此方法
     *
     * @param context
     * @param dataMessage
     */
    @Override
    public void processMessage(Context context, DataMessage dataMessage) {
        super.processMessage(context, dataMessage);
        final MessageDataBean messageData = new MessageDataBean();
        QLog.e("OppoPushMsgService--",dataMessage.toString());
        messageData.setContent(dataMessage.getContent());
        final PushDataBean pushData = new PushDataBean(PushConstants.HandlerWhat.WHAT_THROUGH_MESSAGE);
        pushData.setThroughMessage(messageData);
        ServiceManager.sendPushDataToService(context, dataMessage.toString()/*message.getContent()*/, PushConstants.PushPlatform.PLATFORM_OPPO);
    }

}
