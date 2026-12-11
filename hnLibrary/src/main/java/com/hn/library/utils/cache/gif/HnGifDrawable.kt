package com.hn.library.utils.cache.gif

import android.graphics.ImageDecoder
import android.graphics.drawable.AnimatedImageDrawable
import android.graphics.drawable.Drawable
import android.widget.ImageView
import com.hn.library.R
import com.hn.library.utils.HnLogUtils
import java.io.IOException

/**
 * @Author: weijun
 * @Date: 2021/8/30 11:54
 * @Description:
 */
open class HnGifDrawable  {

    private var resId = 0
    private var animateDrawable:AnimatedImageDrawable ?=  null

    constructor(animateDrawable:AnimatedImageDrawable?):super(){
        this.animateDrawable = animateDrawable
    }

    constructor():super(){

    }

    fun into(imageView: ImageView){
        try {
            animateDrawable?.let { aid ->
                imageView.setImageDrawable(aid)
                aid.apply {
                    repeatCount = AnimatedImageDrawable.REPEAT_INFINITE
                    start()
                    HnLogUtils.e("","LruCacheUtil HnGifDrawable 获取缓存图片成功");
                }
            }
        }catch (e:Throwable){
            e.printStackTrace()
        }
    }

    fun stop(){
        animateDrawable?.stop()
    }
}