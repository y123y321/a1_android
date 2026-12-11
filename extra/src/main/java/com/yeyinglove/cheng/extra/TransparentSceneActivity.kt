package com.yeyinglove.cheng.extra

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bytedance.scene.NavigationSceneUtility
import com.bytedance.scene.Scene
import com.bytedance.scene.SceneDelegate
import com.hn.library.manager.HnAppManager
import com.hn.library.statusbar.HnStatusBarCompat
import com.yeyinglove.cheng.extra.base.EmptyHolderScene
import com.yeyinglove.cheng.extra.base.toScene

class TransparentSceneActivity : AppCompatActivity() {

    private var mDelegate: SceneDelegate? = null

    override fun onBackPressed() {
        if (this.mDelegate?.onBackPressed() != true) {
            super.onBackPressed()
        }
    }

    fun topScene(): Scene? = mDelegate?.navigationScene?.currentScene

    private fun getHomeSceneClass(): Class<out Scene> {
        val path = intent.getStringExtra("path")
        val scene = path?.toScene() ?: EmptyHolderScene()
        return scene::class.java
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val arguments = intent?.getBundleExtra("args")
        this.mDelegate = NavigationSceneUtility.setupWithActivity(this, getHomeSceneClass())
            .rootSceneArguments(arguments)
            .drawWindowBackground(false)
            .supportRestore(false).build()
//        HnAppManager.getInstance().addActivity(this)
        HnStatusBarCompat.translucentStatusBar(this, true)
        HnStatusBarCompat.changeToLightStatusBar(this)
    }

//    override fun onDestroy() {
//        super.onDestroy()
//        HnAppManager.getInstance().finishActivity(this)
//    }
}