package com.yuyin.live.room.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnRoomEarningsSearchModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomEaringsDayAdapter extends BaseQuickAdapter<HnRoomEarningsSearchModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnRoomEaringsDayAdapter(@Nullable List<HnRoomEarningsSearchModel.DBean.ListBean> data) {
        super(R.layout.adapter_exchange_coin_log, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomEarningsSearchModel.DBean.ListBean item) {
        helper.setText(R.id.mTvPrice, item.getTotal_coin() + HnAppConfigUtil.getmConfihBean().getCoin_name());
        helper.setText(R.id.mTvContent, item.getGift_name());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));
    }
    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
