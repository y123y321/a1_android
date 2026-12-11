package com.yuyin.live.ui.mine.fragment;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnPrefUtils;
import com.yuyin.live.R;
import com.yuyin.live.manager.HnSuperRichConfig;

import java.util.HashMap;
import java.util.Map;

import butterknife.BindView;

public class HnMostRichFragment extends HnViewPagerBaseFragment {

    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mFrame)
    FrameLayout mFrame;
    private WebView webView;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_most_rich;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (mLoadingLayout != null) {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        }
        initWebView();
    }

    @Override
    public void fetchData() {

    }

    private void initWebView() {
        if (mActivity == null) {
            return;
        }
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
        if (mActivity != null) {
            String appCachePath = mActivity.getApplication().getCacheDir().getAbsolutePath();
            settings.setAppCachePath(appCachePath);
        }
        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (mActivity == null || mActivity.isFinishing()) return;
                if (newProgress >= 80) {
                    if (mLoadingLayout != null) {
                        mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
                    }
                }
            }
        });
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return super.shouldOverrideUrlLoading(view, url);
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
            if (mActivity == null || mActivity.isFinishing()) {
                return;
            }
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
        loadWebUrl();
    }

    private void destroyWeb() {
        if (webView != null) {
            webView.clearCache(true);
            webView.removeAllViews();
            webView.loadUrl("about:blank"); // clearView() should be changed to loadUrl("about:blank"), since clearView() is deprecated now
            webView.freeMemory();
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

    private void loadWebUrl() {
        if (TextUtils.isEmpty(HnSuperRichConfig.getInstance().getH5Url()) || webView == null)
            return;
        Map<String, String> headers = new HashMap<>();
        headers.put("access-token", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        headers.put("Authorization", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        webView.loadUrl(HnSuperRichConfig.getInstance().getH5Url(), headers);
    }

    @Override
    public void onPause() {
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
        if (mActivity != null && mActivity.isFinishing()) {
            destroyWeb();
        }
    }

    @Override
    public void onResume() {
        if (webView != null) {
            webView.onResume();
        }
        super.onResume();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        destroyWeb();
    }

}
