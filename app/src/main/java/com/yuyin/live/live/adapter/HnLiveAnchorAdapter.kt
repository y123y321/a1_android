package com.yuyin.live.live.adapter

import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.HnConstants
import com.hn.library.fresco.FrescoImageView
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnLiveAnchorRankModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.visible
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnColorfulNicknameUtil

/**
 * @Author: weijun
 * @Date: 2021/6/30 17:27
 * @Description:
 */
class HnLiveAnchorAdapter :
        BaseQuickAdapter<HnLiveAnchorRankModel.DBean.ListBean,BaseViewHolder>(R.layout.adapter_live_anchor_item) {

    override fun convert(holder: BaseViewHolder, item: HnLiveAnchorRankModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<ImageView>(R.id.ivRank).apply {
                    when (adapterPosition) {
                        0 -> {
                            getView<TextView>(R.id.tvRank).visible(false)
                            visible(true)
                            setImageDrawable(context.getResDrawable(R.drawable.icon_anchor_rank_no2))
                        }
                        1 -> {
                            getView<TextView>(R.id.tvRank).visible(false)
                            visible(true)
                            setImageDrawable(context.getResDrawable(R.drawable.icon_anchor_rank_no3))
                        }
                        else -> {
                            getView<TextView>(R.id.tvRank).visible(true)
                            visible(false)
                            getView<TextView>(R.id.tvRank).apply {
                                layoutParams = (layoutParams as ConstraintLayout.LayoutParams).apply param@{
                                    leftMargin = if (adapterPosition + 2 < 10){
                                        HnUtils.dip2px(context,24.0f)
                                    }else{
                                        HnUtils.dip2px(context,20.0f)
                                    }
                                }
                                text = "${adapterPosition + 2}"
                            }
                        }
                    }
                }
                getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrl(user_avatar)
                getView<TextView>(R.id.tvName).apply {
                    text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
                    if (HnConstants.GIRL == user_gender){
                        setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_gril_single_cummunity,0)
                    }else{
                        setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_boy_single_community,0)
                    }
                }
                setText(R.id.tvNum,total_score)
            }
        }
    }
}
