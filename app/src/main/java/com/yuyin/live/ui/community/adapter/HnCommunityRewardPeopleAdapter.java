package com.yuyin.live.ui.community.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import android.view.View;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.reslibrarytwo.model.HnCommunityRewardPeopleModel;

import java.util.List;

/**
 */

public class HnCommunityRewardPeopleAdapter extends BaseQuickAdapter<HnCommunityRewardPeopleModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnCommunityRewardPeopleAdapter(@Nullable List<HnCommunityRewardPeopleModel.DBean.ListBean> data) {
        super(R.layout.bbs_adapter_community_reward_people, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, final HnCommunityRewardPeopleModel.DBean.ListBean item) {
        helper.setText(R.id.mTvNumber,item.getRank());
        switch (item.getRank()){
            case "1":
                helper.setGone(R.id.mIvRank,false);
                helper.setImageResource(R.id.mIvRank,R.drawable.icon_community_gift_rank1);
                break;
            case "2":
                helper.setGone(R.id.mIvRank,false);
                helper.setImageResource(R.id.mIvRank,R.drawable.icon_community_gift_rank2);
                break;
            case "3":
                helper.setGone(R.id.mIvRank,false);
                helper.setImageResource(R.id.mIvRank,R.drawable.icon_community_gift_rank3);
                break;
            default:
                helper.setGone(R.id.mIvRank,true);
                break;
        }

       FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead),item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
       FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImage),item.getGift_logo());
        helper.setText(R.id.mTvGiftName, "助力值："+item.getCoin());
        helper.getView(R.id.mIvHead).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnUserHomeActivity.luncher(getContext(), item.getUser_id());
            }
        });
    }
}
