package com.yuyin.live.live.adapter

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.reslibrarytwo.model.HnLiveRoomLuckyBagLogModel
import com.yuyin.live.R

/**
 * 创建日期：2022/4/19 7:38 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明 ：丛林寻宝记录礼物
 */
class HnLiveRoomLuckyBagLogGiftAdapter :
    BaseMultiItemQuickAdapter<HnLiveRoomLuckyBagLogModel.UserJungleStarLogDetailDTO, BaseViewHolder>() {

    companion object {
        const val ITEM_GIFT = 0
        const val ITEM_DIVIDER = 1
    }

    init {
        addItemType(ITEM_GIFT, R.layout.adapter_live_room_lucky_bag_log_gift)
        addItemType(ITEM_DIVIDER, R.layout.adapter_live_room_lucky_bag_log_gift_divider)
    }

    override fun convert(
        holder: BaseViewHolder,
        item: HnLiveRoomLuckyBagLogModel.UserJungleStarLogDetailDTO
    ) {
        if (holder.itemViewType == ITEM_GIFT) {
            var fivGift = holder.getView<FrescoImageView>(R.id.fiv_gift)
            fivGift.setControllerDefUrl(item.gift_logo)
            holder.setText(R.id.tv_gift_count, item.gift_name + " x" + item.gift_number)
        }
    }
}