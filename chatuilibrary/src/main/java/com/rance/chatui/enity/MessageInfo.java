package com.rance.chatui.enity;

import android.text.TextUtils;

import com.hn.library.config.HnConstants;
import com.hn.library.utils.HnUtils;
import com.hn.library.control.HnUserControl;
import com.rance.chatui.adapter.ChatLogAdapter;
import com.rance.chatui.util.HnChatContants;
import com.tencent.imsdk.v2.V2TIMMessage;

import java.io.File;
import java.io.Serializable;

/**
 * 作者：Rance on 2016/12/14 14:13
 * 邮箱：rance935@163.com
 */
public class MessageInfo implements IMessage, Serializable {
    private IMMessageImpl data;
    private String type = HnConstants.EventBus.Send_Pri_Msg;
    private V2TIMMessage timMessage;

    @Override
    public V2TIMMessage getTimMessage() {
        return timMessage;
    }

    public void setTimMessage(V2TIMMessage timMessage) {
        this.timMessage = timMessage;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public MessageInfo() {

    }

    public MessageInfo(IMMessageImpl imMessage) {
        this.data = imMessage;
    }


    @Override
    public String getReadType() {
        return data.getReadType();
    }

    @Override
    public void setReadType(String readType) {
        data.setReadType(readType);
    }

    @Override
    public String getFromUserId() {
        return data.getFromUser().getUser_id();
    }

    public IMMessageImpl getImMessage() {
        return data;
    }

    public void setImMessage(IMMessageImpl imMessage) {
        this.data = imMessage;
    }

    /**
     * 区分接收和发送消息的字段
     */
    @Override
    public int getSendType() {
        if (data == null) {
            return HnChatContants.CHAT_ITEM_TYPE_ETRAX1;
        }
        return data.getDirect() == MessageType.IN ? HnChatContants.CHAT_ITEM_TYPE_LEFT : HnChatContants.CHAT_ITEM_TYPE_RIGHT;
    }


    /**
     * 消息类型
     *
     * @return
     */
    @Override
    public int getMsgType() {
        if (MessageType.HEARTBEAT_VOICE_CALL.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_HEARTBEAT_CALL_VOICE_MSG
                    : ChatLogAdapter.ChatLogType.TYPE_RECEIVE_HEARTBEAT_CALL_VOICE_MSG;
        }else if (MessageType.VOICE_CALL.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_CALL_VOICE_MSG
                    : ChatLogAdapter.ChatLogType.TYPE_RECEIVE_CALL_VOICE_MSG;
        } else if (MessageType.TEAMINVITE.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_INVITE_TEAM
                    : ChatLogAdapter.ChatLogType.TYPE_RECEIVE_INVITE_TEAM;
        } else if (MessageType.IMAGE.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_PICTURE_MSG :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PICTURE_MSG;
        } else if (MessageType.EXPRESSION.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_EXPRESSION_MSG :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_EXPRESSION_MSG;
        } else if (MessageType.AUDIO.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_VOICE_MSG :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_VOICE_MSG;
        } else if (MessageType.TEXT.equals(data.getMsgType()) || MessageType.SAYHI.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_TEXT_MSG
                    : ChatLogAdapter.ChatLogType.TYPE_RECEIVE_TEXT_MSG;
        } else if (MessageType.GIFT.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_GIFT_MSG :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_GIFT_MSG;
        } else if (MessageType.VIDEO.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_VIDEO_MSG :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_VIDEO_MSG;
        } else if (MessageType.ROOMINVITE.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_INVITE_ROOM :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_INVITE_ROOM;
        } else if (MessageType.PUBLIC_CHAT_GIFT.equals(data.getMsgType())) {
            return ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_GIFT;
        } else if (MessageType.FRAGMENT_COLLECT_BOOST.equals(data.getMsgType())) {
            return ChatLogAdapter.ChatLogType.TYPE_RECEIVE_FRAGMENT_COLLECT_BOOST;
        } else if (MessageType.PUBLIC_CHAT_WORD.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_PUBLIC_CHAT_WORD :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_WORD;
        } else if (MessageType.ORDER.equals(data.getMsgType())) {
            return ChatLogAdapter.ChatLogType.TYPE_SKILL_ORDER;
        } else if (MessageType.PUBLIC_CHAT_REDPACKET.equals(data.getMsgType())) {
            return ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_REDPACKET;
        } else if (MessageType.QUICK_MATCH.equals(data.getMsgType())) {
            return ChatLogAdapter.ChatLogType.TYPE_CHAT_MATCH_SUCCESS_MSG;
        }else if (MessageType.RELATIONSHIP.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_RELATION_SHIP :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_RELATION_SHIP;
        } else if (MessageType.RELATIONSHIP_SPLIT.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_RELATION_SHIP_SPLIT :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_RELATION_SHIP_SPLIT;
        } else if (MessageType.PRI_REDPACKET.equals(data.getMsgType())) {
            return HnUserControl.getInstance().isMe(data.getFromUser().getUser_id()) ?
                    ChatLogAdapter.ChatLogType.TYPE_SEND_REDPACK_MSG :
                    ChatLogAdapter.ChatLogType.TYPE_RECEIVE_REDPACK_MSG;
        }else {
            return ChatLogAdapter.ChatLogType.TYPE_REVOKE_MSG;
        }
    }

    /**
     * 文本内容
     *
     * @return
     */
    @Override
    public String getContent() {
        String content = data.getContent();
        return content == null ? "" : content;
    }

    @Override
    public void setContent(String content) {
        if (data != null) data.setContent(content);
    }

    /**
     * 文件路径
     *
     * @return
     */
    @Override
    public String getFilepath() {
        if (TextUtils.isEmpty(data.getFile().getFilePath())) {
            return null;
        } else {
            if (new File(data.getFile().getFilePath()).exists()) {
                return data.getFile().getFilePath();
            } else {
                return null;
            }
        }
    }

    @Override
    public String getFileUrl() {
        if (TextUtils.isEmpty(data.getFile().getFileUrl())) {
            return null;
        } else {
            return data.getFile().getFileUrl();
        }
    }

    /**
     * 发送消息的状态
     *
     * @return
     */
    @Override
    public int getSendState() {
        if (data.getStatus() == MessageType.SENDFAIL) {
            return HnChatContants.CHAT_ITEM_SEND_ERROR;
        } else if (data.getStatus() == MessageType.SENDING) {
            return HnChatContants.CHAT_ITEM_SENDING;
        } else if (MessageType.SEND_FORBIDDEN.equals(data.getStatus())) {
            return HnChatContants.CHAT_ITEM_SEND_FORBIDDEN;
        } else {
            return HnChatContants.CHAT_ITEM_SEND_SUCCESS;
        }
    }


    /**
     * 消息时间(单位ms)
     *
     * @return
     */
    @Override
    public long getTime() {
        return data.getTime();
    }


    public String getHeader() {
        return data.getFromUser().getUser_avatar();
    }


    /**
     * 语音的时长(毫秒)
     *
     * @return
     */
    @Override
    public long getVoiceTime() {
        try {

            return data.getFile().getDuration();
        } catch (Exception e) {
            return 1;
        }

    }

    /**
     * 消息id
     *
     * @return
     */
    @Override
    public String getMsgId() {
        return data.getSessionId();
    }


    @Override
    public boolean isShowMessageTime() {
        return false;
    }

    /**
     * 礼物地址
     *
     * @return
     */
    @Override
    public String getSource_url() {
        return data.getGift().getGiftLogo();
    }


    @Override
    public String getClickType() {
        return data.getClickType();
    }

    @Override
    public String getRoomId() {
        return data.getRoom_id();
    }

    @Override
    public String getRoomName() {
        return data.getRoom_name();
    }

    @Override
    public void setRelationStatus(String status) {
        if (data != null && data.getIntimacy_relation() != null){
            data.getIntimacy_relation().setOperate_status(status);
        }
    }

    public IMMessageImpl.UserBean getToUser() {
        if (data != null) {
            return data.getToUser();
        }
        return null;
    }
}
