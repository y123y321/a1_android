package com.yuyin.live.room.game.nugget.adapter

import android.widget.RelativeLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.fresco.setGlideGif
import com.hn.library.view.group.HnRelativeLayout
import com.yuyin.live.R
import com.hn.library.ext.setResBackground
import com.yuyin.live.room.game.nugget.model.HnNuggetRuleConfigModel

/**
 * @Author: weijun
 * @Date: 2021/8/11 18:14
 * @Description:
 */
class HnNuggetLuckAdapter(private val isLuck : Boolean) :
        BaseQuickAdapter<HnNuggetRuleConfigModel.DBean.MiningLuckyRateBean,BaseViewHolder>(R.layout.adapter_nugget_luck_item) {

    override fun convert(holder: BaseViewHolder, item: HnNuggetRuleConfigModel.DBean.MiningLuckyRateBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.hrlRootView).apply {
                    setResBackground(
                            if (isLuck){
                                R.drawable.icon_nugget_reward_item_dream
                            }else{
                                R.drawable.icon_nugget_reward_item_dream
                            }
                    )
                }

                getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(gift_logo)
                setText(R.id.tvRewardName,gift_name)
                setText(R.id.tvRewardCoin,gift_coin)
                setGlideGif(context,getView<FrescoImageView>(R.id.fivGif),R.drawable.icon_gif_nugget_reward)
            }
        }
    }
}