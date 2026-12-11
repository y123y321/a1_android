package com.hn.library.svga

import android.view.View
import com.bumptech.glide.Glide
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnDimenUtil
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAParser
import com.opensource.svgaplayer.SVGAParser.ParseCompletion
import com.opensource.svgaplayer.SVGAVideoEntity
import com.opensource.svgaplayer.utils.AnimationTargetSize
import java.io.File
import java.io.FileInputStream
import java.net.URL
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference

/**
 * @Author: weijun
 * @Date: 2021/12/28 17:41
 * @Description:
 */
fun loadSVGAFromAssets(
        target: View,
        name: String,
        complete: (videoItem: SVGAVideoEntity) -> Unit,
        error: () -> Unit = {}) {
    if (name.isEmpty()) {
        return
    }
    withTargetParser(target, error) { parser ->
        parser.decodeFromAssets(name, object : ParseCompletion {
                override fun onComplete(videoItem: SVGAVideoEntity) {
                    complete.invoke(videoItem)
                }

                override fun onError() {
                    error.invoke()
                }
            })
    }
}

fun loadSVGAFromUrl(
        target: View,
        url: String,
        complete: (videoItem: SVGAVideoEntity) -> Unit,
        error: () -> Unit = {}) {
    if (url.isEmpty()) {
        error.invoke()
        return
    }
    withTargetParser(target, error) { parser ->
        parser.decodeFromURL(URL(url),
                    object : ParseCompletion {
                        override fun onComplete(videoItem: SVGAVideoEntity) {
                            complete.invoke(videoItem)
                        }

                        override fun onError() {
                            error.invoke()
                        }
                    })
    }
}

/** URL loader variant that propagates cancellation to the parser's HTTP task. */
fun loadSVGAFromUrlCancelable(
        target: View,
        url: String,
        complete: (videoItem: SVGAVideoEntity) -> Unit,
        error: () -> Unit = {}): CancelableTask {
    val task = ParserCancelableTask()
    if (url.isEmpty()) {
        if (task.fail()) error()
        return task
    }
    AnimationTargetSize.withSize(target) { width, height ->
        if (task.isCanceled()) return@withSize
        try {
            val parser = SVGAParser(target.context).apply { setFrameSize(width, height) }
            val cancel = parser.decodeFromURL(URL(url), object : ParseCompletion {
                override fun onComplete(videoItem: SVGAVideoEntity) {
                    if (task.complete()) complete(videoItem) else videoItem.clear()
                }

                override fun onError() {
                    if (task.fail()) error()
                }
            }, null)
            task.setCancel(cancel)
        } catch (e: Throwable) {
            if (task.fail()) error()
        }
    }
    return task
}

/** Loads a room decoration with a hard pixel cap to avoid oversized frame bitmaps. */
fun loadSVGAFromUrlCapped(
        target: View,
        url: String,
        maxDp: Float,
        complete: (videoItem: SVGAVideoEntity) -> Unit,
        error: () -> Unit = {}) {
    if (url.isEmpty()) {
        error.invoke()
        return
    }
    AnimationTargetSize.withSize(target) { width, height ->
        try {
            val maxPx = HnDimenUtil.dp2px(target.context, maxDp)
            val scale = minOf(1f, maxPx.toFloat() / maxOf(width, height).toFloat())
            val parser = SVGAParser(target.context).apply {
                setFrameSize(maxOf(1, (width * scale).toInt()), maxOf(1, (height * scale).toInt()))
            }
            parser.decodeFromURL(URL(url), object : ParseCompletion {
                override fun onComplete(videoItem: SVGAVideoEntity) = complete.invoke(videoItem)
                override fun onError() = error.invoke()
            })
        } catch (e: Exception) {
            error()
        }
    }
}


fun SVGAImageView.loadSVGAUrlFormGlide(
    url: String,
    complete: (videoItem: SVGAVideoEntity) -> Unit,
    error: () -> Unit = {}) {
    if (url.isEmpty()) {
        error.invoke()
        return
    }
    AnimationTargetSize.withSize(this) { width, height ->
        Glide.with(this).load(url).override(width, height).into(this)
    }
}

fun loadSVGAFromInputStream(
        target: View,
        `is`: String,
        cacheKey: String,
        complete: (videoItem: SVGAVideoEntity) -> Unit,
        error: () -> Unit = {}) {
    if (`is`.isEmpty()) {
        error.invoke()
        return
    }
    HnLogUtils.e("svgaPlay","本地动画文件播放")
    withTargetParser(target, error) { parser ->
        parser.decodeFromInputStream(FileInputStream(File(`is`)), cacheKey,
                    object : ParseCompletion {
                        override fun onComplete(videoItem: SVGAVideoEntity) {
                            complete.invoke(videoItem)
                        }

                        override fun onError() {
                            error.invoke()
                        }
                    })
    }
}

private fun withTargetParser(target: View, error: () -> Unit, decode: (SVGAParser) -> Unit) {
    AnimationTargetSize.withSize(target) { width, height ->
        // Dimensions belong to this request; a shared parser would race across views.
        try {
            decode(SVGAParser(target.context).apply { setFrameSize(width, height) })
        } catch (e: Exception) {
            error()
        }
    }
}

private class ParserCancelableTask : CancelableTask {
    private val canceled = AtomicBoolean(false)
    private val cancelBlock = AtomicReference<(() -> Unit)?>(null)

    override fun cancel() {
        if (!canceled.compareAndSet(false, true)) return
        cancelBlock.getAndSet(null)?.invoke()
    }

    override fun isCanceled(): Boolean = canceled.get()

    fun setCancel(cancel: (() -> Unit)?) {
        if (canceled.get()) cancel?.invoke() else cancelBlock.set(cancel)
    }

    fun complete(): Boolean = canceled.compareAndSet(false, true)

    fun fail(): Boolean {
        if (!canceled.compareAndSet(false, true)) return false
        cancelBlock.getAndSet(null)?.invoke()
        return true
    }
}
