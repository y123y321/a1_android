package com.yuyin.live.ui.web;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.text.HtmlCompat;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;

import android.text.TextUtils;
import android.util.Log;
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

import com.alibaba.android.arouter.facade.annotation.Route;
import com.control.TxPictureSelectControl;
import com.google.gson.Gson;
import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUploadListImageControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.basic.PictureSelectorH5SupporterActivity;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.model.HnBannerModel;

import com.yanzhenjie.permission.FileProvider;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.community.activity.HnCommunityTipActivity;
import com.yuyin.live.ui.user.activity.HnFeedbackActivity;

import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
@Route(path = "/main/HnWebActivity", group = "app")
public class HnWebActivity extends BaseActivity implements HnLoadingLayout.OnReloadListener {

    private static final int MAX_BRIDGE_IMAGE_COUNT = 5;

    public static final String Help = "help";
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
    private boolean mSelectingBridgeImages;

    public static void luncher(Context activity, String title, String url, String type) {
        luncher(activity, title, url, type, "0", "N");
    }

    public static void luncher(Context activity, String title, String url, String type, String bannerId, String shareType) {
        HnAppManager.getInstance().finishActivity(HnWebActivity.class);
        HnPrefUtils.setBoolean(HnConstants.Setting.Web_Activity_Show, true);
        activity.startActivity(new Intent(activity, HnWebActivity.class).putExtra("title", title)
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

        if (Help.equals(mType)) {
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
                    TxWebSkipActivity.luncher(HnWebActivity.this, HnBannerModel.Invite_Dialog, "", mBannerId);
                }
            });
        }
        //初始化视图
        initView();
        mIvBack.setOnClickListener(view -> {
            if (webView.canGoBack()) {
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
        settings.setJavaScriptEnabled(!HnUrl.isAgreementPage(mUrl));
        settings.setDomStorageEnabled(true);// 打开本地缓存提供JS调用,至关重要
        settings.setAppCacheMaxSize(1024 * 1024 * 8);// 实现8倍缓存
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        String appCachePath = getApplication().getCacheDir().getAbsolutePath();
        settings.setAppCachePath(appCachePath);
        webView.addJavascriptInterface(new JsInteration(), "android");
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
                    if (HnWebActivity.this.title == null) {
                        HnWebActivity.this.title = "";
                    }
                    mTvTitle.setText(HtmlCompat.fromHtml(HnWebActivity.this.title, HtmlCompat.FROM_HTML_MODE_LEGACY));
                } else {
                    mTvTitle.setText(HtmlCompat.fromHtml(title, HtmlCompat.FROM_HTML_MODE_LEGACY));
                }
                super.onReceivedTitle(view, title);
            }

            @Override
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                resetWebSelectImageCallBack();
                mValueCallback = filePathCallback;
                checkImagePermission();
                return true;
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
                        HnRechargeCoinActivity.luncher(HnWebActivity.this);
                        finish();
                    } else {
                        TxWebSkipActivity.luncher(HnWebActivity.this, type, id, mBannerId);
                    }
                }
            });
        }

        @JavascriptInterface
        public String getUserId() {
            String userId = HnUserAuthProvider.getUserId(HnWebActivity.this);
            Log.e("------", "getUserId: " + userId);
            return userId;
        }

        @JavascriptInterface
        public String getUserToken() {
            String userToken = HnUserAuthProvider.getUserToken(HnWebActivity.this);
            Log.e("------", "getUserToken: " + userToken);
            return userToken;
        }

        @JavascriptInterface
        public String getRoomId() {
            Object roomState = Hawk.get(HnConstants.Setting.ROOM_NOW_BEAN);
            if (!(roomState instanceof HnRoomFloatBean)) {
                roomState = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
            }
            String roomId = roomState instanceof HnRoomFloatBean
                    ? ((HnRoomFloatBean) roomState).getRoomId() : "0";
            if (TextUtils.isEmpty(roomId) || "0".equals(roomId)) {
                roomId = "0";
            }
            Log.e("------", "getRoomId: " + roomId);
            return roomId;
        }

        @JavascriptInterface
        public String getActivity_code() {
            String activity_code ="mid_autumn";
            Log.e("------", "activity_code: " + activity_code);
            return activity_code;
        }

        @JavascriptInterface
        public void openCommunityTip(String tagIdParam) {
            final String tagId = parseCommunityTagId(tagIdParam);
            if (TextUtils.isEmpty(tagId)) {
                HnLogUtils.e("Invalid community tag id: " + tagIdParam);
                return;
            }
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed()) return;
                HnCommunityTipActivity.luncher(HnWebActivity.this, tagId, "");
                finish();
            });
        }

        @JavascriptInterface
        public String getDeviceId() {
            return HnBaseApplication.getDeviceId();
        }
        @JavascriptInterface
        public String getUniqueId() {
            return HnBaseApplication.getUniqueid();
        }



        @JavascriptInterface
        public void selectImages(final int maxCount) {
            Log.e("------web selectImages", "onResult: " + maxCount);
            runOnUiThread(() -> {
                if (!canDispatchPhotoBridgeCallback() || mSelectingBridgeImages) return;
                if (maxCount < 1 || maxCount > MAX_BRIDGE_IMAGE_COUNT) {
                    dispatchPhotoBridgeError("可选择图片数量无效");
                    return;
                }
                mSelectingBridgeImages = true;
                checkBridgeImagePermission(maxCount);
            });
        }
    }

    private String parseCommunityTagId(String tagIdParam) {
        if (TextUtils.isEmpty(tagIdParam)) return null;
        String value = tagIdParam.trim();
        int separatorIndex = value.indexOf('=');
        if (separatorIndex >= 0) {
            if (!"tag_id".equals(value.substring(0, separatorIndex).trim())) return null;
            value = value.substring(separatorIndex + 1).trim();
        }
        if (value.startsWith("[")) {
            try {
                JSONArray tagIds = new JSONArray(value);
                if (tagIds.length() != 1) return null;
                value = tagIds.optString(0, "").trim();
            } catch (Exception exception) {
                return null;
            }
        }
        return TextUtils.isDigitsOnly(value) ? value : null;
    }

    private void checkBridgeImagePermission(final int maxCount) {
        Log.e("------web selectImagescheck", "onResult: " + maxCount);
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (!canDispatchPhotoBridgeCallback()) return;
                openBridgeImageSelector(maxCount);
            }

            @Override
            public void onDenied(String message) {
                if (!canDispatchPhotoBridgeCallback()) return;
                mSelectingBridgeImages = false;
                dispatchPhotoBridgeError(TextUtils.isEmpty(message) ? "请允许访问相册后重试" : message);
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnWebActivity.this, message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);
    }

    private void openBridgeImageSelector(final int maxCount) {
        try {
            // HnWebActivity 运行在 :h5 进程，选择器容器也必须在该进程内，才能共享图片引擎和回调。
            PictureSelector.setSelectorActivityClass(PictureSelectorH5SupporterActivity.class);
            TxPictureSelectControl.getInstance().selectPictureImage(this, maxCount, false,
                    true, true, false, null, new OnResultCallbackListener<LocalMedia>() {
                        @Override
                        public void onResult(ArrayList<LocalMedia> result) {
                            Log.e("------web", "onResult callback, size=" + (result == null ? -1 : result.size()));
                            if (!canDispatchPhotoBridgeCallback()) return;
                            if (result == null || result.isEmpty()) {
                                mSelectingBridgeImages = false;
                                dispatchPhotoBridgeCancel();
                                return;
                            }

                            List<String> imagePaths = new ArrayList<>(result.size());
                            for (LocalMedia media : result) {
                                String imagePath = getLocalImagePath(media);
                                if (TextUtils.isEmpty(imagePath)) {
                                    mSelectingBridgeImages = false;
                                    dispatchPhotoBridgeError("读取所选图片失败，请重新选择");
                                    return;
                                }
                                imagePaths.add(imagePath);
                            }
                            Log.e("------web", "onResult: " + new Gson().toJson(imagePaths));
                            uploadBridgeImages(imagePaths);
                        }

                        @Override
                        public void onCancel() {
                            Log.e("------web", "onCancel callback");
                            if (!canDispatchPhotoBridgeCallback()) return;
                            mSelectingBridgeImages = false;
                            dispatchPhotoBridgeCancel();
                        }
                    });
        } catch (Exception e) {
            mSelectingBridgeImages = false;
            dispatchPhotoBridgeError("打开相册失败，请稍后重试");
            HnLogUtils.e("Open image selector failed: " + e.getMessage());
        }
    }

    private String getLocalImagePath(LocalMedia media) {
        if (media == null) return null;
        String[] paths = {
                media.getCompressPath(),
                media.getSandboxPath(),
                media.getRealPath(),
                media.getAvailablePath(),
                media.getPath()
        };
        for (String path : paths) {
            if (!TextUtils.isEmpty(path) && new File(path).isFile()) return path;
        }
        return null;
    }

    private void uploadBridgeImages(final List<String> imagePaths) {
        showDoing("正在上传，请稍后", false, null);

        Log.e("------web1", "onResult: " + new Gson().toJson(imagePaths));
        HnUploadListImageControl.putImgs(imagePaths, new HnUploadListImageControl.UploadCallback() {
            @Override
            public void onSuccess(List<String> picUrls) {
                if (!canDispatchPhotoBridgeCallback()) return;
                done();
                mSelectingBridgeImages = false;
                if (!areValidHttpsUrls(picUrls, imagePaths.size())) {
                    dispatchPhotoBridgeError("图片上传结果无效，请稍后重试");
                    return;
                }
                Log.e("------web2", "onResult: " + new Gson().toJson(picUrls));
                dispatchPhotoBridgeSelected(picUrls);
            }

            @Override
            public void onError(String msg) {
                if (!canDispatchPhotoBridgeCallback()) return;
                done();
                Log.e("------web3", "onResult: faile");
                mSelectingBridgeImages = false;
                dispatchPhotoBridgeError(TextUtils.isEmpty(msg) ? "图片上传失败，请稍后重试" : msg);
            }
        });
    }

    private boolean areValidHttpsUrls(List<String> urls, int expectedCount) {
        if (urls == null || urls.size() != expectedCount) return false;
        for (String url : urls) {
            if (TextUtils.isEmpty(url) || !"https".equalsIgnoreCase(Uri.parse(url).getScheme())) {
                return false;
            }
        }
        return true;
    }

    private void dispatchPhotoBridgeSelected(List<String> urls) {
        evaluatePhotoBridge("window.AndroidPhotoBridge.onSelected(" + new JSONArray(urls) + ")");
    }

    private void dispatchPhotoBridgeCancel() {
        evaluatePhotoBridge("window.AndroidPhotoBridge.onCancel()");
    }

    private void dispatchPhotoBridgeError(String message) {
        evaluatePhotoBridge("window.AndroidPhotoBridge.onError(" + JSONObject.quote(message) + ")");
    }

    private void evaluatePhotoBridge(final String script) {
        runOnUiThread(() -> {
            if (canDispatchPhotoBridgeCallback()) webView.evaluateJavascript(script, null);
        });
    }

    private boolean canDispatchPhotoBridgeCallback() {
        return !isFinishing() && !isDestroyed() && webView != null;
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
        if(webView!=null){
            webView.destroy();
        }
        HnPrefUtils.setBoolean(HnConstants.Setting.Web_Activity_Show, false);

//        System.exit(0);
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
        HnPrefUtils.setBoolean(HnConstants.Setting.Web_Activity_Show, true);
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
        if (HnUrl.isAgreementPage(mUrl)) {
            if ("https".equals(Uri.parse(mUrl).getScheme())) {
                webView.loadUrl(mUrl);
            } else {
                HnToastUtils.showBottomToast("协议页面须使用 HTTPS");
            }
            return;
        }
        Map<String, String> headers = new HashMap<>();
        String userToken = HnUserAuthProvider.getUserToken(this);
        headers.put("access-token", userToken);
//        headers.put("Authorization", userToken);
//        mUrl = mUrl+"?access_token="+userToken+"&room_id=0&"+"&activity_code=mid_autumn";
        Log.e("---url",mUrl);;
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
        HnPrefUtils.setBoolean(HnConstants.Setting.Web_Activity_Show, false);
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

    private Uri file2Uri(@NonNull File file) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            String authority = getPackageName() + ".fileprovider";
            return FileProvider.getUriForFile(this, authority, file);
        } else {
            return Uri.fromFile(file);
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

                /*TxPictureSelectControl.getInstance().selectPictureImage(HnWebActivity.this, false, true, true, false,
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
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnWebActivity.this, message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);
    }
}
