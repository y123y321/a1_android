package com.yuyin.live.ui.gift.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;

import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.view.HnWebViewWithProgress;
import com.reslibrarytwo.model.HnBannerModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.TxWebSkipActivity;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;


/**
 * 类描述：金蛋
 * Version:  1.0.0
 */
public class HnBoxRuleDialog extends AppCompatDialogFragment  {

    private static HnBoxRuleDialog sDialog;

    @BindView(R.id.mWebPro)
    HnWebViewWithProgress mWebPro;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mHnLoadingLayout;

    private BaseActivity mActivity;
    private WebView webView;
    private String mUrl;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnBoxRuleDialog newInstance(String url) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnBoxRuleDialog();
        args.putString("url", url);
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        mUrl=getArguments().getString("url");


        View view = View.inflate(mActivity, R.layout.dialog_box_rule, null);
        mUnbinder= ButterKnife.bind(this, view);

        initWebView();
        Log.e("----web",mUrl);
        webView.loadUrl(mUrl);


        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width =  (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.6);
        alertWindow.setAttributes(params);

        return dialog;
    }

    /**
     * 初始化webview
     */
    private void initWebView() {
        mHnLoadingLayout.setStatus(HnLoadingLayout.Loading);

        webView = mWebPro.getWebView();
        WebSettings settings = webView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true); // 缩放至屏幕的大小
//        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);// 打开本地缓存提供JS调用,至关重要
        settings.setAppCacheMaxSize(1024 * 1024 * 8);// 实现8倍缓存
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        String appCachePath = getActivity().getCacheDir().getAbsolutePath();
        settings.setAppCachePath(appCachePath);
        webView.addJavascriptInterface(new JsInteration(), "android");

        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                if (newProgress == 100) {
                    if (mHnLoadingLayout != null)
                        mHnLoadingLayout.setStatus(HnLoadingLayout.Success);
                }
            }

        });
    }


    public class JsInteration {

        @JavascriptInterface
        public void back(String type, String id, String refresh) {
            if (!isResumed()||getActivity()==null) return;
            getActivity().runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (!isResumed()||getActivity()==null) return;
                    if (HnBannerModel.WebBack.equals(type)) {
                        if (webView == null) return;
                        if (webView.canGoBack()) {
                            HnLogUtils.e("", "webback --- ");
                            webView.goBack(); //goBack()表示返回WebView的上一页面
                        } else {
                            HnLogUtils.e("", "webback --- finish");
                            dialogDismiss();
                        }
                    } else if (HnBannerModel.Recharge.equals(type)) {
                        if(mWebPro!=null)mWebPro.destroyWeb(webView);
                        HnRechargeCoinActivity.luncher(getActivity());
                       dialogDismiss();
                    } else {
                        TxWebSkipActivity.luncher(getActivity(), type, id, "");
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
    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void dismiss() {
        if(mWebPro!=null)mWebPro.destroyWeb(webView);
        super.dismiss();
        webView=null;
        sDialog = null;

    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "boxRule");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }






}
