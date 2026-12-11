package com.yuyin.live.ui.home.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnLoginTargetModel;
import com.yuyin.live.R;

import java.util.List;

/**
 * 退出房间推荐
 */
public class HnExitRecommondRoomAdapter extends BaseQuickAdapter<HnLoginTargetModel.DBean.TargetInfoBean.ListBean, BaseViewHolder> {

    public HnExitRecommondRoomAdapter(@Nullable List<HnLoginTargetModel.DBean.TargetInfoBean.ListBean> data) {
        super(R.layout.adapter_exit_room_recommond_item,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnLoginTargetModel.DBean.TargetInfoBean.ListBean item) {

        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.mTvRoomName,item.getRoom_name());

    }
}
