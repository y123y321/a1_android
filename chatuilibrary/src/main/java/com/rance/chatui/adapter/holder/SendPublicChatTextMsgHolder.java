package com.rance.chatui.adapter.holder;

import android.graphics.Bitmap;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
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
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.EmotionUtils;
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

public class SendPublicChatTextMsgHolder extends ChatLogBaseHolder {

    private ImageView mIvFailed, mIvVip, mIvGoodNumber;
    private ProgressBar mPbSending;
    private FrescoImageView mIvAvatar, mIvHeadWear,mIvMedal,mIvHeadTitle;

    private TextView mTvMsgContent;

    private HnSkinTextView mTvNick,mIvNewUser;
    private ImageView mIvTopUserRichLv, mIvTopUserCharmLv;

    private FrescoImageView mIvLeftTop, mIvRightTop, mIvLeftBottom, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_send_public_chat_text_msg, parent, false);
        return new SendPublicChatTextMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
    }

    private SendPublicChatTextMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvFailed = itemView.findViewById(R.id.iv_failed);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mPbSending = itemView.findViewById(R.id.pb_sending);
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mTvMsgContent = itemView.findViewById(R.id.tv_msg_content);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvGoodNumber = itemView.findViewById(R.id.mIvGoodNumber);
        mIvNewUser = itemView.findViewById(R.id.mIvNewUser);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mIvTopUserRichLv = itemView.findViewById(R.id.mIvRichLv);
        mIvTopUserCharmLv = itemView.findViewById(R.id.mIvCharmLv);
        mIvMedal = itemView.findViewById(R.id.mIvMedal);
        mIvHeadTitle = itemView.findViewById(R.id.mIvHeadTitle);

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
        if (HnUserControl.getInstance().getUserInfo() != null) {
            HnLevelUtil.setUserLevel(mIvTopUserCharmLv, HnUserControl.getInstance().getUserInfo().getUser_charm_level(),
                    mIvTopUserRichLv, HnUserControl.getInstance().getUserInfo().getUser_rich_level(),
                    mIvMedal, HnUserControl.getInstance().getUserInfo().getUser_nobility_source(),
                    mIvHeadTitle, HnUserControl.getInstance().getUserInfo().getUser_title_source()
            );

            if (HnUserControl.getInstance().getUserShowNew()) {
                HnLevelUtil.setNewUserIcon(mIvNewUser,HnUserControl.getInstance().getUserAgentCategory());
                mIvNewUser.setVisibility(View.VISIBLE);
            } else {
                mIvNewUser.setVisibility(View.GONE);
            }
            if (HnUserControl.getInstance().isGoodUserNumber(HnUserControl.getInstance().getUserNumber(), "")) {
                mIvGoodNumber.setVisibility(View.VISIBLE);
            } else {
                mIvGoodNumber.setVisibility(View.GONE);
            }
        } else {
            HnLevelUtil.setUserLevel(mIvTopUserCharmLv, "1",
                    mIvTopUserRichLv,"1",
                    mIvMedal,null
            );
            mTvNick.setLeftDrawable(0);
            mIvGoodNumber.setVisibility(View.GONE);
            mIvNewUser.setVisibility(View.GONE);
        }
        IMMessageImpl.UserBean fromUser = data.getImMessage() == null
                ? null : data.getImMessage().getFromUser();
        String nickname = fromUser == null || TextUtils.isEmpty(fromUser.getUser_nickname())
                ? HnUserControl.getInstance().getUserName() : fromUser.getUser_nickname();
        Object colorfulNickname = fromUser == null || fromUser.getUser_colorful_nickname() == null
                ? HnUserControl.getInstance().getUserColorfulNickname()
                : fromUser.getUser_colorful_nickname();
        HnColorfulNicknameUtil.setNickname(mTvNick, nickname, colorfulNickname);


        mTvMsgContent.setText(EmotionUtils.getEmotionContent(itemView.getContext(), mTvMsgContent, data.getContent()));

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
                                NinePatchDrawable drawable = ChatUiUtils.createBubbleDrawable(resource);
                                if (mTvMsgContent != null) {
                                    mTvMsgContent.setBackground(drawable);
                                }
                            }        //设置宽高
                });
            } else {
                mTvMsgContent.setBackgroundResource(R.drawable.shape_public_chat_right_normal_bg);
            }

            ChatUiUtils.setBubbleGif(userInfo.getUser_bubble_info().getUser_bubble_gif_list(), mIvLeftTop, mIvLeftBottom, mIvRightTop, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom);
        } else {
            mTvMsgContent.setBackgroundResource(R.drawable.shape_public_chat_right_normal_bg);
            ChatUiUtils.setBubbleGif(null, mIvLeftTop, mIvLeftBottom, mIvRightTop, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom);
        }

        if (HnUserControl.getInstance().getUserInfo() != null && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }

    }
}
