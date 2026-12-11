package com.hn.library

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle

interface RoutePath {
    companion object {
        const val mainModule = "/main/service"
        const val game = "/extra/game"
        const val accountList = "/extra/accountList"
        const val relationList = "/extra/relationList"
        const val myRelation = "/extra/myRelation"
        const val bidingRule = "/extra/bidingRule"
        const val pay = "/extra/pay"
        const val rechargeYB = "/extra/rechargeYB"
        const val withdrawYB = "/extra/withdrawYB"
        const val withdrawYBLog = "/extra/withdrawYBLog"
        const val cardList = "/extra/cardList"
        const val bankList = "/extra/bankList"
        const val walletPassword = "/extra/walletPassword"
        const val checkWalletPassword = "/extra/checkWalletPassword"
        const val withdrawType = "/extra/withdrawType"
        const val gameList = "/extra/gameList"
        const val h5Game = "/extra/h5Game"
        const val capsuleToys = "/extra/capsuleToys"

    }
}

class Router {
    companion object {
        /**
         * 使用MySceneActivity作为容器打开指定的Scene
         */
        fun openScene(
            context: Context,
            path: String,
            args: Bundle? = null,
        ) {
            val intent = Intent()
            intent.setComponent(
                ComponentName(
                    context.packageName,
                    "com.yeyinglove.cheng.extra.MySceneActivity"
                )
            )
            intent.putExtra("path", path)
            if (args != null) {
                intent.putExtra("args", args)
            }
            if (RoutePath.pay == path) intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            context.startActivity(intent)
        }

        fun openDialogScene(
            context: Context,
            path: String,
            args: Bundle? = null,
        ) {
            val intent = Intent()
            intent.setComponent(
                ComponentName(
                    context.packageName,
                    "com.yeyinglove.cheng.extra.TransparentSceneActivity"
                )
            )
            intent.putExtra("path", path)
            if (args != null) {
                intent.putExtra("args", args)
            }
            if (RoutePath.pay == path) intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            context.startActivity(intent)
        }
    }
}

interface SceneDelegateWrapper {
    fun onBackPressed(): Boolean
    fun toNamed(path: String, args: Bundle? = null, resultCallback: ((Any?) -> Unit)? = null)
}