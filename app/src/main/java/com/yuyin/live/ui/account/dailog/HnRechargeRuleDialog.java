package com.yuyin.live.ui.account.dailog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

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

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnPrefUtils;
import com.yuyin.live.R;

import butterknife.ButterKnife;


public class HnRechargeRuleDialog extends DialogFragment implements HnLoadingLayout.OnReloadListener {


    private BaseActivity mActivity;
    private FrameLayout mFrame;
    private HnLoadingLayout mHnLoadingLayout;

    private WebView webView;

    private String url = HnUrl.RULE_RECHARGE;

    public static HnRechargeRuleDialog newInstance(String url) {
        Bundle bundle=new Bundle();
        bundle.putString("url",url);
        HnRechargeRuleDialog dialog=  new HnRechargeRuleDialog();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();


    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View rootView = View.inflate(mActivity, R.layout.dialog_policy, null);
        ButterKnife.bind(this, rootView);
       TextView mTvAgree= rootView.findViewById(R.id.mTvAgree);
        url=getArguments().getString("url");
        if(TextUtils.isEmpty(url)){
            url = HnUrl.RULE_RECHARGE;
        }else {
            mTvAgree.setText(R.string.i_know);
        }
        mFrame = rootView.findViewById(R.id.mFrame);
        mHnLoadingLayout = rootView.findViewById(R.id.activity_hn_web_page);
        mTvAgree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnPrefUtils.setBoolean(HnConstants.Setting.POLICY,true);
                if (onDialogClickListener != null){
                    onDialogClickListener.onAgreeClick();
                }
                dismissAllowingStateLoss();
            }
        });
        rootView.findViewById(R.id.mTvDisagree).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                exitApp();
            }
        });

        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(rootView);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = HnDimenUtil.dp2px(mActivity, 280);

//        params.height = (mActivity.getWindowManager().getDefaultDisplay().getHeight());
        alertWindow.setAttributes(params);

        mHnLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mHnLoadingLayout.setOnReloadListener(this);
        initWebView();

        return dialog;
    }

    public void exitApp() {
        if (mActivity != null){
            HnAppManager.getInstance().finishActivity(mActivity);
            HnAppManager.getInstance().exit();
        }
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
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            setCancelable(false);
            super.show(manager, "signDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (getDialog().isShowing()) {
            dismissAllowingStateLoss();
        }
    }

    @Override
    public boolean isCancelable() {
        return false;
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

    private OnDialogClickListener onDialogClickListener;
    public HnRechargeRuleDialog setOnDialogClickListener(OnDialogClickListener onDialogClickListener) {
        this.onDialogClickListener = onDialogClickListener;
        return this;
    }
    public interface OnDialogClickListener{
        void onAgreeClick();
    }

}
