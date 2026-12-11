package com.yeyinglove.cheng.extra.base

import android.content.Context
import android.graphics.Rect
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.annotation.IdRes
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.viewpager.widget.ViewPager
import com.alibaba.android.arouter.launcher.ARouter
import com.bytedance.scene.Scene
import com.bytedance.scene.animation.animatorexecutor.Android8DefaultSceneAnimatorExecutor
import com.bytedance.scene.group.GroupScene
import com.bytedance.scene.group.UserVisibleHintGroupScene
import com.bytedance.scene.interfaces.PushOptions
import com.bytedance.scene.ktx.navigationScene
import com.bytedance.scene.ui.ScenePageAdapter
import com.hn.library.HnBaseApplication
import com.hn.library.tab.SlidingTabLayout
import com.yeyinglove.cheng.extra.R
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.launch
import java.text.DecimalFormat
import kotlin.math.min
import kotlin.math.roundToLong

typealias EmptyCallBack = () -> Unit

fun Int.dp2px(context: Context = HnBaseApplication.getContext()): Float {
    val scale = context.resources.displayMetrics.density
    return this * scale
}

fun Int.px2dp(context: Context = HnBaseApplication.getContext()): Float {
    val scale = context.resources.displayMetrics.density
    return this / (if (scale > 0) scale else 1f)
}

/**保留两位小数，小数点后的0没有则不显示*/
fun Double?.goldFormat(): String {
    if (this == null) return "0"
    return DecimalFormat("#.##").format(this)
}

fun Double.toFixed(s: Int): String {
    if (s == 0) return roundToLong().toString()
    val patten = StringBuilder().apply {
        append("0.")
        for (i in 0 until s) {
            append("0")
        }
    }.toString()
    return DecimalFormat(patten).format(this)
}

fun Float.toFixed(s: Int): String {
    if (s == 0) return roundToLong().toString()
    val patten = StringBuilder().apply {
        append("0.")
        for (i in 0 until s) {
            append("0")
        }
    }.toString()
    return DecimalFormat(patten).format(this)
}

/**商城物品有效期倒计时*/
fun Long.mallCountdownFormat(): String {
    if (this <= 0) return "已过期"
    var seconds = this
    val day = seconds / 86400
    if (day > 0) {
        seconds %= 86400
    }
    val hours = seconds / 3600
    if (hours > 0) {
        seconds %= 3600
    }
    val minutes = seconds / 60
    if (minutes > 0) {
        seconds %= 60
    }

    val builder = StringBuilder()
    if (day > 0) {
        builder.append(day).append("天")
    }
    if (hours < 10) {
        builder.append("0")
    }
    builder.append(hours).append(":")
    if (minutes < 10) {
        builder.append("0")
    }
    builder.append(minutes).append(":")
    if (seconds < 10) {
        builder.append("0")
    }
    return builder.append(seconds).toString()
}

fun View.isCompleteVisible(): Boolean {
    if (!isShown) return false
    val rect = Rect()
    if (!getGlobalVisibleRect(rect)) return false
    return rect.bottom - rect.top >= measuredHeight
}

fun View.measureSize(mode: Int, sizeExpect: Int, sizeActual: Int): Int {
    var realSize: Int
    if (mode == View.MeasureSpec.EXACTLY) {
        realSize = sizeExpect
    } else {
        realSize = sizeActual
        if (mode == View.MeasureSpec.AT_MOST) {
            realSize = min(realSize, sizeExpect)
        }
    }
    return realSize
}


fun String.toScene(): Scene {
    val scene = ARouter.getInstance().build(this).navigation()
    //arouter内部有缓存，返回的是同一对象，这里需要每次都重新创建对象
    return if (scene is Scene) scene.javaClass.newInstance() else EmptyHolderScene()
//    var scene: Scene? = null
//    val clazz = Class.forName(this)
//    val instance = clazz.newInstance()
//    if (instance is Scene) {
//        scene = instance
//    }
//    return scene ?: EmptyHolderScene()
}

/**
 * @param launchMode 0默认
 *
 * 1:clearCurrent 关闭当前页面并打开新页面
 *
 * 2.clearTask 关闭所有页面并打开新页面
 *
 * 3:SingleTop 如果要打开的页面在顶层，直接复用
 *
 * 4:SingleTask 如果要打开的页面已存在，关闭上面的页面让其回到顶层
 */
fun Scene.toNamed(
    path: String,
    args: Bundle? = null,
    launchMode: Int = 0,
    resultCallback: ((Any?) -> Unit)? = null
) {
    val scene = path.toScene()
    if (args != null) {
        scene.setArguments(args)
    }
    toScene(scene, launchMode, resultCallback)
}

fun Scene.toScene(
    other: Scene,
    launchMode: Int = 0,
    resultCallback: ((Any?) -> Unit)? = null
) {
    val builder = PushOptions.Builder()
    if (resultCallback != null) {
        builder.setPushResultCallback(resultCallback)
    }
    when (launchMode) {
        1 -> builder.setRemovePredicate(PushOptions.ReplacePredicate())
        2 -> builder.setRemovePredicate(PushOptions.ClearTaskPredicate())
        3 -> builder.setRemovePredicate(PushOptions.SingleTopPredicate(other.javaClass))
        4 -> builder.setRemovePredicate(PushOptions.SingleTaskPredicate(other.javaClass))
    }
    builder.setAnimation(Android8DefaultSceneAnimatorExecutor())
    navigationScene?.push(other, builder.build())
}

fun Scene.finish(result: Any? = null) {
    navigationScene?.let {
        if (result != null) {
            it.setResult(this, result)
        }
        it.remove(this)
    }
}

fun <T> LifecycleOwner.repeatOnStarted(flow: Flow<T>, collector: FlowCollector<T>) {
    this.lifecycleScope.launch {
        repeatOnLifecycle(Lifecycle.State.STARTED) {
            flow.collect(collector)
        }
    }
}

fun GroupScene.showChild(@IdRes containerId: Int, children: Array<out Scene>, index: Int) {
    val tag = index.toString()
    val scene = findSceneByTag(tag) ?: children[index]
    if (!isAdded(scene)) {
        add(containerId, scene, tag)
    } else if (!isShowing(scene)) {
        show(scene)
    }

    for (i in children.indices) {
        if (i != index) {
            findSceneByTag<Scene>(i.toString())?.let {
                if (isAdded(it) && isShowing(it)) {
                    hide(it)
                }
            }
        }
    }
}

fun GroupScene.setupViewPager(
    viewPager: ViewPager,
    tabLayout: SlidingTabLayout,
    children: Array<out UserVisibleHintGroupScene>,
    labels: Array<String>,
    firstItem: Int = 0
) {
    viewPager.adapter = object : ScenePageAdapter(this) {
        override fun getCount() = children.size

        override fun getItem(position: Int) = children[position]

        override fun getPageTitle(position: Int) = labels[position]
    }
    tabLayout.setViewPager(viewPager)
    tabLayout.currentTab = firstItem
    //文字大小变化
    viewPager.addOnPageChangeListener(object : ViewPager.SimpleOnPageChangeListener() {
        override fun onPageSelected(position: Int) {
            for (i in children.indices) {
                val tv = tabLayout.getTitleView(i)
                tv.textSize = if (i == position) 17f else 15f
            }
        }
    })
}

fun Scene.setupTitle(
    toolbar: View,
    title: String,
    subTitle: String = "",
    onClickSubTitle: View.OnClickListener? = null
) {
    toolbar.findViewById<View>(R.id.toolbar_back).setOnClickListener {
        if (navigationScene?.onBackPressed() == false) {
            activity?.finish()
        }
    }
    toolbar.findViewById<TextView>(R.id.toolbar_title).text = title
    if (subTitle.isNotEmpty()) {
        toolbar.findViewById<TextView>(R.id.toolbar_subtitle).run {
            visibility = View.VISIBLE
            text = subTitle
            if (title.isEmpty()) {
                setTextColor(ContextCompat.getColor(context, R.color.comm_text_color_black))
            }
            setOnClickListener(onClickSubTitle)
        }
    }
}