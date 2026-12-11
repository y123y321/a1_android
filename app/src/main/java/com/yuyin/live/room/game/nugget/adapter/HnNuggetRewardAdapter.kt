package com.yuyin.live.room.game.nugget.adapter

import android.widget.RelativeLayout
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.hn.library.ext.setResBackground
import com.hn.library.ext.visible
import com.yuyin.live.room.game.nugget.model.HnNuggetResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/12 15:09
 * @Description:
 */
class HnNuggetRewardAdapter : BaseQuickAdapter<HnNuggetResultModel.DBean.GiftBean,BaseViewHolder>(R.layout.adapter_nugget_reward) {

    var isLuck = false

    override fun convert(holder: BaseViewHolder, item: HnNuggetResultModel.DBean.GiftBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlRootView).setResBackground(/*if (isLuck)R.drawable.icon_nugget_luck_reward_item_bg else*/ R.drawable.icon_nugget_dream_reward_item_bg)
                getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(gift_logo)
                getView<TextView>(R.id.tvGiftName).apply {
                    text = "${gift_name}x$gift_number"
                }
            }
        }
    }
}