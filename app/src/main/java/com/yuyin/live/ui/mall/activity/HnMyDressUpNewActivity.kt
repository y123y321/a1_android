package com.yuyin.live.ui.mall.activity

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.control.HnUserControl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.tab.SlidingTabLayout
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.HnMyDressUpModel
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.biz.HnMallBiz
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import com.hn.library.ext.toast
import com.yuyin.live.ui.mall.fragment.HnMyDressUpHostWearFragment
import com.yuyin.live.ui.mall.fragment.HnMyDressUpWearFragment
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment

class HnMyDressUpNewActivity : BaseActivity(),BaseRequestStateListener {

    private lateinit var mSlidTab: SlidingTabLayout
    private lateinit var viewPager: ViewPager
    private lateinit var mLoadingLayout: HnLoadingLayout

    private val mMallBiz by lazy { HnMallBiz(this).apply { setListener(this@HnMyDressUpNewActivity) } }
    private val mInRoom by lazy { intent?.getBooleanExtra(PARAM_INROOM, false) ?: false }
    private var mBean: HnMyDressUpModel.DBean? = null
    
    private val mFragments by lazy {
        ArrayList<HnViewPagerBaseFragment>().apply {
            add(HnMyDressUpWearFragment.getInstance())
            add(HnMyDressUpWearFragment.getInstance())
            add(HnMyDressUpWearFragment.getInstance())
            add(HnMyDressUpWearFragment.getInstance())
            add(HnMyDressUpHostWearFragment.getInstance())//入场特效
            add(HnMyDressUpWearFragment.getInstance())
            add(HnMyDressUpWearFragment.getInstance())

            add(HnMyDressUpWearFragment.getInstance())
            add(HnMyDressUpWearFragment.getInstance())
        }
    }

    private val mTitles by lazy {
        ArrayList<HnTabCateBean>().apply {
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityFrame, "个性头饰", ""))
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalitySoundWave, "发言光波", ""))
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityHeadTitle, "头衔", ""))
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityMount, "座驾", ""))
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityEntranceEffects, "入场特效", ""))
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityBubble, "炫彩气泡", ""))
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityName_Color, "彩色昵称", ""))

            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityUserIntimacy, "关系加速卡", ""))
            add(HnTabCateBean(HnPersonalityTireFragment.PersonalityRoomHot, "房间热度值卡", ""))
        }
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_my_dress_up_new

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowBack(true)
        setShowSubTitle(true)
        title = "我的装扮"
        mSubtitle?.apply {
            setText(if (mInRoom) R.string.personality_mall else R.string.reset_default)
            onClick {
                if (mInRoom) {
                    openActivity(HnPersonalityMallActivity::class.java)
                } else {
//                    mMallBiz.myDressUpClear()
                    if (viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0){
                        showDoing("",null)
                        if (mTitles[viewPager.currentItem].type == HnPersonalityTireFragment.PersonalityEntranceEffects) {
                            (mFragments[viewPager.currentItem] as HnMyDressUpHostWearFragment).clearDress()
                        } else {
                            (mFragments[viewPager.currentItem] as HnMyDressUpWearFragment).clearDress()
                        }
                    }
                }
            }
        }
        mSlidTab = findViewById(R.id.mSlidTab)
        viewPager = findViewById(R.id.viewPager)
        mLoadingLayout = findViewById(R.id.mLoadingLayout)
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout)
        initVp()
    }

    private fun initVp() {
        viewPager.apply {
            offscreenPageLimit = mFragments.size
            adapter = HnTabPagerLazyAdapter(
                supportFragmentManager,
                mFragments,
                mTitles
            )
            mSlidTab.setViewPager(this, mTitles.map { it.name }.toTypedArray())
            currentItem = 0
            mSlidTab.currentTab = 0
            setCheckTitle(0)
        }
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
            titleView.textSize = 14.toFloat()
            if (isCheck) {
                titleView.typeface = Typeface.defaultFromStyle(Typeface.BOLD)
            } else {
                titleView.typeface = Typeface.defaultFromStyle(Typeface.NORMAL)
            }
        }
    }

    override fun getInitData() {
        mMallBiz.getMyMall()
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mMallBiz.MallMyDressUp == type) {
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout)
            val myDressUpModel = obj as HnMyDressUpModel
            if (myDressUpModel.d == null) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout)
                return
            }
            mBean = myDressUpModel.d
            HnUserControl.getInstance().getUserInfo()?.user_colorful_nickname = mBean?.user_colorful_nickname

        } else if (mMallBiz.MallEditUserClear == type) {
            mBean?.user_avatar_frame?.ornament_id = "0"
            mBean?.user_bubble?.ornament_id = "0"
            mBean?.user_mount?.ornament_id = "0"
            mBean?.user_entrance_effects?.ornament_id = "0"
            mBean?.user_sound_wave?.ornament_id = "0"
            mBean?.user_title_id?.ornament_id = "0"
            mBean?.user_profile_effects?.ornament_id = "0"
            mBean?.user_colorful_nickname = null
            
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        msg?.toast()
        setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout)
    }

    companion object{

        private const val PARAM_INROOM = "PARAM_INROOM"

        fun actionStart(activity: Activity, inroom: Boolean){
            activity.startActivity(
                    Intent(activity, HnMyDressUpNewActivity::class.java)
                            .putExtras(PARAM_INROOM to inroom)
            )
        }
    }
}
