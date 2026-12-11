package com.yuyin.live.room.adapter.order

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnRoomOrderBossModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/11/12 15:14
 * @Description:
 */
class HnRoomOrderSkillDetailAdapter : BaseQuickAdapter<HnRoomOrderBossModel, BaseViewHolder>(R.layout.adapter_room_skill_boss_list) {
    override fun convert(holder: BaseViewHolder, item: HnRoomOrderBossModel) {
        holder.apply {
            setText(R.id.tvTitle, item.title)
            setText(R.id.tvCOntent, item.content)
        }
    }
}