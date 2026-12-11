package com.yuyin.live.ui.level.activity

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnColorfulNicknameUtil
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.HnSuperRichRankModel
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnSuperRichBiz
import com.hn.library.ext.*
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.ui.level.fragment.HnSuperRichRankChildFragment
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout

/**
 * @Author: weijun
 * @Date: 2021/12/20 12:14
 * @Description:
 */
class HnSuperRichRankActivity : BaseActivity() {

    private val ivBack by viewId<ImageView>(this, R.id.ivBack)
    private val ivQuestions by viewId<ImageView>(this, R.id.ivQuestions)
    private val mRefresh by viewId<PtrClassicFrameLayout>(this, R.id.mRefresh)
    private val mScrollableLayout by viewId<ScrollableViewPagerLayout>(this, R.id.mScrollableLayout)
    private val llHeader by viewId<LinearLayout>(this, R.id.llHeader)
    private val mViewPager by viewId<ViewPager>(this, R.id.mViewPager)
    private val tvNow by viewId<TextView>(this, R.id.tvNow)
    private val tvLast by viewId<TextView>(this, R.id.tvLast)

    private val tvRankNum by viewId<TextView>(this, R.id.tvRankNum)
    private val tvRankHint by viewId<TextView>(this, R.id.tvRankHint)
    private val tvRankScore by viewId<TextView>(this, R.id.tvRankScore)
    private val tvRankName by viewId<TextView>(this, R.id.tvRankName)
    private val mIvHead by viewId<FrescoImageView>(this, R.id.mIvHead)

    private val mFragments by lazy(LazyThreadSafetyMode.NONE) {
        ArrayList<BaseScollFragment>().apply {
            add(HnSuperRichRankChildFragment())
            add(HnSuperRichRankChildFragment())
        }
    }
    private val mTitles by lazy(LazyThreadSafetyMode.NONE) {
        ArrayList<HnTabCateBean>().apply {
            add(HnTabCateBean(HnSuperRichBiz.TYPE_NOW, "", ""))
            add(HnTabCateBean(HnSuperRichBiz.TYPE_LAST, "", ""))
        }
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_super_rich_rank

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setImmersionStatue()
        setShowTitleBar(false)

        initRefresh()
        initVp()
        initListener()

        mIvHead.setControllerDefUrlNoPlace(HnUserControl.getInstance().userAvatar)
        HnColorfulNicknameUtil.setNickname(
            tvRankName,
            HnUserControl.getInstance().userName,
            HnUserControl.getInstance().userColorfulNickname
        )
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
            checkTab(0)
            mScrollableLayout.helper.setCurrentScrollableContainer(mFragments[0])
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageSelected(position: Int) {
                    checkTab(position)
                    mScrollableLayout.helper.setCurrentScrollableContainer(mFragments[position])
                }

                override fun onPageScrollStateChanged(state: Int) {}
            })
        }
    }

    private fun setCheckTab(tv: TextView) {
        tv.apply {
            setTextColor(Color.parseColor("#382210"))
            background = getResDrawable(R.drawable.icon_most_rich_rank_tab_select)
        }
    }

    private fun setUnCheckTab(tv: TextView) {
        tv.apply {
            setTextColor(Color.parseColor("#b18b5d"))
            background = getResDrawable(R.drawable.icon_most_rich_rank_tab_unselect)
        }
    }

    private fun checkTab(pos: Int) {
        when (pos) {
            0 -> {
                setCheckTab(tvNow)
                setUnCheckTab(tvLast)
            }
            1 -> {
                setCheckTab(tvLast)
                setUnCheckTab(tvNow)
            }
        }
    }

    private fun initRefresh() {
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.NONE
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {}
                override fun checkCanDoRefresh(frame: PtrFrameLayout, content: View, header: View): Boolean {
                    return if (mScrollableLayout.isCanPullToRefresh) {
                        checkContentCanBePulledDown(frame, content, header)
                    } else false
                }
            })
        }
        llHeader.apply {
            viewTreeObserver?.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
                override fun onGlobalLayout() {
                    mScrollableLayout.setScrollMaxY(height)
                    viewTreeObserver.removeOnGlobalLayoutListener(this)
                }
            })
        }

    }

    private fun initListener() {
        ivBack.onClick { finish() }
        tvNow.onClick {
            checkTab(0)
            mViewPager.currentItem = 0
        }
        tvLast.onClick {
            checkTab(1)
            mViewPager.currentItem = 1
        }
    }

    fun updateMineInfo(model: HnSuperRichRankModel.DBean.UserBean?, ruleUrl: String?) {
        takeIf { isFinishing }?.run { return }
        if (model == null) {
            tvRankNum.text = "-"
            tvRankHint.visible(true)
            tvRankScore.text = "0"
        } else {
            model.apply {
                tvRankNum.text = if (rank != "未上榜") rank else "-"
                tvRankHint.visible(false)
                tvRankScore.text = score
            }
        }
        ivQuestions.onClick {
            if (!ruleUrl.isNullOrEmpty()) {
                HnWebActivity.luncher(this@HnSuperRichRankActivity, "", ruleUrl, HnWebActivity.Banner)
            }
        }
    }

    override fun getInitData() {

    }

    companion object {

        fun actionStart(activity: Activity) {
            activity.startActivity<HnSuperRichRankActivity>()
        }
    }
}
