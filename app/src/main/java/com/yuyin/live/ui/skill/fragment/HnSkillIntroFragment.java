package com.yuyin.live.ui.skill.fragment;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;

import butterknife.BindView;

/**
 * 项目介绍
 */

public class HnSkillIntroFragment extends BaseScollFragment implements BaseRequestStateListener {

    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mFrame)
    FrameLayout mFrame;

    private WebView webView;
    private String mUrl;

    public static HnSkillIntroFragment getInstance() {
        HnSkillIntroFragment fragment = new HnSkillIntroFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_skill_intro;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (getArguments() != null){
            mUrl = getArguments().getString("id");
        }
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        initWebView();
    }

    private void initWebView() {
        if (mActivity == null || mFrame == null) return;
        webView = new WebView(mActivity);
        webView.setLayoutParams(new FrameLayout.LayoutParams
                (FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        mFrame.addView(webView);

        WebSettings settings = webView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true); // 缩放至屏幕的大小
//        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);// 打开本地缓存提供JS调用,至关重要
        settings.setAppCacheMaxSize(1024 * 1024 * 8);// 实现8倍缓存
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        String appCachePath = mActivity.getApplication().getCacheDir().getAbsolutePath();
        settings.setAppCachePath(appCachePath);
        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (mActivity == null || mActivity.isFinishing()) return;
                if (newProgress >= 80) {
                    if (mLoadingLayout != null)
                        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
                }
            }
        });
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return super.shouldOverrideUrlLoading(view, url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                if (handler != null) {
                    handler.proceed();
                }
                super.onReceivedSslError(view, handler, error);
            }

            @Override
            public boolean shouldOverrideKeyEvent(WebView view, KeyEvent event) {
                return super.shouldOverrideKeyEvent(view, event);
            }
        });
        webView.setDownloadListener((url, userAgent, contentDisposition, mimeType, contentLength) -> {
            // H5中包含下载链接的话让外部浏览器去处理
            if (mActivity == null || mActivity.isFinishing()) return;
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
        loadWebUrl();
    }

    private void loadWebUrl() {
        if (TextUtils.isEmpty(mUrl) || webView == null) return;
        webView.loadDataWithBaseURL(null,mUrl, "text/html", "utf-8", null);
    }

    private void destroyWeb() {
        if (webView != null) {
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

    @Override
    public void onPause() {
        super.onPause();
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override
    public void onResume() {
        if (webView != null) {
            webView.onResume();
            webView.getSettings().setJavaScriptEnabled(true);
        }
        super.onResume();
    }

    @Override
    public void onStop() {
        super.onStop();
        if (webView != null)
            webView.getSettings().setJavaScriptEnabled(false);
    }

    @Override
    public void onDestroy() {
        destroyWeb();
        super.onDestroy();
    }

    @Override
    public void fetchData() {

    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {

    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }

    @Override
    public void gotoTop() {
        super.gotoTop();
    }

    @Override
    public void pullToRefresh() {
        fetchData();
    }

    @Override
    public void refreshComplete() {

    }


    @Override
    public View getScrollableView() {
        return null;
    }
}
