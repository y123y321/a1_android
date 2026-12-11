package com.yuyin.live.ui.userrank.adapter;

import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.model.HnLuckRankModel;
import com.yuyin.live.R;

import java.util.List;

/** 幸运榜列表适配器。 */
public class HnRankPartyLuckAdapter extends BaseQuickAdapter<HnLuckRankModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnRankPartyLuckAdapter(@Nullable List<HnLuckRankModel.DBean.ListBean> data) {
        super(R.layout.adapter_rank_lucky, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnLuckRankModel.DBean.ListBean item) {
        String nickname = item.getDisplayNickname();
        String displayNickname = TextUtils.isEmpty(nickname) ? "匿名用户" : nickname;
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(
                displayNickname, item.getDisplayColorfulNickname()));
        helper.setText(R.id.mTvTime, getTimeText(item));
        String giftName = item.getRewardName();
        String giftLogo = item.getRewardLogo();
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvAvatar), item.getDisplayAvatar());
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvGift), giftLogo);
        helper.getView(R.id.mIvGift).setContentDescription(giftName);
        helper.setText(R.id.mgiftName, item.getGift_log_gift_name()+"x1");
    }

    private String getTimeText(HnLuckRankModel.DBean.ListBean item) {
        String displayTime = item.getDisplayTime();
        if (TextUtils.isEmpty(displayTime)) {
            return "";
        }
        if (displayTime.equals(item.getReward_time_text())
                || displayTime.equals(item.getCreate_time_text())
                || displayTime.equals(item.getGift_log_create_time_text())) {
            return displayTime;
        }
        if (displayTime.contains("-") || displayTime.contains(":") || displayTime.contains("T")) {
            return displayTime.replace('T', ' ');
        }
        String timestamp = displayTime;
        if (TextUtils.isEmpty(timestamp)) {
            return "";
        }
        return HnDateUtils.dateFormat(timestamp, "yyyy-MM-dd HH:mm");
    }
}
