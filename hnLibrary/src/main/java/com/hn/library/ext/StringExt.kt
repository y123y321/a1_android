package com.hn.library.ext

import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnToastUtils

/**
 * @Author: weijun
 * @Date: 2021/6/16 11:17
 * @Description:
 */

fun String.toast() = isEmpty().no { HnToastUtils.showCenterToast(this) }

fun String.logE(tag:String = "") = HnLogUtils.e("", "$tag $this")

fun String.removeEnd(): String = substring(0, length - 1)