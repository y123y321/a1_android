package com.yuyin.live.ui.skill.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.reslibrarytwo.model.HnMineSkillModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnOrderMessageSetAdapter extends BaseQuickAdapter<HnMineSkillModel.DBean.ListBean, BaseViewHolder> {

    public HnOrderMessageSetAdapter(@Nullable List<HnMineSkillModel.DBean.ListBean> data) {
        super(R.layout.adapter_order_message_set, data);
        addChildClickViewIds(R.id.mIvOpen);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMineSkillModel.DBean.ListBean item) {
        helper.setText(R.id.mTvName,item.getSkill_name());
        helper.getView(R.id.mIvOpen).setSelected("Y".equals(item.getTechnician_receive_flg()));
    }

}
