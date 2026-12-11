package com.yeyinglove.cheng.extra.ui.withdraw

import android.view.View
import com.reslibrarytwo.model.WithdrawAccountModel
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.BindingViewHolder
import com.yeyinglove.cheng.extra.base.ViewBindingAdapter
import com.yeyinglove.cheng.extra.databinding.ItemWithdrawChannelBinding

class WithDrawChannelAdapter :
    ViewBindingAdapter<WithdrawAccountModel.WithdrawAccount, ItemWithdrawChannelBinding>() {

    var selectedItem: String? = null
        set(value) {
            field = value
            notifyItemRangeChanged(0, data.size, "")
        }

    override fun convert(
        holder: BindingViewHolder<ItemWithdrawChannelBinding>,
        item: WithdrawAccountModel.WithdrawAccount
    ) {
        holder.binding.tvName.text = item.name
        holder.binding.tvRecommend.visibility =
            if ("Y" == item.recommended) View.VISIBLE else View.GONE
        holder.binding.tvDesc.text = item.des ?: ""
        if (selectedItem == item.id) {
            holder.binding.ivCheckState.setImageResource(R.drawable.icon_withdraw_select)
        } else {
            holder.binding.ivCheckState.setImageResource(R.drawable.icon_withdraw_unselect)
        }
    }

    override fun convert(
        holder: BindingViewHolder<ItemWithdrawChannelBinding>,
        item: WithdrawAccountModel.WithdrawAccount,
        payloads: List<Any>
    ) {
        if (selectedItem == item.id) {
            holder.binding.ivCheckState.setImageResource(R.drawable.icon_withdraw_select)
        } else {
            holder.binding.ivCheckState.setImageResource(R.drawable.icon_withdraw_unselect)
        }
    }
}