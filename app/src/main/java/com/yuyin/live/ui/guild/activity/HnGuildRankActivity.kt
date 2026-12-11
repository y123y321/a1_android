package com.yuyin.live.ui.guild.activity

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.control.HnUserControl
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter
import com.yuyin.live.base.fragment.BaseScollFragment
import com.hn.library.ext.*
import com.hn.library.fresco.FrescoImageView
import com.yuyin.live.ui.guild.fragment.HnGuildHomeRankFragment

/**
 * @Author: weijun
 * @Date: 2022/1/11 17:51
 * @Description:
 * 公会排行榜
 */
class HnGuildRankActivity : BaseActivity() {

    private val mFragments by lazy(LazyThreadSafetyMode.NONE) {
        ArrayList<BaseScollFragment>().apply {
            add(HnGuildHomeRankFragment())
            add(HnGuildHomeRankFragment())
        }
    }
    private val mTitles by lazy(LazyThreadSafetyMode.NONE) {
        ArrayList<HnTabCateBean>().apply {
            add(HnTabCateBean("1", "本月", "1"))
            add(HnTabCateBean("2", "本周", "2"))
        }
    }
    private val mViewPager by viewId<ViewPager>(this, R.id.mViewPager)
    private val rlCreate by viewId<FrescoImageView>(this, R.id.rlCreate)
    private val rlGuild by viewId<FrescoImageView>(this, R.id.rlGuild)
    private val rlGuide by viewId<FrescoImageView>(this, R.id.rlGuide)
    private val mRlTab by viewId<RelativeLayout>(this, R.id.mRlTab)
    private val mLlTab1 by viewId<LinearLayout>(this, R.id.mLlTab1)
    private val mLlTab2 by viewId<LinearLayout>(this, R.id.mLlTab2)
    private val mTvTabMouth1 by viewId<TextView>(this, R.id.mTvTabMouth1)
    private val mTvTabMouth2 by viewId<TextView>(this, R.id.mTvTabMouth2)
    private val mTvTabDay2 by viewId<TextView>(this, R.id.mTvTabDay2)
    private val mTvTabDay1 by viewId<TextView>(this, R.id.mTvTabDay1)
    private val mIvSearch by viewId<ImageView>(this, R.id.mIvSearch)

    override fun getContentViewId(): Int = R.layout.activity_guild_home

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setShowTitleBar(true)
        setShowBack(true)
        setTitle((R.string.guild_rank))
        mSubtitle.setText((R.string.my_guild))

        if (HnUserControl.getInstance().isUserHaveOrganization) {
           setShowSubTitle(true)
            mSubtitle.onClick {
                HnGuildActivity.start(this,"")
            }
        } else {
            setShowSubTitle(false)
        }


//        rlCreate.onClick { (mFragments[0] as HnGuildHomeRankFragment).showRule1() }
//        rlGuild.onClick { (mFragments[0] as HnGuildHomeRankFragment).showRule2() }
//        rlGuide.onClick { (mFragments[0] as HnGuildHomeRankFragment).showRule3() }
    }

    private fun initVp() {
        mViewPager.apply {
            offscreenPageLimit = mFragments.size
            adapter = HnScrollViewPagerAdapter(
                supportFragmentManager,
                mFragments,
                mTitles
            )
            currentItem = 0
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(
                    position: Int,
                    positionOffset: Float,
                    positionOffsetPixels: Int
                ) {
                }

                override fun onPageSelected(position: Int) {
                    setTabState(0 == position)
                }

                override fun onPageScrollStateChanged(state: Int) {}
            })
        }
        setTabState(true)

    }

    private fun setTabState(isMouth: Boolean) {
        if (isMouth) {
            mRlTab.setBackgroundResource(R.drawable.tx_icon_guild_rank_tab1);
            mLlTab1.visibility = View.VISIBLE
            mLlTab2.visibility = View.GONE
        } else {
            mRlTab.setBackgroundResource(R.drawable.tx_icon_guild_rank_tab2);
            mLlTab1.visibility = View.GONE
            mLlTab2.visibility = View.VISIBLE
        }
    }



    override fun getInitData() {
        initVp()
        mTvTabDay1.onClick { mViewPager.currentItem = 1 }
        mTvTabDay2.onClick { mViewPager.currentItem = 1 }
        mTvTabMouth1.onClick { mViewPager.currentItem = 0 }
        mTvTabMouth2.onClick { mViewPager.currentItem = 0 }
        mIvSearch.onClick {
            openActivity(HnGuildSearchActivity::class.java)
        }
    }

    companion object {
        fun start(context: Activity) {
            context.startActivity<HnGuildRankActivity>()
        }
    }
}