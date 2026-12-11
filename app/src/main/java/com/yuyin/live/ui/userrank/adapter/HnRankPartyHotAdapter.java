package com.yuyin.live.ui.userrank.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnRankHotModel;
import com.yuyin.live.R;

import java.util.List;

public class HnRankPartyHotAdapter extends BaseQuickAdapter<HnRankHotModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnRankPartyHotAdapter(@Nullable List<HnRankHotModel.DBean.ListBean> data) {
        super(R.layout.adapter_rank_party_or_live, data);
        addChildClickViewIds(R.id.mTvGo, R.id.mIvImage);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRankHotModel.DBean.ListBean item) {
        helper.setText(R.id.mTvRank, getData().indexOf(item) + 4 + "");
        helper.setText(R.id.mTvGo, R.string.go_to_room);
        helper.setText(R.id.mTvName, item.getRoom_name());
        FrescoConfig.getGlideGifControllerMin(getContext(), helper.getView(R.id.mIvImage), item.getRoom_cover(), 6);
        helper.setText(R.id.mTvNum, item.getRoom_hot_rank_total_value() + "");
        if ("Y".equals(item.getLive_status())) {
            helper.setGone(R.id.mIvGIF, true);
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF), R.drawable.gif_icon_home_user_inroom);
        } else {
            helper.setGone(R.id.mIvGIF, false);
        }

    }
}
