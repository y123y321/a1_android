package com.yuyin.live.ui.skill.adapter

import android.text.TextUtils
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.reslibrarytwo.model.HnSkillLevelSuperData
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/6 22:30
 * @Description:
 */
class HnSkillLevelSuperAdapter :
        BaseQuickAdapter<HnSkillLevelSuperData.DBean.ListBean,BaseViewHolder>(R.layout.adapter_skill_level_item){

    override fun convert(holder: BaseViewHolder, item: HnSkillLevelSuperData.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.ivLogo).setControllerDefStatic(icon)
                setText(R.id.tvName,title)
                setText(R.id.tvSubName,"$value%")
                setGone(R.id.tvSubName,TextUtils.isEmpty(value))
            }
        }
    }

}