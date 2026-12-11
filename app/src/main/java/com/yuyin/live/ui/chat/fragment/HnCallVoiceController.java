package com.yuyin.live.ui.chat.fragment;


/**
 */

public interface HnCallVoiceController {

    /**
     * 拨打取消
     */
    void onCallDialUserCancel();

    /**
     * 拒绝
     */
    void onCallReceiveUserRefuse();

    /**
     * 接听
     */
    void onCallReceiveUserAnswer(String userId, boolean answer);


    /**
     * 打开关闭麦克风
     * @param open
     */
    void onCallOpenMic(boolean open);

    /**
     * 打开关闭免提
     * @param open
     */
    void onCallOpenSpeak(boolean open);



    /**
     * 挂断
     */
    void onCallChatHangup();




    /**
     * 最小化
     */
    void onCallMinActivity();

    void onUpdateChatTime(String time);
}
