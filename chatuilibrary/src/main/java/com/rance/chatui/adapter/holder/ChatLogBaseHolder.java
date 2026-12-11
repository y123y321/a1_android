package com.rance.chatui.adapter.holder;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;

import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/3 10:41
 * 修改人：
 * 修改时间：2018/2/3 10:41
 * 修改备注：
 * Version:  1.0.0
 */

public abstract class ChatLogBaseHolder extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {
    private OnAvatarClickListener mOnAvatarClickListener;
    private OnMsgClickListener mOnMsgClickListener;
    private OnMsgLongClickListener mOnMsgLongClickListener;
    private OnMsgFailedClickListener mOnMsgFailedClickListener;
    private OnRelationShipListener onRelationShipListener;
    private OnRelationShipSplitListener onRelationShipSplitListener;

    public ChatLogBaseHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        this(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, null);
    }

    public ChatLogBaseHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener) {
        super(itemView);
        mOnAvatarClickListener = onAvatarClickListener;
        mOnMsgClickListener = onMsgClickListener;
        mOnMsgLongClickListener = onMsgLongClickListener;
        mOnMsgFailedClickListener = onMsgFailedClickListener;
    }

    public ChatLogBaseHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener,OnRelationShipListener onRelationShipListener) {
        super(itemView);
        mOnAvatarClickListener = onAvatarClickListener;
        mOnMsgClickListener = onMsgClickListener;
        mOnMsgLongClickListener = onMsgLongClickListener;
        mOnMsgFailedClickListener = onMsgFailedClickListener;
        this.onRelationShipListener = onRelationShipListener;
    }

    public ChatLogBaseHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnMsgFailedClickListener onMsgFailedClickListener, OnRelationShipSplitListener onRelationShipListener) {
        super(itemView);
        mOnAvatarClickListener = onAvatarClickListener;
        mOnMsgClickListener = onMsgClickListener;
        mOnMsgLongClickListener = onMsgLongClickListener;
        mOnMsgFailedClickListener = onMsgFailedClickListener;
        this.onRelationShipSplitListener = onRelationShipListener;
    }

    public void setData(IMessage data, boolean showTime) {
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.iv_avatar) {
            if (mOnAvatarClickListener != null) {
                mOnAvatarClickListener.onAvatarClickListener(getAdapterPosition());
            }
        } else if (id == R.id.tv_msg_content || id == R.id.tv_msg_content || id == R.id.rl_msg_content
                || id == R.id.iv_msg_content || id == R.id.iv_msg_content || id == R.id.mTvNoticeMsg
                || id == R.id.mIvAccept||id==R.id.mTvGo) {
            if (mOnMsgClickListener != null) {
                mOnMsgClickListener.onMsgClickListener(this, getAdapterPosition());
            }
        } else if (id == R.id.iv_failed) {
            if (mOnMsgFailedClickListener != null) {
                mOnMsgFailedClickListener.onMsgFailedClick(getAdapterPosition());
            }
        }
    }

    @Override
    public boolean onLongClick(View v) {
        if (mOnMsgLongClickListener != null) {
            mOnMsgLongClickListener.onMsgLongClickListener(this, getAdapterPosition());
        }
        return true;
    }
}
