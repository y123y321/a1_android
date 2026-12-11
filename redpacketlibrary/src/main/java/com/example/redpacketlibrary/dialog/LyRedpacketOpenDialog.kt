package com.example.redpacketlibrary.dialog

import android.animation.Animator
import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.FragmentManager
import androidx.core.content.ContextCompat
import androidx.appcompat.app.AppCompatDialogFragment
import android.view.Gravity
import android.view.View
import android.view.animation.AccelerateInterpolator
import android.view.animation.DecelerateInterpolator
import android.widget.*
import com.alibaba.android.arouter.launcher.ARouter
import com.coorchice.library.SuperTextView
import com.example.redpacketlibrary.R
import com.example.redpacketlibrary.activity.LyRedpacketDetailActivity
import com.example.redpacketlibrary.bean.LyOpenModel
import com.hn.library.config.LyRedpacketContents
import com.hn.library.base.BaseActivity
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.progressbar.progress.MagicProgressCircle
import com.hn.library.utils.HnDateUtils
import com.hn.library.utils.HnServiceErrorUtil
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnColorfulNicknameUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.lzy.okgo.OkGo
import com.reslibrarytwo.bean.HnEnterRoomRedpacketBean
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers
import java.util.concurrent.TimeUnit


class LyRedpacketOpenDialog : AppCompatDialogFragment() {
    private var mActivity: BaseActivity? = null

    private var mIvClickOpen: ImageView? = null
    private var mTvCountDown: SuperTextView? = null
    private var mRlRedpacket: RelativeLayout? = null
    private var mProgressCircle: MagicProgressCircle? = null
    private var mFlNoOpen: FrameLayout? = null
    private var mIvHead: FrescoImageView? = null
    private var mTvName: TextView? = null
    private var mTvContent: TextView? = null
    private var mTvLookDetail: TextView? = null
    private var mLlOpenHaveCoin: LinearLayout? = null
    private var mLlOpenNoCoin: LinearLayout? = null
    private var mTvHaveCoin: TextView? = null
    private var mTvCoinName1: TextView? = null
    private var mTvNoPermission: TextView? = null
    private var mProgressLoading: ProgressBar? = null

    private var mObservable: Disposable? = null
    private var mRedpacketId: String? = null

    private var mRedpacketBean: HnEnterRoomRedpacketBean.DataBean? = null

    companion object {
        private var sDialog: LyRedpacketOpenDialog? = null
        fun newInstance(bean: HnEnterRoomRedpacketBean.DataBean?): LyRedpacketOpenDialog? {
            val args = Bundle()
            if (sDialog == null) sDialog = LyRedpacketOpenDialog()
            args.putParcelable("bean", bean)
            sDialog!!.setArguments(args)
            return sDialog
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mActivity = activity as BaseActivity?
    }

    private fun initView(view: View) {
        mIvClickOpen = view.findViewById(R.id.mIvClickOpen)
        mProgressLoading = view.findViewById(R.id.mProgressLoading)
        mRlRedpacket = view.findViewById(R.id.mRlRedpacket)
        mTvCountDown = view.findViewById(R.id.mTvCountDown)
        mProgressCircle = view.findViewById(R.id.mProgressCircle)
        mFlNoOpen = view.findViewById(R.id.mFlNoOpen)
        mIvHead = view.findViewById(R.id.mIvHead)
        mTvName = view.findViewById(R.id.mTvName)
        mTvContent = view.findViewById(R.id.mTvContent)
        mTvLookDetail = view.findViewById(R.id.mTvLookDetail)
        mLlOpenHaveCoin = view.findViewById(R.id.mLlOpenHaveCoin)
        mTvHaveCoin = view.findViewById(R.id.mTvHaveCoin)
        mTvCoinName1 = view.findViewById(R.id.mTvCoinName1)
        mLlOpenNoCoin = view.findViewById(R.id.mLlOpenNoCoin)
        mTvNoPermission = view.findViewById(R.id.mTvNoPermission)
        view.findViewById<ImageView>(R.id.mIvClose).setOnClickListener { dialogDismiss() }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        mRedpacketBean = arguments?.getParcelable("bean")
        mRedpacketId = mRedpacketBean?.t_id;
        val view = View.inflate(mActivity, R.layout.dialog_redpack_open, null)
        initView(view)
        mTvCoinName1?.text = HnAppConfigUtil.getCoinName()
        mIvClickOpen?.setOnClickListener { openRedpacket() }
        mTvLookDetail?.setOnClickListener {
            LyRedpacketDetailActivity.luncher(mActivity!!, mRedpacketId!!,
                    mRedpacketBean!!.user_avatar,
                    mRedpacketBean!!.user_nickname,
                    mRedpacketBean!!.content)
            if (mLlOpenHaveCoin?.visibility == View.VISIBLE) {
                dialogDismiss()
            }
        }

        mRedpacketBean?.user_avatar?.let { mIvHead?.setControllerDefUrlNoPlace(it) }
        val nickname = mRedpacketBean?.userNameMaxLength.orEmpty()
        HnColorfulNicknameUtil.setNicknameInText(
                mTvName, "${nickname}的红包", nickname,
                mRedpacketBean?.user_colorful_nickname
        )
        mTvContent?.text = mRedpacketBean?.content;
        if (HnUserControl.getInstance().isMe(mRedpacketBean?.user_id)) {
            mTvLookDetail?.visibility = View.VISIBLE
        } else {
            mTvLookDetail?.visibility = View.INVISIBLE
        }
        if (LyRedpacketContents.Redpacket_Type_All == mRedpacketBean?.get_type) {
            if (mRedpacketBean?.residueTime == 0) {
                setCanOpenState()
            } else {
                mIvClickOpen?.visibility = View.GONE
                mTvCountDown?.visibility = View.VISIBLE
                mProgressCircle?.visibility = View.VISIBLE
                mTvCountDown?.text = "${HnDateUtils.getMinuteText(mRedpacketBean?.residueTime!!.toLong())}\n可抢"
                startObservable(mRedpacketBean?.residueTime!!)
            }

        } else {
            if (LyRedpacketContents.Open_Can == mRedpacketBean?.redpacketType) {
                setCanOpenState()
            } else if (LyRedpacketContents.Open_Sack == mRedpacketBean?.redpacketType) {
                mRlRedpacket?.setBackgroundResource(R.drawable.icon_redpacket_open)
                mFlNoOpen?.visibility = View.GONE
                mLlOpenNoCoin?.visibility = View.VISIBLE
                mTvName?.setTextColor(ContextCompat.getColor(mActivity!!, R.color.redpacket_open_text_color))
            } else {
                mRlRedpacket?.setBackgroundResource(R.drawable.icon_redpacket_not_open)
                mFlNoOpen?.visibility = View.GONE
                mTvContent?.visibility = View.GONE
                mTvNoPermission?.visibility = View.VISIBLE
                mTvNoPermission?.text = mRedpacketBean?.redpacketMsg
                if (LyRedpacketContents.Open_RepeatGet != mRedpacketBean?.redpacketType && LyRedpacketContents.Open_Sack != mRedpacketBean?.redpacketType) {
                    mTvLookDetail?.visibility = View.GONE
                }
                if (HnUserControl.getInstance().isMe(mRedpacketBean?.user_id)) {
                    mTvLookDetail?.visibility = View.VISIBLE
                }

            }

        }


        val dialog = mActivity?.let { Dialog(it, R.style.PXCenterDialog) }
        dialog!!.setContentView(view)
        dialog.setCanceledOnTouchOutside(false)
        val alertWindow = dialog.window
        alertWindow!!.setGravity(Gravity.CENTER)
        val params = alertWindow.attributes
        params.width = (mActivity?.getWindowManager()?.getDefaultDisplay()?.getWidth()!!);
//        params.height =HnDimenUtil.dp2px(mActivity, 480F)
        alertWindow.attributes = params
        return dialog
    }

    private fun setCanOpenState() {
        mIvClickOpen?.visibility = View.VISIBLE
        mTvCountDown?.visibility = View.GONE
        mProgressCircle?.visibility = View.GONE
    }

    /**
     * dialog消失
     */
    private fun dialogDismiss() {
        if (sDialog != null) {
            sDialog!!.dismissAllowingStateLoss()
            sDialog = null
        }
    }

    override fun dismiss() {
        super.dismiss()
        closeObservable()
    }

    override fun show(manager: FragmentManager, tag: String?) {
        try { //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss()
            super.show(manager, "redpackOpen")
        } catch (e: Exception) { //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace()
        }
    }

    /**
     *
     */
    @SuppressLint("ObjectAnimatorBinding")
    fun flipAnimatorXViewShow(type: String?, msg: String?) {
        val animator1 = ObjectAnimator.ofFloat(mRlRedpacket, "rotationY", 0f, 90f)
        val animator2 = ObjectAnimator.ofFloat(mRlRedpacket, "rotationY", -90f, 0f)
        animator1.setInterpolator(AccelerateInterpolator(2.0f))
        animator2.setInterpolator(DecelerateInterpolator(2.0f))
        animator1.addListener(object : Animator.AnimatorListener {
            override fun onAnimationRepeat(animation: Animator?) {
            }

            override fun onAnimationEnd(animation: Animator?) {
                animator2.setDuration(500).start()
                if (LyRedpacketContents.Open_Sack == type) {
                    mRlRedpacket?.setBackgroundResource(R.drawable.icon_redpacket_open)
                    mFlNoOpen?.visibility = View.GONE
                    mLlOpenNoCoin?.visibility = View.VISIBLE
                    mTvName?.setTextColor(ContextCompat.getColor(mActivity!!, R.color.redpacket_open_text_color))
                } else if (LyRedpacketContents.Open_Have == type) {
                    mRlRedpacket?.setBackgroundResource(R.drawable.icon_redpacket_open)
                    mFlNoOpen?.visibility = View.GONE
                    mLlOpenHaveCoin?.visibility = View.VISIBLE
                    mTvLookDetail?.visibility = View.VISIBLE
                    mTvName?.setTextColor(ContextCompat.getColor(mActivity!!, R.color.redpacket_open_text_color))
                } else {
                    mRlRedpacket?.setBackgroundResource(R.drawable.icon_redpacket_not_open)
                    mFlNoOpen?.visibility = View.GONE
                    mTvContent?.visibility = View.GONE
                    mTvNoPermission?.visibility = View.VISIBLE
                    mTvNoPermission?.text = msg
                    if (LyRedpacketContents.Open_RepeatGet != type && LyRedpacketContents.Open_Sack != type) {
                        mTvLookDetail?.visibility = View.GONE
                    }
                    if (HnUserControl.getInstance().isMe(mRedpacketBean?.user_id)) {
                        mTvLookDetail?.visibility = View.VISIBLE
                    }
                }
            }

            override fun onAnimationCancel(animation: Animator?) {
            }

            override fun onAnimationStart(animation: Animator?) {
            }
        })
        animator1.setDuration(500).start()
        if (mIvClickOpen != null) mIvClickOpen?.isEnabled = true
    }

    fun startObservable(time: Int = LyRedpacketContents.Redpacket_All_Time) {
        mObservable?.dispose()
        mObservable = Observable.interval(0L, 1L, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe { aLong: Long? ->
                    if (activity != null && mActivity != null) {
                        if ((time - aLong!!) <= 0) {
                            //取消
                            mProgressCircle?.percent = 1f
                            closeObservable()
                            setCanOpenState()
                        } else {
                            if (mTvCountDown?.visibility != View.VISIBLE) {
                                mIvClickOpen?.visibility = View.GONE
                                mProgressCircle?.visibility = View.VISIBLE
                                mTvCountDown?.visibility = View.VISIBLE
                            }
                            mProgressCircle?.percent = ((aLong + (LyRedpacketContents.Redpacket_All_Time - time)).toFloat() / LyRedpacketContents.Redpacket_All_Time).toFloat()
                            mTvCountDown?.text = "${HnDateUtils.getMinuteText((time - aLong))}\n可抢"
                        }
                    }
                }
    }

    /**
     * 关闭定时器
     */
    fun closeObservable() {
        if (mObservable != null) {
            mObservable?.dispose()
        }
    }

    private var mListener: OnNewRedpacketListener? = null

    interface OnNewRedpacketListener {
        fun newRedpacket(bean: LyOpenModel.DBean.NextRedEnvelopeBean?, type: String?, msg: String? = "", dataCount:Int? = 0)
    }

    fun setOnNewRedpacketListener(listener: OnNewRedpacketListener?): LyRedpacketOpenDialog? {
        mListener = listener
        return sDialog
    }

    private fun openRedpacket() {

        if (!HnUserControl.getInstance().isHavePhone) {
            showBindPhone()
            return
        }
        mIvClickOpen?.isEnabled = false
        mProgressLoading?.visibility = View.VISIBLE
        OkGo.post<LyOpenModel>(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_TAKE_REDPACKET))
                .params("t_id", mRedpacketId)
                .execute(object : JsonCallback<LyOpenModel?>() {
                    override fun onRequestSuccess(model: LyOpenModel?, response: String) {
                        if (mActivity == null) return
                        if (mProgressLoading != null) mProgressLoading?.visibility = View.GONE
                        if (model?.d == null) {
                            HnToastUtils.showToastShort(model?.m)
                            if (mIvClickOpen != null) mIvClickOpen?.isEnabled = true
                            return
                        }
                        if (mListener != null) {
                            mListener?.newRedpacket(model.d?.next_red_envelope, model.d?.state, model.d?.fall_msg,model.d?.dataCount)
                        }
                        if (LyRedpacketContents.Open_Have == model.d?.state) {
                            mTvHaveCoin?.text = "${model.d?.money}"
                        }
                        flipAnimatorXViewShow(model.d?.state, model.d?.fall_msg)

                    }

                    override fun onRequestFailure(errCode: Int, msg: String) {
                        if (mActivity == null) return
                        if (mIvClickOpen != null) mIvClickOpen?.isEnabled = true
                        if (mProgressLoading != null) mProgressLoading?.visibility = View.GONE
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == errCode) {
                            showBindPhone()
                        } else {
                            HnToastUtils.showToastShort(msg)
                        }
                    }
                })
    }

    fun showBindPhone() {
        CommDialog.newInstance(mActivity).setClickTwoListener(object : CommDialog.TwoSelDialog {
            override fun leftClick() {}
            override fun rightClick() {
                ARouter.getInstance().build("/main/HnBindPhoneActivity", "app").navigation()
            }
        }).setContent("领取红包需要绑定手机号哦").showDialog()
    }
}
