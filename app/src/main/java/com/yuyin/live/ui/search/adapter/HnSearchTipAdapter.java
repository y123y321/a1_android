package com.yuyin.live.ui.search.adapter;

import android.graphics.Color;
import androidx.annotation.Nullable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnSearchModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSearchTipAdapter extends BaseQuickAdapter<HnSearchModel.DBean.PostsBean, BaseViewHolder> implements LoadMoreModule {
    private String keyword = "";
    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public HnSearchTipAdapter(@Nullable List<HnSearchModel.DBean.PostsBean> data) {
        super(R.layout.adapter_search_tip, data);
    }

    @Override
    protected void convert(BaseViewHolder helper,HnSearchModel.DBean.PostsBean item) {
        if(TextUtils.isEmpty(item.getShort_posts_tag_img())){
            helper.setGone(R.id.mTvTipFirst,false);
            helper.setText(R.id.mTvTipFirst,item.getShort_posts_tag_text().substring(0,1));
            switch (getData().indexOf(item)%4){
                case 0:
                    FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvImg),R.drawable.icon_community_tip_def1);
                    break;
                case 1:
                    FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvImg),R.drawable.icon_community_tip_def2);
                    break;
                case 2:
                    FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvImg),R.drawable.icon_community_tip_def3);
                    break;
                case 3:
                    FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvImg),R.drawable.icon_community_tip_def4);
                    break;

            }
        }else {
            helper.setGone(R.id.mTvTipFirst,true);
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getShort_posts_tag_img());
        }

        if (!TextUtils.isEmpty(item.getShort_posts_tag_text())) {
            int bstart = item.getShort_posts_tag_text().indexOf(keyword);
            if(bstart>-1){
                SpannableString spannableString = new SpannableString(item.getShort_posts_tag_text());
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")),bstart,  bstart + keyword.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvName,spannableString);
            }else {
                helper.setText(R.id.mTvName,item.getShort_posts_tag_text());
            }
        }

        helper.setText(R.id.mTvContent,item.getShort_posts_word());
        helper.setText(R.id.mTvNum,item.getPosts_count()+"条动态内容");
    }
}
