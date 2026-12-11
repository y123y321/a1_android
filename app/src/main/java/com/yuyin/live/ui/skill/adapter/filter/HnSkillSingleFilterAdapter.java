package com.yuyin.live.ui.skill.adapter.filter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop;
import com.yuyin.live.ui.skill.model.HnSexFilterModel;

import java.util.List;

import androidx.annotation.Nullable;

public class HnSkillSingleFilterAdapter extends BaseQuickAdapter<HnSexFilterModel, BaseViewHolder> {
    private String mType;

    public HnSkillSingleFilterAdapter(@Nullable List<HnSexFilterModel> data) {
        super(R.layout.adapter_skill_single_filter, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSexFilterModel item) {
        if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV().equals(mType)) {
            if(!"0".equals(item.getId())){
                helper.setText(R.id.mTvPrice, "Lv"+item.getId() + item.getText());
            }else {
                helper.setText(R.id.mTvPrice, item.getText());
            }
        } else {
            helper.setText(R.id.mTvPrice,  item.getText());
        }

        helper.getView(R.id.mTvPrice).setSelected(item.isCheck());
    }

    public void setType(String type) {
        mType = type;
    }
}
