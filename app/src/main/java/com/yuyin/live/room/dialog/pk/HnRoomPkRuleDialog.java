package com.yuyin.live.room.dialog.pk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;

/**
 * 发起pk
 */
@SuppressLint({"NewApi", "SetJavaScriptEnabled"})
public class HnRoomPkRuleDialog extends DialogFragment {

    private BaseActivity mActivity;
    private WebView webPkRule;

    private String url = "";

    public static HnRoomPkRuleDialog newInstance(String url) {
        HnRoomPkRuleDialog fragment = new HnRoomPkRuleDialog();
        Bundle bundle = new Bundle();
        bundle.putString("url", url);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return initDialog();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null) {
            url = getArguments().getString("url");
        }
        View rootView = View.inflate(mActivity, R.layout.dialog_room_pk_rule, null);
        rootView.findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        webPkRule = rootView.findViewById(R.id.webPkRule);
        if (TextUtils.isEmpty(url)) {
            dismissAllowingStateLoss();
            return rootView;
        }
        initWebView();
        return rootView;
    }

    private void initWebView() {
        if (webPkRule == null) return;
        WebSettings settings = webPkRule.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        webPkRule.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return false;
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                if (handler != null) {
                    handler.proceed();
                }
            }
        });
        webPkRule.setDownloadListener((url, userAgent, contentDisposition, mimeType, contentLength) -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
        webPkRule.loadUrl(url);
    }



    private Dialog initDialog() {
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        if (getView() != null) {
            dialog.setContentView(getView());
        }
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight());
        window.setAttributes(params);
        return dialog;
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setGravity(Gravity.CENTER);
                int width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth());
                int height =(int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() );
                window.setLayout(width, height);
            }
        }
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "pkRule");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        destroyWebView();
        super.onDismiss(dialog);
    }

    private void destroyWebView() {
        if (webPkRule == null) return;
        webPkRule.stopLoading();
        webPkRule.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
        webPkRule.clearHistory();
        ViewGroup parent = (ViewGroup) webPkRule.getParent();
        if (parent != null) {
            parent.removeView(webPkRule);
        }
        webPkRule.destroy();
        webPkRule = null;
    }
}

