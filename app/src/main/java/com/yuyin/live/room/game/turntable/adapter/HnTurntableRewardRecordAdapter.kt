package com.yuyin.live.room.game.turntable.adapter

import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.utils.DataTimeUtils
import com.yuyin.live.R
import com.yuyin.live.room.game.turntable.model.HnTurntableRewardRecordModel

/**
 * @Author: weijun
 * @Date: 2021/9/3 18:02
 * @Description:
 */
class HnTurntableRewardRecordAdapter:
        BaseQuickAdapter<HnTurntableRewardRecordModel.DBean.ListBean,BaseViewHolder>(R.layout.adapter_turntable_reward_record),LoadMoreModule {
    override fun convert(holder: BaseViewHolder, item: HnTurntableRewardRecordModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvNum,"${turntable_start_coupon}张抽奖券")
                setText(R.id.tvType,"${if ("S" == turntable_start_category) "活力" else "豪华"}转盘")
                setText(R.id.tvTime,"${DataTimeUtils.timeStamp2DetailTime(turntable_start_time.toLong() * 1000)}")
                getView<RecyclerView>(R.id.rvRecordChild).apply {
                    layoutManager = GridLayoutManager(context,4)
                    adapter = HnTurntableRewardRecordChildAdapter().apply { turntable_start_result?.let { addData(it) } }
                }
            }
        }
    }
}