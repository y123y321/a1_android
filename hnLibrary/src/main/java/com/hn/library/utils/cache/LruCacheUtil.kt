package com.hn.library.utils.cache

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import com.hn.library.R
import com.hn.library.utils.HnLogUtils
import com.hn.library.writelog.HnWriteLogSDCard
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers

/**
 * @Author: weijun
 * @Date: 2021/8/27 9:50
 * @Description:
 */
object LruCacheUtil {

    const val maxCacheSize = 10 * 1024 * 1024
    private val size = (Runtime.getRuntime().maxMemory() / 10).toInt()
    private var lruCache = object :LruCache<String, Bitmap>(size){
        override fun sizeOf(key: String?, value: Bitmap?): Int {
            value?.let {
                HnWriteLogSDCard.writeLog("", "LruCacheUtil 缓存得到的bitmap：key=$key，bitmap={width:${it.width},height:${it.height}}")
            }
            return value?.byteCount ?: let { 0 }
        }
    }

    init {
        HnWriteLogSDCard.writeLog("", "LruCacheUtil 缓存大小：$size")
    }

    private val bitmap_container = arrayOf(
            R.drawable.icon_def_refresh,
            R.drawable.icon_def_empty,
            R.drawable.icon_def_empty
    )

    @SuppressLint("CheckResult")
    fun init(context: Context){
        Observable.create<String> { e ->
            bitmap_container.forEach {
                val bitmap = BitmapFactory.decodeResource(context.resources, it)
                HnLogUtils.e("", "LruCacheUtil key=$it ，size=${bitmap.byteCount}")
                putBitmap("$it", bitmap)
                e.onNext("$it")
            }
            e.onComplete()
        }
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe {

                }
    }

    fun getBitmap(key: String):Bitmap? {
        HnWriteLogSDCard.writeLog("", "LruCacheUtil 获取key：$key")
        return lruCache.get(key)
    }

    fun getBitmap(key: Int):Bitmap? {
        HnWriteLogSDCard.writeLog("", "LruCacheUtil 获取key：$key")
        return lruCache.get("$key")
    }

    fun putBitmap(key: String, bitmap: Bitmap){
        HnWriteLogSDCard.writeLog("", "LruCacheUtil 缓存key：$key")
        lruCache.put(key, bitmap)
    }
}