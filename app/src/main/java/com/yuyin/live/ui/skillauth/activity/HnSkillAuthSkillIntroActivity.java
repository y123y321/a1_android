package com.yuyin.live.ui.skillauth.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.model.HnAddSkillModel;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 技能认证选择技能
 */

public class HnSkillAuthSkillIntroActivity extends BaseActivity {

    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mFrame)
    FrameLayout mFrame;
    private HnSkillAllCateModel.DBean.ListBean mBean;
    private WebView webView;
    private String mUrl;

    public static void luncher(Activity activity, HnSkillAllCateModel.DBean.ListBean item) {
        activity.startActivity(new Intent(activity, HnSkillAuthSkillIntroActivity.class).putExtra("bean", item));
    }


    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_auth_skill_intro;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.skill_manage);
        setShowBack(true);
        mBean = getIntent().getParcelableExtra("bean");
        if (mBean == null){
            HnToastUtils.showBottomToast("系统开小差了，请稍后再试~");
            finish();
            return;
        }
        mUrl=mBean.getSkill_intro();
        //初始化视图
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        initView();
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
        settings.setJavaScriptEnabled(true);
//        settings.setDomStorageEnabled(true);// 打开本地缓存提供JS调用,至关重要
//        settings.setAppCacheMaxSize(1024 * 1024 * 8);// 实现8倍缓存
//        settings.setAllowFileAccess(true);
//        settings.setAppCacheEnabled(true);
//        settings.setTextZoom(200);
//        settings.setSupportZoom(true);
//        String appCachePath = getApplication().getCacheDir().getAbsolutePath();
//        settings.setAppCachePath(appCachePath);
        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (isFinishing()) return;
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

    }


    @Override
    public void getInitData() {


        loadWebUrl();
    }


    @OnClick(R.id.mTvNext)
    public void onViewClicked() {
//        HnSkillAuthMessageActivity.luncher(this, mBean);
        submitMessage();
    }

    private void submitMessage() {
        showDoing("", null);
        OkGo.<HnAddSkillModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_ADDTECHNICIAN))
                .params("skill_id", mBean.getSkill_id())
                .isMultipart(true)
                .execute(new JsonCallback<HnAddSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnAddSkillModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if (model == null || model.getD() == null) return;
                        openActivity(HnSkillAuthStateActivity.class);
                        if(!HnUserControl.getInstance().haveSkill()){
//                            HnAppManager.getInstance().finishActivity(HnSkillAuthChooseSkillActivity.class);
                        }
                        HnAppManager.getInstance().finishActivity(HnWebQuestionActivity.class);
                        HnAppManager.getInstance().finishActivity(HnSkillAuthSkillIntroActivity.class);
                        HnAppManager.getInstance().finishActivity(HnSkillAuthInputMessageActivity.class);
                        finish();

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showToastShort(msg);
                    }
                });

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
//        Map<String, String> headers = new HashMap<>();
//        headers.put("access-token", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
//        headers.put("Authorization", HnPrefUtils.getString(NetConstant.User.TOKEN, ""));
//        webView.loadData(mUrl, "text/html", "UTF-8");

        webView.loadDataWithBaseURL(null,mUrl, "text/html", "utf-8", null);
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
    protected void onDestroy() {
        destroyWeb();
        super.onDestroy();
    }
}