package com.yuyin.live.live.adapter

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.model.HnLiveRoomIncomeRvModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/5/21 18:33
 * @Description:
 */
class HnLiveRoomIncomeAdapter : BaseQuickAdapter<HnLiveRoomIncomeRvModel,BaseViewHolder>(R.layout.adapter_live_room_income_item) {

    init {
        addChildClickViewIds(R.id.ivToLeft,R.id.ivToRight)
    }

    override fun convert(holder: BaseViewHolder, item: HnLiveRoomIncomeRvModel) {
        holder.apply {
            item.apply {
                setText(R.id.tvDateTitle, "${year}年${month}月")
                setText(R.id.tvTotalIncome, month_total_dot)
                getView<RecyclerView>(R.id.rvIncomeInfo).apply {
                    layoutManager =
                        HnLinearLayoutManager(
                            context,
                            LinearLayoutManager.VERTICAL,
                            false
                        )
                    adapter = HnLiveRoomIncomeChildAdapter().apply { setList(month_list) }
                }
            }
        }
    }
}