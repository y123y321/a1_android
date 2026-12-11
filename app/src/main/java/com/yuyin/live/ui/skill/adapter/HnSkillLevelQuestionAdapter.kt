package com.yuyin.live.ui.skill.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnSkillLevelSuperData
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/22 16:37
 * @Description:
 */
class HnSkillLevelQuestionAdapter :
        BaseQuickAdapter<HnSkillLevelSuperData.DBean.UpgradeTaskListBean,BaseViewHolder>(R.layout.adapter_skill_question_level_item){

    override fun convert(holder: BaseViewHolder, item: HnSkillLevelSuperData.DBean.UpgradeTaskListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvAnswer,desc)
            }
        }
    }


}