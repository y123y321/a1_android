package com.yuyin.live.ui.web;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Keep;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.text.HtmlCompat;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.manager.HnAppManager;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBannerModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.user.activity.HnFeedbackActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.HashMap;
import java.util.Map;

import okhttp3.HttpUrl;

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
@Route(path = "/main/HnWebServiceActivity", group = "app")
public class HnWebServiceActivity extends BaseActivity implements HnLoadingLayout.OnReloadListener {

    public static final String Help = "help";
    private static final String SUPPORT = "a1_support";
    public static final String Banner = "carousel";
    public static final String Activity = "activity";
    public static final String Other = "Other";
    public static final String Rule = "Rule";
    public static final String StartAd = "start_ad";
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

    private String mUrl, mType = Other;
    private String mBannerId, mShareType;

    private ValueCallback<Uri[]> mValueCallback;
    private String title;

    public static boolean hasSupportSession() {
        return !TextUtils.isEmpty(HnPrefUtils.getString(NetConstant.User.KEY_ID, ""));
    }

    public static void openSupport(Activity activity, String title) {
        String session = HnPrefUtils.getString(NetConstant.User.KEY_ID, "");
        if (session.isEmpty()) {
            HnToastUtils.showBottomToast("请先登录 App");
            return;
        }
        OkGo.<SupportEntry>post(NetConstant.setHttpUrl("/support/entry"))
                .execute(new JsonCallback<SupportEntry>() {
                    @Override
                    public void onRequestSuccess(SupportEntry entry, String response) {
                        if (activity.isFinishing() || activity.isDestroyed()
                                || !session.equals(HnPrefUtils.getString(NetConstant.User.KEY_ID, ""))) return;
                        String address = entry.d == null ? null : entry.d.customer_service_url;
                        HttpUrl url = address == null ? null : HttpUrl.parse(address);
                        if (url == null || !isSupportOrigin(url)
                                || !"/support-ui/index.html".equals(url.encodedPath())
                                || url.query() != null || url.fragment() == null
                                || !url.fragment().matches("[a-f0-9]{64}")) {
                            HnToastUtils.showBottomToast("客服页面地址无效");
                            return;
                        }
                        luncher(activity, title, url.toString(), SUPPORT);
                    }

                    @Override
                    public void onRequestFailure(int code, String message) {
                        if (!activity.isFinishing() && !activity.isDestroyed()) {
                            HnToastUtils.showBottomToast(message);
                        }
                    }
                });
    }

    private static boolean isSupportOrigin(HttpUrl url) {
        HttpUrl api = HttpUrl.parse(NetConstant.getBaseHttpUrl());
        return api != null && url.isHttps() && api.scheme().equals(url.scheme())
                && api.host().equals(url.host()) && api.port() == url.port()
                && url.username().isEmpty() && url.password().isEmpty();
    }

    @Keep
    private static final class SupportEntry extends BaseResponseModel {
        private Data d;

        @Keep
        private static final class Data {
            private String customer_service_url;
        }
    }

    public static void luncher(Context activity, String title, String url, String type) {
        luncher(activity, title, url, type, "0", "N");
    }

    public static void luncher(Context activity, String title, String url, String type, String bannerId, String shareType) {
        HnAppManager.getInstance().finishActivity(HnWebServiceActivity.class);
        activity.startActivity(new Intent(activity, HnWebServiceActivity.class).putExtra("title", title)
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
        mType = getIntent().getStringExtra("type");
        mBannerId = getIntent().getStringExtra("bannerId");
        mShareType = getIntent().getStringExtra("shareType");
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

        if (Help.equals(mType) || SUPPORT.equals(mType)) {
            mTvSubtitle.setText(R.string.feedback);
            mTvSubtitle.setVisibility(View.VISIBLE);
            mTvSubtitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            mTvSubtitle.setOnClickListener(view -> openActivity(HnFeedbackActivity.class));
        } else if (!TextUtils.isEmpty(mBannerId) && "Y".equals(mShareType)) {
            mTvSubtitle.setText("");
            mTvSubtitle.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_web_share, 0, 0, 0);
            mTvSubtitle.setVisibility(View.VISIBLE);
            mTvSubtitle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TxWebSkipActivity.luncher(HnWebServiceActivity.this, HnBannerModel.Invite_Dialog, "", mBannerId);
                }
            });
        }
        //初始化视图
        initView();
        mIvBack.setOnClickListener(view -> {
            if (webView != null && webView.canGoBack()) {
                HnLogUtils.e("", "webback --- back");
                webView.goBack(); //goBack()表示返回WebView的上一页面
            } else {
                HnLogUtils.e("", "webback --- finish");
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
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);// 打开本地缓存提供JS调用,至关重要
        settings.setAppCacheMaxSize(1024 * 1024 * 8);// 实现8倍缓存
        settings.setAllowFileAccess(!SUPPORT.equals(mType));
        settings.setAppCacheEnabled(true);
        String appCachePath = getApplication().getCacheDir().getAbsolutePath();
        settings.setAppCachePath(appCachePath);
        if (SUPPORT.equals(mType)) {
            settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
            settings.setAllowContentAccess(false);
        } else {
            webView.addJavascriptInterface(new JsInteration(), "android");
        }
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
                    if (HnWebServiceActivity.this.title == null) {
                        HnWebServiceActivity.this.title = "";
                    }
                    mTvTitle.setText(HtmlCompat.fromHtml(HnWebServiceActivity.this.title, HtmlCompat.FROM_HTML_MODE_LEGACY));
                } else {
                    mTvTitle.setText(HtmlCompat.fromHtml(title, HtmlCompat.FROM_HTML_MODE_LEGACY));
                }
                super.onReceivedTitle(view, title);
            }

            @Override
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
                resetWebSelectImageCallBack();
                mValueCallback = filePathCallback;
                checkImagePermission();
                return true;
            }

        });
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (SUPPORT.equals(mType)) {
                    HttpUrl target = HttpUrl.parse(url);
                    return target == null || !isSupportOrigin(target);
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
                if (SUPPORT.equals(mType)) {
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
            if (isFinishing() || SUPPORT.equals(mType)) return;
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
    }


    public class JsInteration {

        @JavascriptInterface
        public void back(String type, String id, String refresh) {
            if (isFinishing()) return;
            mRefresh = refresh;
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (isFinishing()) return;
                    if (HnBannerModel.WebBack.equals(type)) {
                        if (webView == null) return;
                        if (webView.canGoBack()) {
                            HnLogUtils.e("", "webback --- ");
                            webView.goBack(); //goBack()表示返回WebView的上一页面
                        } else {
                            HnLogUtils.e("", "webback --- finish");
                            finish();
                        }
                    } else if (HnBannerModel.Recharge.equals(type)) {
                        destroyWeb();
                        HnRechargeCoinActivity.luncher(HnWebServiceActivity.this);
                        finish();
                    } else {
                        TxWebSkipActivity.luncher(HnWebServiceActivity.this, type, id, mBannerId);
                    }
                }
            });
        }

        @JavascriptInterface
        public String getUserId() {
            return HnUserControl.getInstance().getUserId();
        }

        @JavascriptInterface
        public String getUserToken() {
            SharedPreferences sp = getSharedPreferences(HnPrefUtils.PREF_NAME, Context.MODE_PRIVATE);
            return sp.getString(NetConstant.User.TOKEN, "");
        }

        @JavascriptInterface
        public String getDeviceId() {
            return HnBaseApplication.getDeviceId();
        }
        @JavascriptInterface
        public String getUniqueId() {
            return HnBaseApplication.getUniqueid();
        }
    }


    @Override
    public void getInitData() {

    }


    @Override
    public void onReload(View v) {
        if (SUPPORT.equals(mType)) {
            openSupport(this, title);
        } else {
            loadWebUrl();
        }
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
        if (HnBannerModel.Certificatio.equals(mType)) {
            random = HnTracking.INSTANCE.getRandomStr();
            HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_HOST_AUTH(), random);
        }
    }

    private void loadWebUrl() {
        if (TextUtils.isEmpty(mUrl) || webView == null) return;
        if (SUPPORT.equals(mType)) {
            HttpUrl target = HttpUrl.parse(mUrl);
            if (target != null && isSupportOrigin(target)) webView.loadUrl(mUrl);
            return;
        }
        Map<String, String> headers = new HashMap<>();
        headers.put("access-token", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        headers.put("Authorization", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        webView.loadUrl(mUrl, headers);
    }

    @Override
    protected void onPause() {
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
        if (HnBannerModel.Certificatio.equals(mType)) {
            HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_HOST_AUTH(), random);
        }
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
            if (webView != null && webView.canGoBack()) {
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        //将数据返给SDK处理
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {


            if (requestCode == FILECHOOSER_RESULTCODE) {
                if (null == mValueCallback) return;
                Uri result = intent == null || resultCode != RESULT_OK ? null
                        : intent.getData();
                if(result==null){
                    resetWebSelectImageCallBack();
                    return;
                }
                mValueCallback.onReceiveValue(new Uri[]{result});
                mValueCallback = null;
            }else {
                resetWebSelectImageCallBack();
            }
        }
    }




    private void resetWebSelectImageCallBack() {
        if (null != mValueCallback) {
            mValueCallback.onReceiveValue(null);
            mValueCallback = null;
        }
    }
    private final static int FILECHOOSER_RESULTCODE = 1;
    private void checkImagePermission() {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                Intent i = new Intent(Intent.ACTION_GET_CONTENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("image/*");
                startActivityForResult(Intent.createChooser(i, "File Chooser"), FILECHOOSER_RESULTCODE);

                /*TxPictureSelectControl.getInstance().selectPictureImage(HnWebServiceActivity.this, false, true, false, false,
                        new OnResultCallbackSingleListener() {
                            @Override
                            public void onResult(LocalMedia result) {
                                if (!TextUtils.isEmpty(result.getCompressPath())) {
                                    if (null != mValueCallback) {
                                        mValueCallback.onReceiveValue(new Uri[]{file2Uri(new File(result.getCompressPath()))});
                                        mValueCallback = null;
                                        return;
                                    }
                                }
                                resetWebSelectImageCallBack();

                            }

                            @Override
                            public void onCancel() {
                                resetWebSelectImageCallBack();
                            }
                        });*/
            }

            @Override
            public void onDenied(String message) {
                if (isFinishing()) return;
                resetWebSelectImageCallBack();
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnWebServiceActivity.this, message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);
    }

}
