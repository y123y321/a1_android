package com.yuyin.live.ui.web;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.text.HtmlCompat;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;

import com.yuyin.live.R;

import java.util.HashMap;
import java.util.Map;

import butterknife.BindView;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import pl.droidsonroids.gif.GifDrawable;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import pl.droidsonroids.gif.GifImageView;


/**
 * 类描述：用于加载H5界面
 * 创建人：mj
 * 创建时间：
 * 修改人：
 * 修改时间：2017/3/6 16:16
 * 修改备注：
 * Version:  1.0.0
 */
public class HnWebFirstActivity extends BaseActivity implements HnLoadingLayout.OnReloadListener {

    private String mRefresh = "N";

    @BindView(R.id.mFrame)
    FrameLayout mFrame;

    @BindView(R.id.mIvBack)
    AppCompatImageButton mIvBack;
    @BindView(R.id.bar_title)
    AppCompatTextView mTvTitle;
    @BindView(R.id.bar_subtitle)
    TextView mTvSubtitle;
    @BindView(R.id.mIvBackClose)
    ImageView mIvBackClose;
    @BindView(R.id.mTitleBar)
    Toolbar mTitleBar;
    @BindView(R.id.ivLoading)
    GifImageView ivLoading;
    @BindView(R.id.llEmptyView)
    LinearLayout llEmptyView;

    private WebView webView;

    private String mUrl;
    private String title;

    public static void luncher(Context activity, String title, String url, String type) {
        luncher(activity, title, url, type, "0", "N");
    }

    public static void luncher(Context activity, String title, String url, String type, String bannerId, String shareType) {
        HnAppManager.getInstance().finishActivity(HnWebFirstActivity.class);
        activity.startActivity(new Intent(activity, HnWebFirstActivity.class).putExtra("title", title)
                .putExtra("url", url).putExtra("type", type)
                .putExtra("bannerId", bannerId)
                .putExtra("shareType", shareType)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_web_page;
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            mUrl = intent.getStringExtra("url");
            loadWebUrl();
        }
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        initEmptyView();
        mTvSubtitle.setVisibility(View.GONE);

        title = getIntent().getStringExtra("title");
        if (title == null) {
            title = "";
        }
        mTvTitle.setText(HtmlCompat.fromHtml(title, HtmlCompat.FROM_HTML_MODE_LEGACY));
        mUrl = getIntent().getStringExtra("url");
        if (!TextUtils.isEmpty(mUrl) && mUrl.contains("haveTitle=noTitle")) {
            mTitleBar.setVisibility(View.GONE);
            setImmersionStatue();
        } else if (!TextUtils.isEmpty(mUrl) && mUrl.contains("haveTitle=haveStatue")) {
            mTitleBar.setVisibility(View.GONE);
            setColorStatue(R.color.white, true);
        } else {
            mTitleBar.setVisibility(View.VISIBLE);
            setColorStatue(R.color.white, true);
        }
        //初始化视图
        initView();
        mIvBack.setOnClickListener(view -> {
            if (webView.canGoBack()) {
                webView.goBack(); //goBack()表示返回WebView的上一页面
            } else {
                finish();
            }
        });
        mIvBackClose.setOnClickListener(view -> finish());
        loadWebUrl();
    }

    private void initEmptyView() {
        AnimationTargetSize.cancel(ivLoading);
        AnimationTargetSize.withSize(ivLoading, this::initEmptyView);
    }

    private void initEmptyView(int targetWidth, int targetHeight) {
        Observable.create(new ObservableOnSubscribe<GifDrawable>() {
            @Override
            public void subscribe(ObservableEmitter<GifDrawable> e) throws Exception {
                GifDrawable gifFromResource = SizedGifDrawable.fromResource(getResources(), R.drawable.icon_def_refresh,
                        targetWidth, targetHeight);
                e.onNext(gifFromResource);
                e.onComplete();
            }
        })
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe(result -> {
                    if (result != null && ivLoading != null) {
                        ivLoading.setImageDrawable(result);
                    }
                });
    }

    /**
     * 初始化视图
     */
    private void initView() {

        setShowBack(true);
        webView = new WebView(this);
        webView.setLayoutParams(new FrameLayout.LayoutParams
                (FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        mFrame.addView(webView);
        initWebView();
    }

    /**
     * 初始化webview
     */
    private void initWebView() {
        WebSettings settings = webView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true); // 缩放至屏幕的大小
//        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(!HnUrl.isAgreementPage(mUrl));
        settings.setDomStorageEnabled(true);// 打开本地缓存提供JS调用,至关重要
        settings.setAppCacheMaxSize(1024 * 1024 * 8);// 实现8倍缓存
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        String appCachePath = getApplication().getCacheDir().getAbsolutePath();
        settings.setAppCachePath(appCachePath);
        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (isFinishing()) return;
                if (newProgress >= 80) {
                    if (llEmptyView != null) {
                        llEmptyView.setVisibility(View.GONE);
                    }
                }
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                if (TextUtils.isEmpty(title)) {
                    if (HnWebFirstActivity.this.title == null) {
                        HnWebFirstActivity.this.title = "";
                    }
                    mTvTitle.setText(HtmlCompat.fromHtml(HnWebFirstActivity.this.title, HtmlCompat.FROM_HTML_MODE_LEGACY));
                } else {
                    mTvTitle.setText(HtmlCompat.fromHtml(title, HtmlCompat.FROM_HTML_MODE_LEGACY));
                }
                super.onReceivedTitle(view, title);
            }

        });
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (HnUrl.isAgreementPage(mUrl)) {
                    return !"https".equals(Uri.parse(url).getScheme()) || !HnUrl.isAgreementPage(url);
                }
                if (mTitleBar != null) {
                    if (!TextUtils.isEmpty(url) && url.contains("haveTitle=noTitle")) {
                        mTitleBar.setVisibility(View.GONE);
                        setImmersionStatue();
                    } else if (!TextUtils.isEmpty(url) && url.contains("haveTitle=haveStatue")) {
                        mTitleBar.setVisibility(View.GONE);
                        setColorStatue(R.color.white, true);
                    } else {
                        mTitleBar.setVisibility(View.VISIBLE);
                        setColorStatue(R.color.white, true);
                    }
                }
//                view.loadUrl(url);
                return super.shouldOverrideUrlLoading(view, url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (mTitleBar != null) {
                    if (!TextUtils.isEmpty(url) && url.contains("haveTitle=noTitle")) {
                        mTitleBar.setVisibility(View.GONE);
                        setImmersionStatue();
                    } else if (!TextUtils.isEmpty(url) && url.contains("haveTitle=haveStatue")) {
                        mTitleBar.setVisibility(View.GONE);
                        setColorStatue(R.color.white, true);
                    } else {
                        mTitleBar.setVisibility(View.VISIBLE);
                        setColorStatue(R.color.white, true);
                    }
                }
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                if (HnUrl.isAgreementPage(mUrl)) {
                    handler.cancel();
                    return;
                }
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
            if (isFinishing()) return;
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
    }

    @Override
    public void getInitData() {

    }


    @Override
    public void onReload(View v) {
        loadWebUrl();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();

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

    @Override
    protected void onResume() {
        if (webView != null) {
            webView.onResume();
        }
        super.onResume();
        if ("Y".equals(mRefresh)) {
            loadWebUrl();
        }
    }

    private void loadWebUrl() {
        if (TextUtils.isEmpty(mUrl) || webView == null) return;
        if (HnUrl.isAgreementPage(mUrl)) {
            if ("https".equals(Uri.parse(mUrl).getScheme())) {
                webView.loadUrl(mUrl);
            } else {
                HnToastUtils.showBottomToast("协议页面须使用 HTTPS");
            }
            return;
        }
        Map<String, String> headers = new HashMap<>();
        headers.put("access-token", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        headers.put("Authorization", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        Log.e("----web",mUrl);
        webView.loadUrl(mUrl, headers);
    }

    @Override
    protected void onPause() {
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
        if (isFinishing()) {
            destroyWeb();
        }
    }


    @Override
    protected void onStop() {
        super.onStop();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            if (webView.canGoBack()) {
                HnLogUtils.e("", "webback --- back");
                webView.goBack(); //goBack()表示返回WebView的上一页面
                return true;
            } else {
                HnLogUtils.e("", "webback --- finish");
                finish();
                return true;
            }
        }
        return false;
    }

}
