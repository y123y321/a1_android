package com.yeyinglove.cheng.extra.base

import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.util.AttributeSet
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.lifecycle.Lifecycle
import androidx.viewbinding.ViewBinding
import com.alibaba.android.arouter.facade.template.IProvider
import com.bytedance.scene.Scene
import com.bytedance.scene.animation.animatorexecutor.DialogSceneAnimatorExecutor
import com.bytedance.scene.interfaces.PushOptions
import com.bytedance.scene.ktx.navigationScene
import com.bytedance.scene.navigation.NavigationScene
import com.bytedance.scene.navigation.SceneTranslucent
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.yeyinglove.cheng.extra.R
import java.lang.reflect.ParameterizedType


abstract class BaseDialog : Scene(), SceneTranslucent, IProvider {
    override fun init(context: Context?) {
    }

    @JvmField
    protected var cancelable = true

    @JvmField
    protected var canceledOnTouchOutside = false

    open fun setCancelable(cancelable: Boolean) {
        this.cancelable = cancelable
    }

    open fun setCanceledOnTouchOutside(cancel: Boolean) {
        if (cancel && !this.cancelable) {
            this.cancelable = true
        }
        this.canceledOnTouchOutside = cancel
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View {
        return onCreateContentView(inflater, container, savedInstanceState)
            ?: FrameLayout(requireSceneContext())
    }

    abstract fun onCreateContentView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View?

    fun show(hostScene: Scene) {
        if (hostScene.lifecycle.currentState === Lifecycle.State.DESTROYED) {
            return
        }
        val activity: Activity = hostScene.activity ?: return
        if (activity.isFinishing) {
            return
        }
        if (activity.isDestroyed) {
            return
        }
        val navigationScene: NavigationScene = hostScene.navigationScene ?: return
        val options = PushOptions.Builder()
            .setAnimation(DialogSceneAnimatorExecutor())
            .setTranslucent(true)
            .build()
        navigationScene.push(this, options)
    }

    private var callback: (() -> Unit)? = null
    fun setOnDismissListener(callback: () -> Unit): BaseDialog {
        this.callback = callback
        return this
    }

    override fun onDestroyView() {
        super.onDestroyView()
        callback?.invoke()
    }
}

@Suppress("UNCHECKED_CAST")
abstract class ViewBindingDialog<VB : ViewBinding> : BaseDialog() {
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

abstract class AlertDialog(private val bgTranslucent: Boolean = true) : BaseDialog() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.scene_alert_dialog, container, false) as FrameLayout
        view.setBackgroundColor(
            if (bgTranslucent) Color.TRANSPARENT
            else Color.argb(0x80, 0x00, 0x00, 0x00)
        )
        //消耗点击事件防止穿透,同时也监听点击空白区域
        view.setOnClickListener {
            if (canceledOnTouchOutside) {
                navigationScene?.remove(this)
            }
        }

        onCreateContentView(inflater, view, savedInstanceState)?.let {
            view.addView(it, FrameLayout.LayoutParams(-2, -2).apply {
                gravity = Gravity.CENTER
            })
        }
        return view
    }


    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        navigationScene?.addOnBackPressedListener(this) {
            return@addOnBackPressedListener !cancelable
        }
    }
}

@Suppress("UNCHECKED_CAST")
abstract class ViewBindingAlertDialog<VB : ViewBinding> : AlertDialog() {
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


abstract class BottomSheetDialog(private val bgTranslucent: Boolean = true) : BaseDialog() {
    private var mBehavior: BottomSheetBehavior<out FrameLayout>? = null
    private val mBottomSheetCallback = object : BottomSheetBehavior.BottomSheetCallback() {
        override fun onStateChanged(bottomSheet: View, newState: Int) {
            if (newState == BottomSheetBehavior.STATE_HIDDEN) {
                navigationScene?.remove(this@BottomSheetDialog)
            }
        }

        override fun onSlide(bottomSheet: View, slideOffset: Float) {
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View {
        val rootView =
            inflater.inflate(R.layout.scene_bottom_sheet_dialog, container, false) as FrameLayout
        rootView.setBackgroundColor(
            if (bgTranslucent) Color.TRANSPARENT
            else Color.argb(0x80, 0x00, 0x00, 0x00)
        )
        val coordinator = rootView.findViewById<CoordinatorLayout>(R.id.coordinator)
        val bottomSheet = coordinator.findViewById<BottomSheetContentView>(R.id.dialog_content)
        mBehavior = BottomSheetBehavior.from(bottomSheet).apply {
            setBottomSheetCallback(mBottomSheetCallback)
            isHideable = cancelable
//            state = BottomSheetBehavior.STATE_EXPANDED
        }
        onCreateContentView(layoutInflater, bottomSheet, savedInstanceState)?.let {
            bottomSheet.addView(it, -1, -2)
        }
        coordinator.findViewById<View>(R.id.touch_outside).setOnClickListener {
            if (canceledOnTouchOutside && isVisible) {
                navigationScene?.remove(this)
            }
        }
        bottomSheet.mBehavior = mBehavior
        return rootView
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        activity?.window?.let {
            it.clearFlags(67108864)
            it.addFlags(Int.MIN_VALUE)
            it.setLayout(-1, -1)
        }

        navigationScene?.addOnBackPressedListener(this) {
            if (mBehavior?.state != BottomSheetBehavior.STATE_COLLAPSED) {
                mBehavior?.state = BottomSheetBehavior.STATE_COLLAPSED
                return@addOnBackPressedListener true
            }
            return@addOnBackPressedListener false
        }
    }

    override fun onStart() {
        super.onStart()
        if (mBehavior?.state == BottomSheetBehavior.STATE_HIDDEN) {
            mBehavior?.state = BottomSheetBehavior.STATE_COLLAPSED
        }
    }

    override fun onDestroyView() {
        mBehavior?.setBottomSheetCallback(null)
        super.onDestroyView()
    }

    override fun setCancelable(cancelable: Boolean) {
        super.setCancelable(cancelable)
        mBehavior?.isHideable = cancelable
    }

    fun setDraggable(draggable: Boolean) {
        mBehavior?.isHideable = draggable
    }
}

class BottomSheetContentView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private var threshold = 40.dp2px()
    var mBehavior: BottomSheetBehavior<*>? = null
    private var isDraggable = true
    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        if (mBehavior?.isHideable == false) return super.dispatchTouchEvent(ev)
        when (ev.action) {
            MotionEvent.ACTION_DOWN -> {
                if (ev.y > threshold) {
                    isDraggable = mBehavior?.isHideable ?: true;
                    mBehavior?.isHideable = false
                }
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                mBehavior?.isHideable = isDraggable
            }
        }
        return super.dispatchTouchEvent(ev)
    }
}

@Suppress("UNCHECKED_CAST")
abstract class ViewBindingBottomSheetDialog<VB : ViewBinding> : BottomSheetDialog() {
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