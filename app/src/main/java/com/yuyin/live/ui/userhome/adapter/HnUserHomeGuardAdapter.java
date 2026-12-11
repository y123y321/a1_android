package com.yuyin.live.ui.userhome.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnRankModel;
import com.yuyin.live.R;

import java.util.List;

public class HnUserHomeGuardAdapter extends BaseQuickAdapter<HnRankModel.DBean.RankBean, BaseViewHolder> {
    public HnUserHomeGuardAdapter(@Nullable List<HnRankModel.DBean.RankBean> data) {
        super(R.layout.adapter_user_home_guard, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRankModel.DBean.RankBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvMyHead), item.getUser_avatar());
        helper.setText(R.id.mTvMyRankNum, getData().indexOf(item) + 4 + "");
        helper.setText(R.id.mTvMyName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvCoin, item.getRank_score() + "");

        HnLevelUtil.setUserLevelAndNumber(helper.getView(R.id.mIvCharmLv), item.getUser_charm_level(),
                helper.getView(R.id.mIvRichLv), item.getUser_rich_level(),
                helper.getView(R.id.mIvMedal), item.getUser_nobility_source(),
                helper.getView(R.id.mIvMobileNumber), item.getUser_number());
    }
}
