package com.yuyin.live.room.adapter.order

import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnRoomSkillModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/11/12 14:53
 * @Description:
 */
class HnRoomOrderSkillAdapter : BaseQuickAdapter<HnRoomSkillModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_room_order_skill) {

    override fun convert(holder: BaseViewHolder, item: HnRoomSkillModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<LinearLayout>(R.id.llRoot).apply {
                    layoutParams = (layoutParams as RecyclerView.LayoutParams).apply {
                        leftMargin = if (layoutPosition == 0) HnUtils.dip2px(context, 16.0f) else 0
                        rightMargin = HnUtils.dip2px(context, if (layoutPosition == itemCount - 1) 16.0f else 16f)
                    }
                }
                getView<FrescoImageView>(R.id.mIvImg).setControllerOriginal(skill_icon, Width_Size_Max)
                setText(R.id.tvSkillName, skill_name)
            }
        }

    }
}