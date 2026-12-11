package com.yuyin.live.ui.skill.dialog

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.yuyin.live.R
import com.yuyin.live.biz.HnNewMarketBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast

/**
 * @Author: weijun
 * @Date: 2021/12/14 15:38
 * @Description:
 */
class HnNewMarketOrderDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor() : super()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val MAX_COUNT = 50
    private lateinit var mTvNum: TextView
    private lateinit var mEdSign: EditText

    private val mSkillIcon by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_ICON, "") ?: ""
    }
    private val mSkillName by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_NAME, "") ?: ""
    }
    private val mSkillType by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_TYPE, "") ?: ""
    }
    private val mSkillUnit by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_UNIT, "") ?: ""
    }
    private val mSkillPrice by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_PRICE, "") ?: ""
    }
    private val mSkillId by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_ID, "") ?: ""
    }

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnNewMarketBiz().apply { setListener(this@HnNewMarketOrderDialog) } }

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.ivCancel).onClick { dismissAllowingStateLoss() }
            mTvNum = findViewById(R.id.mTvNum)
            mEdSign = findViewById(R.id.mEdSign)

            takeIf { mSkillIcon.isNotEmpty() }?.run { findViewById<FrescoImageView>(R.id.mIvHead).setControllerDefStatic(mSkillIcon) }
            findViewById<TextView>(R.id.tvSkillName).text = mSkillName
            findViewById<TextView>(R.id.tvSkillType).text = mSkillType
            findViewById<TextView>(R.id.tvSkillUnit).text = mSkillUnit
            findViewById<TextView>(R.id.tvCoinNum).text = mSkillPrice
            findViewById<TextView>(R.id.tvCoinName).text = HnAppConfigUtil.getDiamondName()

            initEditText()

            findViewById<TextView>(R.id.tvSure).onClick {
                mBiz.addNewMarketOrder(mSkillId, mEdSign.text?.toString())
                dismissAllowingStateLoss()
            }
        }
    }

    private fun initEditText() {
        mTvNum.text = "${mEdSign.text.toString().length}/$MAX_COUNT"
        mEdSign.addTextChangedListener(object : TextWatcher {
            private var temp: CharSequence? = null
            private var editStart = 0
            private var editEnd = 0
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                temp = s
            }

            override fun afterTextChanged(s: Editable) {
                editStart = mEdSign.selectionStart
                editEnd = mEdSign.selectionEnd
                temp?.let {
                    if (it.length <= MAX_COUNT) {
                        mTvNum.text = "${it.length}/$MAX_COUNT"
                    }
                    if (it.length > MAX_COUNT) {
                        try {
                            s.delete(editStart - 1, editEnd)
                            val tempSelection = editStart
                            mEdSign.text = s
                            mEdSign.setSelection(tempSelection)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }
        })
    }

    companion object {

        private const val PARAM_ICON = "PARAM_ICON"
        private const val PARAM_NAME = "PARAM_NAME"
        private const val PARAM_TYPE = "PARAM_TYPE"
        private const val PARAM_UNIT = "PARAM_UNIT"
        private const val PARAM_PRICE = "PARAM_PRICE"
        private const val PARAM_ID = "PARAM_ID"

        fun getInstance(
                skillId: String,
                skill_icon: String,
                skill_name: String,
                skill_type: String,
                skill_unit: String,
                skill_price: String, block: () -> Unit): HnNewMarketOrderDialog =
                HnNewMarketOrderDialog(
                        DialogBuilder()
                                .setHeight(480)
                                .setShowBottomEnable(true)
                                .setOutCancel(true)
                                .setResId(R.layout.dialog_new_market_order)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_ICON, skill_icon)
                        putString(PARAM_NAME, skill_name)
                        putString(PARAM_TYPE, skill_type)
                        putString(PARAM_UNIT, skill_unit)
                        putString(PARAM_PRICE, skill_price)
                        putString(PARAM_ID, skillId)
                    }
                    mOrderSuccess = block
                }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mBiz.NewMarketOrder == type) {
            dismissAllowingStateLoss()
            mOrderSuccess.invoke()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        msg?.toast()
    }

    lateinit var mOrderSuccess: () -> Unit
}