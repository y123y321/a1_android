package com.yuyin.live.room.adapter.pk

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.room.model.pk.HnRoomPkRewardModel

/**
 * @ClassName: HnPkRoomRewardAdapter
 * @Author: TTKJ-A
 * @Date: 2021/3/9 12:02
 * @Description:
 */
class HnPkRoomRewardAdapter:
        BaseQuickAdapter<HnRoomPkRewardModel.DataBean.GiftListBean, BaseViewHolder>(R.layout.adapter_pk_room_reward) {

    override fun convert(holder: BaseViewHolder, item: HnRoomPkRewardModel.DataBean.GiftListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvGiftName,gift_name)
                setText(R.id.tvGiftCoin,gift_coin)
                getView<FrescoImageView>(R.id.ivGiftLogo).setControllerOriginal(gift_logo)
            }
        }
    }
}