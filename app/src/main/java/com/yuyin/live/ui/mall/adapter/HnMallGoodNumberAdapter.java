package com.yuyin.live.ui.mall.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.reslibrarytwo.model.HnGoodNumberModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnMallGoodNumberAdapter extends BaseQuickAdapter<HnGoodNumberModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private int mSelectItem = -1;

    public HnMallGoodNumberAdapter(@Nullable List<HnGoodNumberModel.DBean.ListBean> data) {
        super(R.layout.adapter_mall_good_number, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnGoodNumberModel.DBean.ListBean item) {
        helper.setText(R.id.mTvGoodNumber, item.getSpecial_number());
        helper.setText(R.id.mTvName, item.getSpecial_number_name());
        helper.setText(R.id.mTvPrice, item.getSpecial_number_coin());

        if (mSelectItem == getData().indexOf(item)) {
            helper.setTextColor(R.id.mTvGoodNumber, 0xffFF6600);
            helper.setGone(R.id.mIvSelect, false);
        } else {
            helper.setTextColor(R.id.mTvGoodNumber, ContextCompat.getColor(getContext(), R.color.comm_text_color_black));
            helper.setGone(R.id.mIvSelect, true);
        }
    }

    public void setSelectItem(int pos) {
        mSelectItem = pos;
        notifyDataSetChanged();
    }
}
