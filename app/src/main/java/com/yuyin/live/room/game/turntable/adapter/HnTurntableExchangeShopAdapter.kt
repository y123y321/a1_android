package com.yuyin.live.room.game.turntable.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.room.game.turntable.model.HnTurntableExchangeShopModel

/**
 * @Author: weijun
 * @Date: 2021/9/3 14:53
 * @Description:
 */
class HnTurntableExchangeShopAdapter(private val isGift:Boolean):
        BaseQuickAdapter<HnTurntableExchangeShopModel.DBean.GiftPatchDataBean,BaseViewHolder>(R.layout.adapter_turntable_exchange_shop) {

    override fun convert(holder: BaseViewHolder, item: HnTurntableExchangeShopModel.DBean.GiftPatchDataBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(patch_logo)
                setText(R.id.tvName,"$patch_name*1")
                setText(R.id.tvCoin,patch_coin)
                getView<TextView>(R.id.tvNeedNum).apply {
                    setCompoundDrawablesWithIntrinsicBounds(
                            if (isGift) R.drawable.icon_turntable_fragment_gift_child else R.drawable.icon_turntable_fragment_gift_child2,
                        0,0,0)
                    text = patch_number
                }
            }
        }
    }
}