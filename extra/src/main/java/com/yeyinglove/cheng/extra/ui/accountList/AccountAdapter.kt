package com.yeyinglove.cheng.extra.ui.accountList

import android.graphics.Color
import android.view.View
import com.facebook.drawee.drawable.RoundedColorDrawable
import com.hn.library.config.CachedAccount
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnUtils
import com.yeyinglove.cheng.extra.base.BindingViewHolder
import com.yeyinglove.cheng.extra.base.ViewBindingAdapter
import com.yeyinglove.cheng.extra.databinding.ItemAccountBinding

class AccountAdapter : ViewBindingAdapter<CachedAccount, ItemAccountBinding>() {

    // 最多显示5个
//    override fun getDefItemCount(): Int {
//        return min(data.size, 5)
//    }

    var currentId = ""

    /**是否显示删除按钮*/
    var editMode = false

    fun changeEditMode() {
        editMode = !editMode
        notifyItemRangeChanged(0, data.size, "")
    }

    override fun convert(holder: BindingViewHolder<ItemAccountBinding>, item: CachedAccount) {
        val binding = holder.binding
        if (item.id.isEmpty()) {
            binding.ivAdd.visibility = View.VISIBLE
            binding.tvAdd.visibility = View.VISIBLE
            binding.ivHeader.visibility = View.GONE
            binding.tvName.visibility = View.GONE
            binding.tvPhone.visibility = View.GONE
            binding.labelCurrent.visibility = View.GONE
            binding.tvDelete.visibility = View.GONE
            holder.itemView.background = RoundedColorDrawable(
                HnUtils.dip2px(holder.itemView.context, 5f).toFloat(),
                Color.rgb(0xF4, 0xF5, 0xFA)
            )
            return
        }
        binding.ivAdd.visibility = View.GONE
        binding.tvAdd.visibility = View.GONE
        binding.ivHeader.visibility = View.VISIBLE
        binding.tvName.visibility = View.VISIBLE
        binding.tvPhone.visibility = View.VISIBLE

        binding.ivHeader.setControllerDefUrl(item.avatar)
        binding.tvName.text = item.nickname ?: ""
        binding.tvPhone.text = item.phone ?: ""
        if (item.id == currentId) {
            binding.labelCurrent.visibility = View.VISIBLE
            binding.tvDelete.visibility = View.GONE

            binding.tvName.setTextColor(Color.WHITE)
            binding.tvPhone.setTextColor(Color.WHITE)
            holder.itemView.background = RoundedColorDrawable(
                HnUtils.dip2px(holder.itemView.context, 5f).toFloat(),
                Color.rgb(0x3D, 0x78, 0xFF)
            )
        } else {
            binding.labelCurrent.visibility = View.GONE
            binding.tvDelete.visibility = if (editMode) View.VISIBLE else View.GONE

            binding.tvName.setTextColor(Color.rgb(0x2B, 0x27, 0x3A))
            binding.tvPhone.setTextColor(Color.rgb(0x90, 0x90, 0x90))
            holder.itemView.background = RoundedColorDrawable(
                HnUtils.dip2px(holder.itemView.context, 5f).toFloat(),
                Color.rgb(0xF4, 0xF5, 0xFA)
            )
        }
    }

    override fun convert(
        holder: BindingViewHolder<ItemAccountBinding>,
        item: CachedAccount,
        payloads: List<Any>
    ) {
        val binding = holder.binding
        if (item.id.isEmpty() || item.id == currentId) {
            binding.tvDelete.visibility = View.GONE
        } else {
            binding.tvDelete.visibility = if (editMode) View.VISIBLE else View.GONE
        }
    }
}