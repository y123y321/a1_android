package com.yuyin.live.room.game.nugget.adapter

import android.graphics.Color
import android.text.SpannableString
import android.text.Spanned
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.utils.DataTimeUtils
import com.hn.library.view.text.LinearGradientFontSpan
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.yuyin.live.room.game.nugget.model.HnNuggetMyRewardLogModel

/**
 * @Author: weijun
 * @Date: 2021/8/16 10:16
 * @Description:
 */
class HnNuggetMyRewardLogAdapter(private val isLuck: Boolean):
        BaseQuickAdapter<HnNuggetMyRewardLogModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_nugget_my_reward_log_item) {
    override fun convert(holder: BaseViewHolder, item: HnNuggetMyRewardLogModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlTitleBg).apply {
                    background = context.getResDrawable(/*if (isLuck) R.drawable.shape_no_transparent_white_10_radius_12_top_game_luck else */R.drawable.shape_no_transparent_white_10_radius_12_top_game_dream)
                }
                getView<TextView>(R.id.tvNuggetTimes).apply {
                    val spannableStringBuilder = SpannableString("${if ("mining_lucky" == type) "" else "梦幻"}许愿瓶-许愿${number}次")
                    spannableStringBuilder.setSpan(
//                            if (isLuck)
//                                LinearGradientFontSpan(0,"#FFF7E3","#FFD66F")
//                            else
                                LinearGradientFontSpan(0,"#E3EBFF","#6FD4FF"),
                            0,
                            spannableStringBuilder.length,
                            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                    )
                    text = spannableStringBuilder
                    setTextColor(Color.parseColor(/*if (isLuck) "#fffff9f0" else */"#6FD4FF"))
                }
                getView<TextView>(R.id.tvNuggetTime).apply {
                    text = DataTimeUtils.timeStamp2DetailTime(create_time.toLong() * 1000)
                    setTextColor(Color.parseColor(/*if (isLuck) "#7FF5D7AF" else */"#7FAFDAF5"))
                }
                getView<RecyclerView>(R.id.rvRewardChild).apply {
                    background = context.getResDrawable(/*if (isLuck) R.drawable.shape_no_transparent_white_5_radius_12_bottom_game_luck else */R.drawable.shape_no_transparent_white_5_radius_12_bottom_game_dream)
                    layoutManager = object :GridLayoutManager(context, 3){
                        override fun canScrollHorizontally(): Boolean = false
                        override fun canScrollVertically(): Boolean = false
                    }
                    adapter = HnNuggetMyRewardLogChildAdapter(isLuck).apply { gift_list?.let { addData(it) } }
                }
            }
        }
    }
}