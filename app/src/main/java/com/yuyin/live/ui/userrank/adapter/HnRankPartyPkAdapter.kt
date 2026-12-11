package com.yuyin.live.ui.userrank.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.graphics.Typeface
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.*
import com.reslibrarytwo.model.HnRankPkWeekModel
import com.yuyin.live.R

/**
 * @ClassName: HnRankPartyPkAdapter
 * @Author: TTKJ-A
 * @Date: 2021/3/10 11:11
 * @Description:
 */
class HnRankPartyPkAdapter : BaseQuickAdapter<HnRankPkWeekModel.DBean.ListBean,BaseViewHolder>(R.layout.adapter_party_room_pk) ,LoadMoreModule{

    init {
        addChildClickViewIds(R.id.rlRootView,R.id.ivHostHead)
    }

    override fun convert(holder: BaseViewHolder, item: HnRankPkWeekModel.DBean.ListBean) {
        holder.apply {
            getView<TextView>(R.id.tvNum).apply {
                typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                text = "$adapterPosition"
            }
            item.apply {
                FrescoConfig.getGlideGifControllerMin(context, getView(R.id.ivImage), room_cover, 6)
                setText(R.id.tvGrade,"${score}分")
                setText(R.id.tvName,room_name)
                FrescoConfig.getGlideSmallGifControllerMostMin(context, getView(R.id.ivHostHead), user_avatar)
                setText(R.id.tvHostName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
            }
        }
    }
}