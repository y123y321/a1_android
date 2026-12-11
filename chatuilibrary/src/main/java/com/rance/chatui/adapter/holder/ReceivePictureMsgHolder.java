package com.rance.chatui.adapter.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DataTimeUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageType;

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

public class ReceivePictureMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar,mIvHeadWear;
    private TextView mTvNick;
    private FrescoImageView mIvMsgContent;
    private TextView mTvDate;
    private ImageView mIvVip;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_picture_msg, parent, false);
        return new ReceivePictureMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceivePictureMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar =  itemView.findViewById(R.id.iv_avatar);
        mIvHeadWear =  itemView.findViewById(R.id.mIvHeadWear);
        mTvNick =  itemView.findViewById(R.id.tv_nick);
        mIvMsgContent =  itemView.findViewById(R.id.iv_msg_content);
        mTvDate =  itemView.findViewById(R.id.tv_date);
        mIvVip =  itemView.findViewById(R.id.mIvVip);
        mIvAvatar.setOnClickListener(this);
        mIvMsgContent.setOnClickListener(this);
        mIvMsgContent.setOnLongClickListener(this);
    }

    @Override
    public void setData(final IMessage data, boolean showTime) {
        super.setData(data, showTime);
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }

        //头像

        FrescoExtKt.setControllerDefUrl(mIvAvatar,data.getHeader());

        if (data.getImMessage().getFromUser() != null && !TextUtils.isEmpty(data.getImMessage().getFromUser().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, data.getImMessage().getFromUser().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }

        if (MessageType.READ_DESTORY.equals(data.getReadType())) {
          FrescoExtKt.setControllerDefRes(mIvMsgContent,R.drawable.icon_msg_destory);
        } else if (MessageType.READ_ONCE.equals(data.getReadType())) {
            FrescoExtKt.setControllerBlur(mIvMsgContent,data.getFileUrl(),8,100);
        } else {
           FrescoExtKt.setControllerDefUrl(mIvMsgContent,data.getFileUrl());
        }
//        mTvDate.setText(DataTimeUtils.getTimestampString(data.getTime()));
        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
    }
}
