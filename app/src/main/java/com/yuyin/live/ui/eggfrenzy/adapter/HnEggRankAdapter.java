package com.yuyin.live.ui.eggfrenzy.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnEggRankModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnEggRankAdapter extends BaseQuickAdapter<HnEggRankModel.DBean.RankBean, BaseViewHolder> implements LoadMoreModule {
    private int threeCoin;

    public HnEggRankAdapter(@Nullable List<HnEggRankModel.DBean.RankBean> data) {
        super(R.layout.adapter_egg_rank, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnEggRankModel.DBean.RankBean item) {
        helper.setGone(R.id.mTvRankNum, false);
        helper.setText(R.id.mTvRankNum, getData().indexOf(item) + 4 + "");
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));

        if (0 == getData().indexOf(item)) {
            helper.setText(R.id.mTvCoin, threeCoin - item.getTotal_coin_int() + "");
        } else {
            helper.setText(R.id.mTvCoin, getData().get(getData().indexOf(item) - 1).getTotal_coin_int() - item.getTotal_coin_int() + "");
        }
    }

    public void setThreeCoin(int threeCoin) {
        this.threeCoin = threeCoin;
    }
}
