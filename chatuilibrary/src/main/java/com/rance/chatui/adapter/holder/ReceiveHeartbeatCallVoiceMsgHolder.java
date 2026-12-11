package com.rance.chatui.adapter.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.userguide.newbieguide.util.LogUtil;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.view.edit.HnSkinTextView;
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

public class ReceiveHeartbeatCallVoiceMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar, mIvHeadWear;
    private TextView mTvNick;
    private HnSkinTextView mTvMsgContent;
    private TextView mTvDate;
    private ImageView mIvVip, mIvSayHiTip;

    private FrescoImageView mIvLeftTop, mIvRightTop, mIvLeftBottom, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_heartbeat_call_voice_msg, parent, false);
        return new ReceiveHeartbeatCallVoiceMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceiveHeartbeatCallVoiceMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mTvMsgContent = itemView.findViewById(R.id.tv_msg_content);
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mIvSayHiTip = itemView.findViewById(R.id.mIvSayHiTip);
        mIvAvatar.setOnClickListener(this);
        mTvMsgContent.setOnClickListener(this);
        mTvMsgContent.setOnLongClickListener(this);


        mIvLeftTop = itemView.findViewById(R.id.mIvLeftTop);
        mIvRightTop = itemView.findViewById(R.id.mIvRightTop);
        mIvLeftBottom = itemView.findViewById(R.id.mIvLeftBottom);
        mIvBigLeftBottom = itemView.findViewById(R.id.mIvBigLeftBottom);
        mIvRightBottom = itemView.findViewById(R.id.mIvRightBottom);
        mIvBigRightBottom = itemView.findViewById(R.id.mIvBigRightBottom);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
            if (data.getTime() > 0) {
                mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
            } else {
                mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
            }
        } else {
            mTvDate.setVisibility(View.GONE);
        }
        if (MessageType.SAYHI.equals(data.getImMessage().getMsgType())) {
            mIvSayHiTip.setVisibility(View.VISIBLE);
        } else {
            mIvSayHiTip.setVisibility(View.GONE);
        }
        FrescoExtKt.setControllerDefUrl(mIvAvatar, data.getHeader());
        if (data.getImMessage().getFromUser() != null && !TextUtils.isEmpty(data.getImMessage().getFromUser().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, data.getImMessage().getFromUser().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }

        mTvMsgContent.setText(data.getImMessage().getContent());
        Context context = mTvMsgContent.getContext();
        LogUtil.e(data.getImMessage().getOrder_type());
        if (HnConstants.HeartBeat.SUPER_ORDER.equals(data.getImMessage().getOrder_type())) {
            //挚爱连麦
            mTvMsgContent.setBackground(ContextCompat.getDrawable(context, R.drawable.shape_chat_heartbeat_super_left_bg));
        } else {
            //心动连麦
            mTvMsgContent.setBackground(ContextCompat.getDrawable(context, R.drawable.shape_chat_heartbeat_normal_left_bg));
        }
    }
}
