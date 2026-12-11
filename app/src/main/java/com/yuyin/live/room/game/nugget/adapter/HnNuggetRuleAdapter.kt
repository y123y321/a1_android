package com.yuyin.live.room.game.nugget.adapter

import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.yuyin.live.room.game.nugget.model.HnNuggetRuleConfigModel

/**
 * @Author: weijun
 * @Date: 2021/8/16 11:03
 * @Description:
 */
class HnNuggetRuleAdapter(private val isLuck :Boolean):BaseQuickAdapter<HnNuggetRuleConfigModel.DBean.MiningLuckyRateBean,BaseViewHolder>(R.layout.adapter_nugget_rule) {
    override fun convert(holder: BaseViewHolder, item: HnNuggetRuleConfigModel.DBean.MiningLuckyRateBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlRootView).apply {
                    background = if (adapterPosition % 2 == 1) ContextCompat.getDrawable(context,R.drawable.shape_no_transparent_white_5) else null
                }

                getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(gift_logo)
                getView<TextView>(R.id.tvGiftName).apply {
                    text = gift_name
                    setTextColor(context.getResColor(/*if (isLuck) R.color.color_nugget_luck_text_50 else */R.color.color_nugget_dream_text_50))
                }
                getView<TextView>(R.id.tvRate).apply {
                    text = value
                    setTextColor(context.getResColor(/*if (isLuck) R.color.color_nugget_luck_text_50 else*/ R.color.color_nugget_dream_text_50))
                }

            }
        }
    }
}