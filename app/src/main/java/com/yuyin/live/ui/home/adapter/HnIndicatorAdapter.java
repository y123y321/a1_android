package com.yuyin.live.ui.home.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.widget.ImageView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;

import java.util.List;

public class HnIndicatorAdapter extends BaseQuickAdapter<Boolean, BaseViewHolder> {
    public HnIndicatorAdapter( @Nullable List<Boolean> data) {
        super(R.layout.adapter_item_indicator, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, Boolean item) {
        ImageView ivIndicator = helper.getView(R.id.ivIndicator);
        if (item){
            ivIndicator.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.recommond_room_check));
        }else {
            ivIndicator.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.recommond_room_uncheck));
        }
    }
}
