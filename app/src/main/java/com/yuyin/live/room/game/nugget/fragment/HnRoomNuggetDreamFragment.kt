package com.yuyin.live.room.game.nugget.fragment

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.text.SpannableString
import android.text.Spanned
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.view.animation.LinearInterpolator
import android.view.animation.TranslateAnimation
import android.widget.ImageView
import android.widget.RelativeLayout
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.svga.loadSVGAFromAssets
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnSystemUtils
import com.hn.library.utils.HnUtils
import com.hn.library.view.spantext.QMUISpanTouchFixTextView
import com.hn.library.view.spantext.QMUITouchableSpan
import com.opensource.svgaplayer.SVGACallback
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAParser
import com.opensource.svgaplayer.SVGAVideoEntity
import com.yuyin.live.R
import com.yuyin.live.biz.HnNuggetBiz
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.yuyin.live.room.game.nugget.*
import com.yuyin.live.room.game.nugget.model.HnNuggetResultModel
import com.yuyin.live.widget.VerticalProgress
import java.lang.ref.WeakReference
import kotlin.math.abs

/**
 * @Author: weijun
 * @Date: 2021/8/11 15:34
 * @Description:许愿瓶
 */
class HnRoomNuggetDreamFragment: HnViewPagerBaseFragment(),BaseRequestStateListener {

    private val MSG_ANIM = 0x12

    private lateinit var ivAdd1:ImageView
    private lateinit var ivAdd10:ImageView
    private lateinit var ivAdd50:ImageView
    private lateinit var mIvUnStart:ImageView
    private lateinit var ivReward:ImageView
    private lateinit var ivRewardLog: ImageView
    private lateinit var ivLuckSetting:ImageView
    private lateinit var ivLuckQuestion:ImageView
    private lateinit var vpProgress:VerticalProgress
    private lateinit var tvNotify: QMUISpanTouchFixTextView
//    private lateinit var viewProgress:View
    private lateinit var mSVGAImage: SVGAImageView
    private lateinit var mSVGAImageBg:SVGAImageView
    private lateinit var mSVGAProgress:SVGAImageView


    private val mBiz by lazy { HnNuggetBiz().apply { setListener(this@HnRoomNuggetDreamFragment) } }
    private val shakeAnim by lazy { AnimationUtils.loadAnimation(mActivity, R.anim.shake_nugget_reward) }
    private val mRoomId by lazy { arguments?.getString("id", "") ?: "" }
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
    private var isNugget = false

    override fun getContentViewId(): Int = R.layout.fragment_room_nugget_dream

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewId(view)
//        ivReward.apply {
//            clearAnimation()
//            startAnimation(shakeAnim)
//        }
//        ivRewardLog.apply {
//            clearAnimation()
//            startAnimation(AnimationUtils.loadAnimation(mActivity, R.anim.shake_nugget_reward))
//        }
        initBg()
        initSvgaImageView(false)
        initListener()
        initData()
    }

    private fun initBg() {
//        loadSVGAFromAssets("game/svga_nugget_dream_bg.svga", complete = { videoItem ->
//            mSVGAImageBg.setVideoItem(videoItem)
//            mSVGAImageBg.stepToFrame(0, true)
//        })
        loadSVGAFromAssets(mSVGAProgress, "game/svga_nugget_progress_down.svga", complete = { videoItem ->
            mSVGAProgress.setVideoItem(videoItem)
            mSVGAProgress.stepToFrame(0, true)
        })
    }

    private fun initSvgaImageView(isStart: Boolean = false) {
        mSVGAImage.stopAnimation(false)
        val path = if (isStart) {
            mSVGAImage.loops = 0
            "svga_nugget_dream_start"
        } else {
            mSVGAImage.loops = 0
            "svga_nugget_dream_start"
        }

        if (isStart) {
            mIvUnStart.visibility=View.INVISIBLE
            mSVGAImage.visibility=View.VISIBLE
            loadSVGAFromAssets(mSVGAImage, "game/$path.svga", complete = { videoItem: SVGAVideoEntity? ->
                mSVGAImage.setVideoItem(videoItem)
                mSVGAImage.stepToPercentage(0.5,true)
//                mSVGAImage.stepToFrame(0, true)
            })
        }else{
            mIvUnStart.visibility=View.VISIBLE
            mSVGAImage.visibility=View.INVISIBLE
        }
    }

    private fun startNuggetAnimation(dBean: HnNuggetResultModel.DBean) {
        initSvgaImageView(true)
        mSVGAImage.callback = object : SVGACallback {
            override fun onFinished() {}
            override fun onPause() {}
            override fun onRepeat() {
                if (!isAdded || isDetached) return
                mSVGAImage.callback = null
                initSvgaImageView(false)
                isNugget = false
                //更新矿池信息
                dBean.apply {
                    gift?.let {
                        if (it.isNotEmpty()){
                            if (it.size == 1){
                                HnNuggetRewardOnlyOneDialog
                                        .getInstance(false, it[0])
                                        .show(childFragmentManager)
                            }else{
                                HnNuggetRewardDialog.getInstance(false, it) {

                                }.show(childFragmentManager)
                            }

                        }
                    }

                    progress_push_data?.data?.apply {
                        if ("Y" == mining_change){
                            (parentFragment as HnNuggetDialog?)?.changeTabAndUpdateProgress(mining_progress, mining_value_config)
                        }
                    }

                    (parentFragment as HnNuggetDialog?)?.apply {
                        progress_push_data?.apply {
                            data?.apply {
                                setProgress(mining_progress, mining_value_config)
                            }
                            sendGroupMsg(this)
                        }
                        gift_push_data?.apply {
                            sendGroupMsg(this)
                        }
                    }

                }
            }
            override fun onStep(frame: Int, percentage: Double) {}
        }
    }

    fun updateMarqueeTv() {
        (parentFragment as HnNuggetDialog?)?.rewardLogList?.apply {
            if (isNotEmpty() && pos >= 0){
                if (pos >= size){
                    pos = 0
                }
                mHandler.removeCallbacksAndMessages(null)
                updateRewardLogTv(this[pos].user_nickname, "获得 ${this[pos].gift_name}x${this[pos].gift_number}")
                mHandler.sendEmptyMessageDelayed(MSG_ANIM, 2 * 1000)
            }
        }
    }

    private fun startRewardLogAnim(){
        (parentFragment as HnNuggetDialog?)?.rewardLogList?.apply {
            if (isNotEmpty()){
                tvNotify.clearAnimation()
                tvNotify.startAnimation(getTranslateAnimationTopOut {
                    tvNotify.clearAnimation()
                    tvNotify.startAnimation(getTranslateAnimationBottomIn {
                        pos++
                        updateMarqueeTv()
                    })
                })
            }
        }
    }

    private fun getTranslateAnimationTopOut(onEnd: () -> Unit): Animation {
        mAnimationTopOut.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}
            override fun onAnimationEnd(animation: Animation?) {
                onEnd()
            }

            override fun onAnimationRepeat(animation: Animation?) {}
        })
        return mAnimationTopOut
    }

    private fun getTranslateAnimationBottomIn(onStart: () -> Unit): Animation {
        mAnimationBottomIn.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {
                onStart()
            }

            override fun onAnimationEnd(animation: Animation?) {}
            override fun onAnimationRepeat(animation: Animation?) {}
        })
        return mAnimationBottomIn
    }

    private fun updateRewardLogTv(userName: String, endText: String){
        val sp = SpannableString("恭喜${userName} $endText")
        try {
            sp.setSpan(object : QMUITouchableSpan(Color.parseColor("#FFE954"), Color.parseColor("#FFE954"),
                    0x00000000, 0x00000000) {
                override fun onSpanClick(widget: View) {}
            }, sp.indexOf(userName), sp.indexOf(userName) + userName.length, Spanned.SPAN_INCLUSIVE_EXCLUSIVE)

            sp.setSpan(object : QMUITouchableSpan(Color.parseColor("#96F5FF"), Color.parseColor("#96F5FF"),
                    0x00000000, 0x00000000) {
                override fun onSpanClick(widget: View) {}
            }, sp.indexOf(endText), sp.indexOf(endText) + endText.length, Spanned.SPAN_INCLUSIVE_EXCLUSIVE)
        } catch (e: Exception) {
        }
        tvNotify.text = sp
    }

    private fun initData() {
        (parentFragment as HnNuggetDialog?)?.model?.apply {
            mActivity?.let { act -> ivLuckQuestion.onClick {
                HnNuggetRuleDialog.getInstance(HnDimenUtil.px2dip(act, (HnSystemUtils.getScreenW(act) * 1.34).toFloat()), false).show(childFragmentManager)
            } }
            mining_dream?.apply {
                setProgress(progress, mining_value_config)
            }
        }
    }

    private fun initListener() {
        ivAdd1.onClick {
            mActivity?.let {
                (parentFragment as HnNuggetDialog?)?.apply {
                    if (goldNum < 1){
                        performBuyClick(false)
//                        "梦幻星道具不足~".toast()
                    }else{
                        if (!isNugget){
                            isNugget = true
                            showParentDoing()
                            mBiz.nuggetLuck(false, mRoomId, "1")
                        }

                    }
                }
            }
        }
        ivAdd10.onClick {
            mActivity?.let {
                (parentFragment as HnNuggetDialog?)?.apply {
                    if (goldNum < 10){
                        performBuyClick(false)
//                        "梦幻星道具不足~".toast()
                    }else{
                        if (!isNugget){
                            isNugget = true
                            showParentDoing()
                            mBiz.nuggetLuck(false, mRoomId, "10")
                        }

                    }
                }
            }
        }
        ivAdd50.onClick {
            mActivity?.let {
                (parentFragment as HnNuggetDialog?)?.apply {
                    if (goldNum < 50){
                        performBuyClick(false)
//                        "梦幻星道具不足~".toast()
                    }else{
                        if (!isNugget){
                            isNugget = true
                            showParentDoing()
                            mBiz.nuggetLuck(false, mRoomId, "50")
                        }
                    }
                }
            }
        }
        ivReward.onClick {
            HnNuggetConfigDialog.getInstance(false).show(childFragmentManager)
        }
        ivLuckSetting.onClick {
            (parentFragment as HnNuggetDialog?)?.apply {
                HnNuggetSettingDialog.getInstance(noticeFlg)
                        .setListener(object : HnNuggetSettingDialog.OnNuggetSettingListener {
                            override fun onDismiss(flg: String) {
                                noticeFlg = flg
                            }
                        })
                        .show(childFragmentManager)
            }
        }
        ivRewardLog.onClick {
            ivRewardLog.onClick {
                mActivity?.let {
                    HnNuggetMyRewardDialog.getInstance(
                            false,
                            HnDimenUtil.px2dip(it, (HnSystemUtils.getScreenW(it) * 1.34).toFloat())
                    )
                            .show(childFragmentManager)
                }
            }
        }
    }

    private fun initViewId(view: View) {
        view.apply {
            ivAdd1 = findViewById(R.id.ivAdd1)
            ivAdd10 = findViewById(R.id.ivAdd10)
            ivAdd50 = findViewById(R.id.ivAdd50)
            mIvUnStart = findViewById(R.id.mIvUnStart)
            vpProgress = findViewById(R.id.vp_progress)
//            viewProgress = findViewById(R.id.viewProgress)
            ivReward = findViewById(R.id.ivReward)
            ivLuckSetting = findViewById(R.id.ivLuckSetting)
            ivLuckQuestion = findViewById(R.id.ivLuckQuestion)
            tvNotify = findViewById(R.id.tvNotify)
            mSVGAImage = findViewById(R.id.mSVGAImage)
            ivRewardLog = findViewById(R.id.ivRewardLog)
            mSVGAImageBg = findViewById(R.id.mSVGAImageBg)
            mSVGAProgress = findViewById(R.id.mSVGAProgress)
        }
    }

    fun setProgress(progress: Int, max: Int){
        HnLogUtils.e("消息分配", "更新矿池进度（当前梦幻矿池）：$progress,$max")
        if (max > 0){
            vpProgress.setMaxProgress(max.toFloat())
        }
        val prog = progress.toFloat() / max.toFloat()

        vpProgress.setProgress(if (prog < 0.1f) (max * 0.1).toFloat() else progress.toFloat())

        vpProgress.postDelayed({
            mSVGAProgress.apply {
                if (visibility != View.VISIBLE) visible(true)
                mActivity?.let {
                    layoutParams = (layoutParams as RelativeLayout.LayoutParams).apply {
                        topMargin = if (prog < 0.1f) HnUtils.dip2px(it, 136.0f) else HnUtils.dip2px(it, (166.0 * (abs(1 - prog)) - 14.0f).toFloat())
                    }
                }
            }
        }, 100)
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.NuggetResult == type){
            (obj as HnNuggetResultModel?)?.d?.apply {
                (parentFragment as HnNuggetDialog?)?.apply {
                    progress_push_data?.apply {
                        data?.apply { goldNum = shovel_number }
                    }
                    updateToolsNum()
                }
                startNuggetAnimation(this)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        msg?.toast()
        isNugget = false
    }

    private fun showParentDoing(){
        (parentFragment as HnNuggetDialog?)?.showDoingDialog {  }
    }

    private fun done(){
        (parentFragment as HnNuggetDialog?)?.done()
    }

    private class MyHandler(fragment: HnRoomNuggetDreamFragment) : Handler() {
        val dialogWeakReference: WeakReference<HnRoomNuggetDreamFragment> = WeakReference(fragment)
        override fun handleMessage(msg: Message) {
            dialogWeakReference.get()?.apply {
                if (msg.what == MSG_ANIM){
                    startRewardLogAnim()
                }
            }
        }
    }

    companion object{

        fun getInstance(): HnRoomNuggetDreamFragment = HnRoomNuggetDreamFragment()
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}

    override fun onDestroyView() {
        super.onDestroyView()
        mHandler.removeCallbacksAndMessages(null)
        mSVGAImage.callback = null
        mSVGAImage.stopAnimation(true)
        mSVGAImage.clearAnimation()
        mSVGAImage.clear()
    }
}