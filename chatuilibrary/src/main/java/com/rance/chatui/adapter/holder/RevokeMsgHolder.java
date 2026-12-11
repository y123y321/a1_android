package com.rance.chatui.adapter.holder;

import androidx.core.content.ContextCompat;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.control.HnUserControl;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnUiUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageType;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/3 10:23
 * 修改人：
 * 修改时间：2018/2/3 10:23
 * 修改备注：
 * Version:  1.0.0
 */

public class RevokeMsgHolder extends ChatLogBaseHolder {
    private TextView mTvDate;
    private TextView mTvNoticeMsg;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_revoke_msg, parent, false);
        return new RevokeMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private RevokeMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvDate = itemView.findViewById(R.id.tv_date);
        mTvNoticeMsg = itemView.findViewById(R.id.mTvNoticeMsg);
        mTvNoticeMsg.setOnClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        super.setData(data, showTime);
        if (MessageType.NOTICE.equals(data.getImMessage().getMsgType())) {
            mTvDate.setVisibility(View.GONE);
        } else {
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
        }

        try {
            if (MessageType.BEAT.equals(data.getImMessage().getMsgType())) {
                if (HnUserControl.getInstance().isMe(data.getFromUserId())) {
                    String nickname = data.getImMessage().getToUser().getUser_nickname();
                    HnColorfulNicknameUtil.setNicknameInText(mTvNoticeMsg, "你 “拍了拍” " + nickname,
                            nickname, data.getImMessage().getToUser().getUser_colorful_nickname());
                } else {
                    String nickname = data.getImMessage().getFromUser().getUser_nickname();
                    HnColorfulNicknameUtil.setNicknameInText(mTvNoticeMsg, nickname + " “拍了拍” 你",
                            nickname, data.getImMessage().getFromUser().getUser_colorful_nickname());
                }
            } else if (MessageType.NOTICE_CLICK_GIFT.equals(data.getClickType())) {
                if (TextUtils.isEmpty(data.getContent())) {
                    data.setContent(HnUiUtils.getString(R.string.chat_default_send_gift));
                }
                String addStr = "    点击送礼";
                SpannableString spannableNotice = new SpannableString(data.getContent() + addStr);
                spannableNotice.setSpan(
                        new ForegroundColorSpan(
                                ContextCompat.getColor(HnUiUtils.getContext(), R.color.comm_text_color_main)),
                        data.getContent().length(),
                        data.getContent().length() + addStr.length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                mTvNoticeMsg.setText(spannableNotice);
            } else if (MessageType.NOTICE_CLICK_FOLLOW.equals(data.getClickType())) {
                if (TextUtils.isEmpty(data.getContent())) {
                    data.setContent(HnUiUtils.getString(R.string.chat_default_follow));
                }
                String addStr = "    点击关注";
                SpannableString spannableNotice = new SpannableString(data.getContent() + addStr);
                spannableNotice.setSpan(
                        new ForegroundColorSpan(
                                ContextCompat.getColor(HnUiUtils.getContext(), R.color.comm_text_color_main)),
                        data.getContent().length(), data.getContent().length() + addStr.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                mTvNoticeMsg.setText(spannableNotice);
            }  else if (MessageType.NOTICE_CLICK_CHAT.equals(data.getClickType())) {
                mTvNoticeMsg.setText(data.getContent());
            } else {
                if (!TextUtils.isEmpty(data.getContent())) {
                    mTvNoticeMsg.setText(data.getContent());
                }
            }
        }catch (Exception e){}
    }
}
