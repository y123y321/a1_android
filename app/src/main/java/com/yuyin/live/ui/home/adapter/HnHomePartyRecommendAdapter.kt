package com.yuyin.live.ui.home.adapter

import android.graphics.Typeface
import android.text.TextUtils
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.*
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnHomeCateRoomModel
import com.yuyin.live.R
import java.util.*

/**
 * @Author: weijun
 * @Date: 2021/7/5 9:45
 * @Description:
 */
class HnHomePartyRecommendAdapter(private val mTabBgMap: MutableMap<String, String>) :
    BaseQuickAdapter<HnHomeCateRoomModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_home_recommend_item) {
    override fun convert(holder: BaseViewHolder, item: HnHomeCateRoomModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvImgLive).setControllerDefUrl(room_cover)
//                if (!TextUtils.isEmpty(item.room_cover_gif) && item.room_cover_gif.toLowerCase(
//                        Locale.getDefault()
//                    ).startsWith("http")
//                ) {
//                    FrescoConfig.getGlideGifNoRoundControllerMid(
//                        context,
//                        getView(R.id.mIvImgGifLive),
//                        item.room_cover_gif
//                    )
//                    setGone(R.id.mIvImgGifLive, false)
//                } else {
//                    setGone(R.id.mIvImgGifLive, true)
//                }
                getView<TextView>(R.id.tvHotValue).apply {
                    text = HnUtils.setTwoPointsParty(room_hot_value)
                    typeface = Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                }
                if (mTabBgMap.containsKey(room_party_category_id)) {
                    getView<FrescoImageView>(R.id.ivTagType).setControllerDefUrl(mTabBgMap[item.room_party_category_id])
                } else {
                    getView<FrescoImageView>(R.id.ivTagType).setControllerDefRes(R.drawable.icon_home_room_type_def)
                }
                setText(R.id.mTvNameLive, room_name)

//                when (room_show_tag) {
//                    "first_sort" -> {
//                        setGone(R.id.ivRankTop, false)
//                        setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_1)
//                    }
//                    "second_sort" -> {
//                        setGone(R.id.ivRankTop, false)
//                        setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_2)
//                    }
//                    "third_sort" -> {
//                        setGone(R.id.ivRankTop, false)
//                        setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_3)
//                    }
//                    "first_place" -> {
//                        setGone(R.id.ivRankTop, false)
//                        setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_1)
//                    }
//                    "second_place" -> {
//                        setGone(R.id.ivRankTop, false)
//                        setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_2)
//                    }
//                    "third_place" -> {
//                        setGone(R.id.ivRankTop, false)
//                        setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_3)
//                    }
//                    "new_room" -> {
//                        setGone(R.id.ivRankTop, false)
//                        setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_new)
//                    }
//                    else -> {
//                        setGone(R.id.ivRankTop, true)
//                    }
//                }

            }
        }
    }

  public  override fun getDefItemCount(): Int {
        return super.getDefItemCount()
    }

}