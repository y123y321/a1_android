package com.yuyin.live.room.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.yuyin.live.R;

import java.util.List;

public class HnRoomUserMsgSkillAdapter extends BaseQuickAdapter<TtUserMessageDialogModel.DBean.UserTechnicianBean, BaseViewHolder> {
    public HnRoomUserMsgSkillAdapter(@Nullable List<TtUserMessageDialogModel.DBean.UserTechnicianBean> data) {
        super(R.layout.adapter_room_user_msg_skill, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, TtUserMessageDialogModel.DBean.UserTechnicianBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg),item.getTechnician_screenshot());
        helper.setText(R.id.mTvSkillCoin,item.getTechnician_coin()+ HnAppConfigUtil.getDiamondName()+"/"+item.getSkill_single_unit());
        helper.setText(R.id.mTvSkillName,item.getSkill_name());
        if("Y".equals(item.getCurrent_order_demand_flg())){
            helper.setGone(R.id.mTvType,false);
        }else {
            helper.setGone(R.id.mTvType,true);
        }
    }
}
