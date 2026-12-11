package com.yeyinglove.cheng.extra.ui.relationList

import com.hn.library.utils.HnColorfulNicknameUtil

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.widget.AppCompatSeekBar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.coorchice.library.SuperTextView
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.reslibrarytwo.model.RelationTopModel
import com.yeyinglove.cheng.extra.R

class RelationItemView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {
    private val singleLayout: View
    private val multiLayout: View
    private val userIcon1: FrescoImageView
    private val userIcon2: FrescoImageView
    private val userName1: TextView
    private val userName2: TextView
    private val relationLogo: FrescoImageView
    private val valueTv: TextView
    private val levelTv: TextView

    private val multiUserIcon1: FrescoImageView
    private val multiUserIcon2: FrescoImageView
    private val multiUserName1: TextView
    private val multiUserName2: TextView
    private val multiRelationLogo: FrescoImageView
    private val multiValueTv: TextView
    private val multiLevelTv: TextView
    private val recyclerView: RecyclerView

    private val levelUpTv1: TextView
    private val levelUpTv2: TextView
    private val levelUpTv3: TextView
    private val levelIcon1: FrescoImageView
    private val levelIcon2: FrescoImageView
    private val levelProgress: AppCompatSeekBar

    init {
        inflate(context, R.layout.include_relation_item_view, this)
        singleLayout = findViewById(R.id.singleLayout)
        multiLayout = findViewById(R.id.multiLayout)
        userIcon1 = findViewById(R.id.userIcon1)
        userIcon2 = findViewById(R.id.userIcon2)
        userName1 = findViewById(R.id.userName1)
        userName2 = findViewById(R.id.userName2)
        relationLogo = findViewById(R.id.relationLogo)
        valueTv = findViewById(R.id.valueTv)
        levelTv = findViewById(R.id.levelTv)

        multiUserIcon1 = findViewById(R.id.multiUserIcon1)
        multiUserIcon2 = findViewById(R.id.multiUserIcon2)
        multiUserName1 = findViewById(R.id.multiUserName1)
        multiUserName2 = findViewById(R.id.multiUserName2)
        multiRelationLogo = findViewById(R.id.multiRelationLogo)
        multiValueTv = findViewById(R.id.multiValueTv)
        multiLevelTv = findViewById(R.id.multiLevelTv)
        recyclerView = findViewById(R.id.recyclerView)

        levelUpTv1 = findViewById(R.id.levelUpTv1)
        levelUpTv2 = findViewById(R.id.levelUpTv2)
        levelUpTv3 = findViewById(R.id.levelUpTv3)
        levelIcon1 = findViewById(R.id.levelIcon1)
        levelIcon2 = findViewById(R.id.levelIcon2)
        levelProgress = findViewById(R.id.levelProgress)
    }

    fun setData(data: RelationTopModel.ListBean) {
        val list = data.user_intimacys
        if (list.isNullOrEmpty()) {
            visibility = View.GONE
            return
        }
        visibility = View.VISIBLE
        if (list.size == 1) {
            singleLayout.visibility = View.VISIBLE
            multiLayout.visibility = View.GONE
//            val first = list.first()
            userIcon1.setControllerDefUrl(data.my_user_avatar)
            userIcon2.setControllerDefUrl(data.user_avatar)
            userName1.text = data.my_user_nickname
            userName2.text = HnColorfulNicknameUtil.buildNickname(data.user_nickname, data.user_colorful_nickname)
            relationLogo.setControllerDefUrlNoPlace(data.intimacy_category_avatar)
            valueTv.text = data.user_exp
            levelTv.text = "Lv.${data.user_level}"
        } else {
            singleLayout.visibility = View.GONE
            multiLayout.visibility = View.VISIBLE
//            val first = list.first()
            multiUserIcon1.setControllerDefUrl(data.my_user_avatar)
            multiUserIcon2.setControllerDefUrl(data.user_avatar)
            multiUserName1.text = data.my_user_nickname
            multiUserName2.text = HnColorfulNicknameUtil.buildNickname(data.user_nickname, data.user_colorful_nickname)
            multiRelationLogo.setControllerDefUrlNoPlace(data.intimacy_category_avatar)
            multiValueTv.text = data.user_exp
            multiLevelTv.text = "Lv.${data.user_level}"

            recyclerView.layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            recyclerView.adapter = object : CommRecyclerAdapter() {
                override fun getItemCount(): Int {
                    return list.size - 1
                }

                override fun onBindView(holder: BaseViewHolder, position: Int) {
                    val item = list[position + 1]
                    holder.getView<FrescoImageView>(R.id.userIcon)
                        .setControllerDefUrl(item.user_avatar)
                    holder.getView<SuperTextView>(R.id.levelTv).let {
                        it.text = "Lv.${item.user_level}"
                        try {
                            it.setTextColor(Color.parseColor(item.intimacy_category_text_color))
                            it.setSolid(Color.parseColor(item.intimacy_category_bg_color))
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }

                override fun getLayoutID(position: Int): Int {
                    return R.layout.item_relation_user
                }
            }
        }

        val current = data.user_exp?.toIntOrNull() ?: 0
        val next = data.level_exp_end?.toIntOrNull() ?: 0
        if (current > next) {
            levelUpTv1.text = "恭喜你已经升到满级"
            levelUpTv2.text = ""
            levelUpTv3.text = ""
        } else {
            val nextLevel = (data.user_level?.toIntOrNull() ?: 0) + 1
            levelUpTv1.text = "距离升级至${data.intimacy_category_name} Lv.${nextLevel} 还需"
            levelUpTv2.text = "${next - current}"
            levelUpTv3.text = "亲密值"
        }

        levelIcon1.setControllerDefUrlNoPlace(data.level_icon_prev)
        levelIcon2.setControllerDefUrlNoPlace(data.level_icon_next)
        levelProgress.max = 100
        val progress = data.upgrade_progress.toInt()
        levelProgress.progress = if (progress < 0) 0 else (if (progress > 100) 100 else progress)
        levelProgress.isEnabled = false
    }
}