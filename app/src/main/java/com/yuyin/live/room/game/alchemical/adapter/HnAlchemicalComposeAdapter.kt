package com.yuyin.live.room.game.alchemical.adapter

import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.invisible
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel

/**
 * @Author: weijun
 * @Date: 2021/8/10 11:34
 * @Description:
 */
class HnAlchemicalComposeAdapter:
        BaseQuickAdapter<HnRoomAlchemicalModel.DBean.AlchemyItemsBean,BaseViewHolder>(R.layout.adapter_alchemical_compose) {

    var checkPos = 0

    init {
        addChildClickViewIds(R.id.viewClick)
    }

    override fun convert(holder: BaseViewHolder, item: HnRoomAlchemicalModel.DBean.AlchemyItemsBean) {
        holder.apply {
            item.apply item@{
                getView<RelativeLayout>(R.id.rlRootView).apply {
                    background = context.getResDrawable(if (checkPos == adapterPosition){
                        getView<TextView>(R.id.tvAlchemicalConsume).isSelected = true
                        R.drawable.icon_alchemical_compose_bg_select
                    } else{
                        getView<TextView>(R.id.tvAlchemicalConsume).isSelected = false
                        R.drawable.icon_alchemical_compose_bg
                    })
                }
                if("-1" == alchemy_gift_setting_id) return@item

                getView<RelativeLayout>(R.id.rlGiftName).isSelected = checkPos == adapterPosition

                setText(R.id.tvCoinUnit, HnAppConfigUtil.getCoinName())
                alchemy_gift_setting_gift?.let {
                    getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(it.gift_logo)
                    setText(R.id.tvGiftName,it.gift_name)
                    setText(R.id.tvGiftCoin,it.gift_coin)
                }
                setText(R.id.tvAlchemicalConsume,"合成消耗 点金石x$alchemy_gift_setting_consumables_numbers")

                getView<RecyclerView>(R.id.rvComposeGift).apply {
                    layoutManager = object : GridLayoutManager(context,4){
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

                    adapter = HnAlchemicalComposeChildAdapter().apply { addData(alchemy_gift_setting_content) }
                }

            }
        }
    }
}