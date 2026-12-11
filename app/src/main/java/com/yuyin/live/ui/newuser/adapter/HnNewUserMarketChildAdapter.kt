package com.yuyin.live.ui.newuser.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.reslibrarytwo.model.HnNewMarketUserModel
import com.yuyin.live.R
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/12/10 12:18
 * @Description:
 */
class HnNewUserMarketChildAdapter :
        BaseQuickAdapter<HnNewMarketUserModel.DBean.ListBean.SkillListBean, BaseViewHolder>(R.layout.adapter_new_user_market_item_child) {

    override fun convert(holder: BaseViewHolder, item: HnNewMarketUserModel.DBean.ListBean.SkillListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefStatic(skill_icon_v2)
                setText(R.id.tvSkillName, skill_name)
                setText(R.id.tvTimeAndPrice, "$skill_market_coin${HnAppConfigUtil.getDiamondName()}/$skill_market_unit")
                getView<TextView>(R.id.tvOrder).onClick {
                    mDownOrderListener.invoke(technician_id, skill_icon_v2, skill_name, skill_market_accompany, skill_market_unit, skill_market_coin)
                }
            }
        }
    }

    lateinit var mDownOrderListener: (skillId: String, skillIcon: String, skillName: String, skill_market_accompany: String, skill_market_unit: String, skill_market_coin: String) -> Unit
}