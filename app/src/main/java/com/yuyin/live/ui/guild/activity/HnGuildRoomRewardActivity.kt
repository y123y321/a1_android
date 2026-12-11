package com.yuyin.live.ui.guild.activity

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import com.hn.library.base.BaseActivity
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerBlur
import com.hn.library.fresco.setControllerDefStatic
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.hn.library.ext.*
import com.yuyin.live.ui.guild.fragment.HnGuildRoomChildFragment
import com.yuyin.live.widget.HnCollapsingToolbarLayout
import com.yuyin.live.widget.NestedViewPager

/**
 * @Author: weijun
 * @Date: 2022/1/13 10:56
 * @Description:
 */
class HnGuildRoomRewardActivity : BaseActivity() {

    private val mIvCover by viewId<FrescoImageView>(this, R.id.main_mIvHeadCover)
    private val mIvHead by viewId<FrescoImageView>(this, R.id.mIvHead)
    private val nsvBottom by viewId<NestedViewPager>(this, R.id.nvp)
    private val ivBackBlack by viewId<ImageView>(this, R.id.ivBackBlack)
    private val ctlRoot by viewId<HnCollapsingToolbarLayout>(this, R.id.ctlRoot)
    private val tvGuildName by viewId<TextView>(this, R.id.tvGuildName)
    private val toolbar by viewId<Toolbar>(this, R.id.toolbar)
    private val viewstatus by viewId<View>(this, R.id.viewstatus)
    private val tvNmae by viewId<TextView>(this, R.id.tvNmae)
    private val tvId by viewId<TextView>(this, R.id.tvidid)

    override fun getContentViewId(): Int = R.layout.activity_guild_room_reward

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowTitleBar(false)
        setImmersionStatue()

        nsvBottom.adapter = PagerAdapter(supportFragmentManager, arrayListOf(
            HnGuildRoomChildFragment()
        ), arrayListOf(HnTabCateBean(roomId, "")))

        ctlRoot.setOnScrimsListener(object : HnCollapsingToolbarLayout.OnScrimsListener {
            override fun onScrimsStateChange(layout: HnCollapsingToolbarLayout?, shown: Boolean) {
                if (shown) {
                    ivBackBlack.setImageResource(R.drawable.icon_black_back)
                    tvGuildName.setTextColor(getResColor(R.color.comm_text_color_black))
                    viewstatus.setBackgroundColor(getResColor(R.color.main_color))
                } else {
                    ivBackBlack.setImageResource(R.drawable.icon_black_back)
                    tvGuildName.setTextColor(Color.parseColor("#cdcccd"))
                    viewstatus.background = getResDrawable(R.drawable.shape_main_radius_12_top)
                }
            }
        })

        ivBackBlack.onClick { finish() }
    }

    override fun getInitData() {
        mIvCover.setControllerBlur(roomCover, 2, 4)
        mIvHead.setControllerDefStatic(roomCover)
        tvNmae.text = roomName
        tvId.text = "$roomNumber"

    }

    private val roomId by intent(PARAM_ROOM_ID) { "" }
    private val roomName by intent(PARAM_ROOM_NAME) { "" }
    private val roomNumber by intent(PARAM_ROOM_NUMBER) { "" }
    private val roomCover by intent(PARAM_ROOM_VOCER) { "" }

    companion object {
        private const val PARAM_ROOM_ID = "PARAM_ROOM_ID"
        private const val PARAM_ROOM_NAME = "PARAM_ROOM_NAME"
        private const val PARAM_ROOM_NUMBER = "PARAM_ROOM_NUMBER"
        private const val PARAM_ROOM_VOCER = "PARAM_ROOM_VOCER"

        fun start(context: Activity, roomId: String, roomName: String, roomNumber: String, roomCover: String) {
            context.startActivity<HnGuildRoomRewardActivity>(PARAM_ROOM_ID to roomId, PARAM_ROOM_NAME to roomName, PARAM_ROOM_NUMBER to roomNumber, PARAM_ROOM_VOCER to roomCover)
        }
    }
}