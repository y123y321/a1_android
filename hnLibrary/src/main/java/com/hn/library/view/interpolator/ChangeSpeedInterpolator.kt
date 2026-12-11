package com.hn.library.view.interpolator

import android.view.animation.Interpolator
import kotlin.math.cos
import kotlin.math.sin

/**
 * @Author: weijun
 * @Date: 2021/8/31 18:41
 * @Description:
 */
class ChangeSpeedInterpolator : Interpolator {

    //input：动画每一次播放过程中的时间比例值，是0-1之间的值
    override fun getInterpolation(input: Float): Float {
        return if (input <= 0.5) {
            ((sin(Math.PI * input)) / 2).toFloat()
        } else {
            ((2 - sin(Math.PI * input)) / 2).toFloat()
        }
    }
}