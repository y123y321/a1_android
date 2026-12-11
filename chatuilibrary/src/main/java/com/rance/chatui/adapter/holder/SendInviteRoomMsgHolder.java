package com.rance.chatui.adapter.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoImageView;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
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

public class SendInviteRoomMsgHolder extends ChatLogBaseHolder {

    private TextView mTvDate;
    private ImageView mIvFailed, mIvVip;
    private ProgressBar mPbSending;
    private FrescoImageView mIvAvatar,mIvHeadWear;
    private TextView mTvNick;
    private TextView mTvHint, mTvContent;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_send_invite_room_msg, parent, false);
        return new SendInviteRoomMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
    }

    private SendInviteRoomMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvFailed = itemView.findViewById(R.id.iv_failed);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mPbSending = itemView.findViewById(R.id.pb_sending);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mTvHint = itemView.findViewById(R.id.mTvHint);
        mTvContent = itemView.findViewById(R.id.mTvContent);
        mIvAvatar.setOnClickListener(this);
        mIvFailed.setOnClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }
        mTvHint.setText(data.getContent());
        mTvContent.setText(data.getRoomName() + "的房间");
        mTvContent.setSelected(true);
//        mTvDate.setText(DataTimeUtils.getTimestampString(data.getTime()));
        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
        //头像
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

        if (HnUserControl.getInstance().getUserInfo() != null && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }

    }
}
