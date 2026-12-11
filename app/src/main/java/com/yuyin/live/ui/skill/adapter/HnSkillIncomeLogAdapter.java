package com.yuyin.live.ui.skill.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnSkillIncomeLogModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillIncomeLogAdapter extends BaseQuickAdapter<HnSkillIncomeLogModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnSkillIncomeLogAdapter(@Nullable List<HnSkillIncomeLogModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_income_log, data);
        addChildClickViewIds(R.id.mIvHead);
    }

    @Override
    protected void convert(BaseViewHolder helper,HnSkillIncomeLogModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead),item.getUser_avatar());
        helper.setText(R.id.mTvCoin, "+"+ HnUtils.setTwoPoint(item.getOrder_get_dot()) + HnAppConfigUtil.getDotName());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvSkill, item.getSkill_name());
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getOrder_finish_time(), "MM-dd HH:mm"));
        helper.setText(R.id.mTvSkillTag, String.format("%1s   %2s",item.getOrder_accompany_type(),item.getOrder_skill_unit()));


    }
}
