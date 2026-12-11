package com.rance.chatui.adapter.holder;

import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.hn.library.HnBaseApplication;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DataTimeUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.util.HnChatContants;

import java.io.File;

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

public class SendVideoMsgHolder extends ChatLogBaseHolder {

    private TextView mTvDate;
    private ImageView mIvFailed, mIvVip;
    private ProgressBar mPbSending;
    private FrescoImageView mIvAvatar,mIvHeadWear;
    private TextView mTvNick;
    private FrescoImageView mIvMsgContent;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_send_video_msg, parent, false);
        return new SendVideoMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
    }

    private SendVideoMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvDate =  itemView.findViewById(R.id.tv_date);
        mIvFailed =  itemView.findViewById(R.id.iv_failed);
        mIvVip =  itemView.findViewById(R.id.mIvVip);
        mPbSending =  itemView.findViewById(R.id.pb_sending);
        mIvAvatar =  itemView.findViewById(R.id.iv_avatar);
        mTvNick =  itemView.findViewById(R.id.tv_nick);
        mIvMsgContent =  itemView.findViewById(R.id.iv_msg_content);
        mIvHeadWear =  itemView.findViewById(R.id.mIvHeadWear);
        mIvAvatar.setOnClickListener(this);
        mIvMsgContent.setOnClickListener(this);
        mIvMsgContent.setOnLongClickListener(this);
        mIvFailed.setOnClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        super.setData(data, showTime);
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }


       FrescoExtKt.setControllerDefUrl(mIvAvatar, HnUserControl.getInstance().getUserAvatar());


        if (TextUtils.isEmpty(data.getImMessage().getFile().getVideoCoverUrl()) && !TextUtils.isEmpty(data.getFilepath())) {
            Glide.with(HnBaseApplication.getContext()).load(Uri.fromFile(new File(data.getFilepath()))).dontAnimate().into(mIvMsgContent);
        } else {
           FrescoExtKt.setControllerDefUrl(mIvMsgContent,data.getImMessage().getFile().getVideoCoverUrl());
        }

        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime()+ ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
//        mTvDate.setText(DataTimeUtils.getTimestampString(data.getTime()));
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
