package com.rance.chatui.enity;


import com.tencent.imsdk.v2.V2TIMMessage;

/**
 * 修改人：
 * 修改时间：2017/12/26 18:18
 * 修改备注：
 * Version:  1.0.0
 */

public interface IMessage {

    /**
     * 发送者的ID
     * @return
     */
    String getFromUserId();
    /**
     * 获取消息
     * @return
     */



    IMMessageImpl getImMessage();
    V2TIMMessage getTimMessage();

    /**
     * 区分接收和发送消息的字段
     *
     * @return
     */
    int getSendType();
    /**
     * 区分消息的类型
     *
     * @return
     */
    int getMsgType();

    /**
     * 文本内容
     *
     * @return
     */
    String getContent();
    void setContent(String content);

    /**
     * 文件路径
     *
     * @return
     */
    String getFilepath();

    /**
     * 发送消息的状态
     *
     * @return
     */
    int getSendState();

    /**
     * 消息时间(单位ms)
     *
     * @return
     */
    long getTime();

    /**
     * 头像
     *
     * @return
     */
    String getHeader();

    /**
     * 文件的url
     *
     * @return
     */
    String getFileUrl();

    /**
     * 语音的时长(毫秒)
     *
     * @return
     */
    long getVoiceTime();

    /**
     * 消息id
     *
     * @return
     */
    String getMsgId();

    /**
     * 是否显示消息日期
     *
     * @return
     */
    boolean isShowMessageTime();

    /**
     * 文件地址
     *
     * @return
     */
    String getSource_url();

    /**
     * 获取我的阅读状态
     *
     * @return
     */
    String getReadType();//'noraml(普通)', 'once(阅后即焚)', 'destroy(已焚毁)'

    void setReadType(String readType);

    String getClickType();

    String getRoomId();
    String getRoomName();
    void setRelationStatus(String status);
}
