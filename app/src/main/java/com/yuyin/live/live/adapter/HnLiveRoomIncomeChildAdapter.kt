package com.yuyin.live.live.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.utils.DataTimeUtils
import com.reslibrarytwo.model.HnLiveRoomIncomeModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/5/21 18:55
 * @Description:
 */
class HnLiveRoomIncomeChildAdapter : BaseQuickAdapter<HnLiveRoomIncomeModel.DBean.MonthListBean,BaseViewHolder>(R.layout.adapter_live_room_income_child_item) {
    override fun convert(holder: BaseViewHolder, item: HnLiveRoomIncomeModel.DBean.MonthListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvDate, DataTimeUtils.timeStamp2Date(date_timestamp * 1000))
                setText(R.id.tvIncome,"$dot${HnAppConfigUtil.getCoinName()}")
            }
        }
    }
}