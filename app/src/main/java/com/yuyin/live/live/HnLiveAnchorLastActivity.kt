package com.yuyin.live.live

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseFragment
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.hn.library.ext.onClick
import com.yuyin.live.live.fragment.HnLiveAnchorLastFragment
import com.yuyin.live.live.biz.HnLiveRankBiz
import kotlinx.android.synthetic.main.activity_hn_live_anchor.*

class HnLiveAnchorLastActivity : BaseActivity() {

    private val mFragments by lazy {
        ArrayList<BaseFragment>().apply {
            add(HnLiveAnchorLastFragment.getInstance())
            add(HnLiveAnchorLastFragment.getInstance())
        }
    }
    private val mTitles by lazy {
        ArrayList<HnTabCateBean>().apply {
            add(HnTabCateBean(HnLiveRankBiz.THIS_WEEK, "周榜"))
            add(HnTabCateBean(HnLiveRankBiz.THIS_MONTH, "月榜"))
        }
    }


    override fun getContentViewId(): Int = R.layout.activity_hn_live_anchor

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setShowTitleBar(false)
        setImmersionStatue()
        LiveDataBus.with<Int>(BusConstant.Setting.LIVE_ANCHOR_RANK_BG_HEIGHT).observeStick(this,{
            ivBg.layoutParams = ivBg.layoutParams.apply { height = it }
        })
        initVp()
        initEvent()
        tvSubTitle.text = "本期榜单"
        tvTop1Hint?.text = "往期榜单"
    }

    private fun initEvent() {
        ivBack?.onClick { finish() }
        tvRewardNotify?.onClick {
            if (mFragments.size > 1 && mViewPager.currentItem < mFragments.size){
                HnWebActivity.luncher(this,"",(mFragments[mViewPager.currentItem] as HnLiveAnchorLastFragment).ruleUrl,"")
            }
        }
        tvSubTitle?.onClick { HnLiveAnchorActivity.actionStart(this) }
    }

    private fun initVp() {
        mViewPager?.apply vp@{
            offscreenPageLimit = mFragments.size
            adapter = PagerAdapter(supportFragmentManager, mFragments, mTitles)
            currentItem = 0
            mSlidTitleTab?.apply {
                setViewPager(this@vp)
                currentTab = 0
            }
            setCheckTitle(0)
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageScrollStateChanged(state: Int) {}
                override fun onPageSelected(position: Int) {
                    setCheckTitle(position)
                    if (isLast){
                        tvTop1Hint?.text = "往期榜单"
                        (mFragments[position] as HnLiveAnchorLastFragment).apply {
                            if (mType == HnLiveRankBiz.THIS_WEEK || mType == HnLiveRankBiz.THIS_MONTH){
                                resetData(if (position == 0) HnLiveRankBiz.LAST_WEEK else HnLiveRankBiz.LAST_MONTH)
                            }
                        }
                    }else{
                        tvTop1Hint?.text = if (position == 0) "本周TOP 1" else "本月TOP 1"
                        (mFragments[position] as HnLiveAnchorLastFragment).apply {
                            if (mType == HnLiveRankBiz.LAST_WEEK || mType == HnLiveRankBiz.LAST_MONTH){
                                resetData(if (position == 0) HnLiveRankBiz.THIS_WEEK else HnLiveRankBiz.THIS_MONTH)
                            }
                        }
                    }
                }
            })
        }
    }

    private fun setCheckTitle(position: Int) {
        if (isFinishing) return
        try {
            for (i in mTitles.indices) {
                if (i == position) {
                    setTabTextState(position, true, mSlidTitleTab)
                } else {
                    setTabTextState(i, false, mSlidTitleTab)
                }
            }
        } catch (e: Exception) {
        }
    }

    override fun getInitData() {

    }

    companion object{

        private var isLast :Boolean = true //是否上期

        fun actionStart(activity: Activity){
            activity.startActivity(Intent(activity, HnLiveAnchorLastActivity::class.java))
        }
    }

    internal class PagerAdapter(
            fm: FragmentManager,
            val mFragments: ArrayList<BaseFragment>,
            val mTitles: ArrayList<HnTabCateBean>
    ) : FragmentPagerAdapter(fm) {

        override fun getCount(): Int {
            return mTitles.size
        }

        override fun getPageTitle(position: Int): CharSequence? {
            return mTitles[position].name
        }

        override fun getItem(position: Int): Fragment {
            val fragment: Fragment = mFragments[position]
            val bundle = Bundle()
            if (isLast){
                bundle.putString(HnLiveAnchorLastFragment.PARAM_TYPE, if (position == 0) HnLiveRankBiz.LAST_WEEK else HnLiveRankBiz.LAST_MONTH)
            }else{
                bundle.putString(HnLiveAnchorLastFragment.PARAM_TYPE, if (position == 0) HnLiveRankBiz.THIS_WEEK else HnLiveRankBiz.THIS_MONTH)
            }
            fragment.arguments = bundle
            return fragment
        }
    }
}
