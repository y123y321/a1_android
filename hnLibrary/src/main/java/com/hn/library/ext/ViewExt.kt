package com.hn.library.ext

import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.drawable.BitmapDrawable
import android.view.View
import android.view.ViewStub
import android.widget.ImageView
import java.lang.Exception

/**
 * @Author: weijun
 * @Date: 2021/8/11 17:59
 * @Description:
 */
fun <T> viewId(context: Activity, view_id: Int): ActivityViewId<T> = ActivityViewId(context, view_id)
fun <T> viewId(content: View, view_id: Int): ViewId<T> = ViewId(content, view_id)
class ActivityViewId<T>(private val context: Activity, private val view_id: Int) {
    private var view: T? = null
    fun get(): T {
        if (view == null) {
            view = context.findViewById(view_id) as T
        }
        return view!!
    }

    fun set(thisRef: Any, view_id: Int) {}
}

class ViewId<T>(private val content: View, private val view_id: Int) {
    private var view: T? = null
    fun get(): T {
        if (view == null) {
            view = content.findViewById(view_id) as T
        }
        return view!!
    }
    fun set(thisRef: Any, view_id: Int) {}
}

fun View.setResBackground(resId: Int){
    var bitmap: Bitmap? = null
    try {
        bitmap = readBitMap(context, resId)
    } catch (oom: OutOfMemoryError) {
        System.gc()
        System.runFinalization()
    } finally {
    }
    if (bitmap != null && !bitmap.isRecycled) {
        background = BitmapDrawable(context.resources, bitmap)
    }
}
fun ImageView.setResDrawable(resId: Int){
    var bitmap: Bitmap? = null
    try {
        bitmap = readBitMap(context, resId)
    } catch (oom: OutOfMemoryError) {
        System.gc()
        System.runFinalization()
    } finally {
    }
    if (bitmap != null && !bitmap.isRecycled) {
         setImageDrawable( BitmapDrawable(context.resources, bitmap))
    }
}
//以decodeStream获取文件
fun readBitMap(context: Context, resId: Int): Bitmap? {
    val opt = BitmapFactory.Options()
    opt.inPreferredConfig = Bitmap.Config.RGB_565
    opt.inSampleSize = 2
    opt.inPurgeable = true
    opt.inInputShareable = true
    //获取资源图片
    val `is` = context.resources.openRawResource(resId)
    return BitmapFactory.decodeStream(`is`, null, opt)
}

//自己是否被加载过
fun ViewStub?.haveNotInflated(): Boolean{
    if (this != null && parent != null){
        return true
    }
    return false
}

fun View.setBackgroundSample(resId:Int,iss :Int = 1){
    try {
        BitmapFactory.decodeResource(context.resources,resId,BitmapFactory.Options().apply {
            inPreferredConfig = Bitmap.Config.RGB_565
            inSampleSize = iss
        })?.apply {
            if (!isRecycled){
                background = BitmapDrawable(context.resources, this)
            }
        }
    } catch (e: Exception) { }
}

fun ImageView.setBitmapSample(resId: Int,iss :Int = 1){
    try {
        BitmapFactory.decodeResource(context.resources,resId,BitmapFactory.Options().apply {
            inPreferredConfig = Bitmap.Config.RGB_565
            inSampleSize = iss
        })?.apply {
            if (!isRecycled){
                setImageBitmap(this)
            }
        }
    }catch (e:Exception){ }
}