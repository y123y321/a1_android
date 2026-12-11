package com.yuyin.live.ui.guild.adapter

import android.graphics.Typeface
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.reslibrarytwo.model.HnGuildRankModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2022/1/11 18:14
 * @Description:
 */
class HnGuildSearchAdapter : BaseQuickAdapter<HnGuildRankModel.DBean.ListBean, BaseViewHolder>(R.layout.adpater_guild_search) {
    override fun convert(holder: BaseViewHolder, item: HnGuildRankModel.DBean.ListBean) {
        holder.apply {
            item.apply {

                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(organization_cover)
                setText(R.id.tvName, organization_name)
                setText(R.id.tvNameLogo, organization_level)
                getView<FrescoImageView>(R.id.ivLogo).setControllerDefUrl(organization_level_icon)

            }
        }
    }

   public override fun getDefItemCount(): Int {
        return super.getDefItemCount()
    }
}