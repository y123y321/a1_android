package com.yuyin.live.ui.account.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnExchangeListModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnAccountBiz;

import java.util.List;

/**
 */

public class HnExchangeCoinAdapter extends BaseQuickAdapter<HnExchangeListModel.DBean.ListBean, BaseViewHolder> {
    private boolean isCoin = true;
    private String mType;
    public HnExchangeCoinAdapter(@Nullable List<HnExchangeListModel.DBean.ListBean> data, boolean isCoin,String type) {
        super(R.layout.adapter_exchange_coin, data);
        this.isCoin = isCoin;
        this.mType=type;
        addChildClickViewIds(R.id.mTvMoney);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnExchangeListModel.DBean.ListBean item) {
        HnSkinTextView mTvCoin = helper.getView(R.id.mTvCoin);
        mTvCoin.setText(HnUiUtils.getString(R.string.exchange) + item.getCoin() + (isCoin ? HnAppConfigUtil.getCoinName() : HnAppConfigUtil.getDiamondName()));

        mTvCoin.setLeftDrawable(isCoin ? R.drawable.icon_coin_92 : R.drawable.icon_diamond_big);
        switch (mType){
            case HnAccountBiz.ACCOUNT_DOT:
            case HnAccountBiz.ACCOUNT_DOT_TECHNICIAN:
            case HnAccountBiz.ACCOUNT_CASH:
                helper.setText(R.id.mTvMoney,  item.getConsume()+" "+HnAppConfigUtil.getDotName());
            break;
            case HnAccountBiz.ACCOUNT_TECHNICIAN:
                helper.setText(R.id.mTvMoney,  item.getConsume()+" "+HnAppConfigUtil.getDiamondName());
                break;
            case HnAccountBiz.ACCOUNT_COIN_TECHNICIAN:
                helper.setText(R.id.mTvMoney,  item.getConsume()+" "+HnAppConfigUtil.getCoinName());
                break;

        }
    }
}
