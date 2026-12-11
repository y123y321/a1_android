package com.yuyin.live.room.game.turntable.fragment

import android.animation.Animator
import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.SimpleItemAnimator
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.control.HnUserControl
import com.hn.library.utils.HnLogUtils
import com.hn.library.writelog.HnWriteLogSDCard
import com.yuyin.live.R
import com.yuyin.live.biz.HnTurntableBiz
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.room.game.turntable.*
import com.yuyin.live.room.game.turntable.adapter.HnTurntableLightAdapter
import com.yuyin.live.room.game.turntable.adapter.HnTurntableLuxuryAdapter
import com.yuyin.live.room.game.turntable.model.HnTurntableInfoModel
import com.yuyin.live.room.game.turntable.model.HnTurntableIntroModel
import com.yuyin.live.room.game.turntable.model.HnTurntableResultModel
import java.lang.ref.WeakReference

/**
 * @Author: weijun
 * @Date: 2021/8/31 17:01
 * @Description: 豪华转盘
 */
class HnTurntableLuxuryFragment: HnViewPagerBaseFragment(),BaseRequestStateListener {

    private lateinit var rvEnergy:RecyclerView
    private lateinit var rvLight:RecyclerView
    private lateinit var tvEnergyCoin:TextView
    private lateinit var tvGotoBuy:ImageView
    private lateinit var ivDraw1:RelativeLayout
    private lateinit var ivDraw10:RelativeLayout
    private lateinit var ivDraw30:RelativeLayout

    private val mRoomId by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString("id","") ?: "" }

    private val mAdapter by lazy {
        HnTurntableLuxuryAdapter(false).apply {
            (0..4).forEach { _ ->
                addData(HnTurntableInfoModel.DBean.RewardListBean().apply {
                    setItem_type(HnTurntableLuxuryAdapter.TURNTABLE_NORMAL)
                    turntable_detail_id = "-999"
                })
            }
            addData(HnTurntableInfoModel.DBean.RewardListBean().apply {
                setItem_type(HnTurntableLuxuryAdapter.TURNTABLE_PROGRESS)
                turntable_detail_id = "-999"
            })
            (0..4).forEach { _ ->
                addData(HnTurntableInfoModel.DBean.RewardListBean().apply {
                    setItem_type(HnTurntableLuxuryAdapter.TURNTABLE_NORMAL)
                    turntable_detail_id = "-999"
                })
            }
        }
    }

    private val mLightAdapter by lazy {
        HnTurntableLightAdapter().apply {
            for (i in 0 until 11){
                addData(i)
            }
            setOnItemChildClickListener {
                onGiftLogoClickFun {
                    showParentDoing()
                    mBiz.turntableIntro(HnTurntableBiz.TURNTABLE_LUXURY)
                }
            }
        }
    }

    private val mBiz by lazy { HnTurntableBiz().apply { setListener(this@HnTurntableLuxuryFragment) } }

    private var mLastArrPosition = 0
    private var lastProgress = -1//上次更新进度的位置
    var isDrawing = false // 是否正在抽奖
    var ruleModel: HnTurntableInfoModel.DBean.RuleTextBean ?= null
    private val mHandler by lazy { MyHandler(this) }

    override fun getContentViewId(): Int = R.layout.fragment_turntable_luxury

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViewId(view)
        initRv()
        initListener()
        getData()
    }

//    private fun startRewardLogAnim(){
//        (parentFragment as HnNuggetDialog?)?.rewardLogList?.apply {
//            if (isNotEmpty()){
//                tvNotify.clearAnimation()
//                tvNotify.startAnimation(getTranslateAnimationTopOut {
//                    tvNotify.clearAnimation()
//                    tvNotify.startAnimation(getTranslateAnimationBottomIn {
//                        pos++
//                        updateMarqueeTv()
//                    })
//                })
//            }
//        }
//    }

    private fun showParentDoing(){
        (parentFragment as HnTurntableDialog?)?.showParentDoing {  }
    }

    private fun done(){
        (parentFragment as HnTurntableDialog?)?.done()
    }

    private fun initListener() {
        ivDraw1.onClick {
            takeIf { isDrawing } ?.run { return@onClick }
            (parentFragment as HnTurntableDialog?)?.apply {
                if (mCouponNum < 1 * 5){
                    tvGotoBuy.performClick()
                }else{
                    isDrawing = true
                    showParentDoing()
                    mBiz.startTurntable(1,HnTurntableBiz.TURNTABLE_LUXURY)
                }
            }
        }
        ivDraw10.onClick {
            takeIf { isDrawing } ?.run { return@onClick }
            (parentFragment as HnTurntableDialog?)?.apply {
                if (mCouponNum < 10 * 5){
                    tvGotoBuy.performClick()
                }else{
                    isDrawing = true
                    showParentDoing()
                    mBiz.startTurntable(10,HnTurntableBiz.TURNTABLE_LUXURY)
                }
            }
        }
        ivDraw30.onClick {
            takeIf { isDrawing } ?.run { return@onClick }
            (parentFragment as HnTurntableDialog?)?.apply {
                if (mCouponNum < 30 * 5){
                    tvGotoBuy.performClick()
                }else{
                    isDrawing = true
                    showParentDoing()
                    mBiz.startTurntable(30,HnTurntableBiz.TURNTABLE_LUXURY)
                }
            }
        }
    }

    private fun getData() {
        mBiz.getTurntableInfo(HnTurntableBiz.TURNTABLE_LUXURY)
    }

    private fun initRv() {
        rvEnergy.apply {
            itemAnimator?.let { it ->
                it.changeDuration = 0
                takeIf { it is SimpleItemAnimator } ?.run { (it as SimpleItemAnimator).supportsChangeAnimations = false }
            }
            layoutManager = GridLayoutManager(mActivity, 4).apply {
                spanSizeLookup = object :GridLayoutManager.SpanSizeLookup(){
                    override fun getSpanSize(position: Int): Int =
                            when {
                                position > mAdapter.data.size -> 1
                                HnTurntableLuxuryAdapter.TURNTABLE_PROGRESS == mAdapter.data[position].itemType -> 2
                                else -> 1
                            }
                }
            }
            adapter = mAdapter
        }

        rvLight.apply {
            itemAnimator?.let { it ->
                it.changeDuration = 0
                takeIf { it is SimpleItemAnimator } ?.run { (it as SimpleItemAnimator).supportsChangeAnimations = false }
            }
            layoutManager = GridLayoutManager(mActivity, 4).apply {
                spanSizeLookup = object :GridLayoutManager.SpanSizeLookup(){
                    override fun getSpanSize(position: Int): Int =
                            if (position == 5) 2 else 1
                }
            }
            adapter = mLightAdapter
        }
    }


    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.TurntableInfo == type){
            (obj as HnTurntableInfoModel?)?.d?.apply {
                mAdapter.data.clear()
                //奖池信息
                rewardList?.apply rewardList@{
                    mAdapter.addData(this@rewardList)
                    //进度信息
                    mAdapter.addData(5,HnTurntableInfoModel.DBean.RewardListBean(HnTurntableLuxuryAdapter.TURNTABLE_PROGRESS).run {
                        currentProgress = globalRewardCurrentTimes
                        maxProgress = globalRewardMaxTimes.toInt()
                        this
                    })
                    //我的抽奖券
                    oUserStatProfile?.apply {
                        HnUserControl.getInstance().userCoin = user_coin
                        (parentFragment as HnTurntableDialog?)?.mCouponNum = user_turntable_coupon_number.toInt()
                        updateUserCouponNum()
                    }
                    rule_text?.apply { ruleModel = this }

                    (parentFragment as HnTurntableDialog?)?.flg = notify

                    tvGotoBuy.onClick {
                        takeIf { singleCouponCoin.toInt() > 0 } ?.run {
                            HnTurntableBuyToolDialog
                                .getInstance(mRoomId,singleCouponCoin.toInt())
                                .apply {
                                    setListener {
                                        HnUserControl.getInstance().userCoin = it.user_coin
                                        (this@HnTurntableLuxuryFragment.parentFragment as HnTurntableDialog?)?.mCouponNum = it.turntable_coupon_number.toInt()
                                        updateUserCouponNum()
                                    }
                                    show(this@HnTurntableLuxuryFragment.childFragmentManager)
                                }
                        }
                    }
                }

            }
        }else if (mBiz.TurntableStart == type){
            (obj as HnTurntableResultModel?)?.d?.apply {
                //抽奖券信息
                (parentFragment as HnTurntableDialog?)?.mCouponNum = user_turntable_coupon_number.toInt()
                updateUserCouponNum()
                //更新进度条
                mAdapter.updateProgress(newGlobalTimes.toInt())
                //匹配转盘终点 停最后一个
                reward?.apply list@{
                    startTurntableAnim(this@list)
                }
            }
        }else if (mBiz.TurntableIntro == type){
            (obj as HnTurntableIntroModel?)?.d?.apply {
                HnTurntableEnergyIntroDialog.getInstance(HnTurntableBiz.TURNTABLE_LUXURY,text,list).show(childFragmentManager)
            }
        }
    }

    private var mMutableList: ArrayList<HnTurntableResultModel.DBean.RewardBean> = ArrayList()
    private val arr = arrayOf(0,1,2,3,6,10,9,8,7,4)
    private var lastStopPosition = 0
    private fun startTurntableAnim(mutableList: ArrayList<HnTurntableResultModel.DBean.RewardBean>) {
        if (mutableList.isEmpty()){
            isDrawing = false
            HnWriteLogSDCard.writeLog("豪华转盘","开始转盘 奖励列表为空：${mutableList.size}")
            return
        }
        val rewardBean = mutableList[mutableList.size - 1]
        if (rewardBean.index < 0){
            isDrawing = false
            HnWriteLogSDCard.writeLog("豪华转盘","开始转盘 index不能小于0：${rewardBean.index}")
            return
        }
        //匹配 user_turntable_extra_id 计算位置
        var adapterPosition = -1 //转盘动画结束后真实应该停留的adapter位置
        takeIf { mAdapter.data.size >= 11 && !TextUtils.isEmpty(rewardBean.user_turntable_extra_id) } ?.run {
            run outside@{
                mAdapter.data.forEachIndexed { index, bean ->
                    //user_turntable_extra_id:礼物碎片=-1，装饰碎片=-2，这两个时要判断数量
                    adapterPosition = if (rewardBean.index < 5){
                        rewardBean.index
                    }else{
                        rewardBean.index + 1
                    }
//                    if (rewardBean.user_turntable_extra_id == "-1" || rewardBean.user_turntable_extra_id == "-2"){
//                        if (rewardBean.user_turntable_extra_id == bean.turntable_detail_extra_id &&
//                                rewardBean.user_turntable_extra_number == bean.turntable_detail_extra_number.toInt()){
//                            adapterPosition = index
//                            return@outside
//                        }
//                    }else{
//                        if (rewardBean.user_turntable_extra_id == bean.turntable_detail_extra_id){
//                            adapterPosition = index
//                            return@outside
//                        }
//                    }
                }
            }
        }
        if (adapterPosition < 0){
            isDrawing = false
            HnWriteLogSDCard.writeLog("豪华转盘","开始转盘 没有匹配到列表中的奖励：index=${rewardBean.index}")
            return
        }
        //匹配真实的arr位置
        val realPosition = arr.indexOf(adapterPosition)
        if (realPosition < 0){
            isDrawing = false
            HnWriteLogSDCard.writeLog("豪华转盘","开始转盘 无法匹配到真实的arr位置：adapterPosition=$adapterPosition")
            return
        }

        if (lastStopPosition < 0){
            lastStopPosition = 0
        }
        val result = ((3 * 10 + realPosition) - lastStopPosition).toFloat()
        HnLogUtils.e("","豪华转盘 realPosition=$realPosition,lastStopPosition=$lastStopPosition,result=$result")
        ValueAnimator.ofFloat(0f,result).apply {
            repeatCount = 0
            duration = 3000
            interpolator = AccelerateDecelerateInterpolator()
//            interpolator = ChangeSpeedInterpolator()
            addUpdateListener { animation ->
                val value = (animation.animatedValue as Float).toInt()
                if (lastProgress == value) return@addUpdateListener
                mAdapter.apply {
                    updatePressState(arr[mLastArrPosition])
                    mLastArrPosition++
                    takeIf { mLastArrPosition >= arr.size } ?.run { mLastArrPosition = 0 }
                }
                lastProgress = value
            }
            addListener(object : Animator.AnimatorListener{
                override fun onAnimationStart(animation: Animator?) {}
                override fun onAnimationEnd(animation: Animator?) {

                    mMutableList.apply {
                        clear()
                        addAll(mutableList)
                    }

                    //先判断是否对准
                    var isCorrect = false //true：没对准
                    mAdapter.data.forEachIndexed rlb@{ index, rewardListBean ->
                        if (rewardListBean.isPress){
                            if (adapterPosition != index){
//                                (parentFragment as HnTurntableDialog?)?.dismissAllowingStateLoss()
//                                HnToastUtils.showBottomToast("出现了点小状况，请重试~")
                                HnWriteLogSDCard.writeLog("豪华转盘",
                                        "结束 位置不匹配：adapterPosition=$adapterPosition，index=$index，rewardBean = $rewardBean")

                                isCorrect = true
                                mHandler.sendMessageDelayed(
                                        Message.obtain().apply {
                                            arg1 = adapterPosition
                                            arg2 = realPosition
                                            what = MSG_UPDATE_POS
                                        },
                                        200
                                )

//                                mLastArrPosition = arr.indexOf(adapterPosition)
//                                if (mLastArrPosition < 0 || mLastArrPosition >= arr.size){
//                                    mLastArrPosition = 0
//                                }
//                                mAdapter.updatePressState(arr[mLastArrPosition])
                            }
                            return@rlb
                        }
                    }
                    //奖励弹窗
                    if (!isCorrect){
                        showRewardDialogAndReset(realPosition)
                    }
                }
                override fun onAnimationCancel(animation: Animator?) {}
                override fun onAnimationRepeat(animation: Animator?) {}
            })
            start()
        }
    }

    private fun showRewardDialogAndReset(realPosition:Int){
        if (!isAdded || isDetached) return
        //奖励弹窗
        lastProgress = 0
        lastStopPosition = realPosition
        isDrawing = false
        mMutableList.let {
            if (it.isNotEmpty()){
                if (it.size == 1){
                    HnTurntableRewardOnlyOneDialog.getInstance(it[0]).show(childFragmentManager)
                }else{
                    HnTurntableRewardDialog.getInstance(it).show(childFragmentManager)
                }
            }
        }
    }

    private fun updateUserCouponNum(){
        (parentFragment as HnTurntableDialog?)?.apply {
            tvEnergyCoin.text = "抽奖券：${mCouponNum}张"
            updateEnergyNum()
        }
    }

    fun updateLuxuryNum(){
        (parentFragment as HnTurntableDialog?)?.apply {
            tvEnergyCoin.text = "抽奖券：${mCouponNum}张"
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.TurntableStart == type){
            isDrawing = false
        }
        msg?.toast()
    }

    private fun initViewId(view: View) {
        view.apply {
            rvEnergy = findViewById(R.id.rvEnergy)
            rvLight = findViewById(R.id.rvLight)
            tvEnergyCoin = findViewById(R.id.tvEnergyCoin)
            tvGotoBuy = findViewById(R.id.tvGotoBuy)
            ivDraw1 = findViewById(R.id.ivDraw1)
            ivDraw10 = findViewById(R.id.ivDraw10)
            ivDraw30 = findViewById(R.id.ivDraw30)
        }
    }

    companion object{

        fun getInstance(): HnTurntableLuxuryFragment = HnTurntableLuxuryFragment()
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}

    @SuppressLint("HandlerLeak")
    private inner class MyHandler(fragment:HnTurntableLuxuryFragment) : Handler(){
        private val mReference: WeakReference<HnTurntableLuxuryFragment> = WeakReference(fragment)

        override fun handleMessage(msg: Message) {
            super.handleMessage(msg)
            msg?.let {
                mReference.get()?.apply {
                    if (MSG_UPDATE_POS == it.what){
                        HnWriteLogSDCard.writeLog("活力转盘",
                                "MSG_UPDATE_POS：arg1 adapterPosition=${it.arg1},arg2 当前奖励应该停留arr的位置=${it.arg2}"
                        )
                        mAdapter.apply {
                            updatePressState(arr[mLastArrPosition])
                            if (it.arg1 != arr[mLastArrPosition]) {
                                mHandler.sendMessageDelayed(
                                        Message.obtain().apply {
                                            arg1 = it.arg1
                                            arg2 = it.arg2
                                            what = MSG_UPDATE_POS
                                        },
                                        200
                                )
                                mLastArrPosition++
                                if (mLastArrPosition < 0 || mLastArrPosition >= arr.size){
                                    mLastArrPosition = 0
                                }
                            }else{
                                showRewardDialogAndReset(it.arg2)
                            }
                        }
                    }
                }
            }
        }
    }

    private val MSG_UPDATE_POS = 0x12
}