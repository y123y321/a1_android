package com.hn.library.view

import android.app.Activity
import android.os.Bundle
import android.widget.FrameLayout
import com.facebook.drawee.backends.pipeline.Fresco
import java.lang.ref.WeakReference

class HeadWearTestActivity : Activity() {
    lateinit var container: FrameLayout
        private set

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Fresco.initialize(applicationContext)
        container = FrameLayout(this)
        setContentView(container)
        current = WeakReference(this)
    }

    override fun onDestroy() {
        if (current.get() === this) current.clear()
        super.onDestroy()
    }

    companion object {
        @Volatile
        var current = WeakReference<HeadWearTestActivity>(null)
    }
}
