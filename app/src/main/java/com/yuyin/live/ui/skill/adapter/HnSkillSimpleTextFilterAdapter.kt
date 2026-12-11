package com.yuyin.live.ui.skill.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.yuyin.live.R
import com.yuyin.live.ui.skill.model.HnSkillSimpleTextFilterModel

/**
 * @Author: weijun
 * @Date: 2021/4/23 11:35
 * @Description:
 */
class HnSkillSimpleTextFilterAdapter :
        BaseQuickAdapter<HnSkillSimpleTextFilterModel,BaseViewHolder>(R.layout.adapter_skill_simple_text_filter_item){

    override fun convert(holder: BaseViewHolder, item: HnSkillSimpleTextFilterModel) {
        holder.getView<TextView>(R.id.tvName).apply view@{
            item.apply model@{
                isSelected = isCheck
                this@view.text = this@model.text
            }
        }
    }
}