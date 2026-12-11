package com.yuyin.live.ui.userrank.adapter;

import android.graphics.Typeface;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnRankPkWeekModel;
import com.yuyin.live.R;

import java.util.List;

public class HnRankPartyPkAdapter2 extends BaseQuickAdapter<HnRankPkWeekModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnRankPartyPkAdapter2(@Nullable List<HnRankPkWeekModel.DBean.ListBean> data) {
        super(R.layout.adapter_rank_party_or_live2, data);
        addChildClickViewIds(R.id.mIvImage);
    }


    @Override
    protected void convert(BaseViewHolder helper, HnRankPkWeekModel.DBean.ListBean item) {
        helper.setText(R.id.mTvRank,getData().indexOf(item)+4+"");
        ((TextView)helper.getView(R.id.mTvRank)).setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
        helper.setText(R.id.mTvName,item.getRoom_name());
        FrescoExtKt.setControllerDefStatic(helper.getView(R.id.mIvImage),item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.mTvNum,item.getScore()+"");
        if ("Y".equals(item.getIn_pk_flg())){
            helper.setGone(R.id.mIvGIF,false);
            FrescoExtKt.setGlideGif(helper.getView(R.id.mIvGIF),R.drawable.icon_gif_host_head);
        }else {
            helper.setGone(R.id.mIvGIF,true);
        }
    }
}
