package com.yuyin.live.room.adapter.pk

import android.widget.ImageView
import android.widget.TextView
import com.hn.library.UnUsed
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.R
import com.yuyin.live.room.entity.HnRoomImPkEntity

/**
 * @ClassName: HnRoomPkConsumeRedAdapter
 * @Author: TTKJ-A
 * @Date: 2021/3/11 18:00
 * @Description:
 */
@UnUsed
class HnRoomPkConsumeRedAdapter(private val sort: Boolean,private val data: ArrayList<HnRoomImPkEntity.DataBean.RoomThreeAvatar>)//true:1 2 3   false:3 2 1
    : CommRecyclerAdapter() {

    override fun getItemCount(): Int = 3
    override fun getLayoutID(position: Int): Int = R.layout.adapter_room_pk_consume

    fun setList(list: List<HnRoomImPkEntity.DataBean.RoomThreeAvatar>){
        data.apply {
            if (size > 0) clear()
            addAll(list)
            notifyDataSetChanged()
        }
    }

    override fun onBindView(holder: BaseViewHolder?, position: Int) {
        holder?.apply {
            if (sort){
                getView<ImageView>(R.id.ivBorder).setBackgroundResource(when (position){
                    0 -> R.drawable.icon_pk_consume_1
                    1 -> R.drawable.icon_pk_consume_2
                    2 -> R.drawable.icon_pk_consume_3
                    else -> 0
                })
            }else{
                getView<ImageView>(R.id.ivBorder).setBackgroundResource(when (position){
                    0 -> R.drawable.icon_pk_consume_3
                    1 -> R.drawable.icon_pk_consume_2
                    2 -> R.drawable.icon_pk_consume_1
                    else -> 0
                })
            }
            data[position].apply {
                if (!user_avatar.isNullOrEmpty()){
                    getView<FrescoImageView>(R.id.ivRedHeader).setControllerDefUrlNoPlace( user_avatar)
                }
                if (!user_pk_value.isNullOrEmpty()){
                    getView<TextView>(R.id.tvRedNum).setText(user_pk_value)
                }
            }
        }
    }

}