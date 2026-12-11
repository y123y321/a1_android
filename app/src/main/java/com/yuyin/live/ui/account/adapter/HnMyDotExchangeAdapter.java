package com.yuyin.live.ui.account.adapter;

import android.text.TextUtils;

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

public class HnMyDotExchangeAdapter extends BaseQuickAdapter<HnExchangeListModel.DBean.ListBean, BaseViewHolder> {
    public HnMyDotExchangeAdapter(@Nullable List<HnExchangeListModel.DBean.ListBean> data) {
        super(R.layout.adapter_recharge_jinbi, data);
    }

    private String mSelectId;
    private String mSelectCoin;

    @Override
    protected void convert(BaseViewHolder helper, HnExchangeListModel.DBean.ListBean item) {
        helper.setText(R.id.mTvCoin, item.getCoin());
        helper.setText(R.id.mTvCoinName, HnAppConfigUtil.getCoinName());
        HnSkinTextView mTvMoney = helper.getView(R.id.mTvMoney);
        mTvMoney.setText(item.getConsume());
        mTvMoney.setLeftDrawable(R.drawable.icon_dot_30);
        if (item.getCombo_id().equals(mSelectId)) {
            helper.setVisible(R.id.mIvBg, true);
        } else {
            helper.setVisible(R.id.mIvBg, false);
        }
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    public void setSelectId(String id) {
        mSelectId = id;
    }
    public void setSelectCoin(String coin) {
        mSelectCoin = coin;
    }

    public void clearSelect() {
        mSelectId = null;
        mSelectCoin = null;
    }

    public String getSelectId() {
       return mSelectId ;
    }
    public String getSelectCoin() {
       return mSelectCoin ;
    }
    public boolean haveSelect(){
        return !TextUtils.isEmpty(mSelectId);
    }
}
