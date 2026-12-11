package com.yuyin.live.ui.user.activity

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.widget.ImageView
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.tab.SlidingTabLayout
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import com.yuyin.live.ui.userhome.fragment.getFansInstance
import com.yuyin.live.ui.userhome.fragment.getFollowInstance
import java.util.*

const val PARAM_FANS_FOLLOW_USER_ID = "PARAM_FANS_FOLLOW_USER_ID"
const val PARAM_FAN_FOLLOW_POSITION = "PARAM_FAN_FOLLOW_POSITION"

fun startFansAndFollowActivity(activity: Activity, userId: String,position: Int = 0){
    activity.startActivity(
            Intent(activity, HnFansAndFollowActivity::class.java)
                    .putExtras(
                            PARAM_FANS_FOLLOW_USER_ID to userId,
                            PARAM_FAN_FOLLOW_POSITION to position
                    )
    )
}

class HnFansAndFollowActivity : BaseActivity() {

    private lateinit var ivBack:ImageView
    private lateinit var mSlidTab: SlidingTabLayout
    private lateinit var mViewPager: ViewPager

    private val mFragments: ArrayList<HnViewPagerBaseFragment> = ArrayList()
    private val mTitles: ArrayList<HnTabCateBean> = ArrayList()
    private val mUserId by lazy { intent?.getStringExtra(PARAM_FANS_FOLLOW_USER_ID) ?: "" }
    private val mPos by lazy { intent?.getIntExtra(PARAM_FAN_FOLLOW_POSITION,0) ?: 0 }
    private val mAdapter by lazy {
        HnTabPagerLazyAdapter(
            supportFragmentManager,
            mFragments,
            mTitles
        )
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_fans_and_follow

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowTitleBar(false)
        initView()

        mTitles.add(HnTabCateBean(mUserId, "关注"))
        mTitles.add(HnTabCateBean(mUserId, "粉丝"))
        mFragments.add(getFollowInstance(mUserId))
        mFragments.add(getFansInstance(mUserId))

        mViewPager.apply {
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageSelected(position: Int) {
                    setCheckTitle(position)
                }

                override fun onPageScrollStateChanged(state: Int) {}
            })
            offscreenPageLimit = mFragments.size
            adapter = mAdapter
            mSlidTab.setViewPager(this)
            currentItem = mPos
        }
        setCheckTitle(mPos)
    }

    private fun initView() {
        ivBack = findViewById(R.id.ivBack)
        mSlidTab = findViewById(R.id.mSlidTab)
        mViewPager = findViewById(R.id.mViewPager)
        ivBack.onClick { finish() }
    }

    override fun getInitData() {}

    private fun setCheckTitle(position: Int) {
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
            titleView.textSize = if (isCheck) 16.toFloat() else 14.toFloat()
            titleView.typeface = if (isCheck) Typeface.defaultFromStyle(Typeface.BOLD) else Typeface.defaultFromStyle(Typeface.NORMAL)
        }
    }
}
