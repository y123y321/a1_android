package com.yuyin.live.live.adapter.pk;

import android.widget.TextView;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.room.model.pk.HnRoomPkModel;

import java.util.List;

public class HnLiveRoomSendPkAdapter extends BaseQuickAdapter<HnRoomPkModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnLiveRoomSendPkAdapter(@Nullable List<HnRoomPkModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_room_send_pk, data);
        addChildClickViewIds(R.id.tvInvite);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomPkModel.DBean.ListBean item) {
        FrescoImageView mIvImg = helper.getView(R.id.mIvImg);
        FrescoExtKt.setControllerDefStatic( mIvImg,item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.tvTitle,item.getRoom_name());
        helper.setText(R.id.tvStatuss,item.getMark());
        TextView tvInvite = helper.getView(R.id.tvInvite);
        if ("N".equals(item.getIn_invite_flg())){
            tvInvite.setText("邀请PK");
            tvInvite.setAlpha(1);
            tvInvite.setPadding(
                    HnUtils.dip2px(getContext(),12),
                    HnUtils.dip2px(getContext(),4),
                    HnUtils.dip2px(getContext(),12),
                    HnUtils.dip2px(getContext(),4)
                    );
        }else {
            tvInvite.setText("已邀请");
            tvInvite.setAlpha(0.5f);
            tvInvite.setPadding(
                    HnUtils.dip2px(getContext(),14),
                    HnUtils.dip2px(getContext(),4),
                    HnUtils.dip2px(getContext(),14),
                    HnUtils.dip2px(getContext(),4)
            );
        }
    }
}
