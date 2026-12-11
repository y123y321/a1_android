package com.yuyin.live.room.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnRoomMicCoinModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomMicCoinAdapter extends BaseQuickAdapter<HnRoomMicCoinModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnRoomMicCoinAdapter(@Nullable List<HnRoomMicCoinModel.DBean.ListBean> data) {
        super(R.layout.adapter_room_mic_coin, data);
        addChildClickViewIds(R.id.mIvImg);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomMicCoinModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getUser_avatar());
        if ("0".equals(item.getRoom_seat_number())) {
            helper.setText(R.id.mTvMic, "主持麦");
        } else {
            helper.setText(R.id.mTvMic, item.getRoom_seat_number() + "号麦");
        }
        helper.setText(R.id.mTvUserCoin, item.getUser_heart_value() + "");
        helper.setText(R.id.mTvAllCoin, "累计" + item.getRoom_seat_heart_value() + "");
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getRoom_seat_heart_stat_start(), "MM-dd HH:mm:ss") + "  至今");
    }
}
