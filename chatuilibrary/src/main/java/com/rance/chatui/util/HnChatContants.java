package com.rance.chatui.util;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：首页直播分类
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */
public interface HnChatContants {

    /**
     * 0x001-接受消息  0x002-发送消息
     **/
    int CHAT_ITEM_TYPE_LEFT = 0x001;
    int CHAT_ITEM_TYPE_RIGHT = 0x002;
    int CHAT_ITEM_TYPE_ETRAX1 = 0x003;
    /**
     * 0x003-发送中  0x004-发送失败  0x005-发送成功
     **/
    int CHAT_ITEM_SENDING = 0x003;
    int CHAT_ITEM_SEND_ERROR = 0x004;
    int CHAT_ITEM_SEND_SUCCESS = 0x005;
    int CHAT_ITEM_SEND_FORBIDDEN = 0x009;


    int MSG_TEXT = 0x006;
    int MSG_IMAGE = 0x007;
    int MSG_AUDIO = 0x008;
}
