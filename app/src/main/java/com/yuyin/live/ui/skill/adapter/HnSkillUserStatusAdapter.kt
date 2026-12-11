package com.yuyin.live.ui.skill.adapter

import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnUserControl
import com.reslibrarytwo.model.HnOrderStatusModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/8/5 15:31
 * @Description:
 */
class HnSkillUserStatusAdapter :BaseQuickAdapter<HnOrderStatusModel,BaseViewHolder>(R.layout.adapter_skill_user_status_item){

    override fun convert(holder: BaseViewHolder, item: HnOrderStatusModel) {
        holder.apply {
            item.apply {
                getView<ConstraintLayout>(R.id.clRoot).isSelected = status_flg == HnUserControl.getInstance().skillResponseStatus
                getView<ImageView>(R.id.ivCheck).isSelected = status_flg == HnUserControl.getInstance().skillResponseStatus
                setText(R.id.tvTitle,title)
                setText(R.id.tvContent,text)
                setText(R.id.tvSubContent,tips)
            }
        }
    }

}