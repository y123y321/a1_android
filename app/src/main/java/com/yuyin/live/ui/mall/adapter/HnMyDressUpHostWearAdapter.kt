package com.yuyin.live.ui.mall.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.reslibrarytwo.model.HnMallListModel
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/9/9 15:46
 * @Description:
 */
class HnMyDressUpHostWearAdapter:
        BaseQuickAdapter<HnMallListModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_my_dress_up_host_wear_item),LoadMoreModule {

    var useage_id = ""

    override fun convert(holder: BaseViewHolder, item: HnMallListModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvImage).setControllerOriginal(ornament_static_img)
                setText(R.id.tvOutDate, show_time)
                setText(R.id.tvName, ornament_name)
//                setText(R.id.tvDay, formatEffectiveDay(ornament_effective_day))

                if ("Y" == expire_flg){
                    //已过期
                    getView<TextView>(R.id.tvDay).apply {
                        background = context.getResDrawable(R.drawable.shape_my_dress_up_outdate_date_bg)
                        setTextColor(context.getResColor(R.color.comm_text_color_black_s))
                    }
                    getView<TextView>(R.id.tvUsage).apply {
                        text = "使用"
                        setTextColor(context.getResColor(R.color.comm_text_color_white))
                        background = context.getResDrawable(R.drawable.shape_my_dress_up_out_date)
                    }
                }else{
                    getView<TextView>(R.id.tvDay).apply {
                        background = context.getResDrawable(R.drawable.shape_my_dress_up_indate_date_bg)
                        setTextColor(context.getResColor(R.color.home_party_pk_week_2))
                    }
                    getView<TextView>(R.id.tvUsage).apply {
                        text = "${if (ornament_id == useage_id) "使用中" else "使用"}"
                        background = if (ornament_id == useage_id) null else context.getResDrawable(R.drawable.shape_main_max)
                        setTextColor(context.getResColor(if (ornament_id == useage_id) R.color.home_party_pk_week_2 else R.color.comm_text_color_white))
                    }
                }
                getView<TextView>(R.id.tvUsage).onClick { mUseListener.invoke(this) }
            }
        }
    }

    lateinit var mUseListener:(item: HnMallListModel.DBean.ListBean) -> Unit
    fun setUseListener(listener:(item: HnMallListModel.DBean.ListBean) -> Unit){
        this.mUseListener = listener
    }

    private fun formatEffectiveDay(value: String?): String {
        val day = value?.trim()?.replace("\\s+".toRegex(), "").orEmpty()
        return when {
            day == "-1" || day == "永久" -> "永久"
            day.isEmpty() -> "--"
            day.endsWith("天") -> day
            day.toLongOrNull() != null -> "${day}天"
            else -> "--"
        }
    }
}
