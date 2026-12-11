package com.yuyin.live.ui.login.activity

import com.hn.library.manager.HnAppManager

/**
 * @Author: weijun
 * @Date: 2021/6/16 11:24
 * @Description:登录成功后
 */

fun finishLoginActivity(){
    HnAppManager.getInstance().apply {
        finishActivity(HnLoginActivity::class.java)
        finishActivity(HnLoginTouristActivity::class.java)
        finishActivity(HnLoginByPwdActivity::class.java)
        finishActivity(HnVerifyCodeActivity::class.java)
        finishActivity(HnMultiAccountActivity::class.java)
        finishActivity(HnChangeDeviceVerifyActivity::class.java)
    }
}