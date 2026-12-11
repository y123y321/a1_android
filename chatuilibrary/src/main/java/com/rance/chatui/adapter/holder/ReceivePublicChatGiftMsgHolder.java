package com.rance.chatui.adapter.holder;

import com.hn.library.utils.HnColorfulNicknameUtil;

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
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.EmotionUtils;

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

public class ReceivePublicChatGiftMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar, mIvHeadWear,mIvMedal,mIvHeadTitle;
    private HnSkinTextView mTvNick,mIvNewUser;
    private ImageView mIvTopUserRichLv, mIvTopUserCharmLv;
    private TextView mTvMsgContent;
    private ImageView mIvVip, mIvGoodNumber;

    private FrescoImageView mIvLeftTop, mIvRightTop, mIvLeftBottom, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_public_chat_text_msg, parent, false);
        return new ReceivePublicChatGiftMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceivePublicChatGiftMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mIvTopUserRichLv = itemView.findViewById(R.id.mIvRichLv);
        mIvTopUserCharmLv = itemView.findViewById(R.id.mIvCharmLv);
        mIvMedal = itemView.findViewById(R.id.mIvMedal);
        mIvHeadTitle = itemView.findViewById(R.id.mIvHeadTitle);
        mTvMsgContent = itemView.findViewById(R.id.tv_msg_content);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mIvGoodNumber = itemView.findViewById(R.id.mIvGoodNumber);
        mIvNewUser = itemView.findViewById(R.id.mIvNewUser);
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
    public void setData(final IMessage data, boolean showTime) {
        mTvMsgContent.setText(EmotionUtils.getEmotionContent(itemView.getContext(), mTvMsgContent,
                data.getImMessage().getGift().getSend_user_nickname() + "  送给  " + data.getImMessage().getGift().getGet_user_nickname()
                        + "  " + data.getImMessage().getGift().getGiftName() + " x" + data.getImMessage().getGift().getGiftNum()));
        FrescoExtKt.setControllerDefUrl(mIvAvatar, data.getHeader());

        if (data.getImMessage().getFromUser() != null && !TextUtils.isEmpty(data.getImMessage().getFromUser().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, data.getImMessage().getFromUser().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }
        HnLevelUtil.setUserLevel(mIvTopUserCharmLv, data.getImMessage().getFromUser().getUser_charm_level(),
                mIvTopUserRichLv, data.getImMessage().getFromUser().getUser_rich_level(),
                mIvMedal, data.getImMessage().getFromUser().getUser_nobility_source(),
                mIvHeadTitle, data.getImMessage().getFromUser().getUser_title_source()
        );
        if (data.getImMessage().getFromUser().getUserShowNew()) {
            HnLevelUtil.setNewUserIcon(mIvNewUser,data.getImMessage().getFromUser().getUser_agent_category());
            mIvNewUser.setVisibility(View.VISIBLE);
        } else {
            mIvNewUser.setVisibility(View.GONE);
        }
        if (HnUserControl.getInstance().isGoodUserNumber(data.getImMessage().getFromUser().getUser_number(), "")) {
            mIvGoodNumber.setVisibility(View.VISIBLE);
        } else {
            mIvGoodNumber.setVisibility(View.GONE);
        }
        mTvNick.setText( HnColorfulNicknameUtil.buildNickname(data.getImMessage().getFromUser().getUser_nickname(), data.getImMessage().getFromUser().getUser_colorful_nickname()));

        IMMessageImpl.UserBean fromUser = data.getImMessage().getFromUser();
        if (fromUser.getUser_bubble_info() != null) {
            if (!TextUtils.isEmpty(fromUser.getUser_bubble_info().getUser_bubble_9patch())) {
                Glide.with(itemView.getContext())
                        .asBitmap()
                        .load(fromUser.getUser_bubble_info().getUser_bubble_9patch())
                        .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
                                    if (mTvMsgContent != null)
                                        mTvMsgContent.setBackground(drawable);    //设置背景
                                } else {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(),resource.getHeight()), new Rect(), null);
                                    if (mTvMsgContent != null) {
                                        mTvMsgContent.setBackground(drawable);
                                    }
                                }
                            }        //设置宽高
                });
            } else {
                setContentBgSex(data.getImMessage().getFromUser().getUser_gender());
            }

            ChatUiUtils.setBubbleGif(fromUser.getUser_bubble_info().getUser_bubble_gif_list(), mIvLeftTop, mIvLeftBottom, mIvRightTop, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom);
        } else {
            setContentBgSex(data.getImMessage().getFromUser().getUser_gender());
            ChatUiUtils.setBubbleGif(null, mIvLeftTop, mIvLeftBottom, mIvRightTop, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom);
        }


    }

    private void setContentBgSex(String sex) {
        if (mTvMsgContent == null) return;
        mTvMsgContent.setBackgroundResource(R.drawable.shape_public_chat_left_normal_bg);
        /*if (HnConstants.BOY.equals(sex)) {
            mTvMsgContent.setBackgroundResource(R.drawable.shape_public_chat_left_boy_bg);
        } else {
            mTvMsgContent.setBackgroundResource(R.drawable.shape_public_chat_left_gril_bg);
        }*/
    }
}
