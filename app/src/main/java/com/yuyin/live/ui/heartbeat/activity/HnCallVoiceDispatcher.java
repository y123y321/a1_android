package com.yuyin.live.ui.heartbeat.activity;

import android.text.TextUtils;
import android.util.Log;

import com.google.gson.Gson;
import com.hn.library.config.HnConstants;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.bean.HnAcceptVoiceCallBean;
import com.reslibrarytwo.model.HnAgainOrderCenterModel;
import com.hn.library.im.TCChatRoomMgr;
import com.tencent.imsdk.v2.V2TIMMessage;

import org.json.JSONObject;

/**
 * 创建日期：2022/3/28 10:05 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：通话状态分发
 */
public class HnCallVoiceDispatcher implements TCChatRoomMgr.TCChatRoomListener {

    private Gson mGson;
    private HnHeartbeatCallVoice mCallVoice;
    private HnHeartbeatCallVoiceActivity mCallVoiceActivity;


    public HnCallVoiceDispatcher(HnHeartbeatCallVoiceActivity activity) {
        mCallVoiceActivity = activity;
    }


    public void setHeartbeatCallVoice(HnHeartbeatCallVoice callVoice) {
        mCallVoice = callVoice;
    }

    /**
     * 分发
     */
    private void dispatch(String type, String content) {
        if (mCallVoice == null)
            return;
        Log.e("HnCallVoiceDispatcher", "dispatch: " + type + "--->content:" + content);
        HnWriteLogSDCard.writeLog("heartbeat：" + this.getClass().getName(), "dispatch: " + type);
        if (HnConstants.HeartBeat.TECHNICIAN_ACCEPT_VOICE_CALLS.equals(type)) {//接受订单通知
            HnAcceptVoiceCallBean msg = mGson.fromJson(content, HnAcceptVoiceCallBean.class);
            mCallVoice.onConnectionSuccess(msg);
        } else if (HnConstants.RoomImMsg.Match_Technician_Voice_Calls.equals(type)) {
            //在一次接收订单通知
            HnAgainOrderCenterModel model = mGson.fromJson(content, HnAgainOrderCenterModel.class);
            mCallVoice.onAgainConnectionSuccess(model.getData());
        } else if (HnConstants.HeartBeat.HANG_UP_TECHNICIAN_VOICE_CALLS.equals(type)) {//挂断通话通知
            mCallVoice.onCallDropped();
        } else if (HnConstants.HeartBeat.CHANGE_TECHNICIAN_VOICE_CALLS.equals(type)) {//换一位达人通知
            mCallVoice.onCallReplace();
        } else if (HnConstants.HeartBeat.RENEWAL_TECHNICIAN_ORDER.equals(type)) {//续费订单通知
            mCallVoice.onRenewalSuccess();
        }
    }

    @Override
    public void onJoinGroupCallback(int code, String msg) {

    }


    @Override
    public void onReceiveMsg(int type, String content, V2TIMMessage timMessage) {
        try {
            if (TextUtils.isEmpty(content) || mCallVoiceActivity.isFinishing()) return;
            JSONObject jsonObject = new JSONObject(content);
            String msgType = jsonObject.getString("type");
            if (mGson == null) mGson = new Gson();
            dispatch(msgType, content);
        } catch (Exception e) {
        }
    }


    @Override
    public void onGroupDelete(String roomId) {

    }

    public void destroy() {
        mCallVoiceActivity = null;
        mCallVoice = null;
    }

}
