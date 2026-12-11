package com.yuyin.live.ui.level.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.widget.RelativeLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.reslibrarytwo.model.HnSuperRichRankModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.fresco.setControllerDefUrlNoPlace

/**
 * @Author: weijun
 * @Date: 2021/12/20 15:07
 * @Description:
 */
class HnSuperRichRankChildAdapter : BaseQuickAdapter<HnSuperRichRankModel.DBean.ListBean, BaseViewHolder>(R.layout.adpater_super_rich_rank_child) {

    init {
        addChildClickViewIds(R.id.mIvHead)
    }

    override fun convert(holder: BaseViewHolder, item: HnSuperRichRankModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlBottom).background = if (adapterPosition % 2 != 0) {
                    context.getResDrawable(R.drawable.shape_bg_super_rich_item_select)
                } else {
                    null
                }

                setText(R.id.tvRankNum, if (rank != "未上榜") rank else "-")
                setGone(R.id.tvRankHint, rank != "未上榜")
                setText(R.id.tvRankScore, score)
                setText(R.id.tvRankName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrlNoPlace(user_avatar, Width_Size_Max)
            }
        }
    }
}