package com.yuyin.live.ui.gift.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;

import java.util.List;

public class HnRecyclerIndicatorAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    private String mSelectItem = "1";

    public HnRecyclerIndicatorAdapter(@Nullable List<String> data) {
        super(R.layout.tx_adapter_recycler_indicator, data);
    }

    public void setSelectItem(int selectItem) {
        mSelectItem = String.valueOf(selectItem);
        notifyDataSetChanged();
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    @Override
    protected void convert(BaseViewHolder helper, String item) {
        if (mSelectItem.equals(item)) {
            helper.setBackgroundResource(R.id.mIvIndicator, R.drawable.shape_white_6);
        } else {
            helper.setBackgroundResource(R.id.mIvIndicator, R.drawable.shape_white_t50_6);
        }
    }
}
