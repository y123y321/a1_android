package com.yuyin.live.ui.skill.adapter

import android.text.TextUtils
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.HnConstants
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.reslibrarytwo.model.HnSkillMyBossModel
import com.yuyin.live.R
import com.hn.library.ext.visible
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.hn.library.utils.HnColorfulNicknameUtil

/**
 * @Author: weijun
 * @Date: 2021/9/6 14:16
 * @Description:
 */
class HnSkillMyBossAdapter:
        BaseQuickAdapter<HnSkillMyBossModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_skill_my_boss_item),LoadMoreModule {

    init {
        addChildClickViewIds(R.id.tvChat,R.id.mIvImg)
    }

    override fun convert(holder: BaseViewHolder, item: HnSkillMyBossModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvImg).setControllerDefUrlNoPlace(user_avatar)
                getView<TextView>(R.id.tvName).apply {
                    text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
                    setCompoundDrawablesWithIntrinsicBounds(0,0,if (HnConstants.GIRL == user_gender) R.drawable.icon_boy_single_community else R.drawable.icon_gril_single_cummunity,0)
                }

                getView<TextView>(R.id.tvOrderNum).apply {
                    text = "${order_num}单"
                    visible(!TextUtils.isEmpty(order_num) && order_num.toInt() > 0)
                }

                getView<TextView>(R.id.tvOrderCoin).apply {
                    text = "$total_coin${HnAppConfigUtil.getDiamondName()}"
                    visible(!TextUtils.isEmpty(total_coin) && total_coin.toInt() > 0)
                }
            }
        }
    }
}
