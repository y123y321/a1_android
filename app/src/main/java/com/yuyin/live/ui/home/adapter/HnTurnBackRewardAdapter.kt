package com.yuyin.live.ui.home.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.reslibrarytwo.model.HnTurnBackModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/11/15 10:41
 * @Description:
 */
class HnTurnBackRewardAdapter : BaseQuickAdapter<HnTurnBackModel.DataBean.RewardBean, BaseViewHolder>(R.layout.adapter_turnback) {

    override fun convert(holder: BaseViewHolder, item: HnTurnBackModel.DataBean.RewardBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvImage).apply iv@{
                    setControllerOriginal(icon)
                }
                getView<TextView>(R.id.tvDay).text = effective
            }
        }
    }
}