package com.yuyin.live.ui.fansgroup

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.tab.SlidingTabLayout
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnCommunityBiz
import com.yuyin.live.ui.fansgroup.fragment.HnCreateFansGroupFragment
import com.yuyin.live.ui.fansgroup.fragment.HnJoinFansGroupFragment
import kotlinx.android.synthetic.main.activity_hn_fans_group.*
import java.util.*

class HnFansGroupActivity : BaseActivity() {

    private val mTitles by lazy {
        ArrayList<HnTabCateBean>().apply {
            clear()
            add(HnTabCateBean(HnCommunityBiz.CommunitySelection, "我加入的", ""))
            add(HnTabCateBean(HnCommunityBiz.CommunityNew, "我创建的", ""))
        }
    }
    private val mFragments by lazy {
        ArrayList<BaseScollFragment>().apply {
            clear()
            add(HnJoinFansGroupFragment())
            add(HnCreateFansGroupFragment())
        }
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_fans_group

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        title = "粉丝团"
        setTitleStyle(true)
        setShowBack(true)
        initVp()
    }

    private fun initVp() {
        mViewPager.apply {
            offscreenPageLimit = mFragments.size
            adapter = HnScrollViewPagerAdapter(
                supportFragmentManager,
                mFragments,
                mTitles
            )
            mSlidTab.setViewPager(this)
            try {
                currentItem = 0
                mSlidTab.currentTab = 0
                mSlidTab.getTitleView(0).typeface = Typeface.defaultFromStyle(Typeface.BOLD)
            } catch (e: Exception) {
            }
            addOnPageChangeListener(object : ViewPager.SimpleOnPageChangeListener() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    setCheckTitle(position)
                }
            })
        }
    }

    private fun setCheckTitle(position: Int) {
        if (isFinishing || mSlidTab == null) return
        for (i in mTitles.indices) {
            if (i == position) {
                setTabTextStateTitle(position, true, mSlidTab)
            } else {
                setTabTextStateTitle(i, false, mSlidTab)
            }
        }

    }

    override fun setTabTextStateTitle(position: Int, isCheck: Boolean, mSlidTab: SlidingTabLayout) {
        val titleView = mSlidTab.getTitleView(position)
        if (titleView != null) {
            titleView.typeface = if (isCheck) Typeface.defaultFromStyle(Typeface.BOLD) else Typeface.defaultFromStyle(Typeface.NORMAL)
        }
    }

    override fun getInitData() {

    }

    companion object {
        const val USER_ID = "user_id"
        fun actionStart(activity: Activity) {
            activity.startActivity(
                    Intent(activity, HnFansGroupActivity::class.java)
            )
        }
    }
}
