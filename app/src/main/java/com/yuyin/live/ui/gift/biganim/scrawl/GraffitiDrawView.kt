package com.yuyin.live.ui.gift.biganim.scrawl

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.event.HnGiftEvent
import java.util.*
import kotlin.collections.ArrayList
import kotlin.collections.containsKey
import kotlin.collections.forEach
import kotlin.collections.get
import kotlin.math.sqrt


/**
 * 绘制涂鸦礼物
 */
class GraffitiDrawView @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) : View(context, attrs, defStyleAttr) {

    private var bitmapData = HashMap<String, Bitmap>()
    private var bitmap: Bitmap? = null
    private var mGift: HnGiftEvent? = null
    private var lastX: Float = 0f
    private var lastY: Float = 0f

    private var cleared: Boolean = false

    private var positions = ArrayList<GraffitiPosition>()


    private val maxCount: Int = 88
    private var count: Int = 0;
    var onPointsChanged: ((ArrayList<GraffitiPosition>) -> Unit)? = null


    fun revocation() {
        if (positions.size == 0) {
            cleared = true
        } else {
            val count1 = positions[positions.size - 1].count
            for (i in positions.size - 1 downTo 0) {
                if (positions[i].count == count1) {
                    positions.removeAt(i);
                }
            }
        }
        invalidate()
        onPointsChanged?.invoke(positions)
    }


    fun clear() {
        cleared = true
        positions.clear()
        invalidate()
        onPointsChanged?.invoke(positions)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
    }
    fun recycler() {
        HnLogUtils.e("Scrawl----bitmap销毁")
//        bitmapData.forEach {
//            it?.run {
//                if (!isRecycled) {
//                    recycle()
//                }
//            }
//        }
//        bitmapData.clear()
    }

    fun setPicBitmap(bit: Bitmap, gift: HnGiftEvent) {
        if (!bitmapData.containsKey(gift.giftImage)) {
            bitmapData.put(gift.giftImage,bit);
        }
        mGift = gift;
        bitmap = bit;

    }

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
            count = 0
            cleared = false
        } else {
            if (positions.size >= maxCount) {
                HnToastUtils.showCenterToast("最多绘制${maxCount}个礼物")
            }
            if (positions.size > 0 && bitmapData.size > 0) {
                positions.forEach {
                    if (bitmapData.containsKey(it.gift?.giftImage)&& !bitmapData[it.gift?.giftImage]!!.isRecycled)
                        bitmapData[it.gift?.giftImage]?.let { it1 -> canvas.drawBitmap(it1, it.x, it.y, null) }
                }
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        when (event?.action) {
            MotionEvent.ACTION_DOWN -> {
                count++;
            }
            MotionEvent.ACTION_MOVE -> {
                val moveX = event.x
                val moveY = event.y
                bitmap?.let {
                    val space = if (it.width < it.height) it.width else it.height
                    if (sqrt(((moveX - lastX) * (moveX - lastX) + (moveY - lastY) * (moveY - lastY)).toDouble()) >= space) {
                        if (positions.size < maxCount) {
                            positions.add(GraffitiPosition(moveX, moveY, mGift, count))
                            invalidate()
                            onPointsChanged?.invoke(positions)
                            lastX = moveX
                            lastY = moveY
                        } else {
                            HnToastUtils.showCenterToast("最多绘制${maxCount}个礼物")
                        }
                    }
                }
            }
        }
        return true
    }
}