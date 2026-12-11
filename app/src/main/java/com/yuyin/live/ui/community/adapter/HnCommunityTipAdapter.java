package com.yuyin.live.ui.community.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnCommunityTagsModel;
import com.yuyin.live.R;

import java.util.List;

public class HnCommunityTipAdapter extends BaseQuickAdapter<HnCommunityTagsModel.DBean.ListBean, BaseViewHolder> {
    public HnCommunityTipAdapter( @Nullable List<HnCommunityTagsModel.DBean.ListBean> data) {
        super(R.layout.adapter_community_tip, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, HnCommunityTagsModel.DBean.ListBean item) {
        holder.setText(R.id.mTvTip,String.format("#%1s#",item.getShort_posts_tag_text()));
        holder.setText(R.id.mTvCommunityNum,String.format(getContext().getString(R.string.tip_num_content_only),item.getShort_posts_num()));
        FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg),item.getShort_posts_tag_bg_image(),FrescoExtKt.Width_Size_Max);
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
