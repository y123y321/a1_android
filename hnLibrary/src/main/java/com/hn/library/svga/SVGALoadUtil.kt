package com.hn.library.svga

import android.text.TextUtils
import android.view.View
import com.opensource.svgaplayer.SVGACallback
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAVideoEntity
import java.io.File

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
    var mDecrypt = ""
    val needDownloadBigGift = TxGiftSVGACacheControl.getInstance().isNeedDownloadBigGift(url, url)
    if (!TextUtils.isEmpty(needDownloadBigGift)) {
        TxGiftSVGACacheControl.getInstance().decrypt(needDownloadBigGift) { result ->
            result?.let {
                if (!TextUtils.isEmpty(it) && File(it).exists()) {
                    loadSVGAFromInputStream(target, it, url, complete = { videoItem -> complete.invoke(videoItem) }, error = { error.invoke() })
                }
                mDecrypt = it
            }
        }
    } else {
        loadSVGAFromUrl(target, url, complete = { videoItem -> complete.invoke(videoItem) }, error = { error.invoke() })
    }
    return mDecrypt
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