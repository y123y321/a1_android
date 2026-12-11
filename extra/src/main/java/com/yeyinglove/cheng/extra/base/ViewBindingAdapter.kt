package com.yeyinglove.cheng.extra.base

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.viewbinding.ViewBinding
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.provider.BaseItemProvider
import com.chad.library.adapter.base.viewholder.BaseViewHolder


import java.lang.reflect.ParameterizedType

@Suppress("UNCHECKED_CAST")
abstract class ViewBindingAdapter<T, VB : ViewBinding>(
    data: MutableList<T>? = null
) : BaseQuickAdapter<T, BindingViewHolder<VB>>(0, data) {

    private val method by lazy {
        val vb = (javaClass.genericSuperclass as ParameterizedType)
            .actualTypeArguments[1] as Class<*>
        vb.getMethod(
            "inflate",
            LayoutInflater::class.java,
            ViewGroup::class.java,
            Boolean::class.java
        )
    }

    override fun onCreateDefViewHolder(parent: ViewGroup, viewType: Int): BindingViewHolder<VB> {
        val binding = method.invoke(null, LayoutInflater.from(parent.context), parent, false) as VB
        return BindingViewHolder(binding)
    }
}


class BindingViewHolder<VB : ViewBinding>(val binding: VB) : BaseViewHolder(binding.root)

@Suppress("UNCHECKED_CAST")
abstract class ViewBindingItemProvider<T, VB : ViewBinding> : BaseItemProvider<T>() {

    var headerLayoutCount: Int = 0

    override val layoutId: Int
        get() = 0

    private val method by lazy {
        val vb = (javaClass.genericSuperclass as ParameterizedType)
            .actualTypeArguments[1] as Class<*>
        vb.getMethod(
            "inflate",
            LayoutInflater::class.java,
            ViewGroup::class.java,
            Boolean::class.java
        )
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
        val binding = method.invoke(null, LayoutInflater.from(parent.context), parent, false) as VB
        return BindingViewHolder(binding)
    }
}
