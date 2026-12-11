package com.hn.library.ext

import android.annotation.SuppressLint
import android.content.Context
import android.database.Observable
import android.text.TextUtils
import com.hn.library.svga.TxGiftSVGACacheControl
import com.hn.library.svga.loadSVGAFromInputStream
import com.hn.library.svga.loadSVGAFromUrl
import com.hn.library.utils.HnLogUtils
import com.lzy.okgo.OkGo
import com.lzy.okgo.model.Progress
import com.lzy.okgo.request.GetRequest
import com.lzy.okgo.utils.IOUtils
import com.lzy.okserver.OkDownload
import com.lzy.okserver.download.DownloadListener
import com.reslibrarytwo.bean.HnGiftDownBean
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import java.io.*
import java.lang.Exception

/**
 * 创建日期：2022/4/24 6:15 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 * VAP（Video Animation Player）是企鹅电竞开发，用于播放酷炫动画的实现方案。
 *
 * 相比Webp, Apng动图方案，具有高压缩率(素材更小)、硬件解码(解码更快)的优点
 * 相比Lottie，能实现更复杂的动画效果(比如粒子特效)
 * 地址：https://gitcode.net/mirrors/Tencent/vap?utm_source=csdn_github_accelerator
 */
const val TAG = "VAPLoadUtil"

data class VideoInfo(val file: File, val md5: String)


fun copyAssetsToStorage(
    context: Context,
    dir: String,
    files: Array<String>,
    loadSuccess: (file: File) -> Unit
) {
    Thread {
        var outputStream: OutputStream
        var inputStream: InputStream
        val buf = ByteArray(4096)
        var file: File? = null
        files.forEach {
            try {
                HnLogUtils.e("lixd", "copy")
                if (File("$dir/$it").exists()) {
                    file = File("$dir/$it")
                    HnLogUtils.e("lixd", File("$dir/$it").absolutePath + ",exists")
                    return@forEach
                }
                file = File("$dir/$it")
                inputStream = context.assets.open(it)
                outputStream = FileOutputStream("$dir/$it")
                var length = inputStream.read(buf)
                while (length > 0) {
                    outputStream.write(buf, 0, length)
                    length = inputStream.read(buf)
                }
                outputStream.close()
                inputStream.close()
                HnLogUtils.e("lixd", File("$dir/$it").absolutePath)
            } catch (e: IOException) {
                e.printStackTrace()
                HnLogUtils.e("lixd", "error")
                return@Thread
            }
        }
        if (file != null) {
            loadSuccess.invoke(file!!)
        }
    }.start()

}

fun getVideoCache(
    giftSourceUrl: String, complete: (videoInfo: VideoInfo) -> Unit,
    error: () -> Unit
) {
    //视频相关存储地址
    val folder = getVideoFolder()
    IOUtils.createFolder(folder)
    //获取文件名称（不包含后缀名）
    val fileName: String =
        giftSourceUrl.substring(giftSourceUrl.lastIndexOf(File.separator), giftSourceUrl.length)
    var secretFileName = fileName.substring(0, fileName.lastIndexOf(".")) + "_v"

    val file = File(folder, fileName)
    val secretFile = File(folder, secretFileName)
    if (file.exists()) {
        HnLogUtils.i(
            TAG, "礼物id:" + giftSourceUrl + "原始礼物地址：" + file.absoluteFile
        )
        try {
            file.delete()
            HnLogUtils.i(
                TAG, "礼物id:" + giftSourceUrl + "删除原始礼物" + file.absoluteFile
            )
        } catch (e: Exception) {
        }
    }
    if (secretFile.exists()) {
        HnLogUtils.i(
            TAG, "礼物id:" + giftSourceUrl + "解密礼物开始：" + secretFile.absoluteFile
        )
        //解密
        TxGiftSVGACacheControl.getInstance().decryptVideo(secretFile.absolutePath) {
            if (it.isNullOrEmpty()) {
                HnLogUtils.i(
                    TAG, "礼物id:" + giftSourceUrl + "解密礼物失败："
                )
                error.invoke()
            } else {
                HnLogUtils.i(
                    TAG, "礼物id:" + giftSourceUrl + "解密礼物成功：" + it
                )
                complete.invoke((VideoInfo(File(it), "")))
            }
        }
    } else {
        HnLogUtils.i(
            TAG, "礼物id:" + giftSourceUrl + "没有缓存"
        )
        downloadVideoFile(HnGiftDownBean(giftSourceUrl, giftSourceUrl), complete, error)
    }
}

fun downloadVideoFile(
    bean: HnGiftDownBean?,
    complete: (videoInfo: VideoInfo) -> Unit,
    error: () -> Unit
) {
    if (bean == null || TextUtils.isEmpty(bean.giftSourceUrl)) {
        error.invoke()
        return
    }
    try {
        val request = OkGo.get<File>(bean.giftSourceUrl)
        //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
        OkDownload.request(bean.giftId, request) //
            .folder(getVideoFolder())
            .priority(1) //
            .extra1(bean) //
            .save() //
            .register(object : DownloadListener(bean.giftId) {
                override fun onStart(progress: Progress) {}
                override fun onProgress(progress: Progress) {}
                override fun onError(progress: Progress) {
                    HnLogUtils.i(
                        TAG,
                        "礼物id:" + bean.giftId + " 下载失败:" + progress.exception.message
                    )
                    error.invoke()
                }

                @SuppressLint("CheckResult")
                override fun onFinish(file: File, progress: Progress) {
                    try {
                        if (file.absolutePath.endsWith(".mp4") || file.absolutePath.endsWith(".MP4")) {
                            HnLogUtils.i(
                                TAG,
                                "礼物id:" + bean.giftId + ",mp4文件加载完成：" + file.absolutePath
                            )
                            io.reactivex.Observable.just(file)
                                .map {
                                    val secretPath =
                                        TxGiftSVGACacheControl.getInstance()
                                            .secretVideo(file.absolutePath);
                                    if (!TextUtils.isEmpty(secretPath)) {
                                        HnLogUtils.i(
                                            TAG,
                                            "礼物id:" + bean.giftId + ",mp4文件加密完成：" + secretPath
                                        )
                                    } else {
                                        HnLogUtils.i(
                                            TAG,
                                            "礼物id:" + bean.giftId + ",mp4文件加密失败：" + secretPath
                                        )
                                    }
                                    file
                                }
                                .subscribeOn(Schedulers.io())
                                .observeOn(AndroidSchedulers.mainThread())
                                .subscribe({
                                    complete.invoke(VideoInfo(file, ""))
                                }, {
                                    it.printStackTrace()
                                    error.invoke()
                                })
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.invoke()
                    }
                }

                override fun onRemove(progress: Progress) {}
            })
            .start()
    } catch (e: Exception) {
        HnLogUtils.i(TAG, "下载出现异常：" + e.message)
        error.invoke()
    }
}

fun getVideoFolder() = OkDownload.getInstance().folder + File.separator + "video"