package com.rance.chatui.enity;

import android.text.TextUtils;

import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;

/**
 * 云信IM消息构造器
 */
public class MessageBuilder {

    /**
     * 创建一条礼物消息
     *
     * @param sessionId   聊天对象ID
     * @param sessionType 会话类型
     * @return IMMessage 生成的消息对象
     */
    public static IMMessageImpl createGiftMessage(String sessionId, String sessionType, HnGiftSendSucceccBean gift) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.GIFT);
        msg.setContent("赠送礼物" + gift.getmGiftName());
        msg.setGift(new IMMessageImpl.GiftBean(gift.getmGiftId(), gift.getmGiftUrl(), gift.getmGiftName(),
                gift.getSendNum(), gift.getRich_exp(), gift.getCharm_exp()));

        return msg;
    }

    /**
     * 创建一条普通文本消息
     *
     * @param sessionId   聊天对象ID
     * @param sessionType 会话类型
     * @param text        文本消息内容
     * @return IMMessage 生成的消息对象
     */
    public static IMMessageImpl createTextMessage(String sessionId, String sessionType, String text) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.TEXT);
        msg.setContent(text);


        return msg;
    }
    public static IMMessageImpl createRedpacketMessage(String sessionId, String sessionType, String text) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.PRI_REDPACKET);
        msg.setContent("[红包]");

        return msg;
    }

    public static IMMessageImpl createTextSayHiMessage(String sessionId, String sessionType, String text) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.SAYHI);
        msg.setContent(text);
        return msg;
    }

    public static IMMessageImpl createTextNotifyMessage(String sessionId, String sessionType, String text) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.BEAT);
        msg.setContent(text);
        return msg;
    }


    /**
     * 创建一条图片消息
     *
     * @param sessionId   聊天对象ID
     * @param sessionType 会话类型
     * @param path        图片文件
     * @return IMMessage 生成的消息对象
     */
    public static IMMessageImpl createImageMessage(String sessionId, String sessionType, String path) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.IMAGE);
        msg.setFile(new IMMessageImpl.FileBean(path));
        msg.setContent("发送一张图片");
        return msg;
    }

    public static IMMessageImpl createImageEmotionMessage(String sessionId, String sessionType, String path) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.EXPRESSION);
        IMMessageImpl.FileBean fileBean = new IMMessageImpl.FileBean();
        fileBean.setFileUrl(path);
        msg.setFile(fileBean);
        msg.setContent("【表情】");
        return msg;
    }

    /**
     * 创建一条音频消息
     *
     * @param sessionId   聊天对象ID
     * @param sessionType 会话类型
     * @param path        音频文件对象
     * @param duration    音频文件持续时间，单位是ms
     * @return IMMessage 生成的消息对象
     */
    public static IMMessageImpl createAudioMessage(String sessionId, String sessionType, String path, long duration) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.AUDIO);
        if (duration > 0 && duration < 1) {// 最低显示1秒
            duration = 1;
        }
        msg.setFile(new IMMessageImpl.FileBean(duration, path));
        msg.setContent("发送一条语音");
        return msg;
    }


    /**
     * 创建一条视频消息
     *
     * @param sessionId   聊天对象ID
     * @param sessionType 会话类型
     * @param path        视频文件对象
     * @return 视频消息
     */
    public static IMMessageImpl createVideoMessage(String sessionId, String sessionType, String path) {
        IMMessageImpl msg = initSendMessage(sessionId, sessionType);
        msg.setMsgType(MessageType.VIDEO);
        msg.setFile(new IMMessageImpl.FileBean(path));
        msg.setContent("发送一个视频");
        return msg;
    }


    public static IMMessageImpl initSendMessage(String toId, String sessionType) {
        IMMessageImpl msg = new IMMessageImpl();

        msg.setSessionId(toId);
        msg.setDirect(MessageType.OUT);
        msg.setStatus(MessageType.SENDING);
        msg.setSessionType(sessionType);
        msg.setTime(System.currentTimeMillis() / 1000);

        return msg;
    }
}
