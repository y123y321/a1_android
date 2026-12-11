package com.yuyin.live.ui.skill.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.reslibrarytwo.model.HnSkillDetailModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillCommentTipTabAdapter extends BaseQuickAdapter<HnSkillDetailModel.DBean.EvaluateTitleListBean, BaseViewHolder> {

    private int mSelectPos = 0;

    public HnSkillCommentTipTabAdapter(@Nullable List<HnSkillDetailModel.DBean.EvaluateTitleListBean> data) {
        super(R.layout.adapter_comment_tip_tab, data);
    }

    @Override
    protected void convert(BaseViewHolder holder, HnSkillDetailModel.DBean.EvaluateTitleListBean item) {
        holder.setText(R.id.mTvTab, item.getTechnician_evaluate_title_name() + "  " + item.getTitle_number());
        if (mSelectPos == getData().indexOf(item)) {
            ((TextView) holder.getView(R.id.mTvTab)).setTextColor(ContextCompat.getColor(getContext(), R.color.comm_color_tip));
             holder.getView(R.id.mTvTab).setBackgroundResource(R.drawable.shape_skill_comm_tip_select);
        } else {
            ((TextView) holder.getView(R.id.mTvTab)).setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
             holder.getView(R.id.mTvTab).setBackgroundResource(R.drawable.shape_storke_blacks_6);
        }
    }

    public void setSelect(int pos) {
        mSelectPos = pos;
        notifyDataSetChanged();
    }


}
