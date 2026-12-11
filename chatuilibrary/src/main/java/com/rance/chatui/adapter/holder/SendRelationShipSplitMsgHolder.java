package com.rance.chatui.adapter.holder;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.DateUtils;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;

public class SendRelationShipSplitMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar, mIvHeadWear;
    private TextView mTvDate;
    private ImageView mIvVip;

    private TextView tvRelationDate;
    private OnRelationShipListener mOnRelationShipListener;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnRelationShipListener mOnRelationShipListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_send_relation_ship_split, parent, false);
        return new SendRelationShipSplitMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, mOnRelationShipListener);
    }

    private SendRelationShipSplitMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener, OnRelationShipListener mOnRelationShipListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, null, mOnRelationShipListener);
        this.mOnRelationShipListener = mOnRelationShipListener;
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvAvatar.setOnClickListener(this);

        tvRelationDate = itemView.findViewById(R.id.tvRelationDate);
    }

    @Override
    public void setData(final IMessage data, boolean showTime) {
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }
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

        try {
            if (data.getImMessage() != null && data.getImMessage().getIntimacy_relation() != null) {
                String relationName = data.getImMessage().getIntimacy_relation().getRelation_name() + "关系";
                String name = "";
                if (data.getImMessage().getToUser() != null) {
                    name = data.getImMessage().getToUser().getUser_nickname();
                }
                if (tvRelationDate != null) {
                    String text = "已申请和" + name + "解除\n" + relationName;
                    tvRelationDate.setText(generateSp(text, relationName));
                }
            }
        } catch (Exception e) {
//            e.printStackTrace();
        }
    }

    private SpannableString generateSp(String text, String text1, String text2) {
        SpannableString sp = new SpannableString(text);
        try {
            sp.setSpan(new QMUITouchableSpan(Color.parseColor("#FFFF00"),
                    Color.parseColor("#FFFF00"),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, text.indexOf(text1), text.indexOf(text1) + text1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

            sp.setSpan(new QMUITouchableSpan(Color.parseColor("#FFFF00"),
                    Color.parseColor("#FFFF00"),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, text.indexOf(text2), text.indexOf(text2) + text2.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        } catch (Exception e) {
        }
        return sp;
    }

    private SpannableString generateSp(String text, String text1) {
        SpannableString sp = new SpannableString(text);
        try {
            sp.setSpan(new QMUITouchableSpan(Color.parseColor("#FFFF00"),
                    Color.parseColor("#FFFF00"),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, text.indexOf(text1), text.indexOf(text1) + text1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        } catch (Exception e) {
        }
        return sp;
    }
}