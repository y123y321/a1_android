package com.yuyin.live.ui.user.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnMyKnighthoodModel;
import com.yuyin.live.R;

import java.util.List;

public class HnKnighthoodAdapter extends BaseQuickAdapter<HnMyKnighthoodModel.DBean.ListBean.RuleBean , BaseViewHolder> {
    public HnKnighthoodAdapter( @Nullable List<HnMyKnighthoodModel.DBean.ListBean.RuleBean> data) {
        super(R.layout.adapter_knighthood, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMyKnighthoodModel.DBean.ListBean.RuleBean item) {
        FrescoExtKt.setGlideUrl(helper.getView(R.id.mIvImg),item.getShow_img());
        helper.setText(R.id.mTvName,item.getNobility_rule_name());
    }
}
