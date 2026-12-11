package com.yuyin.live.ui.account.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnExchangeCoinLogModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnAccountBiz;

import java.util.List;

/**
 */

public class HnExchangeCoinLogAdapter extends BaseQuickAdapter<HnExchangeCoinLogModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private String mExchangeType;

    public HnExchangeCoinLogAdapter(@Nullable List<HnExchangeCoinLogModel.DBean.ListBean> data, String type) {
        super(R.layout.adapter_exchange_coin_log, data);
        this.mExchangeType = type;
    }

    @Override
    protected void convert(BaseViewHolder helper, HnExchangeCoinLogModel.DBean.ListBean item) {
        switch (mExchangeType) {
            case HnAccountBiz.ACCOUNT_COIN_TECHNICIAN:
                helper.setText(R.id.mTvPrice, item.getConsume() + HnAppConfigUtil.getCoinName());
                helper.setText(R.id.mTvContent, HnUiUtils.getString(R.string.exchange) + item.getCoin() + HnAppConfigUtil.getDiamondName());
                break;
            case HnAccountBiz.ACCOUNT_DOT_TECHNICIAN:
                helper.setText(R.id.mTvPrice, item.getConsume() + HnAppConfigUtil.getDotName());
                helper.setText(R.id.mTvContent, HnUiUtils.getString(R.string.exchange) + item.getCoin() + HnAppConfigUtil.getDiamondName());
                break;
            case HnAccountBiz.ACCOUNT_TECHNICIAN:
                helper.setText(R.id.mTvPrice, item.getConsume() + HnAppConfigUtil.getDiamondName());
                helper.setText(R.id.mTvContent, HnUiUtils.getString(R.string.exchange) + item.getCoin() + HnAppConfigUtil.getCoinName());
                break;
            case HnAccountBiz.ACCOUNT_DOT:
            case HnAccountBiz.ACCOUNT_CASH:
            default:
                helper.setText(R.id.mTvPrice, item.getConsume() + HnAppConfigUtil.getDotName());
                helper.setText(R.id.mTvContent, HnUiUtils.getString(R.string.exchange) + item.getCoin() + HnAppConfigUtil.getCoinName());
                break;
        }
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "yyyy-MM-dd HH:mm:ss"));
    }
}
