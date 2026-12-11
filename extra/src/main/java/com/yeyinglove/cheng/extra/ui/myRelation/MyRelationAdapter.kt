package com.yeyinglove.cheng.extra.ui.myRelation

import com.hn.library.utils.HnColorfulNicknameUtil

import android.view.View
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.reslibrarytwo.model.MyRelationModel
import com.yeyinglove.cheng.extra.base.BindingViewHolder
import com.yeyinglove.cheng.extra.base.ViewBindingAdapter
import com.yeyinglove.cheng.extra.databinding.ItemMyRelationBinding

class MyRelationAdapter : ViewBindingAdapter<MyRelationModel.ListBean, ItemMyRelationBinding>() {

    /**是否显示删除按钮*/
    private var editMode = false

    fun setEditMode(editMode: Boolean) {
        if (this.editMode == editMode) return
        this.editMode = editMode
        if (data.isEmpty()) return
        notifyItemRangeChanged(0, data.size, "")
    }

    override fun convert(
        holder: BindingViewHolder<ItemMyRelationBinding>,
        item: MyRelationModel.ListBean
    ) {
        val binding = holder.binding
        binding.userIcon1.setControllerDefUrl(item.my_user_avatar)
        binding.userIcon2.setControllerDefUrl(item.user_avatar)
        binding.userName1.text = item.my_user_nickname
        binding.userName2.text = HnColorfulNicknameUtil.buildNickname(item.user_nickname, item.user_colorful_nickname)
        binding.relationLogo.setControllerDefUrlNoPlace(item.intimacy_category_avatar)
        binding.timeTv.text =
            "${item.build_day_duration}天${item.build_hour_duration}时${item.build_minute_duration}分"
        binding.valueTv.text = item.user_exp
        binding.levelTv.text = "Lv.${item.user_level}"
        val current = item.user_exp?.toIntOrNull() ?: 0
        val next = item.level_exp_end?.toIntOrNull() ?: 0
        if (current > next) {
            binding.levelUpTv1.text = "恭喜你已经升到满级"
            binding.levelUpTv2.text = ""
            binding.levelUpTv3.text = ""
        } else {
            val nextLevel = (item.user_level?.toIntOrNull() ?: 0) + 1
            binding.levelUpTv1.text = "距离升级至${item.intimacy_category_name} Lv.${nextLevel} 还需"
            binding.levelUpTv2.text = "${next - current}"
            binding.levelUpTv3.text = "亲密值"
        }
        binding.tvDelete.visibility = if (editMode) View.VISIBLE else View.GONE
    }

    override fun convert(
        holder: BindingViewHolder<ItemMyRelationBinding>,
        item: MyRelationModel.ListBean,
        payloads: List<Any>
    ) {
        holder.binding.tvDelete.visibility = if (editMode) View.VISIBLE else View.GONE
    }
}