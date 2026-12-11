package com.yuyin.live.ui.userhome.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.*
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.model.HnSkillUserListModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/2 18:46
 * @Description:
 */
class HnUserHomeSkillAdapter(private val isMe: Boolean) : BaseQuickAdapter<HnSkillUserListModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_userhome_skill_item) {
    init {
        addChildClickViewIds(R.id.mTvOrders, R.id.mRlRoot)
    }

    override fun convert(holder: BaseViewHolder, item: HnSkillUserListModel.DBean.ListBean) {
        holder.apply {
            item.apply {
//                getView<TextView>(R.id.mTvOrders).visible(!isMe)
                getView<FrescoImageView>(R.id.mIvImg).setControllerDefUrl(skill_icon)
                setText(R.id.mTvSkillName, skill_name)
            }
        }
    }

    fun setPlayingStop() {
        MediaManager.pause()
        MediaManager.release()
//        mIvPlay = null
    }
}