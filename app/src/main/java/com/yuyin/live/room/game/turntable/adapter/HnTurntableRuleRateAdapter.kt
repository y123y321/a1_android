package com.yuyin.live.room.game.turntable.adapter

import android.widget.LinearLayout
import android.widget.RelativeLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.fresco.setControllerDefRes
import com.yuyin.live.room.game.turntable.model.HnTurntableInfoModel

/**
 * @Author: weijun
 * @Date: 2021/9/6 17:51
 * @Description:
 */
class HnTurntableRuleRateAdapter:
        BaseQuickAdapter<HnTurntableInfoModel.DBean.RuleTextBean.TurntableGiftBean,BaseViewHolder>(R.layout.adapter_turntable_rule_rate_item) {
    override fun convert(holder: BaseViewHolder, item: HnTurntableInfoModel.DBean.RuleTextBean.TurntableGiftBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlRootView).apply {
                    background = context.getResDrawable(if (adapterPosition % 2 != 0) R.drawable.shape_turntable_rule_double else R.drawable.shape_turntable_rule_single)
                }
                when(turntable_detail_extra_id){
                    "-1"->{
                        getView<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_gift)

                    }
                    "-2"->{
                        getView<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_wear)

                    }
                    else->{
                        getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(turntable_detail_extra_icon)


                    }
                }
                setText(R.id.tvGiftName, "${turntable_detail_extra_name}*$turntable_detail_extra_number")
                setText(R.id.tvRate, "$turntable_detail_odds%")
                setText(R.id.tvPrice, "$turntable_detail_extra_detail")
            }
        }
    }
}