package com.rance.chatui.adapter.holder;

import androidx.core.content.ContextCompat;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.config.HnSkillConstans;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnDateUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.IMessage;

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

public class SkillOrderStateHolder extends ChatLogBaseHolder {
    private TextView mTvDate;
    private TextView mTvStateTitle, mTvStateHint, mTvTime, mTvSkillName, mTvAccompanyType, tvOrderTime;
    private SuperTextView mTvSkillOperation;
    private OnOrderClickListener mOnOrderClickListener;
    private RelativeLayout mLlOrderClick;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener,
                                                 OnMsgLongClickListener onMsgLongClickListener, OnOrderClickListener onOrderClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_skill_order_state, parent, false);
        return new SkillOrderStateHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener, onOrderClickListener);
    }

    private SkillOrderStateHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener,
                                  OnMsgLongClickListener onMsgLongClickListener, OnOrderClickListener onOrderClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        this.mOnOrderClickListener = onOrderClickListener;
        initView(itemView);
    }

    private void initView(View itemView) {
        mTvDate = itemView.findViewById(R.id.tv_date);
        mTvStateTitle = itemView.findViewById(R.id.mTvStateTitle);
        mTvStateHint = itemView.findViewById(R.id.mTvStateHint);
        mTvTime = itemView.findViewById(R.id.mTvTime);
        mTvSkillName = itemView.findViewById(R.id.mTvSkillName);
        mTvAccompanyType = itemView.findViewById(R.id.mTvAccompanyType);
        mTvSkillOperation = itemView.findViewById(R.id.mTvSkillOperation);
        mLlOrderClick = itemView.findViewById(R.id.mLlOrderClick);
        tvOrderTime = itemView.findViewById(R.id.tvOrderTime);

    }

    @Override
    public void setData(IMessage data, boolean showTime) {
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
            if (data.getTime() > 0) {
                mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
            } else {
                mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
            }
        } else {
            mTvDate.setVisibility(View.GONE);
        }  //时间


        final IMMessageImpl.OrderBean mOrder = data.getImMessage().getOrder();
        if (mOrder == null) return;
        tvOrderTime.setText(mOrder.getOrder_count() + "");
        mTvSkillOperation.setVisibility(View.GONE);
        mTvSkillName.setText(mOrder.getSkill_name());
        mTvAccompanyType.setText(String.format("%1s  %2s", mOrder.getOrder_accompany_type(), mOrder.getOrder_skill_unit()));
        mTvTime.setText(HnDateUtils.dateFormat(mOrder.getOrder_create_time(), "yyyy-MM-dd HH:mm"));
        clickItem(mOrder, true);
        if (HnUserControl.getInstance().isMe(data.getFromUserId())) {
            mTvStateTitle.setText(data.getImMessage().getTitle());
            mTvStateHint.setText(data.getImMessage().getUser_content());
            //下单
            switch (mOrder.getOrder_status()) {
                case HnSkillConstans.ORDER_WaitPay:

                    break;
                case HnSkillConstans.ORDER_Running://进行中
                    if (HnSkillConstans.CHAT_OrderUserSureFinish == data.getImMessage().getOrder().getAction_status()) {

                    }
                    break;
                case HnSkillConstans.ORDER_WaitUserSure://确认完成
                    if (HnSkillConstans.CHAT_OrderUserSureFinish == data.getImMessage().getOrder().getAction_status()
                            || HnSkillConstans.CHAT_OrderHasOperation == data.getImMessage().getOrder().getAction_status()) {
                        mTvSkillOperation.setText("已确认");
                        mTvSkillOperation.setVisibility(View.VISIBLE);
                        mTvSkillOperation.setSolid(Color.parseColor("#ffCCCBD0"));
                    } else {
                        mTvSkillOperation.setText("确认");
                        mTvSkillOperation.setVisibility(View.VISIBLE);
                        mTvSkillOperation.setSolid(ContextCompat.getColor(mTvSkillOperation.getContext(),R.color.comm_text_color_main));
                        mTvSkillOperation.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (mOnOrderClickListener != null) {
                                    mOnOrderClickListener.onOrderClickListener(getAdapterPosition(), 1, mOrder.getOrder_id(), false);
                                }
                            }
                        });
                    }
                    break;
                case HnSkillConstans.ORDER_WaitComment://待评价
                    if (HnSkillConstans.CHAT_OrderUserCommented == data.getImMessage().getOrder().getAction_status()) {
                    } else {
                    }
                    break;
                case HnSkillConstans.ORDER_WaitTake://待接单
                case HnSkillConstans.ORDER_AdvancedApply://提前服务
                case HnSkillConstans.ORDER_RefundFinish:
                case HnSkillConstans.ORDER_WaitServe://待服务
                case HnSkillConstans.ORDER_CheckReject://结果驳回
                case HnSkillConstans.ORDER_Cancel://已取消
                case HnSkillConstans.ORDER_Refuse://已拒绝
                case HnSkillConstans.ORDER_Finish://已完成
                default:
                    break;
            }
        } else {
            //接单
            mTvStateTitle.setText(data.getImMessage().getTechnician_title());
            mTvStateHint.setText(data.getImMessage().getTechnician_content());
            switch (mOrder.getOrder_status()) {
                case HnSkillConstans.ORDER_WaitTake://待接单
                    if (HnSkillConstans.CHAT_OrderUserCancel == data.getImMessage().getOrder().getAction_status()
                            || HnSkillConstans.CHAT_OrderRefuseOrder == data.getImMessage().getOrder().getAction_status()
                            || HnSkillConstans.CHAT_OrderHasOperation == data.getImMessage().getOrder().getAction_status()) {
                        mTvSkillOperation.setText(R.string.order_receiving);
                        mTvSkillOperation.setSolid(Color.parseColor("#ffCCCBD0"));
                        mTvSkillOperation.setVisibility(View.VISIBLE);
                    } else if (HnSkillConstans.CHAT_OrderAcceptOrder == data.getImMessage().getOrder().getAction_status()) {
                        mTvSkillOperation.setText("已接单");
                        mTvSkillOperation.setSolid(Color.parseColor("#ffCCCBD0"));
                        mTvSkillOperation.setVisibility(View.VISIBLE);
                    } else {
                        mTvSkillOperation.setText(R.string.order_receiving);
                        mTvSkillOperation.setSolid(ContextCompat.getColor(mTvSkillOperation.getContext(),R.color.comm_text_color_main));
                        mTvSkillOperation.setVisibility(View.VISIBLE);
                        mTvSkillOperation.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (mOnOrderClickListener != null) {
                                    mOnOrderClickListener.onOrderClickListener(getAdapterPosition(), 1, mOrder.getOrder_id(), false);
                                }
                            }
                        });
                    }
                    break;
                case HnSkillConstans.ORDER_WaitServe://待服务
                    mTvSkillOperation.setText("开始陪伴");
                    mTvSkillOperation.setVisibility(View.VISIBLE);
                    if (HnSkillConstans.CHAT_OrderClickNowServer == data.getImMessage().getOrder().getAction_status()
                    ||HnSkillConstans.CHAT_OrderHasOperation == data.getImMessage().getOrder().getAction_status()
                    ||HnSkillConstans.CHAT_OrderAutoStart == data.getImMessage().getOrder().getAction_status()) {
                        mTvSkillOperation.setSolid(Color.parseColor("#ffCCCBD0"));
                    } else {
                        mTvSkillOperation.setSolid(ContextCompat.getColor(mTvSkillOperation.getContext(),R.color.comm_text_color_main));
                        mTvSkillOperation.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (mOnOrderClickListener != null) {
                                    mOnOrderClickListener.onOrderClickListener(getAdapterPosition(), 1, mOrder.getOrder_id(), false);
                                }
                            }
                        });
                    }
                    break;
                case HnSkillConstans.ORDER_Running://进行中
                case HnSkillConstans.ORDER_CheckReject:
                    mTvSkillOperation.setText("陪伴完成");
                    mTvSkillOperation.setVisibility(View.VISIBLE);
                    if (HnSkillConstans.CHAT_OrderSubmitResult == data.getImMessage().getOrder().getAction_status()
                            || HnSkillConstans.CHAT_OrderHasOperation == data.getImMessage().getOrder().getAction_status()) {
                        mTvSkillOperation.setSolid(Color.parseColor("#ffCCCBD0"));
//                        mTvSkillOperation.setText(HnSkillConstans.ORDER_Running.equals(mOrder.getOrder_status()) ? "已提交" : "已修改");
                    } else {
                        mTvSkillOperation.setSolid(ContextCompat.getColor(mTvSkillOperation.getContext(),R.color.comm_text_color_main));
//                        mTvSkillOperation.setText(HnSkillConstans.ORDER_Running.equals(mOrder.getOrder_status()) ? R.string.submit_result : R.string.change_result);
                        mTvSkillOperation.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (mOnOrderClickListener != null) {
                                    mOnOrderClickListener.onOrderClickListener(getAdapterPosition(), 1, mOrder.getOrder_id(), false);
                                }
                            }
                        });
                    }
                    break;
                case HnSkillConstans.ORDER_Finish:
                    break;
                case HnSkillConstans.ORDER_RefundFinish:
                case HnSkillConstans.ORDER_WaitComment://已完成
                case HnSkillConstans.ORDER_AdvancedApply://提前服务申请
                case HnSkillConstans.ORDER_WaitUserSure://等待用户确认
                case HnSkillConstans.ORDER_Cancel://已取消
                case HnSkillConstans.ORDER_Refuse://已拒绝
                default:
                    break;
            }
        }
    }

    private void clickItem(final IMMessageImpl.OrderBean order, final boolean toDetail) {
        mLlOrderClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mOnOrderClickListener != null) {
                    mOnOrderClickListener.onOrderClickListener(getAdapterPosition(), 0, order.getOrder_id(), toDetail);
                }
            }
        });
    }

}
