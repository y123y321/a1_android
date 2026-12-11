package com.rance.chatui.adapter.holder;

import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.glide.GlideUtil;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.util.ChatUiUtils;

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

public class ReceiveCallVoiceMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar,mIvHeadWear;
    private TextView mTvNick;
    private HnSkinTextView mTvMsgContent;
    private TextView mTvDate;
    private ImageView mIvVip, mIvSayHiTip;

    private FrescoImageView mIvLeftTop, mIvRightTop, mIvLeftBottom, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_call_voice_msg, parent, false);
        return new ReceiveCallVoiceMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceiveCallVoiceMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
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

        IMMessageImpl.UserBean fromUser = data.getImMessage().getFromUser();
        if (fromUser.getUser_bubble_info() != null) {
            if (!TextUtils.isEmpty(fromUser.getUser_bubble_info().getUser_bubble_9patch())) {
                Glide.with(itemView.getContext())
                        .asBitmap()
                        .load(fromUser.getUser_bubble_info().getUser_bubble_9patch())//签到整体 背景
                        .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
                                    mTvMsgContent.setBackground(drawable);    //设置背景
                                    mTvMsgContent.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(), R.color.comm_text_color_white));
                                }else {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(),resource.getHeight()), new Rect(), null);
                                    mTvMsgContent.setBackground(drawable);    //设置背景
                                    mTvMsgContent.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(), R.color.comm_text_color_white));
                                }
                            }        //设置宽高

                });
            }

            ChatUiUtils.setBubbleGif(fromUser.getUser_bubble_info().getUser_bubble_gif_list(),mIvLeftTop,mIvLeftBottom,mIvRightTop,mIvRightBottom,mIvBigLeftBottom,mIvBigRightBottom);
        }
        if (fromUser.getUser_bubble_info() != null) {
            if (!TextUtils.isEmpty(fromUser.getUser_bubble_info().getUser_bubble_9patch())) {
                //有气泡
                mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_right_ok);
            }else {
                mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_left_ok);
            }
        }else {
            mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_left_ok);
        }
        if(MessageType.CallType.Call_Offline.equals(data.getImMessage().getTextType())){
            mTvMsgContent.setText("离线未接听");
        }else  if(MessageType.CallType.Call_Wheat.equals(data.getImMessage().getTextType())){
            mTvMsgContent.setText("在麦上未接听");
        }else  if(MessageType.CallType.Call_Answer_HangUp.equals(data.getImMessage().getTextType())){
            mTvMsgContent.setText("通话时长 "+ChatUiUtils.getChatTime(data.getImMessage().getUser_chat_duration()));
            if (fromUser.getUser_bubble_info() != null) {
                if (!TextUtils.isEmpty(fromUser.getUser_bubble_info().getUser_bubble_9patch())) {
                    //有气泡
                    mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_right_no);
                }else {
                    mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_left_no);
                }
            }else {
                mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_left_no);
            }
        }else  if(MessageType.CallType.Call_Automatic_HangUp.equals(data.getImMessage().getTextType())){
            mTvMsgContent.setText("对方已取消语音通话");
        }else  if(MessageType.CallType.Call_CallIn.equals(data.getImMessage().getTextType())){
            mTvMsgContent.setText("忙线未接听");
            if (fromUser.getUser_bubble_info() != null) {
                if (!TextUtils.isEmpty(fromUser.getUser_bubble_info().getUser_bubble_9patch())) {
                    //有气泡
                    mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_right_no);
                }else {
                    mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_left_no);
                }
            }else {
                mTvMsgContent.setLeftDrawable(R.drawable.chat_call_voice_left_no);
            }
        }else  if(MessageType.CallType.Call_HangUp.equals(data.getImMessage().getTextType())){
            mTvMsgContent.setText("对方已取消语音通话");
        }else  if(MessageType.CallType.Call_Refuse.equals(data.getImMessage().getTextType())){
            mTvMsgContent.setText("已拒绝语音通话");
        }


    }
}
