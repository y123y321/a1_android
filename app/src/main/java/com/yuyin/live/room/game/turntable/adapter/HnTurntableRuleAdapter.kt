package com.yuyin.live.room.game.turntable.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.yuyin.live.R
import com.yuyin.live.room.game.turntable.model.HnTurntableIntroModel

/**
 * @Author: weijun
 * @Date: 2021/9/2 20:12
 * @Description:
 */
class HnTurntableRuleAdapter:
        BaseQuickAdapter<HnTurntableIntroModel.DBean.ListBean,BaseViewHolder>(R.layout.adapter_turntable_energy_rule_item) {
    override fun convert(holder: BaseViewHolder, item: HnTurntableIntroModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                setText(R.id.tvTimes,turntable_start_number)
                setText(R.id.tvTime,turntable_start_time)
                setText(R.id.tvNum,turntable_current_global_times)
            }
        }
    }
}