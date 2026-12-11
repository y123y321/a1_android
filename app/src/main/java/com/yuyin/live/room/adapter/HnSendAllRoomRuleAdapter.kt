package com.yuyin.live.room.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnBroadCastConfigModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/6/8 15:36
 * @Description:
 */
class HnSendAllRoomRuleAdapter : BaseQuickAdapter<HnBroadCastConfigModel.DBean.DescBean,BaseViewHolder>(R.layout.adapter_send_all_room_rule_item) {

    override fun convert(holder: BaseViewHolder, item: HnBroadCastConfigModel.DBean.DescBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvTitle,title)
                setText(R.id.tvContent,content)
            }
        }
    }
}