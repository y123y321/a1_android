package com.yuyin.live.ui.heartbeat.fragment

import android.annotation.SuppressLint
import android.view.View
import com.hn.library.utils.DateUtils
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnUiUtils
import com.reslibrarytwo.model.HnSkillOrderCenterModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnHeartBeatCallBiz
import com.yuyin.live.ui.heartbeat.dialog.HnHeartbeatAlertDialog
import com.yuyin.live.ui.heartbeat.dialog.HnHeartbeatRenewalDialog
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceActivity
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers
import kotlinx.android.synthetic.main.fragment_call_voice_normal.*
import java.util.concurrent.TimeUnit

/**
 * 创建日期：2022/3/28 10:02 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：心动通话-陪玩视角
 */
class HnCallVoiceNormalFragment : HnCallVoiceFragment() {

    override fun getCallStatusContentViewId() = R.layout.fragment_call_voice_normal

    override fun initCallViews(callContentView: View?) {}

    override fun initData() {

        mCallVoiceCountDownTime = mCallingTime.toLong()
        mLeaveCountDownTime = mAutoEndWaitingTime.toLong()

        skin(mReplaceLeaveBtn, mFinishLeaveBtn, mFlPrivateIv)

        if (isSuperOrder) {
            mLeaveText.setImageResource(R.drawable.icon_heartbeat_leave_text_super)
            mLeaveText2.setImageResource(R.drawable.icon_heartbeat_leave_text_super)
            mPrivateIv.setImageResource(R.drawable.icon_heartbeat_private_chat_text_super)
        } else {
            mLeaveText.setImageResource(R.drawable.icon_heartbeat_leave_text)
            mLeaveText2.setImageResource(R.drawable.icon_heartbeat_leave_text)
            mPrivateIv.setImageResource(R.drawable.icon_heartbeat_private_chat_text)
        }

        initListener()
        if (mPlayWithModel != null && mPlayWithModel.callVoiceStatus == HnHeartbeatCallVoiceActivity.CALL_DROPPED_STATUS) {
            onCallDropped()
        } else {
            calling()
        }
    }

    private fun calling() {
        //开始房间心跳
        startHeartBeat()

        //更新通话倒计时
        startCallCountDown()
    }


    private var mCallCountDown: Disposable? = null//和老板通话倒计时

    private var mLeaveCountDown: Disposable? = null//自动离开通话房间倒计时

    private var mCallVoiceCountDownTime = 0L//通话倒计时

    private var mLeaveCountDownTime = 0L//离开房间倒计时，默认15s


    private val mDataBiz by lazy(LazyThreadSafetyMode.NONE) {
        HnHeartBeatCallBiz(mActivity)
    }


    //关闭通话倒计时
    private fun stopCallCountDownObservable() {
        mCallCountDown?.dispose()
        mCallCountDown = null
    }

    //开启通话倒计时
    private fun startCallCountDown() {
        mCallCountDown?.dispose()
        mCallCountDown = Observable.interval(1, TimeUnit.SECONDS)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe {
                if (mCallVoiceCountDownTime == 0L) {
                    callEnd()
                }
                mCallVoiceCountDownTime--
                mTvCallTime.text = String.format(
                    HnUiUtils.getString(R.string.normal_call_voice_count_down),
                    DateUtils.secondToTimeDayWithoutText(mCallVoiceCountDownTime)
                )
            }
    }

    //关闭离开房间倒计时
    private fun stopLeaveCountDownObservable() {
        mLeaveCountDown?.dispose()
        mLeaveCountDown = null
    }

    //开启离开房间倒计时
    private fun startLeaveCountDown(total: Long, next: (it: Long) -> Unit, complete: () -> Unit) {
        stopLeaveCountDownObservable()
        mLeaveCountDown = Observable.intervalRange(1, total, 0, 1, TimeUnit.SECONDS)
            .observeOn(AndroidSchedulers.mainThread())
            .doOnNext { next(it) }
            .doOnComplete { complete() }
            .subscribe()
    }

    //初始化监听
    @SuppressLint("CheckResult")
    private fun initListener() {
        //通话被替换离开按钮
        mReplaceLeaveBtn.setOnClickListener {
            if (mActivity == null || mActivity.isFinishing) return@setOnClickListener
            mActivity.finish()
        }

        //服务正常结束离开按钮
        mFinishLeaveBtn.setOnClickListener {
            showHintDialog(
                HnUiUtils.getString(R.string.normal_leave_hint),
                HnUiUtils.getString(R.string.normal_determine_hint),
                HnUiUtils.getString(R.string.normal_cancel_hint)
            )
        }

        //通话出现问题，离开按钮
        mLeaveBtn.setOnClickListener {
            if (mActivity == null || mActivity.isFinishing) return@setOnClickListener
            mActivity.finish()
        }

        //通话出现问题，私信按钮
        mFlPrivateBtn.setOnClickListener {
            if (mActivity == null || mActivity.isFinishing) return@setOnClickListener
            goToChatPage()
        }
    }


    var mAlertDialog: HnHeartbeatAlertDialog? = null

    //展示达人温馨提示弹窗
    private fun showHintDialog(descriptionText: String, cancelText: String, confirmText: String) {
        mAlertDialog = HnHeartbeatAlertDialog.getInstance(descriptionText, cancelText, confirmText)
        mAlertDialog?.apply {
            setOnConfirmListener(object : HnHeartbeatAlertDialog.OnConfirmListener {
                override fun onConfirm() {
                }

                override fun onCancel() {
                    mActivity.finish()
                }

            })
        }
        mAlertDialog?.show(childFragmentManager, "hintDialog")
    }

    override fun onDestroy() {
        super.onDestroy()
        closeAlertDialog()
        closeAllCountDown()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        closeAlertDialog()
        closeAllCountDown()
    }

    override fun callEnd() {
        closeCallingDialog()
        mPlayWithModel.callVoiceStatus = HnHeartbeatCallVoiceActivity.CALL_END_STATUS;
        mGroupServiceFinishView.visibility = View.VISIBLE
        mGroupCallReplaceView.visibility = View.GONE
        mGroupErrorView.visibility = View.GONE

        showCallVoiceControlContainer(false)
        mTvCallTime.visibility = View.GONE

        startLeaveCountDown(mLeaveCountDownTime, {
            mTvLeaveCountDown.text = String.format("%ss", mLeaveCountDownTime - it)
        }, {
            closeAlertDialog();
            mActivity.finish()
        })

        stopHeartBeatObservable()
        stopCallCountDownObservable()
    }

    override fun onAgainConnectionSuccess(callBean: HnSkillOrderCenterModel.DBean.ListBean?) {
        super.onAgainConnectionSuccess(callBean)
        HnLogUtils.e("onConnectionSuccess" + callBean.toString())
        if (callBean != null && mPlayWithModel.callVoiceStatus == HnHeartbeatCallVoiceActivity.CALL_END_STATUS) {
            if (callBean.user_id == mPlayWithModel.user_id) {
                //重新修改订单号
                mOrderId = callBean.release_order_id
                mPlayWithModel.release_order_id = mOrderId
                mCallBiz.acceptOrder(mOrderId)
            }
        }
    }

    override fun onCallDropped() {
        closeCallingDialog()
        mGroupErrorView.visibility = View.VISIBLE
        mGroupServiceFinishView.visibility = View.GONE
        mGroupCallReplaceView.visibility = View.GONE

        showCallVoiceControlContainer(false)
        mTvCallTime.visibility = View.GONE

        closeAllCountDown()
    }

    override fun onCallReplace() {
        closeCallingDialog()
        logoutRoomAndDestroyZGEngine()
        mGroupCallReplaceView.visibility = View.VISIBLE
        mGroupServiceFinishView.visibility = View.GONE
        mGroupErrorView.visibility = View.GONE

        showCallVoiceControlContainer(false)
        mTvCallTime.visibility = View.GONE

        closeAllCountDown()
    }

    private var mRenewalDialog: HnHeartbeatRenewalDialog? = null

    override fun closeCallingDialog() {
        super.closeCallingDialog()
        closeDialogFragment(mRenewalDialog)
    }

    override fun onRenewalSuccess() {
        val minute = calculateMinute(mCallingTime.toLong())
        var timeStr = "";
        if (minute > 0) {
            timeStr = "${minute}分钟"
        }
        mRenewalDialog = HnHeartbeatRenewalDialog.getInstance(false, "", timeStr)
        mRenewalDialog!!.show(childFragmentManager)
        //添加时间
        mCallVoiceCountDownTime += mConfig.call_countdown.toLong()
        startCallCountDown()
    }

    override fun onHangUpSuccess() {
        super.onHangUpSuccess()
        closeAllCountDown()
        mActivity.finish()
    }


    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        super.requestSuccess(type, response, obj)
        if (activity == null || requireActivity().isFinishing || mCallBiz == null) {
            return
        }
        if (mCallBiz.HEARTBEAT_ACCEPT_ORDER.equals(type)) {
            //继续接单成功
            stopLeaveCountDownObservable()
            mCallVoiceController.destroyEngineAndCreate(mPlayWithModel.release_order_id)
            mCallVoiceController.showCallFragment()
        }
    }

    private fun closeAlertDialog() {
        if (mAlertDialog != null && mAlertDialog?.dialog != null && mAlertDialog!!.dialog!!.isShowing) {
            mAlertDialog!!.dismissAllowingStateLoss()
        }
    }

    /**
     * 关闭所有倒计时
     */
    private fun closeAllCountDown() {
        stopCallCountDownObservable()
        stopHeartBeatObservable()
        stopLeaveCountDownObservable()
    }

}