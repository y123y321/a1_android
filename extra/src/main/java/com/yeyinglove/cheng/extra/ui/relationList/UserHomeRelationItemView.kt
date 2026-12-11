package com.yeyinglove.cheng.extra.ui.relationList

import com.hn.library.utils.HnColorfulNicknameUtil

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.PaintDrawable
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.coorchice.library.SuperTextView
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.hn.library.utils.HnSystemUtils
import com.reslibrarytwo.model.RelationTopModel
import com.yeyinglove.cheng.extra.R
import java.math.BigDecimal

class UserHomeRelationItemView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {
    private val singleLayout: View
    private val multiLayout: View
    private val userIcon1: FrescoImageView
    private val userIcon2: FrescoImageView
    private val userName1: TextView
    private val userName2: TextView
    private val relationLogo: FrescoImageView
    private val timeTv: TextView
    private val accelerationStatus: View
    private val accelerationStatusText: TextView

    private val multiUserIcon1: FrescoImageView
    private val multiUserIcon2: FrescoImageView
    private val multiUserName1: TextView
    private val multiUserName2: TextView
    private val multiRelationLogo: FrescoImageView
    private val multiTimeTv: TextView
    private val multiAccelerationStatus: View
    private val multiAccelerationStatusText: TextView
    private val recyclerView: RecyclerView

    init {
        inflate(context, R.layout.include_user_home_relation_item_view, this)
        singleLayout = findViewById(R.id.singleLayout)
        multiLayout = findViewById(R.id.multiLayout)
        userIcon1 = findViewById(R.id.userIcon1)
        userIcon2 = findViewById(R.id.userIcon2)
        userName1 = findViewById(R.id.userName1)
        userName2 = findViewById(R.id.userName2)
        relationLogo = findViewById(R.id.relationLogo)
        timeTv = findViewById(R.id.timeTv)
        accelerationStatus = findViewById(R.id.singleAccelerationStatus)
        accelerationStatusText = findViewById(R.id.singleAccelerationStatusText)

        multiUserIcon1 = findViewById(R.id.multiUserIcon1)
        multiUserIcon2 = findViewById(R.id.multiUserIcon2)
        multiUserName1 = findViewById(R.id.multiUserName1)
        multiUserName2 = findViewById(R.id.multiUserName2)
        multiRelationLogo = findViewById(R.id.multiRelationLogo)
        multiTimeTv = findViewById(R.id.multiTimeTv)
        multiAccelerationStatus = findViewById(R.id.multiAccelerationStatus)
        multiAccelerationStatusText = findViewById(R.id.multiAccelerationStatusText)
        recyclerView = findViewById(R.id.recyclerView)
    }

    fun setData(data: RelationTopModel.ListBean) {
        updateAccelerationStatus(data)
        val list = data.user_intimacys
        val hasRelationUser = !data.user_id.isNullOrEmpty() || !data.user_nickname.isNullOrEmpty()
        if (list.isNullOrEmpty() && !hasRelationUser) {
            visibility = View.GONE
            return
        }
        visibility = View.VISIBLE
        val bgColor = parseColorOrDefault(data.intimacy_category_bg_color, Color.rgb(0xF7, 0xF5, 0xFF))
        if (list == null || list.size <= 1) {
            singleLayout.visibility = View.VISIBLE
            multiLayout.visibility = View.GONE
            singleLayout.background = PaintDrawable(bgColor).apply {
                setCornerRadius(HnSystemUtils.dip2px(context, 10f).toFloat())
            }
//            val first = list.first()
            userIcon1.setControllerDefUrl(data.my_user_avatar)
            userIcon2.setControllerDefUrl(data.user_avatar)
            userName1.text = data.my_user_nickname
            userName2.text = HnColorfulNicknameUtil.buildNickname(data.user_nickname, data.user_colorful_nickname)
            relationLogo.setControllerDefUrlNoPlace(data.level_icon_prev, 120f)
            timeTv.text =
                "${data.build_day_duration}天${data.build_hour_duration}时${data.build_minute_duration}分"

        } else {
            val textColor = parseColorOrDefault(data.intimacy_category_text_color, Color.rgb(0x95, 0x75, 0xFF))
            singleLayout.visibility = View.GONE
            multiLayout.visibility = View.VISIBLE
            multiLayout.background = PaintDrawable(bgColor).apply {
                setCornerRadius(HnSystemUtils.dip2px(context, 10f).toFloat())
            }
//            val first = list.first()
            multiUserIcon1.setControllerDefUrl(data.my_user_avatar)
            multiUserIcon2.setControllerDefUrl(data.user_avatar)
            multiUserName1.text = data.my_user_nickname
            multiUserName2.text = HnColorfulNicknameUtil.buildNickname(data.user_nickname, data.user_colorful_nickname)
            multiRelationLogo.setControllerDefUrlNoPlace(data.level_icon_prev, 120f)
            multiTimeTv.text =
                "${data.build_day_duration}天${data.build_hour_duration}时${data.build_minute_duration}分"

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
                        it.setTextColor(textColor)
                        it.setSolid(bgColor)
                    }
                }

                override fun getLayoutID(position: Int): Int {
                    return R.layout.item_relation_user
                }
            }
        }
    }

    private fun parseColorOrDefault(color: String?, defaultColor: Int): Int {
        return try {
            if (color.isNullOrBlank()) defaultColor else Color.parseColor(color)
        } catch (e: Exception) {
            defaultColor
        }
    }

    private fun updateAccelerationStatus(data: RelationTopModel.ListBean) {
        val ratio = data.accelerationRatio?.trim()?.toBigDecimalOrNull()
        if (ratio == null || ratio.compareTo(BigDecimal.ZERO) == 0) {
            setAccelerationStatus(false, "")
            return
        }

        val expireSeconds = data.accelerationExpireTime?.toLongOrNull()?.let {
            if (it > 100000000000L) it / 1000L else it
        }?.takeIf { it > 0L }
        val remainingSeconds = expireSeconds?.minus(System.currentTimeMillis() / 1000L)
        if (remainingSeconds != null && remainingSeconds <= 0L) {
            setAccelerationStatus(false, "")
            return
        }

        val duration = when {
            remainingSeconds != null -> formatRemainingDuration(remainingSeconds)
            !data.accelerationDuration.isNullOrBlank() -> data.accelerationDuration.trim()
            else -> ""
        }
        setAccelerationStatus(true, if (duration.isEmpty()) "加速中" else "加速中 $duration")
    }

    private fun setAccelerationStatus(visible: Boolean, text: String) {
        accelerationStatus.visibility = if (visible) View.VISIBLE else View.GONE
        accelerationStatusText.text = text
        multiAccelerationStatus.visibility = if (visible) View.VISIBLE else View.GONE
        multiAccelerationStatusText.text = text
    }

    private fun formatRemainingDuration(remainingSeconds: Long): String {
        val days = remainingSeconds / 86_400
        val hours = remainingSeconds % 86_400 / 3_600
        val minutes = ((remainingSeconds % 3_600) + 59) / 60
        return when {
            days > 0 -> "${days}天${hours}时${minutes}分"
            hours > 0 -> "${hours}时${minutes}分"
            else -> "${minutes}分"
        }
    }

}
