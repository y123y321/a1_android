package com.yuyin.live.utils

import com.hn.library.control.HnUserControl

object QuickStartUtils {
    /**
     * 使用当前登录用户id，保证客户端加载游戏与服务端换取code使用同一个用户身份。
     */
    @JvmStatic
    fun genUserID(): String {
        return HnUserControl.getInstance().getUserId()
    }

}
