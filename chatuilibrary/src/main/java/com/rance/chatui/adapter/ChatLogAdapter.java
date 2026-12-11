package com.rance.chatui.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.ViewGroup;

import com.hn.library.utils.DataTimeUtils;
import com.rance.chatui.adapter.holder.ChatLogBaseHolder;
import com.rance.chatui.adapter.holder.ChatMatchSuccessMsgHolder;
import com.rance.chatui.adapter.holder.OnAvatarClickListener;
import com.rance.chatui.adapter.holder.OnMsgClickListener;
import com.rance.chatui.adapter.holder.OnMsgFailedClickListener;
import com.rance.chatui.adapter.holder.OnMsgLongClickListener;
import com.rance.chatui.adapter.holder.OnOrderClickListener;
import com.rance.chatui.adapter.holder.OnRelationShipListener;
import com.rance.chatui.adapter.holder.OnRelationShipSplitListener;
import com.rance.chatui.adapter.holder.ReceiveCallVoiceMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveExpressionMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveFragmentCollectBoostMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveGiftMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveHeartbeatCallVoiceMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveInviteRoomMsgHolder;
import com.rance.chatui.adapter.holder.ReceivePictureMsgHolder;
import com.rance.chatui.adapter.holder.ReceivePublicChatGiftMsgHolder;
import com.rance.chatui.adapter.holder.ReceivePublicChatRedpacketMsgHolder;
import com.rance.chatui.adapter.holder.ReceivePublicChatTextMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveRedpackMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveRelationShipMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveRelationShipSplitMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveTextMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveVideoMsgHolder;
import com.rance.chatui.adapter.holder.ReceiveVoiceMsgHolder;
import com.rance.chatui.adapter.holder.RevokeMsgHolder;
import com.rance.chatui.adapter.holder.SendCallVoiceMsgHolder;
import com.rance.chatui.adapter.holder.SendExpressionMsgHolder;
import com.rance.chatui.adapter.holder.SendGiftMsgHolder;
import com.rance.chatui.adapter.holder.SendHeartbeatCallVoiceMsgHolder;
import com.rance.chatui.adapter.holder.SendInviteRoomMsgHolder;
import com.rance.chatui.adapter.holder.SendPictureMsgHolder;
import com.rance.chatui.adapter.holder.SendPublicChatTextMsgHolder;
import com.rance.chatui.adapter.holder.SendRedpackMsgHolder;
import com.rance.chatui.adapter.holder.SendRelationShipMsgHolder;
import com.rance.chatui.adapter.holder.SendRelationShipSplitMsgHolder;
import com.rance.chatui.adapter.holder.SendTextMsgHolder;
import com.rance.chatui.adapter.holder.SendVideoMsgHolder;
import com.rance.chatui.adapter.holder.SendVoiceMsgHolder;
import com.rance.chatui.adapter.holder.SkillOrderStateHolder;
import com.rance.chatui.enity.IMessage;

import java.util.List;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/2 18:27
 * 修改人：
 * 修改时间：2018/2/2 18:27
 * 修改备注：
 * Version:  1.0.0
 */

public class ChatLogAdapter extends RecyclerView.Adapter<ChatLogBaseHolder> {
    private List<IMessage> mData;
    private OnAvatarClickListener mOnAvatarClickListener;
    private OnMsgClickListener mOnMsgClickListener;
    private OnMsgLongClickListener mOnMsgLongClickListener;
    private OnMsgFailedClickListener mOnMsgFailedClickListener;
    private OnOrderClickListener mOnOrderClickListener;
    private OnRelationShipListener mOnRelationShipListener;
    private OnRelationShipSplitListener mOnRelationShipSplitListener;

    public void setOnRelationShipSplitListener(OnRelationShipSplitListener mOnRelationShipSplitListener) {
        this.mOnRelationShipSplitListener = mOnRelationShipSplitListener;
    }

    public void setOnRelationShipListener(OnRelationShipListener listener){
        mOnRelationShipListener = listener;
    }

    public void setOnMsgFailedClickListener(OnMsgFailedClickListener onMsgFailedClickListener) {
        mOnMsgFailedClickListener = onMsgFailedClickListener;
    }

    public void setOnAvatarClickListener(OnAvatarClickListener onAvatarClickListener) {
        mOnAvatarClickListener = onAvatarClickListener;
    }

    public void setOnMsgClickListener(OnMsgClickListener onMsgClickListener) {
        mOnMsgClickListener = onMsgClickListener;
    }

    public void setOnMsgLongClickListener(OnMsgLongClickListener onMsgLongClickListener) {
        mOnMsgLongClickListener = onMsgLongClickListener;
    }

    public void setOnOrderClickListener(OnOrderClickListener onOrderClickListener) {
        mOnOrderClickListener = onOrderClickListener;
    }

    public ChatLogAdapter(List<IMessage> data) {
        mData = data;
    }

    @Override
    public ChatLogBaseHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        switch (viewType) {
            /**
             * 送达方
             */
            case ChatLogType.TYPE_RECEIVE_HEARTBEAT_CALL_VOICE_MSG:
                return ReceiveHeartbeatCallVoiceMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_CALL_VOICE_MSG:
                return ReceiveCallVoiceMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_TEXT_MSG:
            case ChatLogType.TYPE_RECEIVE_INVITE_TEAM:
                return ReceiveTextMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_PICTURE_MSG:
                return ReceivePictureMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_EXPRESSION_MSG:
                return ReceiveExpressionMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_VOICE_MSG:
                return ReceiveVoiceMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_GIFT_MSG:
                return ReceiveGiftMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_VIDEO_MSG:
                return ReceiveVideoMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_INVITE_ROOM:
                return ReceiveInviteRoomMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_RELATION_SHIP:
                return ReceiveRelationShipMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener,mOnRelationShipListener);
            case ChatLogType.TYPE_RECEIVE_RELATION_SHIP_SPLIT:
                return ReceiveRelationShipSplitMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnRelationShipSplitListener);
            case ChatLogType.TYPE_RECEIVE_REDPACK_MSG:
                return ReceiveRedpackMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);

            /**
             * 发送方
             */
            case ChatLogType.TYPE_SEND_HEARTBEAT_CALL_VOICE_MSG:
                return SendHeartbeatCallVoiceMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_CALL_VOICE_MSG:
                return SendCallVoiceMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_GIFT_MSG:
                return SendGiftMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_TEXT_MSG:
            case ChatLogType.TYPE_SEND_INVITE_TEAM:
                return SendTextMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_PICTURE_MSG:
                return SendPictureMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_EXPRESSION_MSG:
                return SendExpressionMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_VOICE_MSG:
                return SendVoiceMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_VIDEO_MSG:
                return SendVideoMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_INVITE_ROOM:
                return SendInviteRoomMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_SEND_RELATION_SHIP:
                return SendRelationShipMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener,mOnRelationShipListener);
            case ChatLogType.TYPE_SEND_RELATION_SHIP_SPLIT:
                return SendRelationShipSplitMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnRelationShipListener);
            case ChatLogType.TYPE_SEND_REDPACK_MSG:
                return SendRedpackMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);

            /**
             * 热聊大厅
             */
            case ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_GIFT:
                return ReceivePublicChatGiftMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_WORD:
                return ReceivePublicChatTextMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_RECEIVE_FRAGMENT_COLLECT_BOOST:
                return ReceiveFragmentCollectBoostMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            case ChatLogType.TYPE_SEND_PUBLIC_CHAT_WORD:
                return SendPublicChatTextMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnMsgFailedClickListener);
            case ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_REDPACKET:
                return ReceivePublicChatRedpacketMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
            /**
             * 技能
             */
            case ChatLogType.TYPE_SKILL_ORDER:
                return SkillOrderStateHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener, mOnOrderClickListener);
            /**
             * 其他
             */
            case ChatLogType.TYPE_CHAT_MATCH_SUCCESS_MSG:
                return ChatMatchSuccessMsgHolder.createHolder(parent,mOnAvatarClickListener);
            case ChatLogType.TYPE_REVOKE_MSG:
                return RevokeMsgHolder.createHolder(parent, mOnAvatarClickListener, mOnMsgClickListener, mOnMsgLongClickListener);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(ChatLogBaseHolder holder, int position) {
        //设置时间
        if (mData.size() > 1) {
            if (position == 0) {
                holder.setData(mData.get(position), true);
            } else {
                IMessage prevMessage = mData.get(position - 1);
                if (prevMessage != null && DataTimeUtils.isCloseEnough(mData.get(position).getTime(), prevMessage.getTime())) {
                    holder.setData(mData.get(position), false);
                } else {
                    holder.setData(mData.get(position), true);
                }
            }
        } else {
            //只有一条消息必须显示
            holder.setData(mData.get(position), true);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return mData.get(position).getMsgType();
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    public interface ChatLogType {

        //文字、图片、语音
        int TYPE_RECEIVE_TEXT_MSG = 0;
        int TYPE_RECEIVE_PICTURE_MSG = 1;
        int TYPE_RECEIVE_VOICE_MSG = 2;
        //文字、图片、语音
        int TYPE_SEND_TEXT_MSG = 3;
        int TYPE_SEND_PICTURE_MSG = 4;
        int TYPE_SEND_VOICE_MSG = 5;
        //其他
        int TYPE_REVOKE_MSG = 6;
        //礼物
        int TYPE_RECEIVE_GIFT_MSG = 7;
        int TYPE_SEND_GIFT_MSG = 8;
        //视频文件
        int TYPE_RECEIVE_VIDEO_MSG = 9;
        int TYPE_SEND_VIDEO_MSG = 10;
        //邀请进房
        int TYPE_RECEIVE_INVITE_ROOM = 11;
        int TYPE_SEND_INVITE_ROOM = 12;
        //热聊大厅 文字 礼物
        int TYPE_RECEIVE_PUBLIC_CHAT_GIFT = 13;
        int TYPE_RECEIVE_PUBLIC_CHAT_WORD = 14;
        int TYPE_SEND_PUBLIC_CHAT_WORD = 15;
        //技能
        int TYPE_SKILL_ORDER = 16;
        //热聊大厅 红包
        int TYPE_RECEIVE_PUBLIC_CHAT_REDPACKET = 17;
        //邀请组队
        int TYPE_RECEIVE_INVITE_TEAM = 18;
        int TYPE_SEND_INVITE_TEAM = 19;
        //表情
        int TYPE_SEND_EXPRESSION_MSG = 20;
        int TYPE_RECEIVE_EXPRESSION_MSG = 21;
        //语音通话
        int TYPE_SEND_CALL_VOICE_MSG = 22;
        int TYPE_RECEIVE_CALL_VOICE_MSG = 23;

        //速配成功
        int TYPE_CHAT_MATCH_SUCCESS_MSG = 24;

        //亲密关系
        int TYPE_SEND_RELATION_SHIP = 25;
        int TYPE_RECEIVE_RELATION_SHIP = 26;
        int TYPE_SEND_RELATION_SHIP_SPLIT = 27;
        int TYPE_RECEIVE_RELATION_SHIP_SPLIT = 28;

        //心动语音通话
        int TYPE_SEND_HEARTBEAT_CALL_VOICE_MSG = 29;
        int TYPE_RECEIVE_HEARTBEAT_CALL_VOICE_MSG = 30;
        //红包
        int TYPE_SEND_REDPACK_MSG = 31;
        int TYPE_RECEIVE_REDPACK_MSG = 32;
        // 热聊大厅碎片加成通知，不展示用户头像和昵称。
        int TYPE_RECEIVE_FRAGMENT_COLLECT_BOOST = 33;
    }
}
