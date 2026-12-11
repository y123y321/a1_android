package com.yuyin.live.utils

/**
 * 将一些相反的操作放在一起
 */
class Selector(private val selector: () -> Unit, private val unSelector: () -> Unit) {
    var currentState = false
        set(value) {
            field = value
            contraryOperation(value)
        }

    private fun contraryOperation(isSelector: Boolean) {
        if (isSelector) selector() else unSelector.invoke()
    }
}
