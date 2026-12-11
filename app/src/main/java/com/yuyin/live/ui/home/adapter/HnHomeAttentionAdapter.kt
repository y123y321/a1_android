package com.yuyin.live.ui.home.adapter

import com.hn.library.control.HnAppConfigUtil
import com.hn.library.utils.HnColorfulNicknameUtil

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoConfig
import com.reslibrarytwo.model.HnHomeFollowOnlineModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/9 17:45
 * @Description:
 */
class HnHomeAttentionAdapter (mList : ArrayList<HnHomeFollowOnlineModel.DBean.ListBean>) :
        BaseQuickAdapter<HnHomeFollowOnlineModel.DBean.ListBean,BaseViewHolder>(R.layout.adapter_item_home_attention,mList),LoadMoreModule{

    override fun convert(holder: BaseViewHolder, item: HnHomeFollowOnlineModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                FrescoConfig.getGlideGifController(context,getView(R.id.ivHeader),user_avatar)
                setText(R.id.tvUserName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                setText(R.id.tvStatus,when(user_category){
                    "user" -> "在线"
                    "live" -> "直播中"
                    "party" -> context.getString(R.string.party_online_status, HnAppConfigUtil.getAppName())
                    else -> ""
                })
            }
        }
    }
}