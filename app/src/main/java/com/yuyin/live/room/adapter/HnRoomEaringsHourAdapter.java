package com.yuyin.live.room.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnRoomEarningsSearchModel;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnRoomEarningHourModel;

import java.util.List;

/**
 */

public class HnRoomEaringsHourAdapter extends BaseQuickAdapter<HnRoomEarningHourModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnRoomEaringsHourAdapter(@Nullable List<HnRoomEarningHourModel.DBean.ListBean> data) {
        super(R.layout.adapter_room_earings_hour, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomEarningHourModel.DBean.ListBean item) {
        helper.setText(R.id.mTvPrice, String.format("本小时流水：%1s",item.getRoom_stat_consume_coin() ));
        helper.setText(R.id.mTvContent, String.format("进房人次：%1s",item.getRoom_stat_enter_user_count()));
        helper.setText(R.id.mTvTime,item.getRoom_stat_time()+"-"+HnDateUtils.getDateByAddHour(item.getRoom_stat_time(),60));

        helper.setText(R.id.mTvHourPayNew,String.format("付费新用户：%1s",item.getRoom_stat_new_user_count()));
        helper.setText(R.id. mTvHourPayNewCoin,String.format("新用户消费：%1s",item.getRoom_stat_new_consume_coin()));
        helper.setText(R.id. mTvHourPayOld,String.format("付费老用户：%1s",item.getRoom_stat_old_user_count()));
        helper.setText(R.id. mTvHourPayOldCoin,String.format("老用户消费：%1s",item.getRoom_stat_old_consume_coin()));

    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
