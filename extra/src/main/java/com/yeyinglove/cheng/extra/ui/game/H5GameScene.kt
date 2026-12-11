package com.yeyinglove.cheng.extra.ui.game

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.lifecycle.lifecycleScope
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.google.gson.Gson
import com.hn.library.HnBaseApplication
import com.hn.library.RoutePath
import com.hn.library.Router
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.manager.HnAppManager
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.BaseResponseModel
//import com.tencent.msdk.dns.MSDKDnsResolver
import com.yeyinglove.cheng.extra.base.JumpRechargeModel
import com.yeyinglove.cheng.extra.base.ViewBindingDialog
import com.yeyinglove.cheng.extra.base.finish
import com.yeyinglove.cheng.extra.databinding.SceneH5GameBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.HttpURLConnection
import java.net.MalformedURLException
import java.net.URL

@Route(path = RoutePath.h5Game)
class H5GameScene : ViewBindingDialog<SceneH5GameBinding>() {
    private var roomId: String? = null
    private var gameId: String? = null
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val heightRatio = arguments?.getFloat("heightRatio") ?: 1.6f
        val layoutParams = binding.webView.layoutParams
        if (heightRatio <= 0f) {
            //全屏游戏
            layoutParams.height = -1
            binding.closeIv.setOnClickListener { finish() }
        } else {
            layoutParams.height = (HnUtils.getWidthInPx(sceneContext) * heightRatio).toInt()
        }
        binding.webView.layoutParams = layoutParams
        binding.top.setOnClickListener { finish() }

        val url = arguments?.getString("url")
        roomId = arguments?.getString("roomId")
        if (url == null || roomId == null) return
        gameId = arguments?.getString("gameId")
        val name = arguments?.getString("name") ?: "游戏"
        binding.webView.apply {
            if (gameId != null) {
                settings.userAgentString += "Browser_Type/Android_APP"
                settings.allowFileAccessFromFileURLs = true
                settings.allowUniversalAccessFromFileURLs = true
            }
            setBackgroundColor(Color.TRANSPARENT)
//            background?.alpha = 0
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowContentAccess = true
            settings.allowFileAccess = true
            settings.mediaPlaybackRequiresUserGesture = false
            settings.cacheMode = WebSettings.LOAD_NO_CACHE
            webViewClient = object : WebViewClient() {
                override fun onReceivedHttpError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    errorResponse: WebResourceResponse?
                ) {
                    if (request?.url?.toString() == url) {
                        lifecycleScope.launch {
                            binding.webView.clearCache(true)
                            HnToastUtils.showToastShort("${name}打开失败，请稍后重试")
                            finish()
                        }
                    }
                }
            }
            webChromeClient = object : WebChromeClient() {
                private var flag = true
                override fun onProgressChanged(view: WebView?, newProgress: Int) {
                    super.onProgressChanged(view, newProgress)
                    if (flag && newProgress == 100 && heightRatio <= 0f) {
                        flag = false
                        lifecycleScope.launch {
                            delay(3000)
//                            binding.closeIv.visibility = View.VISIBLE
                        }
                    }
                }

                override fun onCloseWindow(window: WebView?) {
                    super.onCloseWindow(window)
                    lifecycleScope.launch { finish() }
                }
            }
            binding.webView.addJavascriptInterface(
                H5GameWebBridge(requireActivity(),roomId ?: "0") { type ->
                    lifecycleScope.launch {
                        when (type) {
                            "web_back" -> finish()
                            "recharge" -> {
                                ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app")
                                    .navigation()
                                finish()
                            }
                        }
                    }
                },
                "android"
            )
        }
//        binding.webView.loadUrl("https://qiniu.wanyou.chat/h5/gobang_prod/index.html")

        binding.webView.loadUrl(url)
    }

    override fun onResume() {
        super.onResume()
        binding.webView.onResume()
        if (gameId != null) {
            binding.webView.evaluateJavascript("javascript:htmlUpdateAmountFun();", null)
        }
    }

    override fun onPause() {
        super.onPause()
        binding.webView.onPause()
    }

    override fun onDestroyView() {
        binding.webView.destroy()
        super.onDestroyView()
        if (gameId != null) {
            OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl("/games/common/leaveGame"))
                .params("gameId", gameId)
                .execute(object : JsonCallback<BaseResponseModel>() {
                    override fun onRequestSuccess(model: BaseResponseModel?, response: String?) {
                    }

                    override fun onRequestFailure(code: Int, msg: String?) {
                    }
                })
        }
    }
}


class H5GameWebBridge(activity: Activity,private val roomId: String, private val jsCallNative: (String) -> Unit) {
    private val activity: Activity = activity

    @JavascriptInterface
    fun getRoomId(): String {
        return roomId
    }

    @JavascriptInterface
    fun getUserId(): String {
        return HnUserControl.getInstance().userId
    }

    @JavascriptInterface
    fun getUserToken(): String {
        return HnPrefUtils.getString(NetConstant.User.TOKEN, "")
    }

    @JavascriptInterface
    fun back(type: String, id: String, refresh: String) {
        jsCallNative(type)
    }

    @JavascriptInterface
    fun appHiddenFun() { //取消游戏页面
        jsCallNative("web_back")
    }

    @JavascriptInterface
    fun getDeviceId(): String {
        return HnBaseApplication.getDeviceId()
    }

    @JavascriptInterface
    fun getUniqueId(): String {
        return HnBaseApplication.getUniqueid()
    }

    @JavascriptInterface
    fun appJumpRechargeFun() {
        ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app").navigation()
    }

    @JavascriptInterface
    fun appJumpRechargeFun(content:String) { // 跳转充值页面
        if (content.isEmpty()) {
            ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app")
                .navigation()
        } else {
            val gson = Gson()
            val model: JumpRechargeModel = gson.fromJson(content, JumpRechargeModel::class.java)
            toRecharge(model.content, model.leftText, model.rightText)
        }
    }


    @JavascriptInterface
    fun appShowAuthenticationFun(message: String) { // 跳转认证
        CommDialog.newInstance(activity).setClickListen(object : CommDialog.TwoSelDialog {
            override fun leftClick() {

            }
            override fun rightClick() {
                if ("R" === HnUserControl.getInstance().userInfo.user_certification_flg
                    || "C" === HnUserControl.getInstance().userInfo.user_certification_flg
                ) {
                    ARouter.getInstance().build("/main/HnRealNameStateActivity", "app")
                        .navigation()
                } else {
                    ARouter.getInstance().build("/main/HnRealNameActivity", "app")
                        .navigation()
                }
            }
        }).setContent(message)
            .setRightText("去认证").showDialog()

    }


    private fun toRecharge(content: String, leftText: String, rightText: String) {

        CommDialog.newInstance(activity).setClickListen(object : CommDialog.TwoSelDialog {
            override fun leftClick() {
            }

            override fun rightClick() {
                ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app")
                    .navigation()
            }
        }).setCanceledOnOutside(false)
//            .setBackGround(R.drawable.comdialog_enough)
//            .setBackGroundLeft(R.drawable.comdialog_enough_left)
//            .setBackGroundRight(R.drawable.comdialog_enough_right)
            .setContent(content)
            .setLeftText(leftText)
            .setRightText(rightText).showDialog()

    }


}