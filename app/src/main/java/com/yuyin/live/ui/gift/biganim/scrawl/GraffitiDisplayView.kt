package com.yuyin.live.ui.gift.biganim.scrawl

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnUiUtils
import io.reactivex.Observable
import io.reactivex.schedulers.Schedulers
import java.util.HashMap
import java.util.concurrent.TimeUnit

/**
 * 展示涂鸦礼物
 */
class GraffitiDisplayView @JvmOverloads constructor(context: Context, attributeSet: AttributeSet? = null, defStyleAttr: Int = 0) : View(context, attributeSet, defStyleAttr) {

    private var toDrawGraffitiPositions: ArrayList<GraffitiPosition> = ArrayList()
    private var bitmapData = HashMap<String, Bitmap>()
    private var cleared: Boolean = false
    @SuppressLint("CheckResult")
    fun display(originWidth: Int, originHeight: Int, path: List<GraffitiPosition>, bitmaps: HashMap<String, Bitmap>, finishCallback: (() -> Unit)? = null) {
        visibility = View.VISIBLE
        valuas = 1f
        cleared = false;
        this.bitmapData.clear()
        this.bitmapData = bitmaps;
        val pointCount = path.size.toLong()
        Observable.intervalRange(0, pointCount+1 , 0, 70, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(Schedulers.io())
                .subscribe {
                    if (it == pointCount) {
                        finishCallback?.invoke()
                    } else {
                        toDrawGraffitiPositions.add(path[it.toInt()])
                        postInvalidate()
                    }
                }
    }

    @SuppressLint("DrawAllocation")
    override fun onDraw(canvas: Canvas) {
        if (cleared) {
            val paint = Paint().apply {
                color = Color.TRANSPARENT
                xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
            }
            canvas.apply {
                val width = width.toFloat()
                val height = height.toFloat()
                val layerId = saveLayer(0f, 0f, width, height, null, Canvas.ALL_SAVE_FLAG)
                drawRect(0f, 0f, width, height, paint)
                restoreToCount(layerId)
            }
            cleared = false
        } else if (bitmapData!!.size > 0 && toDrawGraffitiPositions!!.size > 0) {
            toDrawGraffitiPositions!!.apply {
                for (i in 0 until size) {
                    this[i].apply {
                        if (bitmapData!!.containsKey(gift!!.giftImage) && !bitmapData!![gift!!.giftImage]!!.isRecycled!!) {
                            val matrix = Matrix();
                            matrix.postScale(valuas, valuas);
                            val dstbmp = bitmapData[gift?.giftImage]?.let {
                                Bitmap.createBitmap(
                                    it, 0, 0, bitmapData[gift?.giftImage]!!.width,
                                    bitmapData[gift?.giftImage]!!.height, matrix, true)
                            }
                            if (dstbmp != null) {
                                canvas.drawBitmap(dstbmp!!, x - HnDimenUtil.dp2px(HnUiUtils.getContext(), 18f) * valuas,
                                        y - HnDimenUtil.dp2px(HnUiUtils.getContext(), 18f) * valuas, null)
                                dstbmp.recycle()
                            }
                        }
                    }
                }
            }
        }
    }

    //清除缓存
    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        dismiss()
    }


    fun dismiss() {
        if (cleared) return
        cleared = true;
        invalidate()
        toDrawGraffitiPositions.clear()
        bitmapData.clear()
    }

    var valuas: Float = 1f;
    fun startAnim(finishCallback: (() -> Unit)? = null) {
        val anim = ValueAnimator.ofFloat(1f, 1.5f, 0.2f)
        anim.repeatCount = 0 //设置无限重复
        anim.duration = 1500
        anim.addUpdateListener { animation ->
            valuas = animation.animatedValue as Float
            postInvalidate()
        }
        anim.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationCancel(animation: Animator) {
                super.onAnimationCancel(animation)
                finishCallback?.invoke()
            }

            override fun onAnimationEnd(animation: Animator) {
                super.onAnimationEnd(animation)
                finishCallback?.invoke()
            }

            override fun onAnimationPause(animation: Animator) {
                super.onAnimationPause(animation)
                finishCallback?.invoke()
            }
        })
        anim.start()
    }

}