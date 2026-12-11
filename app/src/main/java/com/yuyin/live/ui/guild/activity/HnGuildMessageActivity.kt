package com.yuyin.live.ui.guild.activity

import android.app.Activity
import android.graphics.Typeface
import android.os.Bundle
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.tab.SlidingTabLayout
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.hn.library.ext.*
import com.yuyin.live.ui.guild.fragment.HnGuildMessageExitFragment
import com.yuyin.live.ui.guild.fragment.HnGuildMessageJoinFragment

/**
 * @Author: weijun
 * @Date: 2022/1/12 15:47
 * @Description:
 */
class HnGuildMessageActivity : BaseActivity() {

    private val ivBack by viewId<ImageView>(this, R.id.ivBack)
    private val mSlidTab by viewId<SlidingTabLayout>(this, R.id.mSlidTab)
    private val mViewPager by viewId<ViewPager>(this, R.id.mViewPager)

    private val mTitles = arrayListOf(HnTabCateBean("", "申请加入"), HnTabCateBean("", "退出记录"))


    override fun getContentViewId(): Int = R.layout.activity_guild_message

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowTitleBar(false)

        ivBack.onClick { finish() }
        initVp()
    }

    private fun initVp() {
        val mFragments = ArrayList<HnViewPagerBaseFragment>().apply {
            add(HnGuildMessageJoinFragment())
            add(HnGuildMessageExitFragment())
        }
        mViewPager.apply {
            doOnPageChange { setCheckTitle(it) }
            offscreenPageLimit = mFragments.size
            adapter = HnTabPagerLazyAdapter(
                supportFragmentManager,
                mFragments,
                mTitles
            )
            mSlidTab.setViewPager(this)
            currentItem = 0
            setCheckTitle(0)
        }
    }

    private fun setCheckTitle(position: Int) {
        if (mSlidTab == null) return
        try {
            for (i in mTitles.indices) {
                if (i == position) {
                    setTabTextStateTitle(position, true, mSlidTab)
                } else {
                    setTabTextStateTitle(i, false, mSlidTab)
                }
            }
        } catch (e: Exception) {
        }
    }

    override fun setTabTextStateTitle(position: Int, isCheck: Boolean, mSlidTab: SlidingTabLayout?) {
        if (mSlidTab == null) return
        val titleView = mSlidTab.getTitleView(position)
        if (titleView != null) {
            titleView.setTextColor(ContextCompat.getColor(this, if (isCheck) R.color.comm_text_color_black else R.color.comm_text_color_black_hs))
            titleView.textSize = if (isCheck) 16.toFloat() else 14.toFloat()
            titleView.typeface = if (isCheck) Typeface.defaultFromStyle(Typeface.BOLD) else Typeface.defaultFromStyle(Typeface.BOLD)
        }
    }

    override fun getInitData() {

    }

    companion object {
        fun start(context: Activity) {
            context.startActivity<HnGuildMessageActivity>()
        }
    }
}