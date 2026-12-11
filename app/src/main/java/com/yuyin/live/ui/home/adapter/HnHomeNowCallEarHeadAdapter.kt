package com.yuyin.live.ui.home.adapter

import androidx.constraintlayout.widget.ConstraintLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.HnConstants
import com.hn.library.fresco.FrescoImageView
import com.reslibrarytwo.model.HnNowCallEarUserGetModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes
import com.hn.library.fresco.setControllerDefUrlNoPlace

/**
 * @Author: weijun
 * @Date: 2021/6/23 14:37
 * @Description:
 */
class HnHomeNowCallEarHeadAdapter :
        BaseQuickAdapter<HnNowCallEarUserGetModel,BaseViewHolder>(R.layout.adapter_home_now_call_ear_head_item){

    override fun convert(holder: BaseViewHolder, item: HnNowCallEarUserGetModel) {
        holder.apply {
            item.apply {
                getView<ConstraintLayout>(R.id.ctRoot).background = context.getResDrawable((user_gender == HnConstants.GIRL).yes { R.drawable.shape_bg_girl_border_1 }.otherwise { R.drawable.shape_bg_boy_border_1 })
                getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrlNoPlace(user_avatar)
            }
        }
    }
}