package com.yuyin.live.ui.account.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;


import com.hn.library.base.BaseActivity;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnIsInstallThirdAppUtil;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;

import java.util.HashMap;
import java.util.Map;


/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：优播
 * 类描述：用于加载H5界面
 * 创建人：mj
 * 创建时间：
 * 修改人：
 * 修改时间：2017/3/6 16:16
 * 修改备注：
 * Version:  1.0.0
 */
public class HnH5PayActivity extends BaseActivity implements HnLoadingLayout.OnReloadListener {

    public static final String Recharge = "recharge";
    public static final String VipMember = "vipMember";
    private static final String H5_PAY_REFERER = "https://srv2-api.wanyou.chat";

    private WebView mWebView;
    private HnLoadingLayout mHnLoadingLayout;

    public static boolean isShow = false;


    public static void luncher(Activity activity, String title, String url, String type) {
        activity.startActivity(new Intent(activity, HnH5PayActivity.class).putExtra("title", title)
                .putExtra("url", url).putExtra("type", type));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_h5_pay;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(true);
        setSwipeBackEnable(false);
        mWebView = findViewById(R.id.mWebView);
        mHnLoadingLayout = findViewById(R.id.activity_hn_web_page);
        mHnLoadingLayout.setStatus(HnLoadingLayout.Success);
        mHnLoadingLayout.setOnReloadListener(this);
        setShowBack(true);
        setTitle(getIntent().getStringExtra("title"));
        initWebView();
        loadUrlWithReferer(getIntent().getStringExtra("url"));
    }


    /**
     * 初始化webview
     */
    private void initWebView() {

        //如果访问的页面中有Javascript，则webview必须设置支持Javascript
        mWebView.getSettings().setJavaScriptEnabled(true);
        mWebView.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);

        mWebView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (isFinishing()) return;
                super.onProgressChanged(view, newProgress);
              /*  if (newProgress == 100) {
                    if (mHnLoadingLayout != null)
                        mHnLoadingLayout.setStatus(HnLoadingLayout.Success);
                }*/
            }

        });

        mWebView.setWebViewClient(new WebViewClient() {

            @Override
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {

                if (sslErrorHandler != null) {
                    sslErrorHandler.proceed();
                } else {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (isFinishing()) return false;
                if (url.startsWith("weixin://wap/pay?")) {
                    if (!HnIsInstallThirdAppUtil.isWeixinAvilible(HnH5PayActivity.this)) {
                        HnToastUtils.showCenterToast(  "请先安装微信客户端");
                    } else {
                        try {
                            Intent intent = new Intent();
                            intent.setAction(Intent.ACTION_VIEW);
                            intent.setData(Uri.parse(url));
                            startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        finish();
                    }
                    return true;
                } else if (url.contains("alipays://platformapi/startApp")) {
                    if (!HnIsInstallThirdAppUtil.checkAliPayInstalled(HnH5PayActivity.this)) {
                        HnToastUtils.showCenterToast( "请先安装支付宝客户端");
                    } else {
                        try {
                            Intent intent = new Intent();
                            intent.setAction(Intent.ACTION_VIEW);
                            intent.setData(Uri.parse(url));
                            startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        finish();
                    }
                    return true;
                } else if (url.contains("wx")) {
                    return super.shouldOverrideUrlLoading(view, url);
                } else {
                    loadUrlWithReferer(url);
                    return true;
                }
            }
        });
    }

    private void loadUrlWithReferer(String url) {
        if (url == null) return;
        Map<String, String> extraHeaders = new HashMap<>();
        extraHeaders.put("Referer", H5_PAY_REFERER);
        if (mWebView != null) {
            mWebView.loadUrl(url, extraHeaders);
        }
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        isShow = true;
    }

    @Override
    public void onReload(View v) {
        if (mWebView != null)
            loadUrlWithReferer(getIntent().getStringExtra("url"));
    }

    @Override
    protected void onStop() {
        super.onStop();
        isShow = false;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mWebView != null && mWebView.getUrl() != null)
            loadUrlWithReferer(mWebView.getUrl());
    }
}
