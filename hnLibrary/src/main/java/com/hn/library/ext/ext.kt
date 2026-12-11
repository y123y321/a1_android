package com.hn.library.ext

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Rect
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Parcelable
import android.text.TextUtils
import android.util.DisplayMetrics
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Checkable
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.ObjectOutputStream
import java.io.Serializable


/**
 * @ClassName: ext
 * @Author: TTKJ-A
 * @Date: 2020/12/24 10:01
 * @Description:一些扩展
 * 测试服：17620439622 123456
 */
fun RecyclerView.cancelTwinkle() {
    try {
        itemAnimator = null
    } catch (e: Exception) {
        e.printStackTrace()
    }
}


fun View.visible(isVisible: Boolean): View {
    visibility = if (isVisible) View.VISIBLE else View.GONE
    return this
}

fun View.invisible(isVisible: Boolean): View {
    visibility = if (isVisible) View.VISIBLE else View.INVISIBLE
    return this
}

var <T : View> T.lastClickTime: Long
    set(value) = setTag(1766613352, value)
    get() = getTag(1766613352) as? Long ?: 0

inline fun <T : View> T.onClick(time: Long = 1000, crossinline block: (T) -> Unit) {
    setOnClickListener {
        val currentTimeMillis = System.currentTimeMillis()
        if (currentTimeMillis - lastClickTime > time || this is Checkable) {
            lastClickTime = currentTimeMillis
            block(this)
        }
    }
}

inline fun Activity.onClicks(time: Long, crossinline block: (View) -> Unit, vararg params: View) {
    if (params.isEmpty()) return
    params.forEach { view ->
        view.onClick(time, block)
    }
}

fun Activity.hideKeyboard() {
    var view = currentFocus
    if (view == null) {
        view = View(this)
    }
    (getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager).hideSoftInputFromWindow(
            view.windowToken,
            0
    )
}

fun Activity.isSoftShowing(): Boolean {
    return window.decorView.height * 2 / 3 > Rect().let {
        window.decorView.getWindowVisibleDisplayFrame(it)
        it
    }.bottom //+ getSoftButtonsBarHeight(this)
}

fun getSoftButtonsBarHeight(activity: Activity): Int {
    var usableHeight = 0
    var realHeight = 0
    DisplayMetrics().let {
        activity.windowManager.defaultDisplay.getMetrics(it)
        usableHeight = it.heightPixels
        activity.windowManager.defaultDisplay.getRealMetrics(it)
        realHeight = it.heightPixels
    }
    return if (realHeight > usableHeight) realHeight - usableHeight else 0

}

fun Intent.putExtras(vararg params: Pair<String, Any>): Intent {
    if (params.isEmpty()) return this
    params.forEach { (key, value) ->
        when (value) {
            is Int -> putExtra(key, value)
            is Byte -> putExtra(key, value)
            is Char -> putExtra(key, value)
            is Long -> putExtra(key, value)
            is Float -> putExtra(key, value)
            is Short -> putExtra(key, value)
            is Double -> putExtra(key, value)
            is Boolean -> putExtra(key, value)
            is Bundle -> putExtra(key, value)
            is String -> putExtra(key, value)
            is IntArray -> putExtra(key, value)
            is ByteArray -> putExtra(key, value)
            is CharArray -> putExtra(key, value)
            is LongArray -> putExtra(key, value)
            is FloatArray -> putExtra(key, value)
            is Parcelable -> putExtra(key, value)
            is ShortArray -> putExtra(key, value)
            is DoubleArray -> putExtra(key, value)
            is BooleanArray -> putExtra(key, value)
            is CharSequence -> putExtra(key, value)
            is Array<*> -> {
                when {
                    value.isArrayOf<String>() ->
                        putExtra(key, value as Array<String?>)
                    value.isArrayOf<Parcelable>() ->
                        putExtra(key, value as Array<Parcelable?>)
                    value.isArrayOf<CharSequence>() ->
                        putExtra(key, value as Array<CharSequence?>)
                    else -> putExtra(key, value)
                }
            }
            is Serializable -> putExtra(key, value)
        }
    }
    return this
}

fun Activity.getStatusBarHeight() : Int{
    val localRect = Rect()
    window.decorView.getWindowVisibleDisplayFrame(localRect)
    var mStatusBarHeight = localRect.top
    if (0 == mStatusBarHeight) {
        try {
            val localClass = Class.forName("com.android.internal.R\$dimen")
            val localObject = localClass.newInstance()
            val i5 =
                    localClass.getField("status_bar_height")[localObject].toString().toInt()
            mStatusBarHeight = resources.getDimensionPixelSize(i5)
        } catch (var6: ClassNotFoundException) {
            var6.printStackTrace()
        } catch (var7: IllegalAccessException) {
            var7.printStackTrace()
        } catch (var8: InstantiationException) {
            var8.printStackTrace()
        } catch (var9: NumberFormatException) {
            var9.printStackTrace()
        } catch (var10: IllegalArgumentException) {
            var10.printStackTrace()
        } catch (var11: SecurityException) {
            var11.printStackTrace()
        } catch (var12: NoSuchFieldException) {
            var12.printStackTrace()
        }
    }
    if (0 == mStatusBarHeight) {
        val resourceId: Int = resources.getIdentifier("status_bar_height", "dimen", "android")
        if (resourceId > 0) {
            mStatusBarHeight = resources.getDimensionPixelSize(resourceId)
        }
    }
    return mStatusBarHeight
}

//实现将特定文本复制到剪贴板的功能
fun Context.copyTextIntoClipboard(text: CharSequence?, label: String? = "") {
    if (text.isNullOrEmpty()) return
    val cbs = applicationContext.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
    cbs.let {it.primaryClip ?.apply {   ClipData.newPlainText("copyText", text)}  }
}

//获取粘贴板里面的文本内容
fun Context.pasteText() : String{
    val manager = applicationContext.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return ""
    if (manager.hasPrimaryClip() && manager.primaryClip!!.itemCount > 0) {
        val addedTextString = manager.primaryClip!!.getItemAt(0).text.toString()
        if (!TextUtils.isEmpty(addedTextString)) {
            return addedTextString
        }
    }
    return ""
}

fun Activity.screenHeight(): Int = DisplayMetrics().run {
    windowManager.defaultDisplay.getMetrics(this)
    heightPixels
}

fun Activity.screenWidth(): Int = DisplayMetrics().run {
    windowManager.defaultDisplay.getMetrics(this)
    widthPixels
}

fun Activity.dp2px(dp: Float): Float = DisplayMetrics().run { dp * resources.displayMetrics.density + 0.5f }
fun Activity.dp2px(dp: Int): Float = DisplayMetrics().run { dp * resources.displayMetrics.density + 0.5f }

fun View.setRoundRectBg(color: Int = Color.WHITE, cornerRadius: Int = 15) {
    background = GradientDrawable().apply {
        setColor(color)
        setCornerRadius(cornerRadius.toFloat())
    }
}

inline fun <reified T : Activity> Activity.startActivity() {
    startActivity(Intent(this, T::class.java))
}

inline fun <reified T : Activity> Activity.startActivity(pair: Pair<String, Int>) {
    val intent = Intent(this, T::class.java)
    intent.putExtra(pair.first, pair.second)
    startActivity(intent)
}

inline fun ViewPager.doOnPageChange(crossinline change: (position: Int) -> Unit) {
    addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
        override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {

        }

        override fun onPageSelected(position: Int) {
            change.invoke(position)
        }

        override fun onPageScrollStateChanged(state: Int) {

        }
    })
}


fun readAsBytes(inputStream: InputStream): ByteArray? {
    MyByteArrayOutputStream().use { byteArrayOutputStream ->
        val byteArray = ByteArray(2048)
        while (true) {
            val count = inputStream.read(byteArray, 0, 2048)
            if (count <= 0) {
                break
            } else {
                byteArrayOutputStream.write(byteArray, 0, count)
            }
        }
        return byteArrayOutputStream.toByteArray()
    }
}

class MyByteArrayOutputStream : ByteArrayOutputStream() {
    fun getBuff(): ByteArray? = this.buf
    fun getCount(): Int = this.count
}

fun testMyByteArrayOutputStream() {
    HashMap<String, String>().apply {
        for (i in 0..1000) {
            put("$i", "abcdefghijklmnopqrstuvwx23sdfasdfsadfad撒的发生的法定danielinbitifasfqwefqwerqljelfq$i")
        }
        val mapToBytes = mapToBytes(this)
    }
}

private fun mapToBytes(map: HashMap<String, String>): ByteArray {
    val mem_out = MyByteArrayOutputStream()
    val out = ObjectOutputStream(mem_out)
    out.writeObject(map)
    out.close()
    mem_out.close()
    "count = ${mem_out.getCount()}".logE("MyByteArrayOutputStream")
    "length = ${mem_out.getBuff()?.size}".logE("MyByteArrayOutputStream")
    return mem_out.toByteArray()
}
