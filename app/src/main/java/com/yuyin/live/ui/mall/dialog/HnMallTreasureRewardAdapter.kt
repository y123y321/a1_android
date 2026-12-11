package com.yuyin.live.ui.mall.dialog

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.ui.gift.HnSendGiftModel

/**
 * @Author: weijun
 * @Date: 2021/8/12 15:09
 * @Description:
 */
class HnMallTreasureRewardAdapter :
    BaseQuickAdapter<HnSendGiftModel.DBean.GiftListBean, BaseViewHolder>(R.layout.adapter_mall_treasure_reward) {

    override fun convert(holder: BaseViewHolder, item: HnSendGiftModel.DBean.GiftListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(gift_logo)
                getView<TextView>(R.id.tvGiftName).apply {
                    text = "${gift_name}x$gift_number"
                }
//                getView<TextView>(R.id.tvGiftCoin).apply {
//                    text ="${gift_coin}x$gift_number"
//                    visibility= View.VISIBLE
//                }
            }
        }
    }
}