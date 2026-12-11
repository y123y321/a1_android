package com.yuyin.live.ui.userhome.adapter

import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnUtils
import com.hn.library.view.edit.HnSkinTextView
import com.reslibrarytwo.model.HnHomeCateRoomModel
import com.yuyin.live.R
import com.yuyin.live.room.TtRoomConstans

/**
 * @Author: weijun
 * @Date: 2021/4/2 19:49
 * @Description:
 */
class HnUserHomeRoomListAdapter(private val isMe: Boolean) :
        BaseQuickAdapter<HnHomeCateRoomModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_userhome_room_item){

    init {
        addChildClickViewIds(R.id.tvExitManager)
    }

    override fun convert(holder: BaseViewHolder, item: HnHomeCateRoomModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.rlRoomRoot).apply {
                    layoutParams = (layoutParams as RecyclerView.LayoutParams).run {
                        width = if (itemCount == 1) RecyclerView.LayoutParams.MATCH_PARENT else HnUtils.dip2px(context, 280.0f)
                        rightMargin = HnUtils.dip2px(context, 8.0f)
                        this
                    }
                }
                setGone(R.id.mRlSuo, "Y" != room_auth_flg)
                when (room_hot_reward_number) {
                    "1" -> {
                        setGone(R.id.ivTopPartyRoom, false)
                        setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_1)
                    }
                    "2" -> {
                        setGone(R.id.ivTopPartyRoom, false)
                        setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_2)
                    }
                    "3" -> {
                        setGone(R.id.ivTopPartyRoom, false)
                        setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_3)
                    }
                    else -> setGone(R.id.ivTopPartyRoom, true)
                }
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(room_cover)
                getView<TextView>(R.id.mTvRoomName).apply {
                    text = room_name
                    isSelected = true
                }
                setText(R.id.tvRoomType, if (TtRoomConstans.ROOM_LIVE == room_category) "直播间" else TtRoomConstans.getRoomTipName(room_category))
                when {
                    TtRoomConstans.userIsAdmin(user_role_flg) -> {
                        setGone(R.id.tvRoomRealType, false)
                        setText(R.id.tvRoomRealType, "管理员")
                    }
                    TtRoomConstans.userIsOwner(user_role_flg) -> {
                        setGone(R.id.tvRoomRealType, false)
                        setText(R.id.tvRoomRealType, "房主")
                    }
                    else -> {
                        setGone(R.id.tvRoomRealType, true)
                    }
                }
                getView<HnSkinTextView>(R.id.mTvRoomId).apply {
                    text = "ID：$room_number"
                    if (TtRoomConstans.isGoodRoomNumber(room_number_pretty_flg, "")) {
                        setLeftDrawable(R.drawable.icon_goodnumber_type)
                    } else {
                        setLeftDrawable(0)
                    }
                }
                setGone(R.id.tvExitManager, if (isMe) !TtRoomConstans.userIsAdmin(user_role_flg) else true)
            }
        }
    }

   public override fun getDefItemCount(): Int {
        return super.getDefItemCount()
    }
}