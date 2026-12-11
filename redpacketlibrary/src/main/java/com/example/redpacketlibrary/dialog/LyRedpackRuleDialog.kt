package com.example.redpacketlibrary.dialog

import android.app.Dialog
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.widget.ImageView
import androidx.appcompat.app.AppCompatDialogFragment
import androidx.fragment.app.FragmentManager
import com.example.redpacketlibrary.R
import com.hn.library.base.BaseActivity
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.utils.HnDimenUtil
import com.hn.library.view.HnWebViewWithProgress

class LyRedpackRuleDialog : AppCompatDialogFragment() {


    private var mLoadingLayout: HnLoadingLayout? = null;
    private var mWebPro: HnWebViewWithProgress? = null;
    private var mActivity: BaseActivity? = null
    private var webView: WebView? = null
    private var mUrl: String? = null

    companion object {
        private var sDialog: LyRedpackRuleDialog? = null
        fun newInstance(url: String?): LyRedpackRuleDialog? {
            val args = Bundle()
            if (sDialog == null) sDialog = LyRedpackRuleDialog()
            args.putString("url", url)
            sDialog!!.setArguments(args)
            return sDialog
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mActivity = activity as BaseActivity?
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        mUrl = arguments!!.getString("url")
        val view = View.inflate(mActivity, R.layout.dialog_redpack_rule, null)

        view.findViewById<ImageView>(R.id.mIvClose).setOnClickListener { dialogDismiss() }
        mLoadingLayout = view.findViewById(R.id.mLoadingLayout)
        mWebPro = view.findViewById(R.id.mWebPro)
        initWebView()
        mUrl?.let { webView?.loadUrl(it) }

        val dialog = mActivity?.let { Dialog(it, R.style.PXCenterDialog) }
        dialog!!.setContentView(view)
        dialog.setCanceledOnTouchOutside(true)
        val alertWindow = dialog.window
        alertWindow!!.setGravity(Gravity.CENTER)
        val params = alertWindow.attributes
        params.width = HnDimenUtil.dp2px(mActivity, 330F)
//        params.height =HnDimenUtil.dp2px(mActivity, 480F)
        alertWindow.attributes = params
        return dialog
    }


    /**
     * 初始化webview
     */
    private fun initWebView() {
        mLoadingLayout?.status = HnLoadingLayout.Loading
        webView = mWebPro?.getWebView()
        val settings = webView?.settings
        settings?.useWideViewPort = true
        settings?.loadWithOverviewMode = true // 缩放至屏幕的大小
        settings?.javaScriptEnabled = true
        webView?.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView, newProgress: Int) {
                super.onProgressChanged(view, newProgress)
                if (newProgress == 100) {
                    if (mLoadingLayout != null) mLoadingLayout!!.status = HnLoadingLayout.Success
                }
            }
        }
    }


    /**
     * dialog消失
     */
    private fun dialogDismiss() {
        if (sDialog != null) {
            sDialog!!.dismissAllowingStateLoss()
            sDialog = null
        }
    }

    override fun dismiss() {
         mWebPro!!.destroyWeb(webView)
        super.dismiss()
        webView = null
        sDialog = null

    }


    override fun show(manager: FragmentManager, tag: String?) {
        try { //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss()
            super.show(manager, "redpackRule")
        } catch (e: Exception) { //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace()
        }
    }


}