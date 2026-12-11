package com.yuyin.live.ui.music

import android.annotation.SuppressLint
import android.text.TextUtils
import com.hn.library.control.HnUpLoadPhotoControl
import com.lzy.okgo.OkGo
import com.lzy.okgo.model.Progress
import com.lzy.okgo.utils.HttpUtils
import com.lzy.okserver.OkDownload
import com.lzy.okserver.download.DownloadListener
import com.reslibrarytwo.model.HnMusicListUserModel
import io.reactivex.Observable
import io.reactivex.schedulers.Schedulers
import java.io.*

/**
 * @Author: weijun
 * @Date: 2021/11/16 16:01
 * @Description:
 */
object HnMusicUploadManager {

    @SuppressLint("CheckResult")
    fun uploadMusic(model: HnMusicUploadStatus, upload: (Int, Int, String) -> Unit) {
        HnUpLoadPhotoControl.getTenSign(model.model.filePath, HnUpLoadPhotoControl.UploadMusic, object : HnUpLoadPhotoControl.UpStutaListener {
            override fun uploadSuccess(key: String?, token: Any?, type: Int) {
                upload(0, 100, key!!)
            }

            override fun uploadProgress(progress: Int) {
                upload(1, progress, "")
            }

            override fun uploadError(code: Int, msg: String?) {
                upload(2, 0, "")
            }
        })
    }

    fun stopUpload() {
        HnUpLoadPhotoControl.stop()
    }

    @SuppressLint("CheckResult")
    fun downloadMusic(item: HnMusicListUserModel.DBean.ListBean, start: () -> Unit, error: (msg: String) -> Unit, finish: (path: String) -> Unit) {
        if (TextUtils.isEmpty(item.music_source_url) || !item.music_source_url.startsWith("http")) {
            return
        }
        try {
            Observable.just(item)
                    .subscribeOn(Schedulers.io())
                    .observeOn(Schedulers.io())
                    .map {
                        OkDownload.request(item.music_source_id, OkGo.get(item.music_source_url))
                                .priority(1)
                                .save()
                                .register(object : DownloadListener(item.music_source_id) {
                                    override fun onStart(progress: Progress?) {
                                        HttpUtils.runOnUiThread { start() }
                                    }

                                    override fun onProgress(progress: Progress?) {}
                                    override fun onError(progress: Progress?) {
                                        HttpUtils.runOnUiThread { error("下载出错啦，请稍后再试~") }
                                    }

                                    override fun onFinish(t: File?, progress: Progress?) {
                                        t?.let { file ->
                                            val realName = updateFileName(file.absolutePath, item.music_source_title)
                                            HttpUtils.runOnUiThread {
                                                realName?.let { finish(it) }
                                            }
                                        }
                                    }

                                    override fun onRemove(progress: Progress?) {}
                                })
                                .start()
                    }
                    .subscribe { }
        } catch (e: Exception) {
            error("下载出错啦~")
        }
    }

    private fun updateFileName(filePath: String, newFileName: String): String? {
        File(filePath).apply {
            if (!exists() || TextUtils.isEmpty(newFileName)) {
                return null
            }
            val newPath =
                    if (isDirectory) {
                        filePath.substring(0, filePath.lastIndexOf("/")) + "/" + newFileName
                    } else {
                        filePath.substring(0, filePath.lastIndexOf("/")) + "/" + newFileName + filePath.substring(filePath.lastIndexOf("."))
                    }
            val newFile = File(newPath)
            try {
                renameTo(newFile)
            } catch (e: Exception) {
                return null
            }
            return newPath
        }
    }

    fun stopDownload() {
        OkDownload.getInstance().removeAll()
    }
}