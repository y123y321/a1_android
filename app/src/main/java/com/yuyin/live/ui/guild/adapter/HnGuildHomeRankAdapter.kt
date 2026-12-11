package com.yuyin.live.ui.guild.adapter

import android.graphics.Typeface
import android.text.TextUtils
import android.widget.ImageView
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerDefUrl
import com.reslibrarytwo.model.HnGuildRankModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2022/1/11 18:14
 * @Description:
 */
class HnGuildHomeRankAdapter : BaseQuickAdapter<HnGuildRankModel.DBean.ListBean, BaseViewHolder>(R.layout.adpater_guild_rank) {
    override fun convert(holder: BaseViewHolder, item: HnGuildRankModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                if (layoutPosition + 1 <= 3) {
                    setGone(R.id.ivRankNum, false)
                    setGone(R.id.mIvRankHead, false)
                    when (layoutPosition + 1) {
                        1 ->{
                            setImageResource(R.id.ivRankNum, R.drawable.icon_guild_home_rank_1)
                            setImageResource(R.id.mIvRankHead, R.drawable.icon_guild_home_rank_head_1)
                        }
                        2 -> {
                            setImageResource(R.id.ivRankNum, R.drawable.icon_guild_home_rank_2)
                            setImageResource(R.id.mIvRankHead, R.drawable.icon_guild_home_rank_head_2)
                        }

                        3 -> {
                            setImageResource(R.id.ivRankNum, R.drawable.icon_guild_home_rank_3)
                            setImageResource(R.id.mIvRankHead, R.drawable.icon_guild_home_rank_head_3)
                        }
                    }
                    setGone(R.id.tvRankNum, true)
                    setText(R.id.tvRankNum, "")
                } else {
                    setImageDrawable(R.id.ivRankNum, null)
                    setImageDrawable(R.id.mIvRankHead, null)
                    setGone(R.id.ivRankNum, true)
                    setGone(R.id.mIvRankHead, true)
                    setGone(R.id.tvRankNum, false)
                    setText(R.id.tvRankNum, "${layoutPosition + 1}")
                }
                getView<TextView>(R.id.tvRankNum).typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(organization_cover)

                setText(R.id.tvName, organization_name)
                setText(R.id.tvNameLogo, organization_level)
                getView<FrescoImageView>(R.id.ivLogo).setControllerDefUrl(organization_level_icon)

//                if(subscript==null){
                    setGone(R.id.mIvRankLab1,true)
                    setGone(R.id.mIvRankLab2,true)
//                }else{
//                    if(TextUtils.isEmpty(subscript.live_image)){
//                        setGone(R.id.mIvRankLab2,true)
//                    }else{
//                        getView<FrescoImageView>(R.id.mIvRankLab2).setControllerDefUrl(subscript.live_image,
//                            Width_Size_Max)
//                        setGone(R.id.mIvRankLab2,false)
//                    }
//                    if(TextUtils.isEmpty(subscript.party_image)){
//                        setGone(R.id.mIvRankLab1,true)
//                    }else{
//                        getView<FrescoImageView>(R.id.mIvRankLab1).setControllerDefUrl(subscript.party_image,Width_Size_Max)
//                        setGone(R.id.mIvRankLab1,false)
//                    }
//                }

                val showTagIv = getView<ImageView>(R.id.showTagIv)
                when (item.nian_du_corner_marker) {
                    "activity_organization_first" -> showTagIv.setImageResource(R.drawable.icon_guild_activity_1)
                    "activity_organization_second" -> showTagIv.setImageResource(R.drawable.icon_guild_activity_2)
                    "activity_organization_third" -> showTagIv.setImageResource(R.drawable.icon_guild_activity_3)
                    else -> showTagIv.setImageResource(0)
                }
            }
        }
    }

   public override fun getDefItemCount(): Int {
        return super.getDefItemCount()
    }
}