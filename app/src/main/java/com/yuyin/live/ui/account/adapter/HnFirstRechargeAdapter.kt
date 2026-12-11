package com.yuyin.live.ui.account.adapter

import android.widget.ImageView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefRes
import com.yuyin.live.R
import com.yuyin.live.ui.account.model.HnFirstRechargeModel

/**
 * @Author: weijun
 * @Date: 2021/5/31 11:57
 * @Description:
 */
class HnFirstRechargeAdapter(
        private val itemWidth:Int,
        modelList: MutableList<HnFirstRechargeModel>
) :
        BaseQuickAdapter<HnFirstRechargeModel,BaseViewHolder>(R.layout.adapter_first_recharge_child_item,modelList) {

    override fun convert(holder: BaseViewHolder, item: HnFirstRechargeModel) {
        holder.apply {
            item.apply {
                setText(R.id.tv,title)
                getView<FrescoImageView>(R.id.ivIcon).setControllerDefRes(iconRes)
                getView<ImageView>(R.id.ivIcon).apply {
                    layoutParams = layoutParams.run {
                        width = itemWidth
                        height = itemWidth
                        this
                    }
                }
            }
        }
    }
}