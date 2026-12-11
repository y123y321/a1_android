package com.yuyin.live.ui.skill.adapter;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnMineSkillModel;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillMyCateAdapter extends BaseQuickAdapter<HnMineSkillModel.DBean.ListBean, BaseViewHolder> {
    public HnSkillMyCateAdapter(@Nullable List<HnMineSkillModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_auth_my_item, data);
        addChildClickViewIds(R.id.mIvOpen);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMineSkillModel.DBean.ListBean item) {


        helper.setText(R.id.mTvTitle,item.getSkill_name());
        helper.setText(R.id.mTvContent,item.getSkill_slogan());
        helper.getView(R.id.mTvTitle).setSelected(!"1".equals(item.getSkill_text_color()));
        helper.getView(R.id.mTvContent).setSelected(!"1".equals(item.getSkill_text_color()));
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImg),item.getSkill_icon_v3(),FrescoExtKt.Width_Size_Max);

        View mIvOpen = helper.getView(R.id.mIvOpen);
        mIvOpen.setSelected("Y".equals(item.getTechnician_open_flg()));
    }
}
