package com.yuyin.live.room.game.alchemical.adapter

import android.widget.ImageView
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.yuyin.live.R
import com.yuyin.live.room.game.alchemical.model.HnRoomGameEnterModel

/**
 * @Author: weijun
 * @Date: 2021/8/9 17:21
 * @Description:
 */
class HnRoomGameEnterAdapter :BaseQuickAdapter<HnRoomGameEnterModel,BaseViewHolder>(R.layout.adapter_room_enter_item){

    override fun convert(holder: BaseViewHolder, item: HnRoomGameEnterModel) {
        holder.apply {
            item.apply {
                getView<TextView>(R.id.tvTitle).apply {
                    text = name
                }
                getView<ImageView>(R.id.ivImg).setImageResource(icon)
            }
        }
    }

}