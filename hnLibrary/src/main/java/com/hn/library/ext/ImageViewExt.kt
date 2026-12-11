package com.hn.library.ext

import android.graphics.drawable.BitmapDrawable
import android.util.Log
import android.widget.ImageView
import com.hn.library.utils.HnLogUtils

/**
 * @Author: weijun
 * @Date: 2021/9/27 10:02
 * @Description:
 */
fun ImageView.recycler(){
    drawable?.let {
        if (it is BitmapDrawable){
            (it as BitmapDrawable?)?.bitmap?.run db@{
                if (!this@db.isRecycled){
                    setImageBitmap(null)
                    recycle()
                    HnLogUtils.e("回收房间背景")
                }
                null
            }
        }
    }
}