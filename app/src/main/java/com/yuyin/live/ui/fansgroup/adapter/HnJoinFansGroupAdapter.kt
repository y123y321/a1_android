package com.yuyin.live.ui.fansgroup.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.graphics.Typeface
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnLevelUtil
import com.reslibrarytwo.model.HnFansGroupUserJoinModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/5/24 16:15
 * @Description:
 */
class HnJoinFansGroupAdapter :
        BaseQuickAdapter<HnFansGroupUserJoinModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_fans_group_join), LoadMoreModule {

    override fun convert(holder: BaseViewHolder, item: HnFansGroupUserJoinModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrl(user_avatar)
                setText(R.id.tvFansUserName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                HnLevelUtil.setFansGroupBg(getView(R.id.rlFans),getView(R.id.tvFansLevel), user_group_level)
                setText(R.id.tvFansLevel, "$user_group_level")
                setText(R.id.tvFansName, group_name)

                getView<TextView>(R.id.tvFansLevel).typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
            }
        }
    }
}