package com.yuyin.live.ui.mall.adapter

import android.view.View
import android.widget.RelativeLayout
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.bean.HnColorfulNicknameBean
import com.reslibrarytwo.model.HnMallListModel
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.onClick
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment

/**
 * @Author: weijun
 * @Date: 2021/9/9 15:46
 * @Description:
 */
class HnMyDressUpWearAdapter(private val mType:String):
        BaseQuickAdapter<HnMallListModel.DBean.ListBean, BaseViewHolder>
        (R.layout.adapter_my_dress_up_wear_item),LoadMoreModule {

    var useage_id = ""

    override fun convert(holder: BaseViewHolder, item: HnMallListModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvImage).apply fiv@{
                    layoutParams = (layoutParams as RelativeLayout.LayoutParams).apply {
                        height =
                                if (mType == HnPersonalityTireFragment.PersonalityHeadTitle)
                                    HnUtils.dip2px(context,22.0f)
                                else
                                    RelativeLayout.LayoutParams.MATCH_PARENT
                    }
                    setControllerOriginal(ornament_static_img)
                }
//                setText(R.id.tvOutDate, show_time)
                setText(R.id.tvName, ornament_name)
                setText(R.id.tvDay, show_time)
                val isCard = mType == HnPersonalityTireFragment.PersonalityUserIntimacy ||
                        mType == HnPersonalityTireFragment.PersonalityRoomHot
                getView<TextView>(R.id.tvAmount).apply {
                    visibility = if (isCard) View.VISIBLE else View.GONE
                    text = if (isCard) {
                        "${user_ornament_attributes?.amount?.takeIf { it.isNotBlank() } ?: "0"}张"
                    } else {
                        ""
                    }
                }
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
                        val using = ornament_id == useage_id || (mType == HnPersonalityTireFragment.PersonalityName_Color
                                && sameColorfulNickname(ornament_attributes, currentColorfulNickname()))
                        text = "${if (using) "使用中" else "使用"}"
                        background = if (using) null else context.getResDrawable(R.drawable.shape_main_max)
                        setTextColor(context.getResColor(if (using) R.color.home_party_pk_week_2 else R.color.comm_text_color_white))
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

    private fun sameColorfulNickname(first: HnColorfulNicknameBean?, second: HnColorfulNicknameBean?): Boolean {
        return first != null && second != null
                && first.type == second.type
                && first.direction == second.direction
                && first.color == second.color
    }

    private fun currentColorfulNickname(): HnColorfulNicknameBean? {
        return HnUserControl.getInstance().getUserInfo()?.user_colorful_nickname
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
