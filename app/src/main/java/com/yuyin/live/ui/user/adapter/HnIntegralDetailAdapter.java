package com.yuyin.live.ui.user.adapter;

import androidx.annotation.Nullable;
import android.text.TextUtils;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnIntegralDetailModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnIntegralDetailAdapter extends BaseQuickAdapter<HnIntegralDetailModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnIntegralDetailAdapter(@Nullable List<HnIntegralDetailModel.DBean.ListBean> data) {
        super(R.layout.adapter_integral_detail, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnIntegralDetailModel.DBean.ListBean item) {
        helper.setText(R.id.mTvIntegral, item.getScore() + "积分");
        helper.setText(R.id.mTvContent, item.getRemark());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));
        if (!TextUtils.isEmpty(item.getCreate_time())) {
            if (DataTimeUtils.IsToday(Long.parseLong(item.getCreate_time()))) {
                helper.setText(R.id.mTvTime, "今天  " + HnDateUtils.dateFormat(item.getCreate_time(), "HH:mm:ss"));
            } /*else if (DataTimeUtils.IsYesterday(Long.parseLong(item.getCreate_time()))) {
                ((TextView) helper.getView(R.id.mTvDay)).setText(R.string.yesteday);
                ((TextView) helper.getView(R.id.mTvTime)).setText(HnDateUtils.dateFormat(item.getCreate_time(), "HH:mm:ss"));
            }*/ else {
                helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));
            }
        }

    }
}
