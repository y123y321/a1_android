package com.yuyin.live.ui.web;


import static com.yuyin.live.ui.transparent.HnTransparentHintActivityKt.startTransparentActivity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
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
 * 类描述：用户上麦队列  当前排名
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnWebDialog extends AppCompatDialogFragment  {
    @BindView(R.id.mFrame)
    WebView webView;

    @BindView(R.id.ivLoading)
    GifImageView ivLoading;
    @BindView(R.id.llEmptyView)
    LinearLayout llEmptyView;

    private static HnWebDialog dialog;
    private Activity mActivity;
    private String mUrl;
    private Unbinder mUnbinder;

    public static HnWebDialog newInstance(String url) {
        if (dialog == null)
            dialog = new HnWebDialog();
        Bundle bundle = new Bundle();
        bundle.putString("url", url);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mUrl = getArguments().getString("url");
        View view = View.inflate(mActivity, R.layout.activity_hn_webgame_page, null);
        mUnbinder = ButterKnife.bind(this, view);

        initWebView();
        initListener();
        initEmptyView();

        return initDialog(view);
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);

        //去掉dialog的标题，需要在setContentView()之前
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        Window window = dialog.getWindow();
        //去掉dialog默认的padding
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = WindowManager.LayoutParams.MATCH_PARENT;
        lp.height = WindowManager.LayoutParams.MATCH_PARENT;
        window.setAttributes(lp);

        dialog.setContentView(view);

//        Window window = dialog.getWindow();
//        window.setGravity(Gravity.BOTTOM);
//        WindowManager.LayoutParams params = window.getAttributes();
//        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
//        params.height = mActivity.getWindowManager().getDefaultDisplay().getHeight();
//        window.setAttributes(params);

        return dialog;
    }


    private void initListener() {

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
     * 初始化webview
     */
    private void initWebView() {
        WebSettings settings = webView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true); // 缩放至屏幕的大小
//        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);// 打开本地缓存提供JS调用,至关重要
        settings.setAppCacheMaxSize(1024 * 1024 * 8);// 实现8倍缓存
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        String appCachePath = mActivity.getApplication().getCacheDir().getAbsolutePath();
        settings.setAppCachePath(appCachePath);
        webView.setLayerType(View.LAYER_TYPE_NONE, null);
        webView.addJavascriptInterface(new JsInteration(), "android");
//        webView.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        webView.setBackgroundColor(0x00000000); // 设置为透明背景
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (mActivity.isFinishing()) return;
                setShowsDialog(true);
//                HnToastUtils.showCenterToast(newProgress + "%");
                Log.e("----onProgressChanged",newProgress + "%");
                if (newProgress >= 100) {
//                    setShowsDialog(false);
                    if (llEmptyView != null) {
                        llEmptyView.setVisibility(View.GONE);
                    }
                }
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
            }

            @Override
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
                return true;
            }
        });
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Log.e("----shouldOverrideUrl",url);
                return false;
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                Log.e("----onPageStarted",url);

            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
//                HnToastUtils.showCenterToast("加载完成："+url);
                Log.e("----onPageFinished","");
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

        loadWebUrl();
    }


    public class JsInteration {

        @JavascriptInterface
        public String getUserToken() {
            SharedPreferences sp = mActivity.getSharedPreferences(HnPrefUtils.PREF_NAME, Context.MODE_PRIVATE);
            return sp.getString(NetConstant.User.TOKEN, "");
        }
        @JavascriptInterface
        public void appJumpRechargeFun() {//跳转充值页面
            HnRechargeCoinActivity.luncher(mActivity);
        }
        @JavascriptInterface
        public void appHiddenFun() {//取消游戏页面
            HnLogUtils.e("", "webback --- finish");
            dialogDismiss();
        }
        @JavascriptInterface
        public void appShowAuthenticationFun(String message) {//跳转认证
//            HnRechargeCoinActivity.luncher(mActivity);
            startTransparentActivity(mActivity, message, "实名", 1);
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


    private void loadWebUrl() {
        if (TextUtils.isEmpty(mUrl) || webView == null) return;
        Map<String, String> headers = new HashMap<>();
        headers.put("access-token", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        headers.put("Authorization", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        Log.e("-----web",mUrl);
        webView.loadUrl(mUrl, headers);
    }



    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "msgList");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }


    @Override
    public void onResume() {
        super.onResume();
        if(webView!=null){
            webView.evaluateJavascript("javascript:htmlUpdateAmountFun();", null);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (webView != null) webView.destroy();
        if (mUnbinder != null) mUnbinder.unbind();
//        EventBus.getDefault().unregister(this);
    }
}
