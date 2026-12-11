package com.yeyinglove.cheng.extra.ui.pay

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import com.alibaba.android.arouter.facade.annotation.Route
import com.hn.library.RoutePath
import com.yeyinglove.cheng.extra.base.BaseScene

@Route(path = RoutePath.pay)
class PayScene : BaseScene() {
    private var webView: WebView? = null
    override fun onCreateContentView(
        inflater: LayoutInflater,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ): View {
        return WebView(requireSceneContext()).apply {
            webView = this
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowContentAccess = true
            settings.allowFileAccess = true
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val url = request?.url?.toString()
                    if (url != null) {
                        if (url.startsWith("weixin://")
                            || url.startsWith("alipays://")
                            || url.startsWith("alipay://")
                        ) {
                            try {
                                val intent = Intent()
                                intent.setAction(Intent.ACTION_VIEW)
                                intent.setData(Uri.parse(url))
                                sceneContext?.startActivity(intent)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            return true
                        }
                    }
                    return super.shouldOverrideUrlLoading(view, request)
                }
            }
            arguments?.getString("url")?.let {
                loadUrl(it)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        webView?.destroy()
        webView = null
    }
}