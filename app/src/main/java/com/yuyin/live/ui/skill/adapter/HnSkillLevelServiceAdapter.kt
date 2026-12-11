package com.yuyin.live.ui.skill.adapter

import android.graphics.Typeface
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.utils.HnLogUtils
import com.hn.library.view.CircleProgressView
import com.reslibrarytwo.model.HnSkillLevelSuperData
import com.yuyin.live.R
import java.util.*

/**
 * @Author: weijun
 * @Date: 2021/5/19 10:01
 * @Description:
 */
class HnSkillLevelServiceAdapter (private val itemWidth : Int)
    : BaseQuickAdapter<HnSkillLevelSuperData.DBean.UpgradeTaskListBean, BaseViewHolder>(R.layout.adapter_skill_level_service_item) {

    init {
        HnLogUtils.e("","itemWidth:$itemWidth")
    }

    override fun convert(holder: BaseViewHolder, item: HnSkillLevelSuperData.DBean.UpgradeTaskListBean) {
        holder.apply {
            item.apply {
                getView<LinearLayout>(R.id.llServiceRoot).apply {
                    layoutParams = (layoutParams as RecyclerView.LayoutParams).apply {
                        width = itemWidth
                    }
                }

                getView<CircleProgressView>(R.id.cpView).apply cp@{
//                    setProgressColor(R.color.main_color_theme)
                    setProgress(my_score.toFloat(), level_score.toFloat(),true)
                    setOnProgressChangedListener {
                        setText(R.id.tvCurrentText,"${it.toInt()}")
                    }
                }

                getView<TextView>(R.id.tvFullText).apply {
                    text = level_score
                    typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                }
                getView<TextView>(R.id.tvName).apply {
                    text = name
                    typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                }
            }
        }
    }

}