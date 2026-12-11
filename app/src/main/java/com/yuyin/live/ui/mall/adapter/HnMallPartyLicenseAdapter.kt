package com.yuyin.live.ui.mall.adapter

import android.widget.RelativeLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.view.edit.HnSkinTextView
import com.reslibrarytwo.model.HnMallPartyRoomLicenseModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable

/**
 * @Author: weijun
 * @Date: 2021/9/7 14:19
 * @Description:
 */
class HnMallPartyLicenseAdapter : BaseQuickAdapter<HnMallPartyRoomLicenseModel.DBean.ListBean, BaseViewHolder>
(R.layout.adapter_mall_party_license), LoadMoreModule {

    var pressPosition = 0 //选中位置
    var lastPressPosition = 0 //上次选中位置

    override fun convert(holder: BaseViewHolder, item: HnMallPartyRoomLicenseModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.hrlRootView).apply {
                    background = context.getResDrawable(if (adapterPosition == pressPosition) R.drawable.shape_mall_item_bg_select else R.drawable.shape_mall_item_bg)
                }
                getView<HnSkinTextView>(R.id.mTvPrice).apply {
                    text = "$party_license_coin${HnAppConfigUtil.getCoinName()}"
                }
                getView<FrescoImageView>(R.id.mIvImage).apply iv@{
                    setControllerOriginal(party_license_icon)
                }
                setText(R.id.tvName, party_license_name)


            }
        }
    }
}