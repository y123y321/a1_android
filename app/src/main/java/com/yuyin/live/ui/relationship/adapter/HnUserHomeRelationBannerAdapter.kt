package com.yuyin.live.ui.relationship.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.graphics.Typeface
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.yuyin.live.R
import com.hn.library.ext.setBackgroundSample
import com.hn.library.ext.setBitmapSample
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel

/**
 * @Author: weijun
 * @Date: 2021/10/19 16:07
 * @Description:
 */
class HnUserHomeRelationBannerAdapter
    : BaseQuickAdapter<HnRelationShipListModel.DBean.ListBean, BaseViewHolder>(R.layout.banner_user_home_relationship) {

    override fun convert(holder: BaseViewHolder, item: HnRelationShipListModel.DBean.ListBean) {
        holder.apply {
            item.apply {

                when (user_intimacy_category_id) {
                    "5" -> {
                        getView<LinearLayout>(R.id.llRelationCardRoot).setBackgroundSample(R.drawable.icon_userhome_relation_ship_lovers_bg)
                        getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_lovers_wear_big, 2)
                        getView<TextView>(R.id.tvRelationName).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_lovers_text))
                        getView<TextView>(R.id.tvRelationDays).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_lovers_text))
                    }
                    "3" -> {
                        getView<LinearLayout>(R.id.llRelationCardRoot).setBackgroundSample(R.drawable.icon_userhome_relation_ship_confidante_bg)
                        getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_confidante_wear_big, 2)
                        getView<TextView>(R.id.tvRelationName).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_confidante_text))
                        getView<TextView>(R.id.tvRelationDays).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_confidante_text))
                    }
                    "2" -> {
                        getView<LinearLayout>(R.id.llRelationCardRoot).setBackgroundSample(R.drawable.icon_userhome_relation_ship_brother_bg)
                        getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_brother_wear_big, 2)
                        getView<TextView>(R.id.tvRelationName).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_brother_text))
                        getView<TextView>(R.id.tvRelationDays).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_brother_text))
                    }
                    "1" -> {
                        getView<LinearLayout>(R.id.llRelationCardRoot).setBackgroundSample(R.drawable.icon_userhome_relation_ship_attendant_bg)
                        getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_attendant_wear_big, 2)
                        getView<TextView>(R.id.tvRelationName).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_attendant_text))
                        getView<TextView>(R.id.tvRelationDays).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_attendant_text))
                    }
                    else -> {
                        getView<LinearLayout>(R.id.llRelationCardRoot).setBackgroundSample(R.drawable.icon_userhome_relation_ship_friend_bg)
                        getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_friend_wear_big, 2)
                        getView<TextView>(R.id.tvRelationName).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_friend_text))
                        getView<TextView>(R.id.tvRelationDays).setTextColor(ContextCompat.getColor(context, R.color.color_relation_ship_friend_text))
                    }
                }


                getView<TextView>(R.id.tvRelationName).text = intimacy_category_name
                getView<FrescoImageView>(R.id.fivRelationHeader).apply {
                    setControllerDefUrlNoPlace(user_avatar)

                }
                getView<TextView>(R.id.tvRelationLv).apply {
                    typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                    text = "LV$user_level"
                }
//                getView<TextView>(R.id.tvRelationDays).text = "${build_duration}天"
                getView<TextView>(R.id.tvRelationDays).text = getDayShowText(false)
                getView<TextView>(R.id.tvRelationUserName).text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
            }
        }
    }
}