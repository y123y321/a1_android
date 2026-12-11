package com.yuyin.live.ui.user.dialog

import android.content.DialogInterface
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.getRotateAnimation

/**
 * @Author: weijun
 * @Date: 2021/9/6 15:51
 * @Description:
 */
class HnSignSuccessDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mScore by lazy { arguments?.getString(PARAM_SCORE,"") ?: "" }
    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<TextView>(R.id.tvScore).text = "${mScore}积分"
            findViewById<ImageView>(R.id.ivLight).apply {
                clearAnimation()
                startAnimation(getRotateAnimation())
            }
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        onSignSuccessListener?.onSuccess()
    }

    companion object{

        private const val PARAM_SCORE = "PARAM_SCORE"

        fun getInstance(score:String): HnSignSuccessDialog =
                HnSignSuccessDialog(
                        DialogBuilder()
                                .setWidth(184)
                                .setHeight(200)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_sign_success)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_SCORE,score)
                    }
                }
    }

    interface OnSignSuccessListener {
        fun onSuccess()
    }

    private var onSignSuccessListener: OnSignSuccessListener? = null
    fun setOnSignSuccessListener(onSignSuccessListener: OnSignSuccessListener): HnSignSuccessDialog {
        this.onSignSuccessListener = onSignSuccessListener
        return this
    }
}