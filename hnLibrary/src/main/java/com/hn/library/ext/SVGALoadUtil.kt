package com.hn.library.ext

import android.text.TextUtils
import android.view.View
import com.hn.library.svga.CancelableTask
import com.hn.library.svga.SvgaSecretLoadCallback
import com.hn.library.svga.SvgaTerminalReason
import com.hn.library.svga.TxGiftSVGACacheControl
import com.hn.library.svga.loadSVGAFromInputStream
import com.hn.library.svga.loadSVGAFromUrl
import com.hn.library.svga.loadSVGAFromUrlCancelable
import com.hn.library.utils.HnLogUtils
import com.opensource.svgaplayer.SVGACallback
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAParser
import com.opensource.svgaplayer.SVGAVideoEntity
import java.io.File
import java.io.FileInputStream
import java.net.URL
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference

/**
 * @Author: weijun
 * @Date: 2021/12/28 18:49
 * @Description:
 */
/**
 * 缓存并加密
 */
fun loadSVGAWithSecret(target: View, url: String,
                       complete: (videoItem: SVGAVideoEntity) -> Unit,
                       error: () -> Unit = {}): String {
    loadSVGAWithSecretAsync(target, url, object : SvgaSecretLoadCallback {
        override fun onSuccess(entity: SVGAVideoEntity, temporaryFile: String?) {
            try {
                complete.invoke(entity)
            } finally {
                deleteTemporaryFile(temporaryFile)
            }
        }

        override fun onFailure(reason: SvgaTerminalReason) = error.invoke()

        override fun onCanceled() = Unit
    })
    // Kept for binary/source compatibility. Temporary-file ownership is now asynchronous.
    return ""
}

/**
 * Loads an encrypted SVGA and transfers ownership of the decrypted temporary file to the caller.
 * The callback reaches exactly one terminal state.
 */
fun loadSVGAWithSecretAsync(target: View, url: String,
                            callback: SvgaSecretLoadCallback): CancelableTask {
    val task = SecretLoadTask(target, callback)
    if (TextUtils.isEmpty(url)) {
        task.fail(SvgaTerminalReason.INVALID_INPUT)
        return task
    }
    val cachedFile = TxGiftSVGACacheControl.getInstance().isNeedDownloadBigGift(url, url)
    if (!TextUtils.isEmpty(cachedFile)) {
        HnLogUtils.e("svgaPlay", "获取缓存动画文件")
        TxGiftSVGACacheControl.getInstance().decrypt(cachedFile) { result ->
            if (task.isCanceled) {
                deleteTemporaryFile(result)
                return@decrypt
            }
            if (TextUtils.isEmpty(result)) {
                task.fail(SvgaTerminalReason.DECRYPT_FAILED)
                return@decrypt
            }
            val decrypted = File(result)
            if (!decrypted.exists()) {
                task.fail(SvgaTerminalReason.FILE_MISSING)
                return@decrypt
            }
            task.temporaryFile.set(result)
            loadSVGAFromInputStream(target, result, url, complete = { entity ->
                task.succeed(entity)
            }, error = {
                task.fail(SvgaTerminalReason.PARSE_FAILED)
            })
        }
    } else {
        HnLogUtils.e("svgaPlay", "获取原动画文件")
        task.setDelegate(loadSVGAFromUrlCancelable(target, url, complete = { entity ->
            task.succeed(entity)
        }, error = {
            task.fail(SvgaTerminalReason.PARSE_FAILED)
        }))
    }
    return task
}

fun loadSVGAWithSecret(url: String,
                       parser: SVGAParser,
                       complete: (videoItem: SVGAVideoEntity) -> Unit,
                       error: () -> Unit = {}): String {
    val cachedFile = TxGiftSVGACacheControl.getInstance().isNeedDownloadBigGift(url, url)
    if (!TextUtils.isEmpty(cachedFile)) {
        HnLogUtils.e("svgaPlay", "获取缓存动画文件")
        TxGiftSVGACacheControl.getInstance().decrypt(cachedFile) { result ->
            result?.let {
                if (!TextUtils.isEmpty(it) && File(it).exists()) {
                    parser.decodeFromInputStream(
                        FileInputStream(File(it)),
                        url,
                        object : SVGAParser.ParseCompletion {
                            override fun onComplete(videoItem: SVGAVideoEntity) {
                                try {
                                    complete.invoke(videoItem)
                                } finally {
                                    deleteTemporaryFile(it)
                                }
                            }

                            override fun onError() {
                                deleteTemporaryFile(it)
                                error.invoke()
                            }
                        },
                        closeInputStream = true
                    )
                } else {
                    error.invoke()
                }
            } ?: error.invoke()
        }
    } else {
        HnLogUtils.e("svgaPlay", "获取原动画文件")
        parser.decodeFromURL(URL(url), object : SVGAParser.ParseCompletion {
            override fun onComplete(videoItem: SVGAVideoEntity) {
                complete.invoke(videoItem)
            }

            override fun onError() {
                error.invoke()
            }
        })
    }
    return ""
}

private class SecretLoadTask(
    private val target: View,
    private val callback: SvgaSecretLoadCallback
) : CancelableTask {
    private val terminal = AtomicBoolean(false)
    val temporaryFile = AtomicReference<String?>()
    private val delegate = AtomicReference<CancelableTask?>(null)

    override fun cancel() {
        if (!terminal.compareAndSet(false, true)) return
        delegate.getAndSet(null)?.cancel()
        deleteTemporaryFile(temporaryFile.getAndSet(null))
        target.post { callback.onCanceled() }
    }

    override fun isCanceled(): Boolean = terminal.get()

    fun succeed(entity: SVGAVideoEntity) {
        if (!terminal.compareAndSet(false, true)) {
            entity.clear()
            deleteTemporaryFile(temporaryFile.getAndSet(null))
            return
        }
        delegate.set(null)
        callback.onSuccess(entity, temporaryFile.getAndSet(null))
    }

    fun fail(reason: SvgaTerminalReason) {
        if (!terminal.compareAndSet(false, true)) return
        delegate.getAndSet(null)?.cancel()
        deleteTemporaryFile(temporaryFile.getAndSet(null))
        target.post { callback.onFailure(reason) }
    }

    fun setDelegate(task: CancelableTask) {
        if (terminal.get()) task.cancel() else delegate.set(task)
    }
}

private fun deleteTemporaryFile(path: String?) {
    if (TextUtils.isEmpty(path)) return
    try {
        File(path!!).takeIf { it.exists() }?.delete()
    } catch (ignored: Throwable) {
    }
}

/**
 * 缓存并不加密
 */
fun loadSVGAWithCache(target: View, url: String,
                      complete: (videoItem: SVGAVideoEntity) -> Unit,
                      error: () -> Unit = {}) {
    val needDownloadBigGift = TxGiftSVGACacheControl.getInstance().isNeedDownloadBigGiftWithoutSecret(url, url)
    if (!TextUtils.isEmpty(needDownloadBigGift) && File(needDownloadBigGift).exists()) {
        loadSVGAFromInputStream(target, needDownloadBigGift, url, complete = { videoItem -> complete.invoke(videoItem) }, error = { error.invoke() })
    } else {
        loadSVGAFromUrl(target, url, complete = { videoItem -> complete.invoke(videoItem) }, error = { error.invoke() })
    }
}

fun SVGAImageView.setSVGACallBack(
        pause: () -> Unit = {},
        repeat: () -> Unit = {},
        step: (frame: Int, percentage: Double) -> Unit = { _, _ -> },
        finished: () -> Unit = {},
) {
    callback = object : SVGACallback {
        override fun onPause() {
            pause.invoke()
        }

        override fun onRepeat() {
            repeat.invoke()
        }

        override fun onStep(frame: Int, percentage: Double) {
            step.invoke(frame, percentage)
        }

        override fun onFinished() {
            finished.invoke()
        }
    }
}

fun SVGAImageView.setSVGAFinishCallBack(finished: () -> Unit = {}) {
    callback = object : SVGACallback {
        override fun onPause() {}
        override fun onRepeat() {}
        override fun onStep(frame: Int, percentage: Double) {}
        override fun onFinished() {
            finished.invoke()
        }

    }
}
fun SVGAImageView.stopAnim(clear: Boolean) {
    stopAnimation(clear)
    clear()

}
