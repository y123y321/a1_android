package com.yuyin.live.room.adapter.pk;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.room.model.pk.HnRoomPkModel;

import java.util.List;

public class HnRoomPkSearchAdapter extends BaseQuickAdapter<HnRoomPkModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnRoomPkSearchAdapter(@Nullable List<HnRoomPkModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_room_pk_search, data);
        addChildClickViewIds(R.id.tvInvite);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomPkModel.DBean.ListBean item) {
        FrescoImageView mIvImg = helper.getView(R.id.mIvImg);
//        mIvImg.getHierarchy().getRoundingParams().setRoundAsCircle(false).setCornersRadius(HnDimenUtil.dp2px(getContext(),6));
        FrescoExtKt.setControllerDefUrl(mIvImg,item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.tvTitle,item.getRoom_name());
        helper.setText(R.id.tvStatuss,item.getMark());
        TextView tvInvite = helper.getView(R.id.tvInvite);
        if ("N".equals(item.getIn_invite_flg())){
            tvInvite.setText("邀请");
            tvInvite.setAlpha(1);
            tvInvite.setPadding(
                    HnUtils.dip2px(getContext(),20),
                    HnUtils.dip2px(getContext(),4),
                    HnUtils.dip2px(getContext(),20),
                    HnUtils.dip2px(getContext(),4)
            );
        }else {
            tvInvite.setText("已邀请");
            tvInvite.setAlpha(0.5f);
            tvInvite.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.live_btn_start_bg_unselect));
            tvInvite.setPadding(
                    HnUtils.dip2px(getContext(),14),
                    HnUtils.dip2px(getContext(),4),
                    HnUtils.dip2px(getContext(),14),
                    HnUtils.dip2px(getContext(),4)
            );
        }
    }
}
