package com.yuyin.live.live.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.yuyin.live.R;
import com.yuyin.live.live.bean.HnEndLiveCommondModel;
import com.yuyin.live.room.TtRoomConstans;

import java.util.List;

/**
 * 直播结束推荐的直播间
 */
public class LiveRoomCommondAdapter extends BaseQuickAdapter<HnEndLiveCommondModel.Dataean.RecommendRoomListBean, BaseViewHolder> {

    public LiveRoomCommondAdapter(@Nullable List<HnEndLiveCommondModel.Dataean.RecommendRoomListBean> data) {
        super(R.layout.adapter_live_room_commond, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnEndLiveCommondModel.Dataean.RecommendRoomListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getCover());
        FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF),R.drawable.gif_icon_room_cate,FrescoExtKt.Width_Size_Min);
        helper.setText(R.id.mTvUserName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvType, TtRoomConstans.getRoomTipName(item.getCategory_show()));
        helper.setText(R.id.mTvName, item.getTitle());
    }
}
