package com.rance.chatui.adapter.holder;

import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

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
import com.hn.library.utils.HnUiUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.HnChatContants;
import com.reslibrarytwo.model.HnLoginModel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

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

public class ChatMatchSuccessMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvRight;
    private FrescoImageView mIvLeft;


    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_match_success_msg, parent, false);
        return new ChatMatchSuccessMsgHolder(itemView, onAvatarClickListener);
    }

    private ChatMatchSuccessMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener) {
        super(itemView, onAvatarClickListener, null, null, null);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvRight = itemView.findViewById(R.id.iv_avatar);
        mIvLeft = itemView.findViewById(R.id.mIvLeft);
        mIvRight.setOnClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        FrescoExtKt.setControllerDefUrlNoPlace(mIvRight,data.getHeader());
        FrescoExtKt.setControllerDefUrlNoPlace(mIvLeft,HnUserControl.getInstance().getUserAvatar());
    }
}
