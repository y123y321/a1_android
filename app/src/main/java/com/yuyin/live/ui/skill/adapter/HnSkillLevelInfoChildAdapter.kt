package com.yuyin.live.ui.skill.adapter

import android.graphics.Typeface
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.reslibrarytwo.model.HnSkillLevelSuperData
import com.yuyin.live.R
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes

/**
 * @Author: weijun
 * @Date: 2021/5/18 17:09
 * @Description:
 */
class HnSkillLevelInfoChildAdapter
    : BaseQuickAdapter<HnSkillLevelSuperData.DBean.ListBean, BaseViewHolder>(R.layout.adapter_skill_level_child_item) {

    override fun convert(holder: BaseViewHolder, item: HnSkillLevelSuperData.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.ivBgIcon).setControllerDefStatic( icon)
                (value == "").yes {
                    setGone(R.id.tvValue, true)
                }.otherwise {
                    getView<TextView>(R.id.tvValue).typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                    setGone(R.id.tvValue, false)
                    setText(R.id.tvValue, "$value%")
                }
                setText(R.id.tvLevelName, title)
            }
        }
    }
}