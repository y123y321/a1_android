package com.yuyin.live.ui.userhome.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/1 15:51
 * @Description:
 */
class HnUserHomeInfoAdapter
    : BaseQuickAdapter<String,BaseViewHolder>(R.layout.adapter_user_home_user_info){
    override fun convert(holder: BaseViewHolder, item: String) {
        holder.apply {
            item.let {
                when (adapterPosition){
                    0 -> { setText(R.id.tvTagName,context.getString(R.string.app_user_number, HnAppConfigUtil.getAppName())) }
                    1 -> { setText(R.id.tvTagName,"") }
                    2 -> { setText(R.id.tvTagName,"年龄") }
                    3 -> { setText(R.id.tvTagName,"职业") }
                    4 -> { setText(R.id.tvTagName,"城市") }
                    5 -> { setText(R.id.tvTagName,"星座") }
                }
                getView<TextView>(R.id.tvTagContent)
                        .setCompoundDrawablesWithIntrinsicBounds(
                                0,
                                0,
                                if (adapterPosition == 0) R.drawable.icon_user_home_copy_id else 0,
                                0
                        )
                setText(R.id.tvTagContent, it)
            }
        }
    }

    fun setGoodNum(){
        (getViewByPosition(0,R.id.tvTagContent) as TextView)?.apply {

        }
    }
}