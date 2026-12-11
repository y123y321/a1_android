package com.rance.chatui.adapter.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DataTimeUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;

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

public class ReceiveGiftMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar, mIvGift, mIvHeadWear;
    private TextView mTvNick, mTvGiftName, mTvLvNum;
    private TextView mTvDate;
    private RelativeLayout mRlItem;
    private ImageView mIvVip;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_gift_msg, parent, false);
        return new ReceiveGiftMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceiveGiftMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mIvGift = itemView.findViewById(R.id.mIvGift);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mTvGiftName = itemView.findViewById(R.id.mTvGiftName);
        mTvLvNum = itemView.findViewById(R.id.mTvLvNum);
        mTvDate = itemView.findViewById(R.id.tv_date);
        mRlItem = itemView.findViewById(R.id.mRlItem);
        mIvVip = itemView.findViewById(R.id.mIvVip);

        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvAvatar.setOnClickListener(this);
        mRlItem.setOnClickListener(this);
        mRlItem.setOnLongClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }
        mTvGiftName.setText("送你" + data.getImMessage().getGift().getGiftNum() + "个" + data.getImMessage().getGift().getGiftName());
        //头像
        FrescoExtKt.setControllerDefUrl(mIvAvatar, data.getHeader());
        FrescoExtKt.setControllerOriginal(mIvGift, data.getSource_url());

        if (data.getImMessage().getFromUser() != null && !TextUtils.isEmpty(data.getImMessage().getFromUser().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, data.getImMessage().getFromUser().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }


        mTvLvNum.setText("魅力值+" + data.getImMessage().getGift().getCharmAddNum());
//        mTvDate.setText(DataTimeUtils.getTimestampString(data.getTime()));
        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
    }
}
