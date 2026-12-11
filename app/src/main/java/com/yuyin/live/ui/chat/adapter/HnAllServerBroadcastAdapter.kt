package com.yuyin.live.ui.chat.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.reslibrarytwo.model.HnBroadCastListModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/6/17 16:34
 * @Description:
 */
class HnAllServerBroadcastAdapter : BaseMultiItemQuickAdapter<HnBroadCastListModel.DBean.ListBean, BaseViewHolder>(),LoadMoreModule{
    companion object{
        const val BROADCAST_TYPE_0 = 0
        const val BROADCAST_TYPE_OTHER = 1
    }
    init {
        addItemType(BROADCAST_TYPE_0,R.layout.adapter_all_broadcast_server_item_0)
        addItemType(BROADCAST_TYPE_OTHER,R.layout.adapter_all_broadcast_server_item)
    }

    override fun convert(holder: BaseViewHolder, item: HnBroadCastListModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrl(user_avatar)
                setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                setText(R.id.tvHint,content)
                when (itemViewType){
                    BROADCAST_TYPE_0 -> {
                        setText(R.id.tvCoin,coin)
                    }
                    BROADCAST_TYPE_OTHER -> {

                    }
                }
            }
        }
    }
}