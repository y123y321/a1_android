package com.yuyin.live.ui.skill.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.reslibrarytwo.model.HnSkillTypeConfigModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillMangerAdapter2 extends BaseQuickAdapter<HnSkillTypeConfigModel.DBean.ListBean, BaseViewHolder> {

    public HnSkillMangerAdapter2(@Nullable List<HnSkillTypeConfigModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_manager2, data);
        addChildClickViewIds(R.id.mIvOpen,R.id.rlPrice,R.id.tvWithTime);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSkillTypeConfigModel.DBean.ListBean item) {
        helper.setText(R.id.mTvSkillName, item.getAccompany_type());
        helper.getView(R.id.mIvOpen).setSelected("Y".equals(item.getSelected()));
        helper.setText(R.id.tvCoinType,  HnAppConfigUtil.getDiamondName() + "起");
        helper.setText(R.id.tvCoinPrice,  item.getMin_price() + " ");
        helper.setText(R.id.tvWithTime,  "陪伴时长");

    }
}
