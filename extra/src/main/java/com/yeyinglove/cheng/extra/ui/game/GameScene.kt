package com.yeyinglove.cheng.extra.ui.game

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.lifecycle.lifecycleScope
import com.alibaba.android.arouter.facade.annotation.Route
import com.bytedance.scene.ktx.isDestroyed
import com.google.gson.Gson
import com.hn.library.RoutePath
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.im.TCChatRoomMgr
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUtils
import com.lzy.okgo.OkGo
import com.tencent.imsdk.v2.V2TIMMessage
import com.yeyinglove.cheng.extra.base.ViewBindingDialog
import com.yeyinglove.cheng.extra.base.finish
import com.yeyinglove.cheng.extra.databinding.SceneGameBinding
import kotlinx.coroutines.launch
import org.json.JSONObject

@Route(path = RoutePath.game)
class GameScene : ViewBindingDialog<SceneGameBinding>() {
    private var mTCChatRoomMgr: TCChatRoomMgr? = null
    private var groupId: String? = null
    private var roomId: String? = null
    private var gameLoadComplete = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val layoutParams = binding.webView.layoutParams
        layoutParams.height = (HnUtils.getWidthInPx(sceneContext) * 1.21).toInt()
        binding.webView.layoutParams = layoutParams
        binding.top.setOnClickListener { finish() }

        val url = arguments?.getString("url")
        roomId = arguments?.getString("roomId")
        if (url == null || roomId == null) return
        binding.webView.apply {
            setBackgroundColor(Color.TRANSPARENT)
//            background?.alpha = 0
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowContentAccess = true
            settings.allowFileAccess = true
            settings.mediaPlaybackRequiresUserGesture = false
            webViewClient = object : WebViewClient() {
                override fun onReceivedHttpError(
                    view: WebView?,
                    request: WebResourceRequest?,
                    errorResponse: WebResourceResponse?
                ) {
                    if (request?.url?.toString() == url) {
                        lifecycleScope.launch {
                            binding.webView.clearCache(true)
                            HnToastUtils.showToastShort("森林茶会打开失败，请稍后重试")
                            finish()
                        }
                    }
                }
            }
            webChromeClient = object : WebChromeClient() {}
            binding.webView.addJavascriptInterface(
                HSBridge(this@GameScene::jsCallNative),
                "HSBridge"
            )
        }

        binding.webView.loadUrl(url)
    }

    override fun onResume() {
        super.onResume()
        binding.webView.onResume()
    }

    override fun onPause() {
        super.onPause()
        binding.webView.onPause()
    }

    override fun onStop() {
        super.onStop()
        gameLoadComplete = false
    }

    override fun onDestroyView() {
        mTCChatRoomMgr?.removeMsgListener()
        mTCChatRoomMgr?.quitGroup(groupId)
        OkGo.cancelTag(OkGo.getInstance().getOkHttpClient(), "GameScene")
        binding.webView.destroy()
        super.onDestroyView()
    }

    private fun joinGroup() {
        //加入茶会群
        if (groupId != null) return//避免重复触发
        groupId = HnUserControl.getInstance().getUserInfo()?.forest_game_group
        if (groupId.isNullOrEmpty()) return
        mTCChatRoomMgr = TCChatRoomMgr.getInstance()
        mTCChatRoomMgr?.joinGroup(groupId)
        mTCChatRoomMgr?.setMessageListener(object : TCChatRoomMgr.TCChatRoomListener {
            override fun onJoinGroupCallback(code: Int, msg: String?) {
            }

            override fun onReceiveMsg(type: Int, content: String?, timMessage: V2TIMMessage?) {
                Log.i("1111111111", content.toString())
                if (!gameLoadComplete) return
                val groupID = timMessage?.groupID
                if (groupID != null && groupID != groupId) return
                content?.let { processMessage(it) }
            }

            override fun onGroupDelete(roomId: String?) {
            }
        })
    }

    private fun processMessage(msg: String) {
        try {
            val obj = JSONObject(msg)
            when (obj.optString("type")) {
                "room_forest_rewards_notify", "room_forest_start_notify" -> {//更新场次
                    val data = obj.getJSONObject("data")
                    data.remove("time")
                    data.remove("user_id")
                    nativeCallJs("nativeCallJsWithGame('${data}')")
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun nativeCallJs(js: String) {
        Log.e("----jsCallNative 场次",Gson().toJson(js))
        if (!gameLoadComplete || !isVisible) return
        lifecycleScope.launch {
            binding.webView.evaluateJavascript("javascript:$js", null)
        }
    }

    private fun jsCallNative(json: String) {
        Log.e("----jsCallNative",Gson().toJson(json))
        try {
            val obj = JSONObject(json)
            when (obj.optString("action")) {
                "backToNative" -> lifecycleScope.launch { finish() }
                "popMessage" -> lifecycleScope.launch {
                    try {
                        val msg = obj.getJSONObject("data").getString("string")
                        if (!msg.isNullOrEmpty()) {
                            HnToastUtils.showToastShort(msg)
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }

                "getRoomId" -> nativeCallJs("nativeCallJsWithGame('{\"action\":\"getRoomId\",\"data\":{\"roomId\":\"$roomId\"}}')")
                "getRoomType" -> nativeCallJs("nativeCallJsWithGame('{\"action\":\"getRoomType\",\"data\":{\"type\":\"1\"}}')")
                "gameLoadComplete" -> {
                    //webview hidden状态无法调用js
                    gameLoadComplete = true
                    lifecycleScope.launch { joinGroup() }
                }

                "apiRequest" -> {
                    val url = obj.optString("url") ?: return
                    //去掉前面的v2和后面的.json
                    var requestUrl = url;
                    if (url.startsWith("v2/")) {
                        requestUrl = requestUrl.substring(2)
                    }
                    if (url.endsWith(".json")) {
                        requestUrl = requestUrl.substring(0, requestUrl.length - 5)
                    }

                    val request = OkGo.post<String>(NetConstant.setHttpUrl(requestUrl))
                    obj.optJSONObject("data")?.let {
                        it.keys().forEach { k ->
                            request.params(k, it.get(k).toString())
                        }
                    }
                    request
                        .tag("GameScene")
                        .execute(object : JsonCallback<String>() {
                            override fun onRequestSuccess(model: String?, response: String?) {
                                if (model.isNullOrEmpty()) return
                                var data: String? = null
                                try {
                                    val params = JSONObject(model)
                                    if (params.optInt("code") != 1) {
                                        val msg = params.optString("msg")
                                        if (!msg.isNullOrEmpty()) {
                                            HnToastUtils.showToastShort(msg)
                                        }
                                        return
                                    }
                                    params.remove("status")
                                    params.remove("msg")
                                    params.put("action", "apiRequest")
                                    params.put("url", url)
                                    data = params.toString()
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                                nativeCallJs("nativeCallJsWithGame('$data')")
                            }

                            override fun onRequestFailure(code: Int, msg: String?) {
                            }
                        })
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}


class HSBridge(private val handler: (String) -> Unit) {
    @JavascriptInterface
    fun jsCallNativeWithGame(json: String?) {
//        Log.i("1111111111", "jsCallNativeWithGame $json")
        if (json.isNullOrEmpty()) return
        handler(json)
    }
}