package com.yuyin.live.ui.skill.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnSkillLevelSuperData
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/22 15:28
 * @Description:
 */
class HnSkillTaskConditionAdapter :
        BaseQuickAdapter<HnSkillLevelSuperData.DBean.UpgradeTaskListBean,BaseViewHolder>(R.layout.adapter_skill_task_condition_item){

    override fun convert(holder: BaseViewHolder, item: HnSkillLevelSuperData.DBean.UpgradeTaskListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvName,name)
                setText(R.id.tvDesc,desc)
                setText(R.id.tvCurrent,"$my_score/")
                setText(R.id.tvTotal,level_score)
            }
        }
    }

}