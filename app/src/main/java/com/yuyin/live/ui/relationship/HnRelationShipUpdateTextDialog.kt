package com.yuyin.live.ui.relationship

import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnRelationShipBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.hn.library.fresco.setControllerDefUrlNoPlace

/**
 * @Author: weijun
 * @Date: 2021/10/15 14:28
 * @Description:
 */
class HnRelationShipUpdateTextDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private val MAX_COUNT = 12
    private val mUserName by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_NAME,"")?.run {
            if (length > 6) substring(0,6)
            this
        } ?: ""
    }
    private val mUserHeader by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_HEADER,"") ?: "" }
    private val mText by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_TEXT,"") ?: "" }
    private val mBiz by lazy { HnRelationShipBiz().apply { setListener(this@HnRelationShipUpdateTextDialog) } }
    private val mId by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_ID, "") ?: "" }

    override fun initView(rootView: View?) {
        rootView?.apply {
            val mEdSign:EditText = findViewById(R.id.mEdSign)
            val mTvNum:TextView = findViewById(R.id.mTvNum)
            findViewById<ImageView>(R.id.ivBack)?.onClick { dismissAllowingStateLoss() }
            findViewById<FrescoImageView>(R.id.fivHeader1).setControllerDefUrlNoPlace(HnUserControl.getInstance().userAvatar)
            findViewById<FrescoImageView>(R.id.fivHeader2).setControllerDefUrlNoPlace(mUserHeader)
            findViewById<TextView>(R.id.tvHint).text = "修改与${mUserName}的关系宣言"

            if (mText.isNotEmpty()){
                mEdSign.setText(mText)
            }
            mTvNum.text = "${mEdSign.text.toString().length}/$MAX_COUNT"
            initEditListener(mEdSign, mTvNum)
            findViewById<TextView>(R.id.tvSure)?.onClick {
                try {
                    if (mEdSign.text == null || mEdSign.text.toString().trim().isEmpty()) {
                        "请输入关系宣言~".toast()
                        return@onClick
                    }
                    if (!TextUtils.isEmpty(mText) && mText == mEdSign.text.toString()) {
                        dismissAllowingStateLoss()
                        return@onClick
                    }
                    showDoing("", null)
                    mBiz.updateRelationShipText(mId, mEdSign.text.toString())
                } catch (e: Exception) {
                    dismissAllowingStateLoss()
                }
            }
        }
    }

    private fun initEditListener(mEdSign: EditText?, mTvNum: TextView?) {
        if (mEdSign == null || mTvNum == null) return
        mEdSign.addTextChangedListener(object : TextWatcher {
            private var temp: CharSequence? = null
            private var editStart = 0
            private var editEnd = 0
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) { temp = s }
            override fun afterTextChanged(s: Editable) {
                editStart = mEdSign.selectionStart
                editEnd = mEdSign.selectionEnd
                temp?.let { sequence ->
                    if (sequence.length <= MAX_COUNT) {
                        mTvNum.text = "${sequence.length}/$MAX_COUNT"
                    }
                    if (sequence.length > MAX_COUNT) {
                        try {
                            s.delete(editStart - 1, editEnd)
                            mEdSign.setText(s)
                            mEdSign.setSelection(editStart)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }
        })
    }

    companion object{

        private const val PARAM_HEADER = "PARAM_HEADER"
        private const val PARAM_NAME = "PARAM_NAME"
        private const val PARAM_TEXT = "PARAM_TEXT"
        private const val PARAM_ID = "PARAM_ID"

        fun getInstance(user_intimacy_id: String, userHeader: String, userName: String, text: String): HnRelationShipUpdateTextDialog =
                HnRelationShipUpdateTextDialog(
                        DialogBuilder()
                                .setWidth(295)
                                .setHeight(236)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_relationship_update_text)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_TEXT,text)
                        putString(PARAM_HEADER,userHeader)
                        putString(PARAM_NAME, userName)
                        putString(PARAM_ID, user_intimacy_id)
                    }
                }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.RelationShipText == type) {
            response?.let {
                listener.success(response)
            }
            (mActivity as HnUserHomeActivity?)?.updateRelationShipData()
            dismissAllowingStateLoss()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        msg?.toast()
    }

    interface OnUpdateSuccess {
        fun success(declaration: String)
    }

    private lateinit var listener: OnUpdateSuccess

    inner class Builder : OnUpdateSuccess {
        private lateinit var listenerVal: (declaration: String) -> Unit
        override fun success(declaration: String) {
            listenerVal.invoke(declaration)
        }

        fun successFun(listener: (declaration: String) -> Unit) {
            this.listenerVal = listener
        }
    }

    fun setListener(listener: Builder.() -> Unit): HnRelationShipUpdateTextDialog {
        this.listener = Builder().apply { listener() }
        return this
    }
}