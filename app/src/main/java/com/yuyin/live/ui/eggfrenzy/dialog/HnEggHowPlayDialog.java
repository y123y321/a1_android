package com.yuyin.live.ui.eggfrenzy.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.loadstate.HnLoadingLayout;
import com.yuyin.live.R;
import com.hn.library.view.HnWebViewWithProgress;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：金蛋
 * Version:  1.0.0
 */
public class HnEggHowPlayDialog extends AppCompatDialogFragment  {

    private static HnEggHowPlayDialog sDialog;

    @BindView(R.id.mWebPro)
    HnWebViewWithProgress mWebPro;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mHnLoadingLayout;
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;

    private BaseActivity mActivity;
    private WebView webView;
    private String mUrl;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnEggHowPlayDialog newInstance(String url,String title) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnEggHowPlayDialog();
        args.putString("url", url);
        args.putString("title", title);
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


        View view = View.inflate(mActivity, R.layout.dialog_egg_how_play, null);
        mUnbinder= ButterKnife.bind(this, view);
        String title=getArguments().getString("title","规则");
        mTvTitle.setText(title);
        initWebView();
        webView.loadUrl(mUrl);


        Dialog dialog = new Dialog(mActivity,"规则".equals(title) ?R.style.PXBottomDialog:R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 1.2);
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
            super.show(manager, "eggFrenzyPlay");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }





    @OnClick({R.id.mIvClose})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;

        }
    }


}
