package com.hn.library.ext

/**
 * @Author: weijun
 * @Date: 2021/4/19 15:52
 * @Description:
 */
sealed class BooleanExt<out T>
object Otherwise : BooleanExt<Nothing>()
class WithData<T>(val data: T) : BooleanExt<T>()

inline fun <T : Any> Boolean.yes(block: () -> T) =
        when {
            this -> WithData(block())
            else -> Otherwise
        }

inline fun <T> Boolean.no(block: () -> T) = when {
    this -> Otherwise
    else -> WithData(block())
}

inline fun <T> BooleanExt<T>.otherwise(block: () -> T): T =
        when (this) {
            is Otherwise -> block()
            is WithData -> this.data
        }

data class Point(val x: Int, val y: Int)

operator fun Point.unaryMinus() = Point(-x, -y)

