package com.yuyin.live.ui.userrank.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnRoomRankLoveModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomRankLoveAdapter extends BaseQuickAdapter<HnRoomRankLoveModel.DBean.RowsBean, BaseViewHolder> implements LoadMoreModule {

    public HnRoomRankLoveAdapter(@Nullable List<HnRoomRankLoveModel.DBean.RowsBean> data) {
        super(R.layout.adapter_room_rank_love, data);
        addChildClickViewIds(R.id.mIvHeadLeft,R.id.mIvHeadRight);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomRankLoveModel.DBean.RowsBean item) {

//        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), null,
//                helper.getView(R.id.mIvRichLv), item.getUser().getUser_rich_level(),
//                helper.getView(R.id.mIvMedal)     ,item.getUser().getUser_nobility_source(),
//                helper.getView(R.id.mIvHeadTitle), "");

        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvHeadLeft), item.getUser().getUser_avatar());
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvGift), item.getGift_log_gift_logo());
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvHeadRight), item.getGet_user().getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser().getUser_nickname(), item.getUser().getUser_colorful_nickname()));
        helper.setText(R.id.mTvOtherName, HnColorfulNicknameUtil.buildNickname(item.getGet_user().getUser_nickname(), item.getGet_user().getUser_colorful_nickname()));
        helper.setText(R.id.mTvHint, DataTimeUtils.timecha(item.getGift_log_create_time()));
        helper.setText(R.id.mGiftName, item.getGift_log_gift_name()+"x1");

        FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvAvater), "male".equals(item.getUser().getUser_gender())? R.drawable.icon_ranklover_boy:R.drawable.icon_ranklover_girl);
        FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvOtherAvater), "male".equals(item.getGet_user().getUser_gender())? R.drawable.icon_ranklover_boy:R.drawable.icon_ranklover_girl);

    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
