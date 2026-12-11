package com.yuyin.live.ui.skill.adapter

import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnUserControl
import com.hn.library.utils.HnLevelUtil
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnSkillLevelDataModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable

/**
 * @Author: weijun
 * @Date: 2021/5/18 16:42
 * @Description:
 */
class HnSkillLevelInfoAdapter(private val itemWidth: Int)
    : BaseQuickAdapter<HnSkillLevelDataModel, BaseViewHolder>(R.layout.adapter_skill_level_info_item) {

    override fun convert(holder: BaseViewHolder, item: HnSkillLevelDataModel) {
        holder.apply {
            item.apply {
                getView<TextView>(R.id.tvLevel).setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        HnLevelUtil.getSkillLevelIcon(
                                HnUserControl.getInstance().userGender,
                                "${adapterPosition + 1}"
                        ),
                        0)
                getView<LinearLayout>(R.id.llCardRoot).apply {
                    background = context.getResDrawable(
                            when (level) {
                                1 -> R.drawable.shape_bg_card_skill_level_1
                                2 -> R.drawable.shape_bg_card_skill_level_2
                                3 -> R.drawable.shape_bg_card_skill_level_3
                                4 -> R.drawable.shape_bg_card_skill_level_4
                                else -> R.drawable.shape_bg_card_skill_level_5
                            }
                    )
                    layoutParams = (layoutParams as RecyclerView.LayoutParams).apply {
                        width = itemWidth
                        when (adapterPosition){
                            0 -> {
                                leftMargin = HnUtils.dip2px(context,16.0f)
                                rightMargin = HnUtils.dip2px(context,6.0f)
                            }
                            itemCount-1 -> {
                                leftMargin = HnUtils.dip2px(context,6.0f)
                                rightMargin = HnUtils.dip2px(context,16.0f)
                            }
                            else -> {
                                leftMargin = HnUtils.dip2px(context,6.0f)
                                rightMargin = HnUtils.dip2px(context,6.0f)
                            }
                        }
                    }
                }

                getView<RecyclerView>(R.id.rvChildLevel).apply {
                    layoutManager = object : GridLayoutManager( context,5) {
                        override fun canScrollHorizontally(): Boolean = false
                        override fun canScrollVertically(): Boolean = false
                    }
                    adapter = HnSkillLevelInfoChildAdapter().apply { setList(list) }
                }
            }
        }
    }

}