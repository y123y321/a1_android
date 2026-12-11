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
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;

public class ReceiveRelationShipMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar,mIvHeadWear;
    private TextView mTvDate;
    private ImageView mIvVip;

    private QMUISpanTouchFixTextView tvRelationHint;
    private TextView tvRelationText;
    private TextView tvRelationRefruse;
    private TextView tvRelationSure;
    private FrescoImageView mIvGift;
    private View viewSpace;
    private OnRelationShipListener mOnRelationShipListener;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener,OnRelationShipListener mOnRelationShipListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_relation_ship, parent, false);
        return new ReceiveRelationShipMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener,mOnRelationShipListener);
    }

    private ReceiveRelationShipMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener,OnRelationShipListener mOnRelationShipListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener,null,mOnRelationShipListener);
        this.mOnRelationShipListener = mOnRelationShipListener;
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvDate = itemView.findViewById(R.id.tv_date);
        mIvAvatar = itemView.findViewById(R.id.iv_avatar);
        mIvHeadWear = itemView.findViewById(R.id.mIvHeadWear);
        mIvVip = itemView.findViewById(R.id.mIvVip);
        mIvAvatar.setOnClickListener(this);

        tvRelationHint = itemView.findViewById(R.id.tvRelationHint);
        tvRelationText = itemView.findViewById(R.id.tvRelationText);
        tvRelationRefruse = itemView.findViewById(R.id.tvRelationRefruse);
        tvRelationSure = itemView.findViewById(R.id.tvRelationSure);
        mIvGift = itemView.findViewById(R.id.mIvGift);
        viewSpace = itemView.findViewById(R.id.viewSpace);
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

        if (data.getImMessage() != null && data.getImMessage().getIntimacy_relation() != null){
            String text = "我送出了" +
                            data.getImMessage().getIntimacy_relation().getRelation_name() + "信物" +
                            "，想要和你结成" +
                            data.getImMessage().getIntimacy_relation().getRelation_name()
                            + "关系。";

            tvRelationHint.setText(generateSp(
                    text,data.getImMessage().getIntimacy_relation().getRelation_name() + "信物",data.getImMessage().getIntimacy_relation().getRelation_name() + "关系"
            ));
            tvRelationText.setText("“" + data.getImMessage().getIntimacy_relation().getDeclaration() + "”");
            FrescoExtKt.setControllerDefUrl(mIvGift,data.getImMessage().getIntimacy_relation().getRelation_gift_url());

            //四种状态：0=等待接受,1=已经接受,2=已经拒绝,3=超时失效,4=已经解散,5=已经重建
            if (!TextUtils.isEmpty(data.getImMessage().getIntimacy_relation().getOperate_status())){
                switch (data.getImMessage().getIntimacy_relation().getOperate_status()){
                    case "0":
                        viewSpace.setVisibility(View.VISIBLE);
                        tvRelationRefruse.setVisibility(View.VISIBLE);
                        tvRelationRefruse.setSelected(true);
                        tvRelationRefruse.setText("拒绝");
                        tvRelationSure.setVisibility(View.VISIBLE);
                        tvRelationSure.setSelected(true);
                        tvRelationSure.setText("同意");
                        tvRelationRefruse.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (mOnRelationShipListener != null){
                                    mOnRelationShipListener.onRefuse(data.getImMessage(),getAdapterPosition());
                                }
                            }
                        });
                        tvRelationSure.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (mOnRelationShipListener != null){
                                    mOnRelationShipListener.onAccept(data.getImMessage(),getAdapterPosition());
                                }
                            }
                        });
                        break;
                    case "1":
                        viewSpace.setVisibility(View.GONE);
                        tvRelationRefruse.setVisibility(View.GONE);
                        tvRelationSure.setVisibility(View.VISIBLE);
                        tvRelationSure.setSelected(false);
                        tvRelationSure.setText("已同意");
                        tvRelationRefruse.setOnClickListener(null);
                        tvRelationSure.setOnClickListener(null);
                        break;
                    case "2":
                        viewSpace.setVisibility(View.GONE);
                        tvRelationRefruse.setVisibility(View.VISIBLE);
                        tvRelationRefruse.setSelected(false);
                        tvRelationRefruse.setText("已拒绝");
                        tvRelationSure.setVisibility(View.GONE);
                        tvRelationRefruse.setOnClickListener(null);
                        tvRelationSure.setOnClickListener(null);
                        break;
                    case "3":
                        viewSpace.setVisibility(View.GONE);
                        tvRelationRefruse.setVisibility(View.VISIBLE);
                        tvRelationRefruse.setSelected(false);
                        tvRelationRefruse.setText("已失效");
                        tvRelationSure.setVisibility(View.GONE);
                        tvRelationRefruse.setOnClickListener(null);
                        tvRelationSure.setOnClickListener(null);
                        break;
                    default:
                        viewSpace.setVisibility(View.GONE);
                        tvRelationRefruse.setVisibility(View.GONE);
                        tvRelationSure.setVisibility(View.GONE);
                        tvRelationRefruse.setOnClickListener(null);
                        tvRelationSure.setOnClickListener(null);
                        break;
                }
            }
        }

    }

    private SpannableString generateSp(String text, String text1, String text2) {
        SpannableString sp = new SpannableString(text);
        try {
            sp.setSpan(new QMUITouchableSpan(Color.parseColor("#FFFF00"),
                    Color.parseColor("#FFFF00"),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) { }
            }, text.indexOf(text1),text.indexOf(text1)+text1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

            sp.setSpan(new QMUITouchableSpan(Color.parseColor("#FFFF00"),
                    Color.parseColor("#FFFF00"),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) { }
            }, text.indexOf(text2),text.indexOf(text2)+text2.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        }catch (Exception e){}
        return sp;
    }
}