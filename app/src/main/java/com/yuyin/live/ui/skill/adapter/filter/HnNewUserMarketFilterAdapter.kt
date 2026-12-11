package com.yuyin.live.ui.skill.adapter.filter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/12/10 15:10
 * @Description:
 */
class HnNewUserMarketFilterAdapter : BaseQuickAdapter<HnNewUserMarketFilterModel, BaseViewHolder>(R.layout.adapter_skill_single_filter) {

    override fun convert(holder: BaseViewHolder, item: HnNewUserMarketFilterModel) {
        holder.apply {
            item.apply {
                getView<TextView>(R.id.mTvPrice).apply {
                    text = name
                    isSelected = status
                }
            }
        }
    }
}

data class HnNewUserMarketFilterModel(
        val id: String,
        val name: String,
        var status: Boolean
)