package com.yuyin.live.ui.skill.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.utils.DateUtils
import com.reslibrarytwo.model.HnChatSkillModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/23 18:54
 * @Description:
 */
class HnSkillChatGoldInfoAdapter :
        BaseQuickAdapter<HnChatSkillModel.DBean.VisitStatBean,BaseViewHolder>(R.layout.adapter_skill_chat_gold_info_item){

    override fun convert(holder: BaseViewHolder, item: HnChatSkillModel.DBean.VisitStatBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvTime,"${DateUtils.getStandardDate(time.toLong())}")
                setText(R.id.tvInfo,"$desc")
            }
        }
    }
}