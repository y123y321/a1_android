package com.rance.chatui.adapter.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.config.LyRedpacketContents;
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

public class ReceiveRedpackMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar, mIvHeadWear;
    private TextView mTvNick, mTvContent, mTvCoin,mTvState;
    private TextView mTvDate;
    private ImageView mIvVip;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_redpack_msg, parent, false);
        return new ReceiveRedpackMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceiveRedpackMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mTvNick = itemView.findViewById(R.id.tv_nick);
        mTvContent = itemView.findViewById(R.id.mTvContent);
        mTvCoin = itemView.findViewById(R.id.mTvCoin);
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mTvState = itemView.findViewById(R.id.mTvState);

        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvAvatar.setOnClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }
        mTvContent.setText(data.getImMessage().getRepacket_content());
        mTvCoin.setText(data.getImMessage().getRepacket_coin());
        switch (data.getImMessage().getRepacket_state()) {
            case LyRedpacketContents.Open_Can:
                mTvState.setText("未领取");
                break;
            case LyRedpacketContents.Open_NotCan:
                mTvState.setText("不可领取");
                break;
            case LyRedpacketContents.Open_Expires:
                mTvState.setText( "已过期");
                break;
            case LyRedpacketContents.Open_Sack:
                mTvState.setText( "已抢光");
                break;
            case LyRedpacketContents.Open_Have:
            case LyRedpacketContents.Open_RepeatGet:
            default:
                mTvState.setText( "已到账");
                break;

        }        //头像
        FrescoExtKt.setControllerDefUrl(mIvAvatar, data.getHeader());

        if (data.getImMessage().getFromUser() != null && !TextUtils.isEmpty(data.getImMessage().getFromUser().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, data.getImMessage().getFromUser().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }


        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
    }
}
