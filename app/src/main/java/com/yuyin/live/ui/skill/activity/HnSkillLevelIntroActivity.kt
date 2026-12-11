package com.yuyin.live.ui.skill.activity

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.text.TextUtils
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.tab.SlidingTabLayout
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.HnSkillLevelModel
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.yuyin.live.ui.skill.fragment.HnSkillLevelInfoFragment
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import kotlinx.android.synthetic.main.activity_hn_skill_level_intro.*
import kotlin.properties.Delegates

class HnSkillLevelIntroActivity : BaseActivity() {

    private val mSkillBiz by lazy { HnSkillBiz(this) }
    private val mTitles: ArrayList<HnTabCateBean> by Delegates.observable(ArrayList()){ _, _, new -> }
    private val mFragments: ArrayList<HnViewPagerBaseFragment> = ArrayList()
    private var level by Delegates.notNull<Int>() //用户等级
    var model:HnSkillLevelModel ?= null

    override fun getContentViewId(): Int = R.layout.activity_hn_skill_level_intro

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setColorStatue(R.color.main_color, true)
        setToolbarColor(R.color.main_color)
        setContentLayoutColor(R.color.main_color)
        setShowTitleBar(false)
        setSwipeBackEnable(true)
        level = intent?.getIntExtra("level",0) ?: 0
        ivBack.onClick { finish() }
    }

    override fun getInitData() {
        mSkillBiz.getSkillLv(object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                if (isFinishing) return
                (obj as HnSkillLevelModel).apply {
                    model = this
                    if (d == null || d.list == null || d.list.size <= 0 || d.user_level == null) {
                        return@apply
                    }
                    d.list.forEach {
                        mTitles.add(HnTabCateBean(it.technician_level_level, it.technician_level_name, it.technician_level_name))
                        mFragments.add(
                                HnSkillLevelInfoFragment.newInstance(
                                        it.technician_level_name,
                                        it.technician_level_level)
                        )
                    }
                    level--
                    level = when {
                        level >= mFragments.size -> mFragments.size - 1
                        level < 0 -> 0
                        else -> level
                    }
                    mViewPager.apply {
                        offscreenPageLimit = mFragments.size
                        adapter = HnTabPagerLazyAdapter(
                            supportFragmentManager,
                            mFragments,
                            mTitles
                        )
                        mSlidTab.setViewPager(this)
                        currentItem = level + 1
                        addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                            override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                            override fun onPageSelected(position: Int) {
                                setCheckTitle(position)
                                if (position < mFragments.size) {
                                    (mFragments[position] as HnSkillLevelInfoFragment).updateHeaderRightLevel(position + 1)
                                }
                            }

                            override fun onPageScrollStateChanged(state: Int) {}
                        })
                    }
                    setCheckTitle(level + 1)
                }
            }

            override fun requestFail(type: String?, code: Int, msg: String?) {
                if (isFinishing) return
                if (!TextUtils.isEmpty(msg)) {
                    HnToastUtils.showCenterToast(msg)
                }
            }

        })
    }


    private fun setCheckTitle(position: Int) {
        if (isFinishing || mSlidTab == null) return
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
            titleView.textSize = if (isCheck) 20.toFloat() else 14.toFloat()
            titleView.typeface = if (isCheck) Typeface.defaultFromStyle(Typeface.BOLD) else Typeface.defaultFromStyle(Typeface.NORMAL)
        }
    }

    companion object{
        fun actionStart(activity: Activity){
            activity.startActivity(Intent(activity, HnSkillLevelIntroActivity::class.java))
        }

        fun actionStart(activity: Activity,level:Int = 0){
            activity.startActivity(
                    Intent(activity, HnSkillLevelIntroActivity::class.java)
                            .putExtras("level" to level)
            )
        }
    }
}
