package com.yuyin.live.room.game.nugget

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.biz.HnNuggetBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.*
import com.yuyin.live.room.game.nugget.fragment.HnRoomNuggetRewardLuckFragment
import com.yuyin.live.room.game.nugget.model.HnNuggetRuleConfigModel

/**
 * @Author: weijun
 * @Date: 2021/8/11 17:15
 * @Description:
 */
class HnNuggetConfigDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mIsLuck by lazy { arguments?.getBoolean(PARAM_IS_LUCK,false) ?: false }
    private lateinit var rlTabView:LinearLayout
    private lateinit var llRootView:RelativeLayout
    private lateinit var viewPager:ViewPager

    private lateinit var ivLuckTab:ImageView
    private lateinit var ivLuckTabText:ImageView
    private lateinit var ivDreamTab:ImageView
    private lateinit var ivDreamTabText:ImageView
    private lateinit var ivBack:ImageView
    private lateinit var rlLuck:RelativeLayout
    private lateinit var rlDream:RelativeLayout

    private val mBiz by lazy { HnNuggetBiz().apply { setListener(this@HnNuggetConfigDialog) } }

    private val mFragments by lazy { ArrayList<HnViewPagerBaseFragment>().apply {
        add(HnRoomNuggetRewardLuckFragment.getInstance())
        add(HnRoomNuggetRewardLuckFragment.getInstance())
    } }
    private val mTitles by lazy { ArrayList<HnTabCateBean>().apply {
        add(HnTabCateBean("", "", "0"))
        add(HnTabCateBean("", "", "1"))
    } }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.dialog_nugget_config, container)
        view?.apply {
            rlTabView = findViewById(R.id.rlTabView)
            ivLuckTab = findViewById(R.id.ivLuckTab)
            ivLuckTabText = findViewById(R.id.ivLuckTabText)
            ivDreamTab = findViewById(R.id.ivDreamTab)
            ivDreamTabText = findViewById(R.id.ivDreamTabText)
            llRootView = findViewById(R.id.llRootView)
            viewPager = findViewById(R.id.viewPager)
            rlLuck = findViewById(R.id.rlLuck)
            rlDream = findViewById(R.id.rlDream)
            ivBack = findViewById(R.id.ivBack)

            if (mIsLuck){
                ivBack.setImageResource(R.drawable.icon_nugget_reward_luck_back)
            }else{
                ivBack.setImageResource(R.drawable.icon_nugget_reward_dream_back)
            }
            findViewById<ImageView>(R.id.ivBack).onClick { dismissAllowingStateLoss() }
        }
        initViewPager()
        changeTab(if (mIsLuck) 0 else 1)
        mBiz.getNuggetRuleConfig()
        rlLuck.onClick {
            takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 }?.run {
                if (viewPager.currentItem == 1){
                    changeTab(0)
                }
            }
        }
        rlDream.onClick {
            takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 }?.run {
                if (viewPager.currentItem == 0){
                    changeTab(1)
                }
            }
        }

        return view
    }

    private fun initViewPager() {
        viewPager.apply {
            offscreenPageLimit = 0
            adapter = HnTabPagerLazyAdapter(
                childFragmentManager,
                mFragments,
                mTitles
            )
            currentItem = 0
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageSelected(position: Int) {
                    changeTab(position)
                }
                override fun onPageScrollStateChanged(state: Int) {}
            })
        }
    }

    private fun changeTab(pos:Int){
        if (mActivity == null || mActivity.isFinishing) return
        takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 } ?.run {
            rlTabView.background = mActivity.getResDrawable(
                    if (pos == 0){
                        viewPager.currentItem = 0
                       /* llRootView.setResBackground(R.drawable.icon_nugget_reward_bg)

                        ivLuckTabText.setImageResource(R.drawable.icon_nugget_reward_text_luck)
                        ivLuckTab.invisible(true)
                        ivDreamTab.invisible(false)
                        ivDreamTabText.setImageResource(R.drawable.icon_nugget_reward_text_dream_unselect)
                        ivBack.setImageResource(R.drawable.icon_nugget_reward_luck_back)

                        R.drawable.icon_nugget_reward_luck_unselect*/
                        llRootView.setResBackground(R.drawable.icon_dream_reward_bg)

                        ivLuckTabText.setImageResource(R.drawable.icon_nugget_reward_text_dream)
                        ivLuckTab.invisible(true)
                        ivDreamTab.invisible(false)
                        ivDreamTabText.setImageResource(R.drawable.icon_nugget_reward_text_luck_unselect)
                        ivBack.setImageResource(R.drawable.icon_nugget_reward_dream_back)

                        R.drawable.icon_nugget_reward_dream_unselect
                    }else {
                        viewPager.currentItem = 1
                        llRootView.setResBackground(R.drawable.icon_dream_reward_bg)

                        ivLuckTabText.setImageResource(R.drawable.icon_nugget_reward_text_dream_unselec)
                        ivLuckTab.invisible(false)
                        ivDreamTab.invisible(true)
                        ivDreamTabText.setImageResource(R.drawable.icon_nugget_reward_text_luck)
                        ivBack.setImageResource(R.drawable.icon_nugget_reward_dream_back)

                        R.drawable.icon_nugget_reward_dream_unselect
                    }
            )
        }
    }

    companion object {

        private const val PARAM_IS_LUCK = "PARAM_IS_LUCK"

        fun getInstance(isLuck:Boolean): HnNuggetConfigDialog =
                HnNuggetConfigDialog(
                        DialogBuilder()
                                .setHeight(458)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_nugget_config)
                ).apply {
                    arguments = Bundle().apply { putBoolean(PARAM_IS_LUCK,isLuck) }
                }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.NuggetRuleConfig == type){
            (obj as HnNuggetRuleConfigModel?)?.d?.apply {
                if (mFragments.isNotEmpty() && mFragments.size > 1){
                    mining_lucky_rate?.let {
                        (mFragments[0] as HnRoomNuggetRewardLuckFragment?)?.updateData(it)
                    }
                    mining_dream_rate?.let {
                        (mFragments[1] as HnRoomNuggetRewardLuckFragment?)?.updateData(it)
                    }
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
    }
}