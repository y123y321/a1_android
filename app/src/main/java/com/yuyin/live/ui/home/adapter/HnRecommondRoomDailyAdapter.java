package com.yuyin.live.ui.home.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.yuyin.live.R;
import com.yuyin.live.room.entity.HnRoomRecommendDailyBean;

import java.util.List;

/**
 * 退出房间推荐
 */
public class HnRecommondRoomDailyAdapter extends BaseQuickAdapter<HnRoomRecommendDailyBean.DBean.ListBean, BaseViewHolder> {

    public HnRecommondRoomDailyAdapter(@Nullable List<HnRoomRecommendDailyBean.DBean.ListBean> data) {
        super(R.layout.adapter_room_recommond_daily_item,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomRecommendDailyBean.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.mTvRoomName,item.getRoom_name());
        HnSkinTextView tvUsername = helper.getView(R.id.tvUsername);
        tvUsername.setText( HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        if ("male".equals(item.getUser_gender())){
            tvUsername.setRightDrawable(R.drawable.icon_register_sex_boy_logo);
        }else {
            tvUsername.setRightDrawable(R.drawable.icon_register_sex_girl_logo);
        }

    }
}
