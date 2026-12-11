package com.yuyin.live.room.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnGuardRankModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomGuardRankAdapter extends BaseQuickAdapter<HnGuardRankModel.DBean.RankBean, BaseViewHolder> implements LoadMoreModule {
    public HnRoomGuardRankAdapter(@Nullable List<HnGuardRankModel.DBean.RankBean> data) {
        super(R.layout.adapter_room_guard_rank, data);
        addChildClickViewIds(R.id.mIvHead);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnGuardRankModel.DBean.RankBean item) {
        HnSkinTextView mTvNum = helper.getView(R.id.mTvNum);
        mTvNum.setText("");
        if (0 == getData().indexOf(item)) {
            mTvNum.setLeftDrawable(R.drawable.icon_guard_rank_1);
        } else if (1 == getData().indexOf(item)) {
            mTvNum.setLeftDrawable(R.drawable.icon_guard_rank_2);
        } else if (2 == getData().indexOf(item)) {
            mTvNum.setLeftDrawable(R.drawable.icon_guard_rank_3);
        } else {
            mTvNum.setLeftDrawable(0);
            mTvNum.setText(getData().indexOf(item) + 1 + "");
        }
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setText(R.id.mTvHostName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        if ("Y".equals(item.getBronze_flg())) {
            helper.setGone(R.id.mIvLv1, false);
            helper.setText(R.id.mTvGuardNum, "青铜守护剩余：" + item.getShow_time());
        }else {
            helper.setGone(R.id.mIvLv1, true);
        }
        if ("Y".equals(item.getSilver_flg())) {
            helper.setGone(R.id.mIvLv2, false);
            helper.setText(R.id.mTvGuardNum, "白银守护剩余：" + item.getShow_time());
        }else {
            helper.setGone(R.id.mIvLv2, true);
        }

        if ("Y".equals(item.getGold_flg())) {
            helper.setGone(R.id.mIvLv3, false);
            helper.setText(R.id.mTvGuardNum, "黄金守护剩余：" + item.getShow_time());
        }else {
            helper.setGone(R.id.mIvLv3, true);
        }

    }
}
