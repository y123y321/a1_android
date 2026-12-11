package com.yuyin.live.live.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.text.TextUtils
import android.widget.RelativeLayout
import androidx.core.content.ContextCompat
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnLiveRoomHotRankModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/6/29 10:54
 * @Description:上期榜单
 */
class HnLiveRoomFreeGiftRankLastAdapter(private val mRoomId: String, now:Boolean = true) :
        BaseQuickAdapter<HnLiveRoomHotRankModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_live_room_free_gift_rank_last),LoadMoreModule{

    var nowRank = now //true:实时热度，false:上小时

    override fun convert(holder: BaseViewHolder, item: HnLiveRoomHotRankModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                setText(R.id.mTvRank, "${adapterPosition + 1}")
                setText(R.id.mTvRoomName, roomNameMaxLength)
                getView<FrescoImageView>(R.id.mIvImg).setControllerDefUrl( room_user_avatar)

                if (nowRank) {
                    setText(R.id.mTvRoomHot, "在线人数：$room_online_count")
                    setGone(R.id.tvEndHint,true)
                    setText(R.id.tvEnd,"当前热度：${HnUtils.setTwoPoints(room_hot_value)}")
                } else {
                    setText(R.id.mTvRoomHot, "热度：${HnUtils.setTwoPoints(room_hot_value)}")
                    setGone(R.id.tvEndHint,false)
                    setText(R.id.tvEnd, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                }

                if (!TextUtils.isEmpty(mRoomId) && mRoomId == item.room_id) {
                    if (adapterPosition == 0){
                        getView<RelativeLayout>(R.id.mRlP).background = ContextCompat.getDrawable(context, R.drawable.shape_bg_live_hot_my_1)
                    }else{
                        getView<RelativeLayout>(R.id.mRlP).background = ContextCompat.getDrawable(context, R.drawable.shape_bg_live_hot_my_other)
                    }
                } else {
                    getView<RelativeLayout>(R.id.mRlP).background = null
                }
            }
        }
    }

}