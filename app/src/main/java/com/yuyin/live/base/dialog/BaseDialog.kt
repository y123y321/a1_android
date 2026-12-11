package com.yuyin.live.base.dialog

import android.app.Activity
import android.app.Dialog
import android.content.ContextWrapper
import android.content.DialogInterface
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import com.hn.library.ext.dp2px
import com.hn.library.ext.screenWidth

/**
 * @Author: weijun
 * @Date: 2021/12/7 18:02
 * @Description:
 */
open class BaseDialog(activity: Activity, private val dialogBuilder: DialogBuilder, themeResId: Int = 0)
    : Dialog(activity, themeResId), DialogInterface.OnKeyListener {

    private var mRootView: View

    init {
        dialogBuilder.apply {
            window?.apply {
                attributes = attributes?.run {
                    width = if (mWidth <= 0) activity.screenWidth() - 2 * activity.dp2px(mMargin).toInt() else activity.dp2px(mWidth).toInt()
                    height = if (mHeight <= 0) WindowManager.LayoutParams.WRAP_CONTENT else activity.dp2px(mHeight).toInt()
                    gravity = if (mShowBottomEnable) Gravity.BOTTOM else Gravity.CENTER
                    dimAmount = mDimAbout
                    this
                }
            }
            setCanceledOnTouchOutside(mOutCancel)
            setContentView(View.inflate(context, resId, null).apply { mRootView = this })
        }
    }

    fun setCallBack(callBack: (view: View) -> Unit) {
        callBack.invoke(mRootView)
    }

    override fun onKey(dialog: DialogInterface?, keyCode: Int, event: KeyEvent?): Boolean {
        return keyCode == KeyEvent.KEYCODE_BACK && !dialogBuilder.mOutCancel
    }

    fun showDialog() {
        if (!isShowing) {
            try {
                val context = (context as ContextWrapper).baseContext
                if (context != null) {
                    show()
                }
            } catch (e: Exception) {
            }
        }
    }

    fun dismissDialog() {
        if (isShowing) {
            dismiss()
        }
    }
}