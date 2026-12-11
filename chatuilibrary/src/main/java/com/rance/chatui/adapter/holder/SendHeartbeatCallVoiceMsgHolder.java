package com.rance.chatui.adapter.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.userguide.newbieguide.util.LogUtil;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.util.HnChatContants;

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

public class SendHeartbeatCallVoiceMsgHolder extends ChatLogBaseHolder {

    private TextView mTvDate;
    private ImageView mIvFailed, mIvVip, mIvSayHiTip;
    private ProgressBar mPbSending;
    private FrescoImageView mIvAvatar, mIvHeadWear;
    private TextView mTvNick;
    private HnSkinTextView mTvMsgContent;

    private FrescoImageView mIvLeftTop, mIvRightTop, mIvLeftBottom, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_send_heartbeat_call_voice_msg, parent, false);
        return new SendHeartbeatCallVoiceMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
    }

    private SendHeartbeatCallVoiceMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvFailed = itemView.findViewById(R.id.iv_failed);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mIvSayHiTip = itemView.findViewById(R.id.mIvSayHiTip);
        mPbSending = itemView.findViewById(R.id.pb_sending);
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mTvMsgContent = itemView.findViewById(R.id.tv_msg_content);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvAvatar.setOnClickListener(this);
        mTvMsgContent.setOnClickListener(this);
        mTvMsgContent.setOnLongClickListener(this);
        mIvFailed.setOnClickListener(this);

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
        FrescoExtKt.setControllerDefUrl(mIvAvatar, HnUserControl.getInstance().getUserAvatar());

        if (HnChatContants.CHAT_ITEM_SEND_ERROR == data.getSendState()) {
            mIvFailed.setVisibility(View.VISIBLE);
            mPbSending.setVisibility(View.GONE);
        } else if (HnChatContants.CHAT_ITEM_SEND_SUCCESS == data.getSendState()) {
            mIvFailed.setVisibility(View.GONE);
            mPbSending.setVisibility(View.GONE);
        } else {
            mIvFailed.setVisibility(View.GONE);
            mPbSending.setVisibility(View.VISIBLE);
        }

        mTvMsgContent.setText(data.getImMessage().getContent());
        Context context = mTvMsgContent.getContext();
        LogUtil.e(data.getImMessage().getOrder_type());
        if (HnConstants.HeartBeat.SUPER_ORDER.equals(data.getImMessage().getOrder_type())) {
            //挚爱连麦
            mTvMsgContent.setBackground(ContextCompat.getDrawable(context, R.drawable.shape_chat_heartbeat_super_right_bg));
        } else {
            //心动连麦
            mTvMsgContent.setBackground(ContextCompat.getDrawable(context, R.drawable.shape_chat_heartbeat_normal_right_bg));
        }
    }
}
