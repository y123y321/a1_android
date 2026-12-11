package com.yuyin.live.ui.skill.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillAuthCateAdapter extends BaseQuickAdapter<HnSkillAllCateModel.DBean.ListBean, BaseViewHolder> {
    public HnSkillAuthCateAdapter(@Nullable List<HnSkillAllCateModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_auth_choose, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSkillAllCateModel.DBean.ListBean item) {
        helper.setText(R.id.mTvTitle,item.getSkill_name());
        helper.setText(R.id.mTvContent,item.getSkill_slogan());
        helper.getView(R.id.mTvTitle).setSelected(!"1".equals(item.getSkill_text_color()));
        helper.getView(R.id.mTvContent).setSelected(!"1".equals(item.getSkill_text_color()));
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImg),item.getSkill_icon_v3(),FrescoExtKt.Width_Size_Max);

        //'C(审核中)', 'N(审核未通过)', 'none(未提交)'
        switch (item.getCertification_flg()) {
            case "C":
                helper.setGone(R.id.mIvState,false);
                break;
            case "N":
            default:
            case "none":
                helper.setGone(R.id.mIvState,true);
                break;
        }
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
