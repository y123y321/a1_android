package com.opensource.svgaplayer.utils

import android.app.Activity
import android.os.Bundle
import android.widget.FrameLayout

class TargetSizeTestActivity : Activity() {
    lateinit var container: FrameLayout
        private set

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        container = FrameLayout(this)
        setContentView(container)
    }
}
