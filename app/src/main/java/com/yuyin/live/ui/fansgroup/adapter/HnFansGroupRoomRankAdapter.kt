package com.yuyin.live.ui.fansgroup.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.graphics.Typeface
import android.widget.ImageView
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.utils.HnLevelUtil
import com.reslibrarytwo.model.HnFansGroupRankModel
import com.yuyin.live.R
import com.hn.library.ext.visible
import com.hn.library.fresco.setControllerDefUrl

/**
 * @Author: weijun
 * @Date: 2021/5/25 14:51
 * @Description:房间内粉丝团排行榜
 */
class HnFansGroupRoomRankAdapter :
        BaseQuickAdapter<HnFansGroupRankModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_fans_group_rank_dialog_item),LoadMoreModule {
    override fun convert(holder: BaseViewHolder, item: HnFansGroupRankModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                when(adapterPosition){
                    0 -> {
                        getView<ImageView>(R.id.ivRankNum).apply {
                            visible(true)
                            setImageResource(R.drawable.icon_fans_group_rank_1)
                        }
                        setGone(R.id.tvRankNum, true)
                    }
                    1 -> {
                        getView<ImageView>(R.id.ivRankNum).apply {
                            visible(true)
                            setImageResource(R.drawable.icon_fans_group_rank_2)
                        }
                        setGone(R.id.tvRankNum, true)
                    }
                    2 -> {
                        getView<ImageView>(R.id.ivRankNum).apply {
                            visible(true)
                            setImageResource(R.drawable.icon_fans_group_rank_3)
                        }
                        setGone(R.id.tvRankNum, true)
                    }
                    else -> {
                        setGone(R.id.ivRankNum, true)
                        setGone(R.id.tvRankNum, false)
                        setText(R.id.tvRankNum, "${adapterPosition + 1}")
                    }
                }
                getView<FrescoImageView>(R.id.ivRankHead).setControllerDefUrl( user_avatar)
                HnLevelUtil.setFansGroupBg(getView(R.id.rlFans),getView<TextView>(R.id.tvFansLevel), user_group_level)
                setText(R.id.tvFansName,group_name)
                setText(R.id.tvFansLevel,"$user_group_level")
                setText(R.id.tvRankName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                setText(R.id.tvRankHeart,fans_value)

                getView<TextView>(R.id.tvFansLevel).typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
            }
        }
    }
}