package com.yuyin.live.room.game.turntable

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.MotionEvent
import android.view.View
import android.widget.*
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.utils.HnServiceErrorUtil
import com.yuyin.live.R
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity
import com.yuyin.live.biz.HnTurntableBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.room.game.turntable.model.HnTurntableBuyResultModel
import java.lang.ref.WeakReference
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit

/**
 * @Author: weijun
 * @Date: 2021/8/11 19:15
 * @Description:
 */
class HnTurntableBuyToolDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mUnit by lazy { arguments?.getInt(PARAM_UNIT, 0) ?: 0 }
    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID, "") ?: "" }

    private lateinit var llRootView:LinearLayout
    private lateinit var rlNum:RelativeLayout
    private lateinit var ivSub:ImageView
    private lateinit var ivAdd:ImageView
    private lateinit var tvNumText:TextView
    private lateinit var tvPriceHint:TextView
    private lateinit var tvPriceCoin:TextView
    private lateinit var etInputNum:EditText
    private lateinit var tvBuy:TextView
    private lateinit var tvHaveCoin:TextView
    private lateinit var tvRecharge:TextView

    private var scheduledExecutor: ScheduledExecutorService? = null
    private val myHandler = MyHandler(this)
    private var currentNum = 10

    private val mBiz by lazy { HnTurntableBiz().apply { setListener(this@HnTurntableBuyToolDialog) } }

    override fun initView(rootView: View?) {
        rootView?.apply {
            llRootView = findViewById(R.id.llRootView)
            rlNum = findViewById(R.id.rlNum)
            ivSub = findViewById(R.id.ivSub)
            ivAdd = findViewById(R.id.ivAdd)
            tvNumText = findViewById(R.id.tvNumText)
            etInputNum = findViewById(R.id.etInputNum)
            tvPriceHint = findViewById(R.id.tvPriceHint)
            tvPriceCoin = findViewById(R.id.tvPriceCoin)
            tvBuy = findViewById(R.id.tvBuy)
            tvHaveCoin = findViewById(R.id.tvHaveCoin)
            tvRecharge = findViewById(R.id.tvRecharge)
            setNum()
            initListener()
            tvHaveCoin.text = "钻石余额：${HnUserControl.getInstance().userCoin}"
        }
    }

    private fun initListener() {
        tvRecharge.onClick { mActivity?.let { HnRechargeCoinActivity.luncher(it) } }
        ivSub.setOnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                updateAddOrSubtract(v.id)
            } else if (event.action == MotionEvent.ACTION_UP) {
                stopAddOrSubtract()
            }
            true
        }
        ivAdd.setOnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                updateAddOrSubtract(v.id)
            } else if (event.action == MotionEvent.ACTION_UP) {
                stopAddOrSubtract()
            }
            true
        }

        etInputNum.addTextChangedListener(object : TextWatcher {
            private var temp: CharSequence? = null

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                temp = s
            }

            override fun afterTextChanged(s: Editable?) {
                try {
                    temp?.let {
                        val editNum = it.toString().toInt()
                        when {
                            editNum > 1000 -> {
                                currentNum = 1000
                                etInputNum.setText("1000")
                                etInputNum.setSelection(4)
                            }
                            editNum < 0 -> {
                                currentNum = 0
                                etInputNum.setText("0")
                                etInputNum.setSelection(1)
                            }
                            else -> {
                                currentNum = editNum
                            }
                        }
                        tvPriceCoin.text = "${currentNum * mUnit}"
                    }
                } catch (e: Exception) {
                }
            }
        })

        tvBuy.onClick {
            if (mActivity == null || mActivity.isFinishing) {
                return@onClick
            }
            if (TextUtils.isEmpty(etInputNum.text.toString())){
                etInputNum.setText("0")
            }
            val num = etInputNum.text.toString().toInt()
            if (num <= 0){
                "至少要购买1个哦~".toast()
                return@onClick
            }
            if (num > 1000){
                "最多可购买1000个哦~".toast()
                return@onClick
            }
            if (HnUserControl.getInstance().userCoin.toInt() < tvPriceCoin.text.toString().toInt()){
//                HnNuggetNotEnoughDialog.getInstance(mIsLuck).show(childFragmentManager)
                CommDialog
                        .newInstance(mActivity)
                        .setTitleHint("余额不足")
                        .setContent("当前钻石不足，是否充值？")
                        .setLeftText("取消")
                        .setRightText("充值")
                        .setClickTwoListener(object : CommDialog.TwoSelDialog {
                            override fun leftClick() {}
                            override fun rightClick() {
                                mActivity?.let { it.startActivity(Intent(it,
                                    HnRechargeCoinActivity::class.java)) }
                            }
                        })
                        .show()
                return@onClick
            }
            showDoingAlchemical("", null)
            mBiz.buyTools(num, mRoomId)
        }
    }

    private var isFirstVisible = false
    override fun onResume() {
        super.onResume()
        if (!isFirstVisible) {
            isFirstVisible = true
            return
        }
        tvHaveCoin.text = "钻石余额：${HnUserControl.getInstance().userCoin}"
    }

    companion object{

        const val PARAM_UNIT = "PARAM_UNIT"
        private const val PARAM_ROOM_ID = "PARAM_ROOM_ID"

        fun getInstance(roomId: String, unit: Int): HnTurntableBuyToolDialog =
                HnTurntableBuyToolDialog(
                        DialogBuilder()
                                .setHeight(248)
                                .setWidth(260)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_turntable_buy_tool)

                ).apply {
                    arguments = Bundle().apply {
                        putInt(PARAM_UNIT, unit)
                        putString(PARAM_ROOM_ID, roomId)
                    }
                }
    }

    private fun updateAddOrSubtract(viewId: Int) {
        scheduledExecutor = Executors.newSingleThreadScheduledExecutor()
        scheduledExecutor?.scheduleWithFixedDelay({
            val msg = Message.obtain()
            msg.what = viewId
            myHandler.sendMessage(msg)
        }, 0, 100, TimeUnit.MILLISECONDS)
    }

    private fun stopAddOrSubtract() {
        if (scheduledExecutor != null) {
            scheduledExecutor?.shutdownNow()
            scheduledExecutor = null
        }
    }

    private fun setNum(){
        etInputNum.setText("$currentNum")
        tvPriceCoin.text = "${currentNum * mUnit}"
    }

    private class MyHandler(dialog: HnTurntableBuyToolDialog) : Handler() {
        val dialogWeakReference: WeakReference<HnTurntableBuyToolDialog> = WeakReference(dialog)
        override fun handleMessage(msg: Message) {
            val dialog = dialogWeakReference.get()
            when (msg.what) {
                R.id.ivSub -> {
                    dialog?.let {
                        it.currentNum -= 10
                        if (it.currentNum < 0) {
                            it.currentNum = 0
                            "至少要购买1个哦~".toast()
                            it.stopAddOrSubtract()
                        }
                        it.setNum()
                    }
                }
                R.id.ivAdd -> {
                    dialog?.let {
                        it.currentNum += 10
                        if (it.currentNum > 1000) {
                            it.currentNum = 1000
                            "最多可购买1000个哦~".toast()
                            it.stopAddOrSubtract()
                        }
                        it.setNum()
                    }
                }
            }
        }

    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.TurntableBuy == type){
            (obj as HnTurntableBuyResultModel?)?.d?.apply {
                mListener.invoke(this)
                dismissAllowingStateLoss()
            }
        }

    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
            CommDialog
                    .newInstance(mActivity)
                    .setTitleHint("余额不足")
                    .setContent(
                        HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                            code, msg, "当前钻石不足，是否充值？"
                        )
                    )
                    .setLeftText("取消")
                    .setRightText("充值")
                    .setClickTwoListener(object : CommDialog.TwoSelDialog {
                        override fun leftClick() {}
                        override fun rightClick() {
                            mActivity?.let { it.startActivity(Intent(it,
                                HnRechargeCoinActivity::class.java)) }
                        }
                    })
                    .show()
        }
        done()
        msg?.toast()
    }

    lateinit var mListener: (dBean: HnTurntableBuyResultModel.DBean) -> Unit
    fun setListener(listener: (dBean: HnTurntableBuyResultModel.DBean) -> Unit) {
        this.mListener = listener
    }
}
