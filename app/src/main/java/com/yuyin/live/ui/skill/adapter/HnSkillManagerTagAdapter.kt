package com.yuyin.live.ui.skill.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/3 17:14
 * @Description:
 */
class HnSkillManagerTagAdapter : BaseQuickAdapter<String,BaseViewHolder>(R.layout.adapter_skill_manager_tag_item){

    override fun convert(holder: BaseViewHolder, item: String) {
        holder.apply {
            item.apply {
                setText(R.id.tvSkillTag,item)
            }
        }
    }
}