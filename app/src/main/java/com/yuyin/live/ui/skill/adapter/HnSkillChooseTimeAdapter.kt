package com.yuyin.live.ui.skill.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.reslibrarytwo.model.HnSkillTypeConfigModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/5/13 17:35
 * @Description:
 */
class HnSkillChooseTimeAdapter(beans: MutableList<HnSkillTypeConfigModel.DBean.ListBean.AccompanyDurationBean>) :
        BaseQuickAdapter<HnSkillTypeConfigModel.DBean.ListBean.AccompanyDurationBean,BaseViewHolder>(R.layout.adapter_skill_choose_time,beans) {
    override fun convert(holder: BaseViewHolder, item: HnSkillTypeConfigModel.DBean.ListBean.AccompanyDurationBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvTime,skill_unit_name)
                setText(R.id.tvCoin,"$skill_price${HnAppConfigUtil.getDiamondName()}")
                setGone(R.id.ivChoose,"Y" != selected)
            }
        }
    }
}