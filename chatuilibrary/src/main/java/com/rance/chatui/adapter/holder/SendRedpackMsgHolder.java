package com.rance.chatui.adapter.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.config.LyRedpacketContents;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DataTimeUtils;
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

public class SendRedpackMsgHolder extends ChatLogBaseHolder {

    private TextView mTvDate;
    private ImageView mIvFailed, mIvVip;
    private ProgressBar mPbSending;
    private FrescoImageView mIvHeadWear, mIvAvatar;
    private TextView mTvNick;
    private TextView mTvContent, mTvCoin,mTvState;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_send_redpack_msg, parent, false);
        return new SendRedpackMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onMsgFailedClickListener);
    }

    private SendRedpackMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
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
        mTvContent = itemView.findViewById(R.id.mTvContent);
        mTvCoin = itemView.findViewById(R.id.mTvCoin);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mTvState = itemView.findViewById(R.id.mTvState);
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
                mTvState.setText( "已送出");
                break;

        }
//            mTvExpNum.setText(HnUiUtils.getString(R.string.anchor_level_name)+"+" + data.getAnchorLvNum());

//        mTvDate.setText(DataTimeUtils.getTimestampString(data.getTime()));
        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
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

        if (HnUserControl.getInstance().getUserInfo() != null && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }

    }
}
