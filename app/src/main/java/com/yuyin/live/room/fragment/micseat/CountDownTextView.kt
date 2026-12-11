package com.yuyin.live.room.fragment.micseat

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

class CountDownTextView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : AppCompatTextView(context, attrs, defStyleAttr) {

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        doDetach()
    }

    override fun onStartTemporaryDetach() {
        super.onStartTemporaryDetach()
        doDetach()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        doAttach()
    }

    override fun onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach()
        doAttach()
    }

    private fun doDetach() {
        mainScope?.cancel()
    }

    private var mainScope: CoroutineScope? = null
    private fun doAttach() {
        doDetach()
        if (timeMillis == 0L) {
            return
        }
        updateView()
        MainScope().also {
            mainScope = it
        }.launch {
            while (true) {
                delay(1000)
                updateView()
            }
        }
    }

    /***
     * 结束时间
     */
    private var timeMillis: Long = 0

    /**
     * 到期后是否自动结束
     */
    private var autoStop: Boolean = true
    private var textFormat: CountDownTextFormat? = null
    private val defaultTextFormat by lazy {
        object : CountDownTextFormat {
            override fun format(h: Int, m: Int, s: Int): String {
                return String.format("%02d:%02d:%02d", h, m, s)
            }
        }
    }

    fun setData(timeMillis: Long, autoStop: Boolean, textFormat: CountDownTextFormat? = null) {
        this.textFormat = textFormat
        this.timeMillis = timeMillis
        this.autoStop = autoStop
        doAttach()
    }

    private fun updateView() {
        val seconds = (timeMillis - System.currentTimeMillis()).div(1000).toInt()
        if (autoStop && seconds <= 0) {
            doDetach()
            text = (textFormat ?: defaultTextFormat).format(0, 0, 0)
            return
        }
        var duration = seconds.absoluteValue
        val hours = duration / 3600
        if (hours > 0) {
            duration %= 3600
        }
        val minutes = duration / 60
        if (minutes > 0) {
            duration %= 60
        }
        text = (textFormat ?: defaultTextFormat).format(hours, minutes, duration)
    }
}

interface CountDownTextFormat {
    fun format(h: Int, m: Int, s: Int): String
}