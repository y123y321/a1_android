package com.yuyin.live.ui.skillauth.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;

import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnPrefUtils;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.umeng.socialize.UMShareAPI;
import com.yanzhenjie.permission.FileProvider;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;

import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import butterknife.BindView;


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
public class HnWebQuestionActivity extends BaseActivity {


    @BindView(R.id.webContainer)
    FrameLayout mFrame;

    private WebView webView;

    private String mUrl, mUrlTitle;
    private ValueCallback<Uri[]> mValueCallback;

    private HnSkillAllCateModel.DBean.ListBean mSkillBean;

    public static void luncher(Activity activity, String question_title, String question_url, HnSkillAllCateModel.DBean.ListBean bean) {
        activity.startActivity(new Intent(activity, HnWebQuestionActivity.class)
                .putExtra("question_title", question_title)
                .putExtra("question_url", question_url)
                .putExtra("skill_bean", bean)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_skill_auth_question_web;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {


        if (mSkillBean != null && !TextUtils.isEmpty(mSkillBean.getSkill_id())) {
            setColorStatue(R.color.main_color, true);
            setToolbarColor(R.color.main_color);
            setContentLayoutColor(R.color.main_color);
        }
        mUrlTitle = getIntent().getStringExtra("question_title");
        mUrl = getIntent().getStringExtra("question_url");
        mSkillBean = getIntent().getParcelableExtra("skill_bean");
        setTitle(mUrlTitle);

        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getSKILL_APPLY_ANSWER_QUESTION(), HnTracking.INSTANCE.getRandomStr());

        //初始化视图
        initView();
        loadWebUrl();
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
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        String appCachePath = getApplication().getCacheDir().getAbsolutePath();
        settings.setAppCachePath(appCachePath);
        webView.addJavascriptInterface(new JsInteration(), "android");
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
                resetWebSelectImageCallBack();
                mValueCallback = filePathCallback;
                checkImagePermission();
                return true;
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                if (!TextUtils.isEmpty(title)) {
                    setTitle(title);
                }
                super.onReceivedTitle(view, title);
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
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (isFinishing()) return;
                    if ("is_Sub".equals(type)) {
//                        HnSkillAuthMessageActivity.luncher(HnWebQuestionActivity.this, mSkillBean);
                        HnUserControl.getInstance().setSkillApplyQuestionUrl();
                        HnSkillAuthChooseSkillActivity.actionStart(HnWebQuestionActivity.this, "-1");
                        finish();
                    } else if ("to_SelectSkill".equals(type)) {
                        HnUserControl.getInstance().setSkillApplyIntroduceUrl();
                        if (!HnUserControl.getInstance().haveSkill() && !TextUtils.isEmpty(HnUserControl.getInstance().getSkillApplyQuestionUrl())) {
                            loadWebUrl(HnUserControl.getInstance().getSkillApplyQuestionUrl());
                            return;
                        }
                        HnSkillAuthChooseSkillActivity.actionStart(HnWebQuestionActivity.this, "-1");
                        finish();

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
            return HnPrefUtils.getString(NetConstant.User.TOKEN, "");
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
    protected void onDestroy() {
        destroyWeb();
        super.onDestroy();
        UMShareAPI.get(this).release();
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
    protected void onResume() {
        if (webView != null) {
            webView.onResume();
            webView.getSettings().setJavaScriptEnabled(true);
        }
        super.onResume();
    }

    private void loadWebUrl() {
        if (TextUtils.isEmpty(mUrl) || webView == null) return;
        Map<String, String> headers = new HashMap<>();
        headers.put("access-token", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        headers.put("Authorization", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        webView.loadUrl(mUrl, headers);
    }

    private void loadWebUrl(String url) {
        if (TextUtils.isEmpty(url) || webView == null) return;
        Map<String, String> headers = new HashMap<>();
        headers.put("access-token", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        headers.put("Authorization", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
        webView.loadUrl(url, headers);
    }

    @Override
    protected void onPause() {
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (webView != null)
            webView.getSettings().setJavaScriptEnabled(false);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            if (webView.canGoBack()) {
                webView.goBack(); //goBack()表示返回WebView的上一页面
                return true;
            } else {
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
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, intent);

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

                /*TxPictureSelectControl.getInstance().selectPictureImage(HnWebQuestionActivity.this, false, true, true, false,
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
                        });
*/
            }

            @Override
            public void onDenied(String message) {
                if (isFinishing()) return;
                resetWebSelectImageCallBack();
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnWebQuestionActivity.this, message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);
    }
}
