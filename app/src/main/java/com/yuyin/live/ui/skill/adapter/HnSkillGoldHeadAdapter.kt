package com.yuyin.live.ui.skill.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/22 20:40
 * @Description:
 */
class HnSkillGoldHeadAdapter :
        BaseQuickAdapter<String,BaseViewHolder>(R.layout.adapter_skill_gold_head_item){
    override fun convert(holder: BaseViewHolder, item: String) {
        holder.apply {
            getView<FrescoImageView>(R.id.ivHead).setControllerDefStatic(item)
        }
    }
}