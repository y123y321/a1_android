package com.yuyin.live.widget

import com.hn.library.utils.HnColorfulNicknameUtil

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.reslibrarytwo.model.HnRankModel
import com.yuyin.live.R

class DadaRankView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private val ll_1: View
    private val ll_2: View
    private val ll_3: View
    private val ll_4: View
    private val ll_5: View

    private val mIvImg1: FrescoImageView
    private val name1: TextView
    private val mIvImg2: FrescoImageView
    private val name2: TextView
    private val mIvImg3: FrescoImageView
    private val name3: TextView

    private val name4: TextView
    private val name5: TextView

    init {
        inflate(context, R.layout.include_dada_rank_view, this)
        ll_1 = findViewById(R.id.ll_1)
        ll_2 = findViewById(R.id.ll_2)
        ll_3 = findViewById(R.id.ll_3)
        ll_4 = findViewById(R.id.ll_4)
        ll_5 = findViewById(R.id.ll_5)

        mIvImg1 = ll_1.findViewById(R.id.mIvImg1)
        name1 = ll_1.findViewById(R.id.name1)
        mIvImg2 = ll_2.findViewById(R.id.mIvImg2)
        name2 = ll_2.findViewById(R.id.name2)
        mIvImg3 = ll_3.findViewById(R.id.mIvImg3)
        name3 = ll_3.findViewById(R.id.name3)

        name4 = ll_4.findViewById(R.id.name4)
        name5 = ll_5.findViewById(R.id.name5)
    }

    fun setData(list: List<HnRankModel.DBean.RankBean>) {
        ll_1.visibility = View.INVISIBLE
        ll_2.visibility = View.INVISIBLE
        ll_3.visibility = View.INVISIBLE
        ll_4.visibility = View.INVISIBLE
        ll_5.visibility = View.INVISIBLE

        val item1 = list.getOrNull(0) ?: return
        ll_1.visibility = View.VISIBLE
        mIvImg1.setControllerDefUrl(item1.user_avatar)
        name1.text = HnColorfulNicknameUtil.buildNickname(item1.user_nickname, item1.user_colorful_nickname)

        val item2 = list.getOrNull(1) ?: return
        ll_2.visibility = View.VISIBLE
        mIvImg2.setControllerDefUrl(item2.user_avatar)
        name2.text = HnColorfulNicknameUtil.buildNickname(item2.user_nickname, item2.user_colorful_nickname)

        val item3 = list.getOrNull(2) ?: return
        ll_3.visibility = View.VISIBLE
        mIvImg3.setControllerDefUrl(item3.user_avatar)
        name3.text = HnColorfulNicknameUtil.buildNickname(item3.user_nickname, item3.user_colorful_nickname)

        val item4 = list.getOrNull(3) ?: return
        ll_4.visibility = View.VISIBLE
        name4.text = HnColorfulNicknameUtil.buildNicknameInText(
            "4.   ${item4.user_nickname}", item4.user_nickname, item4.user_colorful_nickname
        )

        val item5 = list.getOrNull(4) ?: return
        ll_5.visibility = View.VISIBLE
        name5.text = HnColorfulNicknameUtil.buildNicknameInText(
            "5.   ${item5.user_nickname}", item5.user_nickname, item5.user_colorful_nickname
        )
    }
}
