package com.rance.chatui.adapter.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.util.EmotionUtils;

/** Hot-chat activity notice without user identity UI. */
public class ReceiveFragmentCollectBoostMsgHolder extends ChatLogBaseHolder {
    private final TextView messageView;

    public static ChatLogBaseHolder createHolder(ViewGroup parent,
                                                  OnAvatarClickListener onAvatarClickListener,
                                                  OnMsgClickListener onMsgClickListener,
                                                  OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_receive_fragment_collect_boost_msg, parent, false);
        return new ReceiveFragmentCollectBoostMsgHolder(
                itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceiveFragmentCollectBoostMsgHolder(View itemView,
                                                  OnAvatarClickListener onAvatarClickListener,
                                                  OnMsgClickListener onMsgClickListener,
                                                  OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        messageView = itemView.findViewById(R.id.tv_msg_content);
        messageView.setOnClickListener(this);
        messageView.setOnLongClickListener(this);
    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        messageView.setText(EmotionUtils.getEmotionContent(
                itemView.getContext(), messageView, data.getContent()));
    }
}
