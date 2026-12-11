package com.yeyinglove.cheng.extra

import android.content.Intent
import android.os.Bundle
import com.bytedance.scene.Scene
import com.bytedance.scene.ui.SceneActivity
import com.hn.library.manager.HnAppManager
import com.hn.library.statusbar.HnStatusBarCompat
import com.yeyinglove.cheng.extra.base.EmptyHolderScene
import com.yeyinglove.cheng.extra.base.toScene

class MySceneActivity : SceneActivity() {
    override fun getHomeSceneClass(): Class<out Scene> {
        val path = intent.getStringExtra("path")
        val scene = path?.toScene() ?: EmptyHolderScene()
        return scene::class.java
    }

    override fun getHomeSceneArguments(intent: Intent?): Bundle? {
        return intent?.getBundleExtra("args")
    }

    override fun supportRestore() = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HnAppManager.getInstance().addActivity(this)
        HnStatusBarCompat.translucentStatusBar(this, true)
        HnStatusBarCompat.changeToLightStatusBar(this)
    }

    override fun onDestroy() {
        super.onDestroy()
        HnAppManager.getInstance().finishActivity(this)
    }
}