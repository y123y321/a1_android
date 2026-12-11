package com.yuyin.live.ui.wall.adapter

import android.app.Activity
import android.graphics.Color
import android.text.SpannableString
import android.text.Spanned
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.hn.library.fresco.setControllerHeadWear
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.DataTimeUtils
import com.hn.library.utils.HnColorfulNicknameUtil
import com.hn.library.view.spantext.QMUITouchableSpan
import com.reslibrarytwo.model.HnWallModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.ui.wall.activity.HnConfessionWallDetailActivity
import com.hn.library.ext.onClick
import com.hn.library.fresco.setControllerDefUrl


/**
 * @Author: weijun
 * @Date: 2021/10/21 17:31
 * @Description:
 */
class HnLoveWallAdapter
    : BaseQuickAdapter<HnWallModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_item_love_wall), LoadMoreModule {
    override fun convert(holder: BaseViewHolder, item: HnWallModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                if (!TextUtils.isEmpty(love_wall_create_time)) {
                    setText(R.id.mTvTime, DataTimeUtils.timecha(love_wall_create_time))
                } else {
                    setText(R.id.mTvTime, DataTimeUtils.timecha((System.currentTimeMillis() / 1000).toString() + ""))
                }
                getView<FrescoImageView>(R.id.mIvGiftImg).setControllerOriginal(item.love_wall_gift_logo)
                getView<FrescoImageView>(R.id.mIvSendHead).setControllerDefUrl(item.user_avatar)
                if (!TextUtils.isEmpty(item.user_frame_source)) {
                    setVisible(R.id.mIvSendHeadWear, true)
                    getView<FrescoImageView>(R.id.mIvSendHeadWear).setControllerHeadWear(item.user_frame_source)
                } else {
                    setVisible(R.id.mIvSendHeadWear, false)
                }
                getView<FrescoImageView>(R.id.mIvToHead).setControllerDefUrl(item.get_user_avatar)
                if (!TextUtils.isEmpty(item.get_user_frame_source)) {
                    setVisible(R.id.mIvToHeadWear, true)
                    getView<FrescoImageView>(R.id.mIvToHeadWear).setControllerHeadWear(item.get_user_frame_source)
                } else {
                    setVisible(R.id.mIvToHeadWear, false)
                }

                val senderNickname = user_nickname.orEmpty()
                val content = generateSp(
                    "${senderNickname}对${get_user_nickname}表白：$love_wall_content",
                    "对", "表白："
                )
                setText(
                    R.id.tvContent,
                    HnColorfulNicknameUtil.applyNickname(
                        content, 0, senderNickname.length, user_colorful_nickname
                    )
                )

                getView<ImageView>(R.id.ivLike).setImageResource(
                        if ("Y" == my_like_flg) R.drawable.icon_love_wall_love_select else R.drawable.icon_love_wall_love_unselect
                )

                getView<View>(R.id.mIvSendHead).onClick {
                    HnUserHomeActivity.luncher(context as Activity, user_id)
                }
                getView<View>(R.id.mIvToHead).onClick {
                    HnUserHomeActivity.luncher(context as Activity, get_user_id)
                }
                getView<View>(R.id.rlRoot).onClick {
                    HnConfessionWallDetailActivity.luncher(context as Activity, item, love_wall_id)
                }
                getView<View>(R.id.ivLike).onClick {
                    onLikeListener.onLike(love_wall_id, my_like_flg, adapterPosition)
                }
            }
        }
    }

    private fun generateSp(text: String, t1: String, t2: String): SpannableString =
            SpannableString(text).apply {
                setSpan(object : QMUITouchableSpan(Color.parseColor("#FF71B4"),
                        Color.parseColor("#FF71B4"),
                        0x00000000, 0x00000000) {
                    override fun onSpanClick(widget: View) {}
                }, text.indexOf(t1), text.indexOf(t1) + t1.length, Spanned.SPAN_INCLUSIVE_EXCLUSIVE)
                setSpan(object : QMUITouchableSpan(Color.parseColor("#FF71B4"),
                        Color.parseColor("#FF71B4"),
                        0x00000000, 0x00000000) {
                    override fun onSpanClick(widget: View) {}
                }, text.indexOf(t2), text.indexOf(t2) + t2.length, Spanned.SPAN_INCLUSIVE_EXCLUSIVE)
            }

    interface OnLikeListener {
        fun onLike(love_wall_id: String, my_like_flg: String, position: Int)
    }

    private lateinit var onLikeListener: OnLikeListener

    inner class Builder : OnLikeListener {
        private lateinit var onLikeListenerVal: (love_wall_id: String, my_like_flg: String, position: Int) -> Unit
        override fun onLike(love_wall_id: String, my_like_flg: String, position: Int) {
            onLikeListenerVal.invoke(love_wall_id, my_like_flg, position)
        }

        fun onLikeClickFun(listener: (love_wall_id: String, my_like_flg: String, position: Int) -> Unit) {
            onLikeListenerVal = listener
        }
    }

    fun setListener(listener: Builder.() -> Unit) {
        this.onLikeListener = Builder().apply { listener() }
    }
}
