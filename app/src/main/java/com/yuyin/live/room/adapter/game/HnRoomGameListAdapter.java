package com.yuyin.live.room.adapter.game;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnRoomGameMethodModel;

import java.util.List;

public class HnRoomGameListAdapter extends BaseQuickAdapter<HnRoomGameMethodModel.DBean.ListBean, BaseViewHolder> {

    public HnRoomGameListAdapter(@Nullable List<HnRoomGameMethodModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_room_game_list, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomGameMethodModel.DBean.ListBean item) {
        helper.setText(R.id.tvContent,item.getRoom_game_detail());
        helper.setText(R.id.tvTitle,item.getRoom_game_name());
    }
}
