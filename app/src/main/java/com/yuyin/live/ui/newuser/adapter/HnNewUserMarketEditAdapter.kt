package com.yuyin.live.ui.newuser.adapter

import android.widget.ImageView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.reslibrarytwo.model.HnNewMarketInfoModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/12/10 16:25
 * @Description:
 */
class HnNewUserMarketEditAdapter : BaseQuickAdapter<HnNewMarketInfoModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_new_user_market_edit) {

    override fun convert(holder: BaseViewHolder, item: HnNewMarketInfoModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefStatic(skill_icon_v2)
                setText(R.id.tvSkillName, "$skill_name")
                setText(R.id.tvPrice, "$skill_market_coin${HnAppConfigUtil.getDiamondName()}/$skill_market_unit")
                getView<ImageView>(R.id.ivCheck).isSelected = "Y" == selected
            }
        }
    }
}