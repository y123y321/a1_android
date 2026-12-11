package com.yuyin.live.live.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnLiveRoomHotRankModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/6/29 12:23
 * @Description:
 */
class HnLiveRoomHotRuleAdapter:BaseQuickAdapter<HnLiveRoomHotRankModel.DBean.RuleBean,BaseViewHolder>(R.layout.adapter_live_room_hot_rule) {
    override fun convert(holder: BaseViewHolder, item: HnLiveRoomHotRankModel.DBean.RuleBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvTitle,title)
                setText(R.id.tvAnswer,content)
            }
        }
    }
}