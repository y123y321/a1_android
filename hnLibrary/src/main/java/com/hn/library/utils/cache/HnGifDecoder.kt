package com.hn.library.utils.cache

/**
 * @Author: weijun
 * @Date: 2021/8/30 17:01
 * @Description:
 */
class HnGifDecoder(vararg resId: Int){

    private val resList = arrayListOf<Int>()

    init {
        takeIf { resId.isNotEmpty() } ?.run { resId.forEach { resList.add(it) } }
    }

    fun a(){

    }

}