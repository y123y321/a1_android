package com.yuyin.live.room.game.alchemical.adapter

import android.widget.RelativeLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel

/**
 * @Author: weijun
 * @Date: 2021/8/20 15:59
 * @Description:
 */
class HnAlchemicalRuleAdapter:
        BaseQuickAdapter<HnRoomAlchemicalModel.DBean.AlchemyItemsBean,BaseViewHolder>(R.layout.adapter_alchemical_rule_item) {
    override fun convert(holder: BaseViewHolder, item: HnRoomAlchemicalModel.DBean.AlchemyItemsBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlRootView).apply {
                    background = context.getResDrawable(if (adapterPosition % 2 != 0) R.drawable.shape_bg_alchemical_rule_double else R.drawable.shape_bg_alchemical_rule_single)
                }
                alchemy_gift_setting_gift?.let {
                    getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(it.gift_logo)
                    setText(R.id.tvGiftName,it.gift_name)
                }
                setText(R.id.tvRate,success_rate)
            }
        }
    }
}