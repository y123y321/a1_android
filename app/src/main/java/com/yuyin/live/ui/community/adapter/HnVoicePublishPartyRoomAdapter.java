package com.yuyin.live.ui.community.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;

import java.util.List;

/**
 * 首页房间适配器
 */

public class HnVoicePublishPartyRoomAdapter extends BaseQuickAdapter<HnHomeCateRoomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnVoicePublishPartyRoomAdapter( @Nullable List<HnHomeCateRoomModel.DBean.ListBean> data) {
        super(R.layout.adapter_voice_publish_party_room, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeCateRoomModel.DBean.ListBean item) {
                helper.setGone(R.id.mRlSuo, !"Y".equals(item.getRoom_auth_flg()));
                FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
                helper.setText(R.id.mTvName, item.getRoom_name());

                helper.setText(R.id.mTvNum, HnUtils.setMaxOneThousand(item.getRoom_online_count()));
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF), R.drawable.gif_icon_room_cate,FrescoExtKt.Width_Size_Min);




    }
}
