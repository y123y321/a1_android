package com.hn.library.ext

import kotlin.reflect.KProperty

/**
 * @Author: weijun
 * @Date: 2021/11/8 11:56
 * @Description:
 */
operator fun <T> ActivityViewId<T>.setValue(thisRef: Any, property: KProperty<*>, value: Int) = set(thisRef, value)
operator fun <T> ActivityViewId<T>.getValue(thisRef: Any, property: KProperty<*>) = get()

operator fun <T> ViewId<T>.setValue(thisRef: Any, property: KProperty<*>, value: Int) = set(thisRef, value)
operator fun <T> ViewId<T>.getValue(thisRef: Any, property: KProperty<*>) = get()