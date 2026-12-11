package com.hn.library.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.http.SslError;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

import com.hn.library.R;


/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：
 * 类描述：继承自RelativeLayout封装的WebView加载控件
 * 创建人：Kevin
 * 创建时间：2017/3/29 19:18
 * 修改人：Kevin
 * 修改时间：2017/3/29 19:18
 * 修改备注：
 * Version:  1.0.0
 */
public class HnWebViewWithProgress extends RelativeLayout {


    private Context context;
    public WebView mWebView = null;


    public HnWebViewWithProgress(Context context) {
        super(context);
        this.context = context;
        init();
    }

    public HnWebViewWithProgress(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
        TypedArray attributes = context.obtainStyledAttributes(attrs, R.styleable.WebViewWithProgress);
        attributes.recycle();
        init();
    }

    public HnWebViewWithProgress(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        TypedArray attributes = context.obtainStyledAttributes(attrs, R.styleable.WebViewWithProgress);
        attributes.recycle();
        init();
    }

    private void init() {
        mWebView = new WebView(context);
        this.addView(mWebView, LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
        mWebView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {

                return super.shouldOverrideUrlLoading(view, url);
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                if (handler != null){
                    handler.proceed();
                }
                super.onReceivedSslError(view, handler, error);
            }
        });
    }

    public WebView getWebView() {
        return mWebView;
    }


    public void destroyWeb(WebView webView){
        if (webView != null) {
            webView.onPause();
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            webView.clearHistory();
            ViewGroup parent = (ViewGroup) webView.getParent();
            if (parent != null) {
                parent.removeView(webView);
            }
            webView.destroy();
            webView = null;
        }
    }

}
