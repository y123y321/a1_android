package com.yuyin.live.ui.wall.adapter;

import android.widget.RelativeLayout;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnConfessionWallRankModel;
import com.yuyin.live.R;

import java.util.List;

public class HnConfessionWallRankAdapter extends BaseQuickAdapter<HnConfessionWallRankModel.DBean.ListBean, BaseViewHolder> {
    public HnConfessionWallRankAdapter(@Nullable List<HnConfessionWallRankModel.DBean.ListBean> data) {
        super(R.layout.adapter_confession_wall_rank,data);
        addChildClickViewIds(R.id.mIvLeft,R.id.mIvRight);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnConfessionWallRankModel.DBean.ListBean item) {
        RelativeLayout mLlBg = helper.getView(R.id.mLlBg);
       if(getData().indexOf(item)==0){
           mLlBg.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.icon_wall_rank_1_bg));
       }else if(getData().indexOf(item)%2==0){
           mLlBg.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.icon_wall_rank_2_bg));
       }else {
           mLlBg.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.icon_wall_rank_3_bg));
       }
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvLeft),item.getUser_avatar());
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvRight),item.getGu_user_avatar());

        helper.setText(R.id.mTvRank,getData().indexOf(item)+4+"");
        helper.setText(R.id.mTvName,item.getUserNameMaxLength()+"&"+item.getGuUserNameMaxLength());
        helper.setText(R.id.mTvLoveNum,item.getTotal_coin());
    }
}
