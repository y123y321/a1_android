package com.yuyin.live.room.game.nugget

import android.graphics.Color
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
import com.yuyin.live.R
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity
import com.yuyin.live.biz.HnNuggetBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.getResColor
import com.hn.library.ext.onClick
import com.hn.library.ext.setResBackground
import com.hn.library.ext.toast
import com.yuyin.live.room.game.nugget.model.HnNuggetBuyModel
import java.lang.ref.WeakReference
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit

/**
 * @Author: weijun
 * @Date: 2021/8/11 19:15
 * @Description:
 */
class HnNuggetBuyToolDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mIsLuck by lazy { arguments?.getBoolean(PARAM_TYPE_IS_LUCK, false) ?: false }
    private val mIsGold by lazy { arguments?.getBoolean(PARAM_IS_BUY_GOLD, false) ?: false }
    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID, "") ?: "" }
    private val mUnit by lazy { arguments?.getInt(PARAM_UNIT, 0) ?: 0 }

    private lateinit var llRootView: LinearLayout
    private lateinit var ivTitle: ImageView
    private lateinit var rlNum: RelativeLayout
    private lateinit var ivSub: ImageView
    private lateinit var ivAdd: ImageView
    private lateinit var tvNumText: TextView
    private lateinit var tvPriceHint: TextView
    private lateinit var tvPriceCoin: TextView
    private lateinit var etInputNum: EditText
    private lateinit var rlBuyBtn: RelativeLayout
    private lateinit var ivBuyTool: ImageView
    private var tvHaveCoin: TextView? = null
    private lateinit var tvRecharge: TextView

    private var scheduledExecutor: ScheduledExecutorService? = null
    private val myHandler = MyHandler(this)
    private var currentNum = 10

    private val mBiz by lazy { HnNuggetBiz().apply { setListener(this@HnNuggetBuyToolDialog) } }

    override fun initView(rootView: View?) {
        rootView?.apply {
            llRootView = findViewById(R.id.llRootView)
            ivTitle = findViewById(R.id.ivTitle)
            rlNum = findViewById(R.id.rlNum)
            ivSub = findViewById(R.id.ivSub)
            ivAdd = findViewById(R.id.ivAdd)
            tvNumText = findViewById(R.id.tvNumText)
            etInputNum = findViewById(R.id.etInputNum)
            tvPriceHint = findViewById(R.id.tvPriceHint)
            tvPriceCoin = findViewById(R.id.tvPriceCoin)
            rlBuyBtn = findViewById(R.id.rlBuyBtn)
            ivBuyTool = findViewById(R.id.ivBuyTool)
            tvHaveCoin = findViewById(R.id.tvHaveCoin)
            tvRecharge = findViewById(R.id.tvRecharge)
            setNum()
            initUI()
            initListener()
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

        rlBuyBtn.onClick {
            if (mActivity == null || mActivity.isFinishing) {
                return@onClick
            }
            if (TextUtils.isEmpty(etInputNum.text.toString())) {
                etInputNum.setText("0")
            }
            val num = etInputNum.text.toString().toInt()
            if (num <= 0) {
                "至少要购买1个哦~".toast()
                return@onClick
            }
            if (num > 1000) {
                "最多可购买1000个哦~".toast()
                return@onClick
            }
            if (HnUserControl.getInstance().userCoin.toInt() < tvPriceCoin.text.toString().toInt()) {
                HnNuggetNotEnoughDialog.getInstance(mIsLuck).show(childFragmentManager)
                return@onClick
            }
            showDoingNugget("", null)
            mBiz.buyTools(mIsGold, mRoomId, "$num")
        }
    }

    private fun initUI() {
        if (mIsLuck) {
           /* llRootView.setResBackground(R.drawable.icon_nugget_buy_tool_luck)
            rlNum.setResBackground(R.drawable.icon_nugget_luck_num_bg)
            ivSub.setImageResource(R.drawable.icon_nugget_luck_sub)
            ivAdd.setImageResource(R.drawable.icon_nugget_luck_add)
            mActivity?.let {
                tvNumText.setTextColor(it.getResColor(R.color.color_nugget_luck_text))
                tvPriceHint.setTextColor(it.getResColor(R.color.color_nugget_luck_text))
                tvHaveCoin?.setTextColor(Color.parseColor("#7FF5D7AF"))
                etInputNum.setTextColor(it.getResColor(R.color.color_nugget_luck_text_input))
                tvPriceCoin.setTextColor(it.getResColor(R.color.color_nugget_luck_text_coin))
                tvRecharge.setTextColor(it.getResColor(R.color.color_nugget_luck_text_input))
            }
            rlBuyBtn.setResBackground(R.drawable.icon_nugget_buy_btn_luck)
            if (mIsGold) {
                ivTitle.setImageResource(R.drawable.icon_nugget_buy_luck_title_gold)
                ivBuyTool.setImageResource(R.drawable.icon_nugget_luck_tool_gold)
            } else {
                ivTitle.setImageResource(R.drawable.icon_nugget_buy_luck_title_silver)
                ivBuyTool.setImageResource(R.drawable.icon_nugget_luck_tool_silver)
            }*/
            llRootView.setResBackground(R.drawable.icon_nugget_buy_tool_dream)
            rlNum.setResBackground(R.drawable.icon_nugget_dream_num_bg)
            ivSub.setImageResource(R.drawable.icon_nugget_dream_sub)
            ivAdd.setImageResource(R.drawable.icon_nugget_dream_add)
            mActivity?.let {
                tvNumText.setTextColor(it.getResColor(R.color.color_nugget_dream_text))
                tvPriceHint.setTextColor(it.getResColor(R.color.color_nugget_dream_text))
                tvHaveCoin?.setTextColor(Color.parseColor("#7FAFDAF5"))
                etInputNum.setTextColor(it.getResColor(R.color.color_nugget_dream_text_input))
                tvPriceCoin.setTextColor(it.getResColor(R.color.color_nugget_dream_text_coin))
                tvRecharge.setTextColor(it.getResColor(R.color.color_nugget_dream_text_input))
            }
            rlBuyBtn.setResBackground(R.drawable.icon_nugget_buy_btn_dream)
            if (mIsGold) {
                ivTitle.setImageResource(R.drawable.icon_nugget_buy_dream_title_gold)
                ivBuyTool.setImageResource(R.drawable.icon_nugget_luck_tool_gold)
            } else {
                ivTitle.setImageResource(R.drawable.icon_nugget_buy_dream_title_silver)
                ivBuyTool.setImageResource(R.drawable.icon_nugget_luck_tool_silver)
            }
        } else {
            llRootView.setResBackground(R.drawable.icon_nugget_buy_tool_dream)
            rlNum.setResBackground(R.drawable.icon_nugget_dream_num_bg)
            ivSub.setImageResource(R.drawable.icon_nugget_dream_sub)
            ivAdd.setImageResource(R.drawable.icon_nugget_dream_add)
            mActivity?.let {
                tvNumText.setTextColor(it.getResColor(R.color.color_nugget_dream_text))
                tvPriceHint.setTextColor(it.getResColor(R.color.color_nugget_dream_text))
                tvHaveCoin?.setTextColor(Color.parseColor("#7FAFDAF5"))
                etInputNum.setTextColor(it.getResColor(R.color.color_nugget_dream_text_input))
                tvPriceCoin.setTextColor(it.getResColor(R.color.color_nugget_dream_text_coin))
                tvRecharge.setTextColor(it.getResColor(R.color.color_nugget_dream_text_input))
            }
            rlBuyBtn.setResBackground(R.drawable.icon_nugget_buy_btn_dream)
            if (mIsGold) {
                ivTitle.setImageResource(R.drawable.icon_nugget_buy_dream_title_gold)
                ivBuyTool.setImageResource(R.drawable.icon_nugget_luck_tool_gold)
            } else {
                ivTitle.setImageResource(R.drawable.icon_nugget_buy_dream_title_silver)
                ivBuyTool.setImageResource(R.drawable.icon_nugget_luck_tool_silver)
            }
        }

    }

    override fun onResume() {
        super.onResume()
        if (tvHaveCoin != null)
            tvHaveCoin?.text = "钻石余额：${HnUserControl.getInstance().userCoin}"
    }

    companion object {

        const val PARAM_TYPE_IS_LUCK = "PARAM_TYPE_IS_LUCK"//true:许愿瓶
        const val PARAM_IS_BUY_GOLD = "PARAM_IS_BUY_GOLD"//true:买金色道具
        const val PARAM_ROOM_ID = "PARAM_ROOM_ID"
        const val PARAM_UNIT = "PARAM_UNIT"

        fun getInstance(isLuck: Boolean, isGold: Boolean, roomId: String, unit: Int): HnNuggetBuyToolDialog =
                HnNuggetBuyToolDialog(
                        DialogBuilder()
                                .setHeight(305)
                                .setWidth(312)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_nugget_buy_tool)

                ).apply {
                    arguments = Bundle().apply {
                        putBoolean(PARAM_TYPE_IS_LUCK, isLuck)
                        putBoolean(PARAM_IS_BUY_GOLD, isGold)
                        putString(PARAM_ROOM_ID, roomId)
                        putInt(PARAM_UNIT, unit)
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

    private fun setNum() {
        etInputNum.setText("$currentNum")
        tvPriceCoin.text = "${currentNum * mUnit}"
    }

    private class MyHandler(dialog: HnNuggetBuyToolDialog) : Handler() {
        val dialogWeakReference: WeakReference<HnNuggetBuyToolDialog> = WeakReference(dialog)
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
        if (mBiz.NuggetBuy == type) {
            (obj as HnNuggetBuyModel?)?.d?.apply {
                onBuySuccessListener?.afterBuy(this)
                dismissAllowingStateLoss()
            }
        }

    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        msg?.toast()
    }

    private var onBuySuccessListener: OnBuySuccessListener? = null

    fun setOnBuySuccessListener(onBuySuccessListener: OnBuySuccessListener): HnNuggetBuyToolDialog {
        this.onBuySuccessListener = onBuySuccessListener
        return this
    }

    interface OnBuySuccessListener {
        fun afterBuy(dBean: HnNuggetBuyModel.DBean)
    }
}