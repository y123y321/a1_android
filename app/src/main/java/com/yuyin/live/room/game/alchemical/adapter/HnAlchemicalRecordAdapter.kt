package com.yuyin.live.room.game.alchemical.adapter

import android.widget.RelativeLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.DataTimeUtils
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.yuyin.live.room.game.alchemical.model.HnAlchemicalRecordModel

/**
 * @Author: weijun
 * @Date: 2021/8/10 15:55
 * @Description:
 */
class HnAlchemicalRecordAdapter : BaseQuickAdapter<HnAlchemicalRecordModel.DBean.RecordBean,BaseViewHolder>(R.layout.adapter_alchemical_record_item),LoadMoreModule {

    override fun convert(holder: BaseViewHolder, item: HnAlchemicalRecordModel.DBean.RecordBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlRootView).apply {
                    background = context.getResDrawable(
                            if ("1" == alchemy_gift_synthesis_record_operate_type){
                                //合成礼物
                                R.drawable.icon_alchemical_record_item_bg_compose
                            }else{
                                //升级礼物
                                if ("1" == alchemy_gift_synthesis_record_type){
                                    R.drawable.icon_alchemical_record_item_bg_upgrade_success
                                }else{
                                    R.drawable.icon_alchemical_record_item_bg_upgrade_fail
                                }
                            })
                }
                setText(R.id.tvTime, DataTimeUtils.timeStamp2DetailTime(alchemy_gift_synthesis_record_createtime.toLong() * 1000))
                gift_info?.let {
                    getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(it.gift_logo)
                    setText(R.id.tvGiftName, it.gift_name)
                }
                setText(R.id.tvGiftNum,"x${alchemy_alchemy_gift_synthesis_record_gift_number}")
            }
        }
    }
}