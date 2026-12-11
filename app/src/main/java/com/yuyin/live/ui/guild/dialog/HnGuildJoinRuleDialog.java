package com.yuyin.live.ui.guild.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnPrefUtils;
import com.yuyin.live.R;

import butterknife.ButterKnife;


public class HnGuildJoinRuleDialog extends TxBaseDialogFragment implements HnLoadingLayout.OnReloadListener {


    private FrameLayout mFrame;
    private HnLoadingLayout mHnLoadingLayout;

    private WebView webView;

    private String url = HnUrl.RULE_RECHARGE;

    public static HnGuildJoinRuleDialog newInstance(String url) {
        Bundle bundle=new Bundle();
        bundle.putString("url",url);
        HnGuildJoinRuleDialog dialog=  new HnGuildJoinRuleDialog();
        dialog.setArguments(bundle);
        return dialog;
    }




    @Override
    public int getContentView() {
        return R.layout.dialog_policy;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXCenterDialog)
                .setGravity(Gravity.CENTER)
                .setHeight(PARAMS_WrapContent)
                .setWidth(76)
                ;
    }

    @Override
    public void initView(View view) {
        TextView mTvAgree= view.findViewById(R.id.mTvAgree);
        url=getArguments().getString("url");
        mFrame = view.findViewById(R.id.mFrame);
        TextView mTvTitle = view.findViewById(R.id.mTvTitle);
        mHnLoadingLayout = view.findViewById(R.id.activity_hn_web_page);

        mTvTitle.setText("签约须知");
        mTvAgree.setText(R.string.apply_join_org);

        mTvAgree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnPrefUtils.setBoolean(HnConstants.Setting.POLICY,true);
                if (mCallBack != null){
                    mCallBack.callBack("","","");
                }
                dismissDialog();
            }
        });
        view.findViewById(R.id.mTvDisagree).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissDialog();
            }
        });

        mHnLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mHnLoadingLayout.setOnReloadListener(this);
        initWebView();

    }

    @Override
    public void initData() {

    }


    private void initWebView() {
        webView = new WebView(getActivity());
        webView.setLayoutParams(new FrameLayout.LayoutParams
                (FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        mFrame.addView(webView);
        WebSettings settings = webView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true); // 缩放至屏幕的大小
//        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setTextSize(WebSettings.TextSize.SMALLER);

        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (newProgress >=80) {
                    if (mHnLoadingLayout != null)
                        mHnLoadingLayout.setLoadViewState(HnLoadingLayout.Success,mHnLoadingLayout);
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
                if (handler != null){
                    handler.proceed();
                }
                super.onReceivedSslError(view, handler, error);
            }
        });
        webView.setDownloadListener((url, userAgent, contentDisposition, mimeType, contentLength) -> {
            // H5中包含下载链接的话让外部浏览器去处理
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
        webView.loadUrl(url);
    }





    @Override
    public void onDismiss(DialogInterface dialog) {
        destroyWeb();
        super.onDismiss(dialog);

    }
    private void destroyWeb(){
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
    public void onReload(View v) {
        webView.loadUrl(url);
    }



}
