package com.yuyin.live.room.game.turntable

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
import com.yuyin.live.R
import com.yuyin.live.biz.HnTurntableBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.room.game.turntable.model.HnTurntableExchangeResultModel
import com.yuyin.live.room.game.turntable.model.HnTurntableExchangeShopModel
import java.lang.ref.WeakReference
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit

/**
 * @Author: weijun
 * @Date: 2021/8/11 19:15
 * @Description:
 */
class HnTurntableExchangeDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mUserResult by lazy { arguments?.getInt(PARAM_USER_RESULT,0) ?: 0 } // 用户剩余碎片
    private val mUnit by lazy { arguments?.getInt(PARAM_UNIT,0) ?: 0 }
    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID,"") ?: "" }
    private val mIsGift by lazy { arguments?.getBoolean(PARAM_IS_GIFT,false) ?: false }
    private var model: HnTurntableExchangeShopModel.DBean.GiftPatchDataBean ?= null

    private lateinit var rlNum:RelativeLayout
    private lateinit var ivTitle:ImageView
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
    private var currentNum = 1

    private val mBiz by lazy { HnTurntableBiz().apply { setListener(this@HnTurntableExchangeDialog) } }

    override fun initView(rootView: View?) {
        model = arguments?.getParcelable(PARAM_MODEL)
        rootView?.apply {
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
            ivTitle = findViewById(R.id.ivTitle)

            if (mIsGift){
                ivTitle.setImageResource(R.drawable.icon_turntable_shop_title_gift)
                tvPriceCoin.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_turntable_exchange_small_gift,0,0,0)
                tvHaveCoin.text = "礼物碎片余额：$mUserResult"
            }else{
                ivTitle.setImageResource(R.drawable.icon_turntable_shop_title_coupon)
                tvPriceCoin.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_turntable_exchange_small_luxury,0,0,0)
                tvHaveCoin.text = "装饰碎片余额：$mUserResult"
            }

            setNum()
            initListener()
        }
    }

    private fun initListener() {
        tvRecharge.onClick {
            dismissAllowingStateLoss()
            mToOrnamentListener.invoke()
        }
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
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { temp = s }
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
                "至少要兑换1个哦~".toast()
                return@onClick
            }
            if (num > 1000){
                "最多可兑换1000个哦~".toast()
                return@onClick
            }
            if (mUserResult < tvPriceCoin.text.toString().toInt()){
                "碎片余额不足".toast()
                return@onClick
            }
            model?.let {
                showDoingAlchemical("",null)
                mBiz.turntableExchange(mIsGift,it.patch_id,num)
            }
        }
    }

    companion object{

        private const val PARAM_UNIT = "PARAM_UNIT"
        private const val PARAM_ROOM_ID = "PARAM_ROOM_ID"
        private const val PARAM_IS_GIFT = "PARAM_IS_GIFT"
        private const val PARAM_MODEL = "PARAM_MODEL"
        private const val PARAM_USER_RESULT = "PARAM_USER_RESULT" //用户碎片余额

        fun getInstance(
                roomId:String,
                unit: Int,
                isGift: Boolean,
                model: HnTurntableExchangeShopModel.DBean.GiftPatchDataBean,
                userResult:Int): HnTurntableExchangeDialog =
                HnTurntableExchangeDialog(
                        DialogBuilder()
                                .setHeight(248)
                                .setWidth(260)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_turntable_exchange)

                ).apply {
                    arguments = Bundle().apply {
                        putInt(PARAM_UNIT,unit)
                        putString(PARAM_ROOM_ID,roomId)
                        putBoolean(PARAM_IS_GIFT,isGift)
                        putParcelable(PARAM_MODEL,model)
                        putInt(PARAM_USER_RESULT,userResult)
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

    private class MyHandler(dialog: HnTurntableExchangeDialog) : Handler() {
        val dialogWeakReference: WeakReference<HnTurntableExchangeDialog> = WeakReference(dialog)
        override fun handleMessage(msg: Message) {
            val dialog = dialogWeakReference.get()
            when (msg.what) {
                R.id.ivSub -> {
                    dialog?.let {
                        it.currentNum -= 1
                        if (it.currentNum < 0) {
                            it.currentNum = 0
                            "至少要兑换1个哦~".toast()
                            it.stopAddOrSubtract()
                        }
                        it.setNum()
                    }
                }
                R.id.ivAdd -> {
                    dialog?.let {
                        it.currentNum += 1
                        if (it.currentNum > 1000) {
                            it.currentNum = 1000
                            "最多可兑换1000个哦~".toast()
                            it.stopAddOrSubtract()
                        }
                        it.setNum()
                    }
                }
            }
        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.TurntableExchangeResult == type){
            (obj as HnTurntableExchangeResultModel?)?.d?.apply {
                mListener.invoke(this)
                dismissAllowingStateLoss()
            }
        }

    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        msg?.toast()
    }

    lateinit var mListener: (dBean: HnTurntableExchangeResultModel.DBean) -> Unit
    fun setAfterExchangeListener(listener: (dBean: HnTurntableExchangeResultModel.DBean) -> Unit) {
        this.mListener = listener
    }

    lateinit var mToOrnamentListener: () -> Unit
    fun setToOrnamentListener(listener:() -> Unit){
        this.mToOrnamentListener = listener
    }
}