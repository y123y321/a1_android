package com.yuyin.live.room.game.alchemical.adapter

import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel

/**
 * @Author: weijun
 * @Date: 2021/8/9 18:53
 * @Description:
 */
class HnAlchemicalUpgradeAdapter:BaseQuickAdapter<HnRoomAlchemicalModel.DBean.AlchemyItemsBean, BaseViewHolder>(R.layout.adapter_item_alchemical_upgrade) {

    internal var checkPos = 0

    init {
        addChildClickViewIds(R.id.viewClick)
    }

    override fun convert(holder: BaseViewHolder, item: HnRoomAlchemicalModel.DBean.AlchemyItemsBean) {
        holder.apply {
            item.apply item@{
                getView<RelativeLayout>(R.id.rlRootView).apply {
                    background = context.getResDrawable(
                            if (checkPos == adapterPosition){
                                R.drawable.icon_alchemical_upgrade_bg_select
                            } else{
                                R.drawable.icon_alchemical_upgrade_bg
                            })
                }

                if("-1" == alchemy_gift_setting_id) return@item
                //升级或合成炼金得到物品信息
                alchemy_gift_setting_gift?.let {
                    getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(it.gift_logo)
                    setText(R.id.tvGiftCoin,it.gift_coin)
                    getView<TextView>(R.id.tvGiftName).apply {
                        text = it.gift_name
                        isSelected = checkPos == adapterPosition
                    }
                }

                getView<RecyclerView>(R.id.rvGiftUpgrade).apply {

                    layoutManager = object :GridLayoutManager(context,2){
                        override fun canScrollHorizontally(): Boolean = false
                        override fun canScrollVertically(): Boolean = false
                    }
                    alchemy_gift_setting_content?.let {
                        when (it.size){
                            0 -> {
                                for (i in 0..3){
                                    it.add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean("-11"))
                                }
                            }
                            1 -> {
                                for (i in 0..2){
                                    it.add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean("-11"))
                                }
                            }
                            2 -> {
                                for (i in 0..1){
                                    it.add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean("-11"))
                                }
                            }
                            3 -> it.add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean("-11"))
                            else -> {}
                        }
                    }
                    adapter = HnAlchemicalUpgradeChildAdapter().apply { addData(alchemy_gift_setting_content) }
                }
            }
        }
    }
}