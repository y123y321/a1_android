package com.hn.library.ext

import android.app.Activity
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.*

/**
 * @Author: weijun
 * @Date: 2021/9/18 14:10
 * @Description:
 */
/* 获取传参 */
inline fun <reified T : Any> Activity.intent(
        key: String,
        crossinline defaultValue: () -> T
) = lazy(LazyThreadSafetyMode.NONE) {
    val value = intent?.extras?.get(key)
    if (value is T) value else defaultValue()
}

inline fun <reified T : Any> Activity.intent(
        key: String
) = lazy(LazyThreadSafetyMode.NONE) {
    intent?.extras?.get(key)
}

/* 跳转 */
inline fun <reified T : Activity> Context.startActivity() {
    val intent = Intent(this, T::class.java)
    startActivity(intent)
}

inline fun <reified T : Activity> Context.startActivity(vararg params: Pair<String, Any>) {
    startActivity<T> {
        params
    }
}

inline fun <reified T : Any> Context.startActivity(params: () -> Array<out Pair<String, Any>>) {
    startActivity(makeIntent(this, T::class.java, params))
}

inline fun makeIntent(
        context: Context,
        targetClass: Class<*>,
        params: () -> Array<out Pair<String, Any>>
): Intent = with(Intent(context, targetClass)) {
    params().forEach {
        makeParams(it)
    }
    this
}

inline fun makeIntent(
        params: () -> Array<out Pair<String, Any>>
): Intent = with(Intent()) {
    params().forEach {
        makeParams(it)
    }
    this
}

fun Intent.makeParams(it: Pair<String, Any>) {
    val value = it.second
    // from anko
    when (value) {
        is Int -> putExtra(it.first, value)
        is Long -> putExtra(it.first, value)
        is CharSequence -> putExtra(it.first, value)
        is String -> putExtra(it.first, value)
        is Float -> putExtra(it.first, value)
        is Double -> putExtra(it.first, value)
        is Char -> putExtra(it.first, value)
        is Short -> putExtra(it.first, value)
        is Boolean -> putExtra(it.first, value)
        is java.io.Serializable -> putExtra(it.first, value)
        is Bundle -> putExtra(it.first, value)
        is Parcelable -> putExtra(it.first, value)
        is Array<*> -> when {
            value.isArrayOf<CharSequence>() -> putExtra(it.first, value)
            value.isArrayOf<String>() -> putExtra(it.first, value)
            value.isArrayOf<Parcelable>() -> putExtra(it.first, value)
            else -> throw IllegalArgumentException("Intent extra ${it.first} has wrong type ${value.javaClass.name}")
        }
        is IntArray -> putExtra(it.first, value)
        is LongArray -> putExtra(it.first, value)
        is FloatArray -> putExtra(it.first, value)
        is DoubleArray -> putExtra(it.first, value)
        is CharArray -> putExtra(it.first, value)
        is ShortArray -> putExtra(it.first, value)
        is BooleanArray -> putExtra(it.first, value)
        else -> throw IllegalArgumentException("Intent extra ${it.first} has wrong type ${value.javaClass.name}")
    }
}

fun Activity.vibrate(seconds:Long,amplitude:Int = 125){
    (getSystemService(Service.VIBRATOR_SERVICE) as Vibrator?)?.apply {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrate(VibrationEffect.createOneShot(seconds, amplitude))
        }else{
            vibrate(seconds)
        }
    }
}