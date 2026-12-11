package com.yuyin.live.ui.relationship.util

import android.graphics.Typeface
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.yuyin.live.R
import com.hn.library.ext.setBitmapSample
import com.hn.library.fresco.setControllerDefUrlNoPlace

/**
 * @Author: weijun
 * @Date: 2021/10/18 10:53
 * @Description:
 */
class HnRelationShipUtil {

    companion object{

        fun getRelationShipType(relationId: String?): String? {
            return when (relationId) {
                "5" -> "情侣"
                "3" -> "闺蜜"
                "2" -> "兄弟"
                "1" -> "小跟班"
                else -> "挚友"
            }
        }

        fun setUserRelationHeader(relationId: String?, lv: String?, headerUrl: String?,
                                  fivHeader: FrescoImageView?, ivBorder: ImageView?,tvLv:TextView?) {
            fivHeader?.setControllerDefUrlNoPlace(headerUrl)
            ivBorder?.setBitmapSample(
                    when (relationId) {
                        "5" -> R.drawable.icon_relation_ship_lovers_wear_big
                        "3" -> R.drawable.icon_relation_ship_confidante_wear_big
                        "2" -> R.drawable.icon_relation_ship_brother_wear_big
                        "1" -> R.drawable.icon_relation_ship_attendant_wear_big
                        else -> R.drawable.icon_relation_ship_friend_wear_big

                    }
            )
            tvLv?.apply {
                text = "LV$lv"
                typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
            }
        }
    }
}