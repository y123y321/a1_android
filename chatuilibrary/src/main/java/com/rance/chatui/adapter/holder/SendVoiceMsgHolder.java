package com.rance.chatui.adapter.holder;

import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.glide.GlideUtil;
import com.hn.library.utils.DataTimeUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.HnChatContants;
import com.reslibrarytwo.model.HnLoginModel;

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

public class SendVoiceMsgHolder extends ChatLogBaseHolder {

    private TextView mTvDate;
    private ImageView mIvFailed, mIvVip;
    private ProgressBar mPbSending;
    private FrescoImageView mIvAvatar, mIvHeadWear;
    private TextView mTvNick;
    private RelativeLayout mRlMsgContent;
    private TextView mTvVoiceDuration;
    private ImageView mIvVoiceTint;

    private FrescoImageView mIvLeftTop, mIvRightTop, mIvLeftBottom, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_send_voice_msg, parent, false);
        return new SendVoiceMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
    }

    private SendVoiceMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvFailed = itemView.findViewById(R.id.iv_failed);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mPbSending = itemView.findViewById(R.id.pb_sending);
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mRlMsgContent = itemView.findViewById(R.id.rl_msg_content);
        mTvVoiceDuration = itemView.findViewById(R.id.tv_voice_duration);
        mIvVoiceTint = itemView.findViewById(R.id.iv_voice_tint);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvAvatar.setOnClickListener(this);
        mRlMsgContent.setOnClickListener(this);
        mRlMsgContent.setOnLongClickListener(this);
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
        } else {
            mTvDate.setVisibility(View.GONE);
        }

        mTvVoiceDuration.setText(ChatUiUtils.formatTime(data.getVoiceTime()));
        FrescoExtKt.setControllerDefUrl(mIvAvatar, HnUserControl.getInstance().getUserAvatar());

        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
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


        HnLoginModel.DBean userInfo = HnUserControl.getInstance().getUserInfo();
        if (userInfo != null && userInfo.getUser_bubble_info() != null) {
            if (!TextUtils.isEmpty(userInfo.getUser_bubble_info().getUser_bubble_9patch())) {
                Glide.with(itemView.getContext())
                        .asBitmap()
                        .load(userInfo.getUser_bubble_info().getUser_bubble_9patch())//签到整体 背景
                        .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
                                    mRlMsgContent.setBackground(drawable);    //设置背景
                                }else {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(),resource.getHeight()), new Rect(), null);
                                    if (mRlMsgContent != null) {
                                        mRlMsgContent.setBackground(drawable);
                                    }
                                }
                            }        //设置宽高
                });
            }

            ChatUiUtils.setBubbleGif(userInfo.getUser_bubble_info().getUser_bubble_gif_list(), mIvLeftTop, mIvLeftBottom, mIvRightTop, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom);
        }

        if (HnUserControl.getInstance().getUserInfo() != null && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }
    }
}
