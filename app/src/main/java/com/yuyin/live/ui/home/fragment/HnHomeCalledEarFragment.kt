package com.yuyin.live.ui.home.fragment

import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseFragment
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.svga.loadSVGAFromAssets
import com.hn.library.utils.DateUtils
import com.hn.library.utils.HnLogUtils
import com.hn.library.view.swipecards.CardLayoutManager
import com.hn.library.view.swipecards.CardSetting
import com.hn.library.view.swipecards.CardTouchHelperCallback
import com.hn.library.view.swipecards.OnSwipeCardListener
import com.hn.library.view.swipecards.utils.ReItemTouchHelper
import com.opensource.svgaplayer.SVGAImageView
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.bean.HnChatFriendMsgBean
import com.reslibrarytwo.model.HnNowCallEarUserGetModel
import com.yuyin.live.R
import com.yuyin.live.ui.chat.activity.HnChatActivity
import com.yuyin.live.ui.home.EarCallUtil
import com.yuyin.live.ui.home.activity.HnHomeNowCallEarActivity
import com.yuyin.live.ui.home.adapter.HnHomeNowCallEarUserCardAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.yuyin.live.ui.skill.dialog.nowcall.HnSkillNowCallTimeOutDialog
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.hn.library.ext.yes

/**
 * @Author: weijun
 * @Date: 2021/6/23 11:53
 * @Description: 已经召唤到了达人
 */
class HnHomeCalledEarFragment :BaseFragment(),BaseRequestStateListener{

    private lateinit var tvTimeCount:TextView
    private lateinit var tvHeadText:TextView
    private lateinit var rvUserCard:RecyclerView
    private lateinit var mSVGAAnim:SVGAImageView

    private var mHelperCallback: CardTouchHelperCallback<HnNowCallEarUserGetModel>?= null
    private var mReItemTouchHelper: ReItemTouchHelper ?= null
    private val mCardSetting by lazy {
        CardSetting(true).apply {
            setBothDistance(18)
            setSwipeListener(object : OnSwipeCardListener<HnNowCallEarUserGetModel> {
                override fun onSwiping(viewHolder: RecyclerView.ViewHolder?, dx: Float, dy: Float, direction: Int) {
                    if (mActivity == null || mActivity.isFinishing) return

                }

                override fun onSwipedOut(viewHolder: RecyclerView.ViewHolder?, t: HnNowCallEarUserGetModel?, direction: Int) {
                    if (mActivity == null || mActivity.isFinishing) return
                    stopVoicePlay()
                }

                override fun onSwipedClear() {
                    if (mActivity == null || mActivity.isFinishing) return

                }
            })
        }
    }

    private val mCardAdapter by lazy {
        HnHomeNowCallEarUserCardAdapter().apply {
            setOnItemChildClickListener { adapter, view, position ->
                (position < adapter.data.size && mActivity != null).yes {
                    when (view.id){
                        R.id.tvPick -> {
                            (adapter.data[position] as HnNowCallEarUserGetModel).apply {
                                if (!TextUtils.isEmpty((mActivity as HnHomeNowCallEarActivity).releaseOrderId)) {
                                    mSkillBiz.confirmAcceptOrderUser((mActivity as HnHomeNowCallEarActivity).releaseOrderId, user_id, this)
                                }
                            }
                        }
                        else -> {}
                    }
                }
            }
        }
    }

    private val mSkillBiz by lazy { HnSkillBiz(mActivity).apply { setListener(this@HnHomeCalledEarFragment) } }

    override fun getContentViewId(): Int = R.layout.fragment_home_called_ear

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tvTimeCount = view.findViewById(R.id.tvTimeCount)
        tvHeadText = view.findViewById(R.id.tvHeadText)
        rvUserCard = view.findViewById(R.id.rvUserCard)
        mSVGAAnim = view.findViewById(R.id.mSVGAAnim)

        loadSVGAFromAssets(mSVGAAnim, "svga_ear_call_star.svga", complete = {
            mSVGAAnim.visible(true)
            mSVGAAnim.stepToFrame(0, true)
        })
        initRv()
    }

    private fun initRv() {
        rvUserCard.apply {
            mHelperCallback = CardTouchHelperCallback(this, mCardAdapter.data, mCardSetting)
            mReItemTouchHelper = ReItemTouchHelper(mHelperCallback)
            layoutManager = CardLayoutManager(mReItemTouchHelper!!, mCardSetting)
            adapter = mCardAdapter
        }
    }

    private fun stopVoicePlay() {
        mCardAdapter.setPlayingStop()
        MediaManager.pause()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        MediaManager.release()
    }

    fun addRvData(model: HnNowCallEarUserGetModel, should_time_count: Boolean = false, time: Long = 0){
//        (0..6).forEach {
//            mCardAdapter.addData(HnNowCallEarUserGetModel().apply {
//                user_avatar = ""
//                user_nickname = "$it$it$it$it$it"
//                user_constellation = "asda"
//                technician_voice_duration = "36"
//            })
//        }
        mCardAdapter.addData(model)
        mCardSetting.setIsCanSwipeOutDirection(mCardAdapter.data.size > 1)
        tvHeadText.text = "已召唤到${mCardAdapter.data.size}个达人"
        //已有用户抢单
        EarCallUtil.listener?.onCallingHaveOrder(mCardAdapter.data.size)
        //派单中的流程结束，再开始选人倒计时
        //(should_time_count && time > 0).yes { startUserConfirmTime(time) }
    }

    fun havePigOrderReceiving():Boolean = mCardAdapter.data.isNotEmpty()

    fun clearAllData(){
        mCardAdapter.apply {
            data.clear()
            notifyDataSetChanged()
        }
    }

    fun updateTimeCountText(str: String){
        if (isAdded && !isDetached && !isHidden){
            tvTimeCount.text = str
        }
    }

    fun startUserConfirmTime(time: Long){
        mActivity?.let {
            EarCallUtil.startCountDown(time, {
                tvTimeCount.text = "倒计时${DateUtils.secondToTime(time - it)}"
                EarCallUtil.listener?.onCalledCountDown(time, it)
            }, {
                tvTimeCount.text = "已结束"
                HnLogUtils.e("一键召唤达人：HnHomeCalledEarFragment状态：isAdded=$isAdded，isDetached=$isDetached")

                EarCallUtil.listener?.onCalledComplete()
            })
        }
    }

    fun showTimeEndDialog(){
        if (isAdded && !isDetached){
            HnSkillNowCallTimeOutDialog
                    .newInstance("达人已经等很久啦，下次别放鸽子了哦~")
                    .setOnTimeOutListener { (mActivity as HnHomeNowCallEarActivity).killMySelf(true) }
                    .show(childFragmentManager, "")
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mCardAdapter.setPlayingStop()
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun initData() {}
    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity.done()
        if (mSkillBiz.SkillAcceptOrderUser == type){
            (obj as HnNowCallEarUserGetModel?)?.apply {
                mActivity?.let { act ->
                    HnChatActivity.luncher(act, HnChatFriendMsgBean(user_id, user_avatar, user_nickname), false)
                    (act as HnHomeNowCallEarActivity?)?.killMySelf(true)
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity.done()
        msg?.toast()
    }
}