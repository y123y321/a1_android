package com.yuyin.live.room.game.turntable.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.room.game.turntable.model.HnTurntableRewardRecordModel

/**
 * @Author: weijun
 * @Date: 2021/9/3 18:12
 * @Description:
 */
class HnTurntableRewardRecordChildAdapter :
        BaseQuickAdapter<HnTurntableRewardRecordModel.DBean.ListBean.TurntableStartResultBean,BaseViewHolder>(R.layout.adapter_turntable_reward_record_child){
    override fun convert(holder: BaseViewHolder, item: HnTurntableRewardRecordModel.DBean.ListBean.TurntableStartResultBean) {
        holder.apply {
            item.apply {
                when(user_turntable_extra_id){
                    "-1"->{
                        getView<FrescoImageView>(R.id.fivGiftChild).setControllerDefRes(R.drawable.icon_turntable_fragment_gift)

                    }
                    "-2"->{
                        getView<FrescoImageView>(R.id.fivGiftChild).setControllerDefRes(R.drawable.icon_turntable_fragment_wear)

                    }
                    else->{
                        getView<FrescoImageView>(R.id.fivGiftChild).setControllerOriginal(user_turntable_extra_icon)

                    }
                }
//                getView<FrescoImageView>(R.id.fivGiftChild).setControllerOriginal(user_turntable_extra_icon)
                setText(R.id.tvName,"${user_turntable_extra_name}x$user_turntable_extra_number")
            }
        }
    }
}