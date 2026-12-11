package com.yuyin.live.widget

import android.content.Context
import android.util.AttributeSet
import com.google.android.material.appbar.CollapsingToolbarLayout

/**
 * @Author: weijun
 * @Date: 2022/1/12 10:55
 * @Description:
 */
class HnCollapsingToolbarLayout @JvmOverloads constructor(
        context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) :
        CollapsingToolbarLayout(context, attrs, defStyleAttr) {

    private var listener: OnScrimsListener? = null
    private var scrimsShownStatus: Boolean = false

    override fun setScrimsShown(shown: Boolean, animate: Boolean) {
        super.setScrimsShown(shown, true)
        if (scrimsShownStatus == shown) {
            return
        }
        scrimsShownStatus = shown
        listener?.onScrimsStateChange(this, scrimsShownStatus)
    }

    fun setOnScrimsListener(listener: OnScrimsListener?) {
        this.listener = listener
    }

    interface OnScrimsListener {
        fun onScrimsStateChange(layout: HnCollapsingToolbarLayout?, shown: Boolean)
    }
}