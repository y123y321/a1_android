package com.hn.library.ext

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.inputmethod.InputMethodManager
import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat

/**
 * @Author: weijun
 * @Date: 2021/4/22 12:25
 * @Description:
 */
fun Context.getResDrawable(@DrawableRes resId:Int) : Drawable? = ContextCompat.getDrawable(this,resId)
fun Context.getResColor(@ColorRes resId:Int) : Int = ContextCompat.getColor(this,resId)