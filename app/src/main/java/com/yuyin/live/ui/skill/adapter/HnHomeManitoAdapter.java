package com.yuyin.live.ui.skill.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnHomeManitoModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnHomeManitoAdapter extends BaseQuickAdapter<HnHomeManitoModel.DBean.ListBean, BaseViewHolder> {

    public HnHomeManitoAdapter(@Nullable List<HnHomeManitoModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_manitor, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeManitoModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getTechnician_cover());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvSkillName, item.getSkill_name());
        helper.setText(R.id.mTvIntro, item.getTechnician_intro());
        helper.setText(R.id.mTvSkillPrice, item.getTechnician_coin() + HnAppConfigUtil.getDiamondName() + "/" + item.getSkill_single_unit());


    }

}
