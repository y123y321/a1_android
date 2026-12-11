package com.yeyinglove.cheng.extra

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.IdRes
import com.bytedance.scene.NavigationSceneUtility
import com.bytedance.scene.Scene
import com.bytedance.scene.SceneDelegate
import com.bytedance.scene.animation.animatorexecutor.Android8DefaultSceneAnimatorExecutor
import com.bytedance.scene.animation.animatorexecutor.DialogSceneAnimatorExecutor
import com.bytedance.scene.interfaces.PushOptions
import com.yeyinglove.cheng.extra.base.BaseDialog
import com.yeyinglove.cheng.extra.base.toScene

class RootScene : Scene() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View {
        return View(activity)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.setBackgroundColor(Color.TRANSPARENT)
    }

    companion object {
        fun bindActivity(activity: Activity, @IdRes layoutId: Int): SceneDelegateWrapper {
            val delegate = NavigationSceneUtility.setupWithActivity(activity, RootScene::class.java)
                .toView(layoutId)
                .drawWindowBackground(false)
                .fixSceneWindowBackgroundEnabled(true)
                .sceneBackground(android.R.color.white)
                .supportRestore(false)
                .build()
            return SceneDelegateWrapper(delegate)
        }
    }
}

class SceneDelegateWrapper(private val delegate: SceneDelegate) {
    fun onBackPressed() = delegate.onBackPressed()

    fun toNamed(path: String, args: Bundle? = null) {
        val scene = path.toScene()
        if (args != null) {
            scene.setArguments(args)
        }
        val builder = PushOptions.Builder()
        if (scene is BaseDialog) {
            builder.setAnimation(DialogSceneAnimatorExecutor())
                .setTranslucent(true)
        } else {
            builder.setAnimation(Android8DefaultSceneAnimatorExecutor())
        }
        delegate.navigationScene?.push(scene, builder.build())
    }

    fun topScene(): Scene? = delegate.navigationScene?.currentScene
}