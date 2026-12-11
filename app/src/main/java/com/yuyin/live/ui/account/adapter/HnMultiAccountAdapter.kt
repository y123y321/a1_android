package com.yuyin.live.ui.account.adapter

import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.reslibrarytwo.model.HnLoginModel
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.hn.library.utils.HnColorfulNicknameUtil

/**
 * @Author: weijun
 * @Date: 2022/1/10 17:38
 * @Description:
 */
class HnMultiAccountAdapter : BaseQuickAdapter<HnLoginModel.DBean.AccountListBean, BaseViewHolder>(R.layout.adapter_muitl_account) {

    var selectPos = 0

    override fun convert(holder: BaseViewHolder, item: HnLoginModel.DBean.AccountListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrlNoPlace(user_avatar)
                getView<ImageView>(R.id.ivCheck).isSelected = selectPos == layoutPosition
                with(getView<TextView>(R.id.tvName)) {
                    text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
                    if (selectPos == layoutPosition) {
                        setTextColor(context.getResColor(R.color.comm_text_color_black))
                    } else {
                        setTextColor(context.getResColor(R.color.comm_text_color_black_hs))
                    }
                }
                getView<TextView>(R.id.tvId).text = "ID：$user_number"
                getView<ImageView>(R.id.ivCheck).isSelected = selectPos == layoutPosition
                getView<RelativeLayout>(R.id.rlRoot).isSelected = selectPos == layoutPosition
            }
        }
    }
}
