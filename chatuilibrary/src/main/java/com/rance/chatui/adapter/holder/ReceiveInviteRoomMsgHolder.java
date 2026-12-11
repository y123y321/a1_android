package com.rance.chatui.adapter.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoImageView;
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

public class ReceiveInviteRoomMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar,mIvHeadWear;
    private TextView mTvNick;
    private TextView mTvHint,mTvContent;
    private TextView mTvDate;
    private ImageView mIvVip;
    private SuperTextView mIvAccept;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_invite_room_msg, parent, false);
        return new ReceiveInviteRoomMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceiveInviteRoomMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mTvHint = itemView.findViewById(R.id.mTvHint);
        mTvContent = itemView.findViewById(R.id.mTvContent);
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mIvAccept = itemView.findViewById(R.id.mIvAccept);

        mIvAvatar.setOnClickListener(this);
        mIvAccept.setOnClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }
        mTvHint.setText(data.getContent());
        mTvContent.setText(data.getRoomName()+"的房间");
        mTvContent.setSelected(true);
        FrescoExtKt.setControllerDefUrl(mIvAvatar, data.getHeader());

        if (data.getImMessage().getFromUser() != null && !TextUtils.isEmpty(data.getImMessage().getFromUser().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, data.getImMessage().getFromUser().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }
        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }

    }
}
