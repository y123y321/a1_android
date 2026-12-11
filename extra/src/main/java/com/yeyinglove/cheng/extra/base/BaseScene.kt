package com.yeyinglove.cheng.extra.base

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.view.WindowCompat
import androidx.viewbinding.ViewBinding
import com.alibaba.android.arouter.facade.template.IProvider
import com.bytedance.scene.Scene
import com.bytedance.scene.group.UserVisibleHintGroupScene
import com.bytedance.scene.ui.template.AppCompatScene
import com.yeyinglove.cheng.extra.dialog.LoadingDialog
import java.lang.reflect.ParameterizedType


abstract class BaseScene : AppCompatScene(), IProvider {
    override fun init(context: Context?) {
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(requireActivity().window, false)
        setStatusBarVisible(false)
        setToolbarVisible(false)
        setNavigationBarVisible(false)
    }

    private var loadingDialog: LoadingDialog? = null
    private var loadingDialogShowing = false

    fun showLoadingDialog(cancelable: Boolean = true) {
        if (loadingDialogShowing) return
        loadingDialogShowing = true
        val dialog = loadingDialog ?: LoadingDialog().also { loadingDialog = it }
        dialog.setCancelable(cancelable)
        dialog.setOnDismissListener { loadingDialogShowing = false }
        dialog.show(this)
    }

    fun hideLoadingDialog() {
        if (!loadingDialogShowing) return
        loadingDialog?.finish()
    }
}

@Suppress("UNCHECKED_CAST")
abstract class ViewBindingScene<VB : ViewBinding> : BaseScene() {
    private var _binding: VB? = null
    protected val binding: VB get() = _binding!!

    override fun onCreateContentView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View? {
        return try {
            val vb = (javaClass.genericSuperclass as ParameterizedType)
                .actualTypeArguments[0] as Class<*>
            _binding = vb.getMethod(
                "inflate",
                LayoutInflater::class.java,
                ViewGroup::class.java,
                Boolean::class.java
            ).invoke(null, inflater, container, false) as VB
            _binding?.root
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class EmptyHolderScene : Scene() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View {
        return View(requireSceneContext())
    }
}

/**
 * tab切换场景子界面继承
 */
abstract class BaseChildScene : UserVisibleHintGroupScene(), IProvider {
    override fun init(context: Context?) {
    }
}

@Suppress("UNCHECKED_CAST")
abstract class ViewBindingChildScene<VB : ViewBinding> : BaseChildScene() {
    private var _binding: VB? = null
    protected val binding: VB get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): ViewGroup {
        return try {
            val vb = (javaClass.genericSuperclass as ParameterizedType)
                .actualTypeArguments[0] as Class<*>
            _binding = vb.getMethod(
                "inflate",
                LayoutInflater::class.java,
                ViewGroup::class.java,
                Boolean::class.java
            ).invoke(null, inflater, container, false) as VB
            _binding?.root as ViewGroup
        } catch (e: Exception) {
            e.printStackTrace()
            FrameLayout(container.context)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}