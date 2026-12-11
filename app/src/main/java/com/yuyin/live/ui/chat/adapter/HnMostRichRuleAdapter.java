package com.yuyin.live.ui.chat.adapter;

import androidx.annotation.Nullable;
import android.text.TextUtils;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.model.HnMostRichModel;

import java.util.List;

public class HnMostRichRuleAdapter extends BaseQuickAdapter<HnMostRichModel.DBean.RuleBean, BaseViewHolder> {

    public HnMostRichRuleAdapter(@Nullable List<HnMostRichModel.DBean.RuleBean> data) {
        super(R.layout.adapter_item_rule_pop, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMostRichModel.DBean.RuleBean item) {
        if (item != null){
            if (!TextUtils.isEmpty(item.getTitle())){
                helper.setText(R.id.tvTitle,item.getTitle());
            }
            if (!TextUtils.isEmpty(item.getContent())){
                helper.setText(R.id.tvContent,item.getContent());
            }
        }
    }
}
