package com.yuyin.live.ui.skill.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnSkillContributionRankModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSkillContributionRankAdapter extends BaseQuickAdapter<HnSkillContributionRankModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnSkillContributionRankAdapter(@Nullable List<HnSkillContributionRankModel.DBean.ListBean> data) {
        super(R.layout.adapter_skill_contribution_rank, data);
        addChildClickViewIds(R.id.mIvImg);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSkillContributionRankModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getUser_avatar());
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        if (HnConstants.BOY.equals(item.getUser_gender())) {
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }
        helper.setText(R.id.mTvDot, "+"+HnUtils.setTwoPoint(item.getItem_total_dot())+ HnAppConfigUtil.getDotName());
        helper.setText(R.id.mTvOrderNum, String.format("下单%1$s笔",item.getFinish_order_number()));
        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUser_charm_level(),
                helper.getView(R.id.mIvRichLv), item.getUser_rich_level(),
                helper.getView(R.id.mIvMedal), item.getUser_nobility_source());
    }
}
