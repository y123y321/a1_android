package com.yuyin.live.ui.home.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.yuyin.live.R;
import com.yuyin.live.room.entity.HnMicSeatVacancy;

import java.util.List;

/**
 * 首页直播列表的头
 */

public class HnHomeLiveRoomHeadAdapter extends CommRecyclerAdapter {
    private List<String> mData;

    public HnHomeLiveRoomHeadAdapter(@Nullable List<String> data) {
        mData = data;
    }

    @Override
    protected void onBindView(BaseViewHolder helper, int position) {
        if (position >= mData.size() || TextUtils.isEmpty(mData.get(position))) {
            if (position == 6) {
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.ivHead), R.drawable.icon_room_home_item_seat_add);
            } else {
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.ivHead), R.drawable.icon_room_home_item_seat);
            }
        } else {
            FrescoExtKt.setControllerDefStatic(helper.getView(R.id.ivHead), mData.get(position), 40);
        }
    }

    @Override
    protected int getLayoutID(int position) {
        return R.layout.adapter_home_live_room_head_item;
    }

    @Override
    public int getItemCount() {
        return Math.max(mData.size(), 6);
    }
}
/*
public class HnHomeLiveRoomHeadAdapter extends BaseQuickAdapter<String, BaseViewHolder> {

    public HnHomeLiveRoomHeadAdapter(@Nullable List<String> data) {
        super(R.layout.adapter_home_live_room_head_item, data);
    }

    @Override
    public int getItemCount() {
        return ;
    }

    @Override
    protected void convert(BaseViewHolder helper, String item) {
        if(TextUtils.isEmpty(item)){
            FrescoExtKt.setControllerDefRes( helper.getView(R.id.ivHead), R.drawable.icon_room_mic_user);
        }else {
            FrescoConfig.getGlideSmallGifControllerMostMin(getContext(), helper.getView(R.id.ivHead), item);
        }
    }

}
 */
