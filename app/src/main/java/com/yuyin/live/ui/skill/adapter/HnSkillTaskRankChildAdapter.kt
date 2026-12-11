package com.yuyin.live.ui.skill.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.widget.ImageView
import androidx.core.content.ContextCompat
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.reslibrarytwo.model.HnSkillDotRankModel
import com.yuyin.live.R
import com.hn.library.ext.visible
import com.hn.library.fresco.setControllerDefUrl

/**
 * @Author: weijun
 * @Date: 2021/4/22 9:50
 * @Description:
 */
class HnSkillTaskRankChildAdapter(mutableList: ArrayList<HnSkillDotRankModel.DBean.ListBean>) :
        BaseQuickAdapter<HnSkillDotRankModel.DBean.ListBean,BaseViewHolder>(R.layout.adapter_skill_task_rank_child_item,mutableList) {

    override fun convert(holder: BaseViewHolder, item: HnSkillDotRankModel.DBean.ListBean) {
        holder.apply {
            setGone(R.id.tvRank,true)
            when(adapterPosition){
                0 -> getView<ImageView>(R.id.ivRank).apply {
                        visible(true)
                        setImageDrawable(ContextCompat.getDrawable(context,R.drawable.icon_skill_task_rank_1))
                    }
                1 -> getView<ImageView>(R.id.ivRank).apply {
                        visible(true)
                        setImageDrawable(ContextCompat.getDrawable(context,R.drawable.icon_skill_task_rank_2))
                    }
                2 -> getView<ImageView>(R.id.ivRank).apply {
                        visible(true)
                        setImageDrawable(ContextCompat.getDrawable(context,R.drawable.icon_skill_task_rank_3))
                    }
                else -> {
                    setGone(R.id.tvRank,false)
                    setGone(R.id.ivRank,true)
                    setText(R.id.tvRank,"${adapterPosition+1}")
                }
            }
            getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrl(item.user_avatar)
            setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(item.user_nickname, item.user_colorful_nickname))
            setText(R.id.tvMoney,"${item.total_dot}元")
        }
    }
}