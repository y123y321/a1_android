package com.yuyin.live.ui.account.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnMyDiscountAdapter extends BaseQuickAdapter<String , BaseViewHolder> implements LoadMoreModule {
    public HnMyDiscountAdapter(@Nullable List<String> data) {
        super(R.layout.adapter_my_discount,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, String item) {

    }
}
