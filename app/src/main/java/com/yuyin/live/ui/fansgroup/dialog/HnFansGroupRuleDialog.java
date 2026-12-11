package com.yuyin.live.ui.fansgroup.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.HnWebViewWithProgress;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;


/**
 * 粉丝团说明
 */
public class HnFansGroupRuleDialog extends AppCompatDialogFragment  {

    private static HnFansGroupRuleDialog sDialog;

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
    public static HnFansGroupRuleDialog newInstance(String url) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnFansGroupRuleDialog();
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

        View view = View.inflate(mActivity, R.layout.dialog_fans_group_rule, null);
        mUnbinder= ButterKnife.bind(this, view);

        view.findViewById(R.id.ivBack).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });

        initWebView();
        Log.e("----url",mUrl);
        webView.loadUrl(NetConstant.getShowHttpUrl()+mUrl);


        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width =  (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = HnUtils.dip2px(mActivity,490.0f);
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
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setJavaScriptEnabled(true);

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
        if(getFragmentManager()!=null) {
            if (mWebPro != null) mWebPro.destroyWeb(webView);
            super.dismiss();
            webView = null;
            sDialog = null;
        }
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "fansGroupRule");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }






}
