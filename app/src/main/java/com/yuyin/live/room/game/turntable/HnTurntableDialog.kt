package com.yuyin.live.room.game.turntable

import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.view.animation.TranslateAnimation
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.svga.loadSVGAFromAssets
import com.hn.library.utils.HnColorfulNicknameUtil
import com.opensource.svgaplayer.SVGAImageView
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.biz.HnTurntableBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.*
import com.yuyin.live.room.game.turntable.fragment.HnTurntableEnergyFragment
import com.yuyin.live.room.game.turntable.fragment.HnTurntableLuxuryFragment
import com.yuyin.live.room.game.turntable.model.HnTurntableRecordDetailModel
import com.yuyin.live.widget.NoScrollViewPager
import java.lang.ref.WeakReference

/**
 * @Author: weijun
 * @Date: 2021/8/31 16:52
 * @Description:
 */
class HnTurntableDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val MSG_ANIM = 0x16

    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID,"") ?: "" }
    private val mBiz by lazy { HnTurntableBiz().apply { setListener(this@HnTurntableDialog) } }

    private val mFragments by lazy {
        ArrayList<HnViewPagerBaseFragment>().apply {
            add(HnTurntableEnergyFragment.getInstance())
            add(HnTurntableLuxuryFragment.getInstance())
        }
    }
    private val mTitles by lazy {
        ArrayList<HnTabCateBean>().apply {
            add(HnTabCateBean(mRoomId, ""))
            add(HnTabCateBean(mRoomId, ""))
        }
    }

    private lateinit var viewPager:NoScrollViewPager
    private lateinit var ivTabEnergy:ImageView
    private lateinit var ivTabLuxury:ImageView
    private lateinit var tvRewardRecord:TextView
    private lateinit var ivMachion:ImageView
    private lateinit var rlNotify:RelativeLayout
    private lateinit var tvRecord:TextView
    private lateinit var ivRule:ImageView
    private lateinit var ivSetting:ImageView

    private lateinit var svgaLightStart:SVGAImageView
    private lateinit var svgaLightEnd:SVGAImageView

    private lateinit var rlExchangeShop:RelativeLayout
    private lateinit var rlLuxury:RelativeLayout
    private lateinit var rlEnergy:RelativeLayout

    var mCouponNum = 0 //用户拥有的抽奖券数量，两个奖池通用
    private var recordModel:List<HnTurntableRecordDetailModel.DBean.ListBean> ?= null
    var flg = ""

    fun updateEnergyNum(){
        if (mFragments.isNotEmpty() && viewPager.currentItem >= 0 && viewPager.currentItem < mFragments.size){
            (mFragments[0] as HnTurntableEnergyFragment?)?.updateEnergyNum()
        }
    }

    fun updateLuxuryNum(){
        if (mFragments.isNotEmpty() && viewPager.currentItem >= 0 && viewPager.currentItem < mFragments.size){
            (mFragments[1] as HnTurntableLuxuryFragment?)?.updateLuxuryNum()
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.dialog_turntable, container)
        view?.apply {
            viewPager = findViewById(R.id.viewPager)
            ivTabEnergy = findViewById(R.id.ivTabEnergy)
            ivTabLuxury = findViewById(R.id.ivTabLuxury)
            tvRewardRecord = findViewById(R.id.tvRewardRecord)
            ivMachion = findViewById(R.id.ivMachion)
            rlNotify = findViewById(R.id.rlNotify)
            tvRecord = findViewById(R.id.tvRecord)
            ivRule = findViewById(R.id.ivRule)
            svgaLightStart = findViewById(R.id.svgaLightStart)
            svgaLightEnd = findViewById(R.id.svgaLightEnd)
            ivSetting = findViewById(R.id.ivSetting)
            rlEnergy = findViewById(R.id.rlEnergy)
            rlLuxury = findViewById(R.id.rlLuxury)
            rlExchangeShop = findViewById(R.id.rlExchangeShop)
        }
        initViewPager()
        initTabListener()
        initSvgaImageView()
        mBiz.turntableRecordDetail()
        return view
    }

    fun showParentDoing(dismiss:() -> Unit){
        showDoingAlchemical("") { dismiss() }
    }

    private fun initTabListener() {
        rlEnergy.onClick {
            takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 } ?.run {
                if (!(mFragments[0] as HnTurntableEnergyFragment).isDrawing){
                    viewPager.currentItem = 0
                    selectTab(0)
                }
            }
        }
        rlLuxury.onClick {
            takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 } ?.run {
                if (!(mFragments[1] as HnTurntableLuxuryFragment).isDrawing){
                    viewPager.currentItem = 1
                    selectTab(1)
                }
            }
        }
        rlExchangeShop.onClick {
            HnTurntableExchangeShopDialog.getInstance().show(childFragmentManager)
        }
        tvRecord.onClick {
            HnTurntableRecordLogDialog.getInstance().show(childFragmentManager)
        }
        ivRule.onClick {
            takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 } ?.run {
                when (viewPager.currentItem){
                    0 -> {
                        (mFragments[0] as HnTurntableEnergyFragment?)?.ruleModel?.let {
                            HnTurntableRuleDialog.getInstance(it).show(childFragmentManager)
                        }
                    }
                    1 -> {
                        (mFragments[1] as HnTurntableLuxuryFragment?)?.ruleModel?.let {
                            HnTurntableRuleDialog.getInstance(it).show(childFragmentManager)
                        }
                    }
                    else -> {}
                }
            }

        }

        ivSetting.onClick {
            HnTurntableSettingDialog.getInstance(flg)
                    .setListener(object : HnTurntableSettingDialog.OnNuggetSettingListener{
                        override fun onDismiss(flg: String) {
                            this@HnTurntableDialog.flg = flg
                        }
                    })
                    .show(childFragmentManager)
        }
    }

    private fun initSvgaImageView(){
        loadSVGAFromAssets(svgaLightStart, "game/svga_turntable_light.svga", complete = { videoItem ->
            svgaLightStart.setVideoItem(videoItem)
            svgaLightStart.stepToFrame(0, true)

            svgaLightEnd.setVideoItem(videoItem)
            svgaLightEnd.stepToFrame(0, true)
        }, error = {
            svgaLightStart.invisible(false)
            svgaLightEnd.invisible(false)
        })
    }

    private fun selectTab(position:Int){
        mActivity?.let { act ->
            when(position){
                0 -> {
                    rlEnergy.background = act.getResDrawable(R.drawable.icon_turntable_tab_energy_select_bg)
                    rlLuxury.background = act.getResDrawable(R.drawable.icon_turntable_tab_unselect)

                    ivMachion.setImageResource(R.drawable.icon_turntable_machine)
                    rlNotify.background = act.getResDrawable(R.drawable.shape_bg_turntable_energy)
                    tvRecord.background = act.getResDrawable(R.drawable.shape_bg_turntable_record_bg_energy)

                    svgaLightStart.invisible(false)
                    svgaLightEnd.invisible(false)

                    ivTabEnergy.setImageResource(R.drawable.icon_turntable_tab_energy_select_text)
                    ivTabLuxury.setImageResource(R.drawable.icon_turntable_tab_luxury_uncheck)
                }
                1 -> {
                    rlEnergy.background = act.getResDrawable(R.drawable.icon_turntable_tab_unselect)
                    rlLuxury.background = act.getResDrawable(R.drawable.icon_turntable_tab_luxury_select_bg)

                    ivMachion.setImageResource(R.drawable.icon_turntable_machine_luxury)
                    rlNotify.background = act.getResDrawable(R.drawable.shape_bg_turntable_energy)
                    tvRecord.background = act.getResDrawable(R.drawable.shape_bg_turntable_record_bg_luxury)

                    svgaLightStart.invisible(true)
                    svgaLightEnd.invisible(true)

                    ivTabEnergy.setImageResource(R.drawable.icon_turntable_tab_energy_uncheck)
                    ivTabLuxury.setImageResource(R.drawable.icon_turntable_tab_luxury_select_text)
                }
                2 -> {

                }
                else -> {}
            }
        }
    }

    private fun initViewPager() {
        viewPager.apply {
            setNoScroll(true)
            offscreenPageLimit = mFragments.size
            adapter = HnTabPagerLazyAdapter(
                childFragmentManager,
                mFragments,
                mTitles
            )
            currentItem = 0
            selectTab(0)
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageSelected(position: Int) {
                    selectTab(position)
                }

                override fun onPageScrollStateChanged(state: Int) {}
            })
        }
    }

    companion object{

        private const val PARAM_ROOM_ID = "PARAM_ROOM_ID"

        fun getInstance(roomId:String):HnTurntableDialog =
                HnTurntableDialog(
                        DialogBuilder()
                                .setHeight(570)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_turntable)
                ).apply {
                    arguments = Bundle().apply { putString(PARAM_ROOM_ID,roomId) }
                }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.TurntableRecordDetail == type){
            (obj as HnTurntableRecordDetailModel?)?.d?.apply {
                list?.let {
                    recordModel = it
                    if (it.isNotEmpty()){
                        tvRewardRecord.text = HnColorfulNicknameUtil.buildNicknameInText(
                            "${it[0].user_nickname} 获得 ${it[0].user_turntable_extra_name}x${it[0].user_turntable_extra_number}",
                            it[0].user_nickname,
                            it[0].user_colorful_nickname
                        )
                    }
                    startRewardLogAnim()
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
    }

    private val mHandler = MyHandler(this)
    private val mAnimationTopOut by lazy {
        TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, -1.6f).apply {
            duration = 300
            repeatCount = 0
            interpolator = LinearInterpolator()
            fillAfter = false
        }
    }
    private val mAnimationBottomIn by lazy {
        TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 1.6f,
                Animation.RELATIVE_TO_SELF, 0f).apply {
            duration = 300
            repeatCount = 0
            interpolator = LinearInterpolator()
            fillAfter = false
        }
    }
    private var pos = 0

    private fun getTranslateAnimationTopOut(onEnd: () -> Unit):Animation {
        mAnimationTopOut.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}
            override fun onAnimationEnd(animation: Animation?) {
                onEnd()
            }

            override fun onAnimationRepeat(animation: Animation?) {}
        })
        return mAnimationTopOut
    }

    private fun getTranslateAnimationBottomIn(onStart: () -> Unit):Animation {
        mAnimationBottomIn.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {
                onStart()
            }

            override fun onAnimationEnd(animation: Animation?) {}
            override fun onAnimationRepeat(animation: Animation?) {}
        })
        return mAnimationBottomIn
    }

    private fun startRewardLogAnim(){
        recordModel?.apply {
            tvRewardRecord.clearAnimation()
            tvRewardRecord.startAnimation(getTranslateAnimationTopOut {
                tvRewardRecord.clearAnimation()
                tvRewardRecord.startAnimation(getTranslateAnimationBottomIn {
                    pos++
                    updateMarqueeTv()
                })
            })
        }
    }

    private fun updateMarqueeTv() {
        recordModel?.apply {
            if (isNotEmpty() && pos >= 0){
                if (pos >= size){
                    pos = 0
                }
                mHandler.removeCallbacksAndMessages(null)
                tvRewardRecord.text = HnColorfulNicknameUtil.buildNicknameInText(
                    "${this[pos].user_nickname} 获得 ${this[pos].user_turntable_extra_name}x${this[pos].user_turntable_extra_number}",
                    this[pos].user_nickname,
                    this[pos].user_colorful_nickname
                )
                mHandler.sendEmptyMessageDelayed(MSG_ANIM, 2 * 1000)
            }
        }
    }

    private class MyHandler(dialog: HnTurntableDialog) : Handler() {
        val dialogWeakReference: WeakReference<HnTurntableDialog> = WeakReference(dialog)
        override fun handleMessage(msg: Message) {
            dialogWeakReference.get()?.apply {
                if (msg.what == MSG_ANIM){
                    startRewardLogAnim()
                }
            }
        }
    }
}
