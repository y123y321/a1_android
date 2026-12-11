package com.yuyin.live.ui.skill.adapter.filter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.reslibrarytwo.model.HnSkillFilterModel;
import com.yuyin.live.R;

import java.util.List;

public class HnSkillFilterCoinPriceAdapter extends BaseQuickAdapter<HnSkillFilterModel.DBean.PriceBean, BaseViewHolder> {

    public HnSkillFilterCoinPriceAdapter(@Nullable List<HnSkillFilterModel.DBean.PriceBean> data) {
        super(R.layout.adapter_skill_filter_price2,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSkillFilterModel.DBean.PriceBean item) {
        SuperTextView mTvPrice = helper.getView(R.id.mTvPrice);
        if (mTvPrice == null) return;
        mTvPrice.setText(item.getMin() + "-" + (0 == item.getMax() ? "以上" : item.getMax()));
        mTvPrice.setSelected(item.isCheck());
        if (item.isCheck()) {
            mTvPrice.setSolid(ContextCompat.getColor(getContext(),R.color.main_color_theme_tra_90));
        } else {
            mTvPrice.setSolid(ContextCompat.getColor(getContext(),R.color.comm_text_color_black_s_90));
        }
    }
}
