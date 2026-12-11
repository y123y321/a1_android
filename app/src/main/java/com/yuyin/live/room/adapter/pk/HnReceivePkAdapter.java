package com.yuyin.live.room.adapter.pk;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DateUtils;
import com.yuyin.live.R;
import com.yuyin.live.room.model.pk.HnRoomPkReceiveModel;

import java.util.List;

public class HnReceivePkAdapter extends BaseQuickAdapter<HnRoomPkReceiveModel.DBean.ListBean, BaseViewHolder> {

    public HnReceivePkAdapter(@Nullable List<HnRoomPkReceiveModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_room_receive_pk, data);
        addChildClickViewIds(R.id.tvRefruse,R.id.tvStart);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomPkReceiveModel.DBean.ListBean item) {
        FrescoImageView mIvImg = helper.getView(R.id.mIvImg);
//        mIvImg.getHierarchy().getRoundingParams().setRoundAsCircle(false).setCornersRadius(HnDimenUtil.dp2px(getContext(),6));
        FrescoExtKt.setControllerDefUrl(mIvImg,item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.tvTitle,item.getRoom_name());
        try {
            helper.setText(R.id.tvStatus, DateUtils.getStandardDate(Long.parseLong(item.getRoom_pk_invite_create_time())));
        }catch (Exception e){
            helper.setText(R.id.tvStatus,"");
            e.printStackTrace();
        }

    }
}
