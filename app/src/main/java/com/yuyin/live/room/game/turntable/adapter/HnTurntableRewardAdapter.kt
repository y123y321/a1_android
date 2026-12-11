package com.yuyin.live.room.game.turntable.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.room.game.turntable.model.HnTurntableResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/12 15:09
 * @Description:
 */
class HnTurntableRewardAdapter :
        BaseQuickAdapter<HnTurntableResultModel.DBean.RewardBean,BaseViewHolder>(R.layout.adapter_turntable_reward) {

    override fun convert(holder: BaseViewHolder, item: HnTurntableResultModel.DBean.RewardBean) {
        holder.apply {
            item.apply {

                when(user_turntable_extra_id){
                    "-1"->{
                        getView<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_gift)

                    }
                    "-2"->{
                        getView<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_wear)

                    }
                    else->{
                        getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(user_turntable_extra_icon)

                    }
                }
//                getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(user_turntable_extra_icon)
                getView<TextView>(R.id.tvGiftName).apply {
                    text = "${user_turntable_extra_name}x$user_turntable_extra_number"
                }
            }
        }
    }
}