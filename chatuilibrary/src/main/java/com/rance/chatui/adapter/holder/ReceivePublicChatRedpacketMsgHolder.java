package com.rance.chatui.adapter.holder;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/3 9:48
 * 修改人：
 * 修改时间：2018/2/3 9:48
 * 修改备注：
 * Version:  1.0.0
 */

public class ReceivePublicChatRedpacketMsgHolder extends ChatLogBaseHolder {

    private TextView mTvName,mTvRoomName,mTvGo;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_public_chat_redpacket_msg, parent, false);
        return new ReceivePublicChatRedpacketMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceivePublicChatRedpacketMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvName = itemView.findViewById(R.id.mTvName);
        mTvRoomName = itemView.findViewById(R.id.mTvRoomName);
        mTvGo = itemView.findViewById(R.id.mTvGo);
        mTvGo.setOnClickListener(this);

    }

    @Override
    public void setData(final IMessage data, boolean showTime) {
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(data.getImMessage().getFromUser().getUser_nickname(), data.getImMessage().getFromUser().getUser_colorful_nickname()));
        mTvRoomName.setText("在【"+data.getImMessage().getRoomNameMaxLength()+"】发红包啦!");
    }

}
