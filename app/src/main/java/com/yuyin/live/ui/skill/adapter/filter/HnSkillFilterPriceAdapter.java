package com.yuyin.live.ui.skill.adapter.filter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.model.HnPriceFilterModel;

import java.util.List;

public class HnSkillFilterPriceAdapter extends BaseQuickAdapter<HnPriceFilterModel, BaseViewHolder> {

    public HnSkillFilterPriceAdapter(@Nullable List<HnPriceFilterModel> data) {
        super(R.layout.adapter_skill_filter_price2,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnPriceFilterModel item) {
        SuperTextView mTvPrice = helper.getView(R.id.mTvPrice);
        if (mTvPrice == null) return;
        mTvPrice.setText(item.getText());
        mTvPrice.setSelected(item.isCheck());
        if (item.isCheck()) {
            mTvPrice.setSolid(ContextCompat.getColor(getContext(),R.color.main_color_theme_tra_90));
        } else {
            mTvPrice.setSolid(ContextCompat.getColor(getContext(),R.color.comm_text_color_black_s_90));
        }
    }
}
