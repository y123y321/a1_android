package com.yuyin.live.ui.home.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerDefStatic
import com.hn.library.utils.HnColorfulNicknameUtil
import com.reslibrarytwo.model.HnHomeSkillPageModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2022/1/24 10:19
 * @Description:
 */
class HnSkillHomeSKillAdapter : BaseQuickAdapter<HnHomeSkillPageModel.DBean.ListBean, BaseViewHolder>(R.layout.item_skill_home) {
    var status = false
    override fun convert(holder: BaseViewHolder, item: HnHomeSkillPageModel.DBean.ListBean) {
        holder.getView<FrescoImageView>(R.id.mIvHead).setControllerDefStatic(item.user_avatar, Width_Size_Max)
        if (status) {
            holder.setText(R.id.tvCoin, "${item.skill_coin}${HnAppConfigUtil.getDiamondName()}/${item.skill_unit}")
//            holder.setText(R.id.tvName, "${item.user_nickname}")
        } else {
            holder.setText(
                R.id.tvCoin,
                HnColorfulNicknameUtil.buildNickname(item.user_nickname, item.user_colorful_nickname)
            )
        }
    }
}
