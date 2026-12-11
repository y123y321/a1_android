package com.yuyin.live.widget.voice

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/12/6 12:13
 * @Description:
 */
class ProgressRecordView : View {

    private var diameter = 0F
    private var barPressWidth = 0F
    private var barPressColor = 0xFFFFFFFF.toInt()
    private var bgPressColor = 0xFFFFFFFF.toInt()
    private var bgWidth = diameter
    private var bgPressAlwaysShow = false

    private var bgInnerWidth = 0F
    private var bgInnerColor = 0xFFFFFFFF.toInt()
    private var bgColor = 0xFFFFFFFF.toInt()

    private val pressPaint by lazy(LazyThreadSafetyMode.NONE) {
        Paint().apply {
            color = barPressColor
            isAntiAlias = true
            style = Paint.Style.STROKE
            strokeWidth = barPressWidth
        }
    }
    private val pressBgPaint by lazy(LazyThreadSafetyMode.NONE) {
        Paint().apply {
            color = bgPressColor
            isAntiAlias = true
            style = Paint.Style.FILL
        }
    }
    private val bgPaint by lazy(LazyThreadSafetyMode.NONE) {
        Paint().apply {
            color = bgColor
            isAntiAlias = true
            style = Paint.Style.FILL
        }
    }
    private val bgInnerPaint by lazy(LazyThreadSafetyMode.NONE) {
        Paint().apply {
            color = bgInnerColor
            isAntiAlias = true
            style = Paint.Style.FILL
        }
    }
    private val pressBarBounds = RectF()

    var pressing = false
    var progress = 0f //0 ~ 360
        set(value) {
            field = value
            postInvalidate()
        }

    constructor(context: Context) : this(context, null)
    constructor(context: Context, attrs: AttributeSet?) : this(context, attrs, 0)
    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr) {
        context.obtainStyledAttributes(attrs, R.styleable.ProgressRecordView)?.run {
            //宽度都是指直径
            barPressWidth = getDimension(R.styleable.ProgressRecordView_pr_barPressWidth, barPressWidth)
            bgInnerWidth = getDimension(R.styleable.ProgressRecordView_pr_bgInnerWidth, bgInnerWidth)
            bgWidth = getDimension(R.styleable.ProgressRecordView_pr_bgWidth, bgWidth)

            barPressColor = getColor(R.styleable.ProgressRecordView_pr_barPressColor, barPressColor)
            bgPressColor = getColor(R.styleable.ProgressRecordView_pr_bgPressColor, bgPressColor)
            bgInnerColor = getColor(R.styleable.ProgressRecordView_pr_bgInnerColor, bgInnerColor)
            bgColor = getColor(R.styleable.ProgressRecordView_pr_bgColor, bgColor)
            bgPressAlwaysShow = getBoolean(R.styleable.ProgressRecordView_pr_bgAlwaysShow, false)
            recycle()
        }
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        super.onMeasure(widthMeasureSpec, widthMeasureSpec)
        //以宽度为准的正方形
    }

    override fun onSizeChanged(w: Int, h: Int, oldWidth: Int, oldHeight: Int) {
        super.onSizeChanged(w, h, oldWidth, oldHeight)
        diameter = w.toFloat()
        pressBarBounds.set(barPressWidth / 2,
                barPressWidth / 2,
                width - barPressWidth / 2,
                height - barPressWidth / 2)
    }

    override fun onDraw(canvas: Canvas?) {
        super.onDraw(canvas)
        canvas?.apply {
            if (bgPressAlwaysShow) {
                drawCircle(diameter / 2, diameter / 2, diameter / 2 - 1, pressBgPaint)
                drawCircle(diameter / 2, diameter / 2, bgInnerWidth / 2, bgInnerPaint)
            }
            if (pressing) {
                if (!bgPressAlwaysShow) {
                    drawCircle(diameter / 2, diameter / 2, diameter / 2 - 1, pressBgPaint)
                }
                drawArc(pressBarBounds, -90F, progress, false, pressPaint)
            } else {
                drawCircle(diameter / 2, diameter / 2, bgWidth / 2, bgPaint)
                if (!bgPressAlwaysShow) {
                    drawCircle(diameter / 2, diameter / 2, bgInnerWidth / 2, bgInnerPaint)
                }
            }
        }
    }
}
