package com.yuyin.live.ui.skill.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.yuyin.live.ui.chat.model.HnOrderMessageModel;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;

import java.util.List;

public class HnOrderMessageAdapter extends BaseQuickAdapter<HnOrderMessageModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnOrderMessageAdapter(@Nullable List<HnOrderMessageModel.DBean.ListBean> data) {
        super(R.layout.adapter_order_message, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnOrderMessageModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvSkillImg), item.getSkill_icon());
        helper.setText(R.id.mTvSkillName, item.getSkill_name());
        helper.setText(R.id.mTvSkillPrice, item.getMin_price() + "-" + item.getMax_price() + HnAppConfigUtil.getDiamondName());
        helper.setText(R.id.mTvSkillRemark, "备注：" + (TextUtils.isEmpty(item.getRemark()) ? "无需求" : item.getRemark()));
        helper.setText(R.id.mTvRoomName, item.getRoomNameMaxLength());

        if (TtRoomConstans.ORDER_STATE_CANCEL.equals(item.getState())
                || TtRoomConstans.ORDER_STATE_OVER.equals(item.getState())) {

            helper.setText(R.id.mTvTime,  TtRoomConstans.ORDER_STATE_OVER.equals(item.getState())?"已结束":"已取消");
            ((HnSkinTextView) helper.getView(R.id.mTvRoomName)).setRightDrawable(0);
            helper.setTextColor(R.id.mTvRoomName, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomName)).setRightDrawable(R.drawable.icon_order_message_choice);
            helper.setTextColor(R.id.mTvRoomName, ContextCompat.getColor(getContext(), R.color.main_color_theme));
            try {
                helper.setText(R.id.mTvTime, "已持续 " +getHour((System.currentTimeMillis() / 1000) - Integer.parseInt(item.getCreate_time())));
            } catch (Exception e) {
                helper.setText(R.id.mTvTime, "已结束");
                ((HnSkinTextView) helper.getView(R.id.mTvRoomName)).setRightDrawable(0);
                helper.setTextColor(R.id.mTvRoomName, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
            }
        }


    }

    public  String getHour(long seconds) {
        if (seconds==0) return "00:00:00";
        try {
        } catch (Exception e) {
            return "00:00:00";
        }
        long hour = seconds / 60 / 60;
        long minute = (seconds - hour * 60 * 60) / 60;
        long sec = (seconds - hour * 60 * 60) - minute * 60;
        if(hour>0){
            return ((hour<10)?("0"+hour):hour ) + ":" + ((minute<10)?("0"+minute): minute) + ":" + ((sec<10)?("0"+sec): sec);
        }else {
            return  ((minute<10)?("0"+minute): minute) + ":" + ((sec<10)?("0"+sec): sec);
        }


    }


}
