package com.hn.library.ext

import androidx.recyclerview.widget.RecyclerView
import java.lang.Exception

/**
 * @Author: weijun
 * @Date: 2021/10/14 16:56
 * @Description:
 */
fun RecyclerView.setMaxFlingVelocity(velocity: Int) {
    try {
        val field = javaClass.getDeclaredField("mMaxFlingVelocity")
                .apply { isAccessible = true }
        field.set(this, velocity)
    }catch (e: Exception){}
}