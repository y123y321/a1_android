package com.yuyin.live.widget

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnColorfulNicknameUtil
import com.rance.chatui.util.EmotionUtils
import com.yuyin.live.R
import com.yuyin.live.ui.chat.model.HnPublicChatHistoryModel

class DadaPublicChatView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private val mIvImg: FrescoImageView;
    private val mIvHeadWear: FrescoImageView;
    private val contentTv: TextView;
    private val mIvImgSecond: FrescoImageView;
    private val contentTvSecond: TextView;

    init {
        inflate(context, R.layout.include_dada_public_chat_view, this)
        mIvImg = findViewById(R.id.mIvImg)
        mIvHeadWear = findViewById(R.id.mIvHeadWear)
        contentTv = findViewById(R.id.contentTv)
        mIvImgSecond = findViewById(R.id.mIvImgSecond)
        contentTvSecond = findViewById(R.id.contentTvSecond)
    }

    fun setData(list: List<HnPublicChatHistoryModel.DBean.ListBean>) {
        mIvImg.visibility = View.INVISIBLE
        mIvHeadWear.visibility = View.INVISIBLE
        contentTv.visibility = View.INVISIBLE
        mIvImgSecond.visibility = View.INVISIBLE
        contentTvSecond.visibility = View.INVISIBLE
        val first = list.getOrNull(0) ?: return

        mIvImg.visibility = View.VISIBLE
        mIvImg.setControllerDefUrl(first.user_avatar)
        val user_avatar_frame = first.public_chat_extra?.fromUser?.user_frame_source
        if (user_avatar_frame.isNullOrEmpty()) {
            mIvHeadWear.visibility = View.INVISIBLE
        } else {
            mIvHeadWear.visibility = View.VISIBLE
            mIvHeadWear.setControllerDefUrl(user_avatar_frame)
        }
        contentTv.visibility = View.VISIBLE
        val firstNickname = first.user_nickname.orEmpty()
        val firstContent = EmotionUtils.getEmotionContent(
            context,
            contentTv,
            "$firstNickname: ${first.public_chat_content}"
        )
        contentTv.text = HnColorfulNicknameUtil.applyNickname(
            firstContent, 0, firstNickname.length, first.user_colorful_nickname
        )

        val second = list.getOrNull(1) ?: return
        mIvImgSecond.visibility = View.VISIBLE
        mIvImgSecond.setControllerDefUrl(second.user_avatar)
        contentTvSecond.visibility = View.VISIBLE
        val secondNickname = second.user_nickname.orEmpty()
        val secondContent = EmotionUtils.getEmotionContent(
            context,
            contentTvSecond,
            "$secondNickname: ${second.public_chat_content}"
        )
        contentTvSecond.text = HnColorfulNicknameUtil.applyNickname(
            secondContent, 0, secondNickname.length, second.user_colorful_nickname
        )
    }
}
