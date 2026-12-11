package com.hn.library.ext

import android.view.View
import android.view.animation.*

/**
 * @Author: weijun
 * @Date: 2021/9/8 16:11
 * @Description:
 */
fun getRotateAnimation(time: Long = 5000, i: Interpolator = LinearInterpolator()): RotateAnimation =
        RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f).apply {
            duration = time
            repeatCount = Animation.INFINITE
            interpolator = i
            fillAfter = true
        }

fun View.fadeIn(startAlpha: Float = 0f, endAlpha: Float = 1f, duration: Long = 400) {
    if (visibility == View.VISIBLE) {
        return
    }
    invisible(true)
    startAnimation(AlphaAnimation(startAlpha, endAlpha).apply aa@{ this@aa.duration = duration })
    isEnabled = true
}

fun View.fadeOut(startAlpha: Float = 1f, endAlpha: Float = 0f, duration: Long = 400) {
    if (visibility != View.VISIBLE) {
        return
    }
    isEnabled = false
    startAnimation(AlphaAnimation(startAlpha, endAlpha).apply aa@{ this@aa.duration = duration })
    invisible(false)
}