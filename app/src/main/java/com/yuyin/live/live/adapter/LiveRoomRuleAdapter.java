package com.yuyin.live.live.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.widget.LinearLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.List;

public class LiveRoomRuleAdapter extends BaseQuickAdapter<TtEnterRoomMessageModel.DBean.SeatConfig, BaseViewHolder> {

    public LiveRoomRuleAdapter(@Nullable List<TtEnterRoomMessageModel.DBean.SeatConfig> data) {
        super(R.layout.adapter_item_live_room_rule,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, TtEnterRoomMessageModel.DBean.SeatConfig item) {
        helper.setText(R.id.tvCharmLevel,item.getCharm_level_show());
        helper.setText(R.id.tvMicNum,item.getCan_open_seat_number_show());

        LinearLayout llLiveRoomRuleItem = helper.getView(R.id.llLiveRoomRuleItem);
        if (helper.getAdapterPosition() % 2 != 0){
            llLiveRoomRuleItem.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.bg_live_room_rule_dialog_single));
        }else {
            llLiveRoomRuleItem.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.bg_live_room_rule_dialog_double));
        }
    }
}
