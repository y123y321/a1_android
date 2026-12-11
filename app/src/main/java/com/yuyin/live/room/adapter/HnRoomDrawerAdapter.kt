package com.yuyin.live.room.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.view.edit.HnSkinTextView
import com.reslibrarytwo.bean.HnRoomSetBean
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/10/13 16:26
 * @Description:
 */
class HnRoomDrawerAdapter : BaseQuickAdapter<HnRoomSetBean, BaseViewHolder>(R.layout.adapter_room_drawer_menu) {

    override fun convert(holder: BaseViewHolder, item: HnRoomSetBean) {
        holder.apply {
            item.apply {
                getView<HnSkinTextView>(R.id.mTvName).apply {
                    setTopDrawable(imageBg)
                    text = name
                }
            }
        }
    }

}