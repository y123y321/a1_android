package com.yuyin.live.room.game.nugget.adapter

import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.fresco.setGlideGif
import com.hn.library.utils.HnUiUtils
import com.hn.library.utils.HnUtils
import com.yuyin.live.R
import com.hn.library.ext.setResBackground
import com.hn.library.ext.visible
import com.yuyin.live.room.game.nugget.model.HnNuggetMyRewardLogModel
import com.yuyin.live.room.game.nugget.model.HnNuggetResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/12 15:09
 * @Description:
 */
class HnNuggetMyRewardLogChildAdapter(private val isLuck:Boolean) :
        BaseQuickAdapter<HnNuggetMyRewardLogModel.DBean.ListBean.GiftListBean,BaseViewHolder>(R.layout.adapter_nugget_reward) {

    override fun convert(holder: BaseViewHolder, item: HnNuggetMyRewardLogModel.DBean.ListBean.GiftListBean) {
        holder.apply {
            item.apply {
                getView<LinearLayout>(R.id.llRootView).apply {
                    layoutParams = (layoutParams as RecyclerView.LayoutParams).apply {
                        topMargin = HnUtils.dip2px(context,12.0f)
                    }
                }
                getView<RelativeLayout>(R.id.rlRootView).setResBackground(/*if (isLuck)R.drawable.icon_nugget_luck_reward_item_bg else*/ R.drawable.icon_nugget_dream_reward_item_bg)
                getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(gift_logo)
                getView<TextView>(R.id.tvGiftName).apply {
                    text = "${gift_name}x$gift_number"
                }
                setGlideGif(context,getView<FrescoImageView>(R.id.fivGif),R.drawable.icon_gif_nugget_reward)
            }
        }
    }
}