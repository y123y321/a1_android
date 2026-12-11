package com.rance.chatui.enity;

/**
 */

public class MessageType {

    /**
     * 消息类型
     */
    public static final String IMAGE = "image";
    public static final String EXPRESSION = "expression";//表情
    public static final String VIDEO = "video";
    public static final String TEXT = "word";
    public static final String AUDIO = "voice";
    public static final String GIFT = "gift";
    public static final String NOTICE = "notice";
    public static final String SAYHI = "say_hi";
    public static final String ORDER = "order";
    public static final String BEAT = "beat";
    public static final String VOICE_CALL = "voice_call";//语音聊天
    public static final String HEARTBEAT_VOICE_CALL = "heartbeat_voice_call";//心动语音聊天
    public static final String TEAMINVITE = "team_room_invite";
    public static final String ROOMINVITE = "room_invite";//房间邀请
    public static final String PUBLIC_CHAT_GIFT = "public_chat_gift";//公聊房间送礼
    public static final String PUBLIC_CHAT_WORD = "public_chat_word";//公聊房间文字
    public static final String PUBLIC_CHAT_REDPACKET = "public_chat_red_envelope";//发红包
    public static final String FRAGMENT_COLLECT_BOOST = "fragment_collect_boost";//碎片集换限时加成
    public static final String FRAGMENT_COLLECT_DROP = "fragment_collect_drop";//碎片集换掉落
    public static final String QUICK_MATCH ="quick_match";//速配
    public static final String RELATIONSHIP ="intimacy_relation";//亲密关系
    public static final String RELATIONSHIP_SPLIT = "split_intimacy_relation";//亲密关系
    public static final String PRI_REDPACKET = "redpacket";//亲密关系




    /**
     * 发送状态
     */
    public static final String SENDSUCCESS = "sendSuccsess";
    public static final String SENDING = "sending";
    public static final String SENDFAIL = "sendFail";
    public static final String SEND_FORBIDDEN = "SEND_FORBIDDEN";

    /**
     * 消息方向枚举
     */
    public static final String OUT = "out";  //发出去的消息
    public static final String IN = "in"; // 接收到的消息

    /**
     * 消息聊天类型
     */
    public static final String P2P = "p2p";  //单聊
    public static final String GROUP = "GROUP"; // 群组


    /**
     * 消息阅读状态  'noraml(普通)', 'once(阅后即焚)', 'destroy(已焚毁)'
     */
    public static final String READ_NORAML = "normal";  //普通
    public static final String READ_ONCE = "once";  //阅后即焚
    public static final String READ_DESTORY = "destroy";  //已焚毁


    /**
     * 通知类型点进事件判断
     */
    public static final String NOTICE_CLICK_GIFT = "send_gift";
    public static final String NOTICE_CLICK_FOLLOW = "follow";

    public static final String NOTICE_CLICK_CHAT = "chat";


    public   interface CallType{
      /*   离线 voice_chat_off_line
        在麦上 voice_chat_wheat
        挂断 voice_chat_hang_up
        自动挂断 voice_chat_automatic_hang_up
        拒绝 voice_chat_refuse
        接听挂断 voice_chat_answer_hang_up
        正在通话 voice_chat_call_in*/
      String Call_Offline="voice_chat_off_line";
      String Call_Wheat="voice_chat_wheat";
      String Call_HangUp="voice_chat_hang_up";
      String Call_Automatic_HangUp="voice_chat_automatic_hang_up";
      String Call_Refuse="voice_chat_refuse";
      String Call_Answer_HangUp="voice_chat_answer_hang_up";
      String Call_CallIn="voice_chat_call_in";
    }

}
