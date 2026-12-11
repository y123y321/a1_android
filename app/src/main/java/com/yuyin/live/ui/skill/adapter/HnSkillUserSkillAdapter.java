package com.yuyin.live.ui.skill.adapter;

import androidx.annotation.Nullable;
import android.text.TextUtils;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillUserSkillAdapter extends BaseQuickAdapter<HnSkillUserListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnSkillUserSkillAdapter(@Nullable List<HnSkillUserListModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_user_skill, data);
        addChildClickViewIds(R.id.mTvOrders,R.id.mRlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSkillUserListModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg),item.getTechnician_cover());
        helper.setText(R.id.mTvSkillName,item.getSkill_name());
        helper.setText(R.id.mTvLv,item.getTechnician_title());
        helper.setText(R.id.mTvSkillGrade,item.getTechnician_score());
        helper.setText(R.id.mTvSkillTakeNum,item.getTechnician_order_number());
        helper.setText(R.id.mTvSkillPrice,item.getTechnician_coin());
        helper.setText(R.id.mTvCoinName, HnAppConfigUtil.getDiamondName()+"/"+item.getSkill_single_unit());

        if(TextUtils.isEmpty(item.getTechnician_title())){
            helper.setGone(R.id.mTvLv,true);
        }else {
            helper.setGone(R.id.mTvLv,false);
            helper.setText(R.id.mTvLv,item.getTechnician_title());
        }
    }
}
