package com.yuyin.live.ui.music.dialog

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.yuyin.live.R
import com.yuyin.live.biz.HnMusicBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast

/**
 * @Author: weijun
 * @Date: 2021/11/18 15:51
 * @Description:
 */
class HnMusicReportDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mMusicBiz by lazy(LazyThreadSafetyMode.NONE) { HnMusicBiz(mActivity) }
    private val mMusicId by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_ID, "") ?: ""
    }

    override fun initView(rootView: View?) {
        rootView?.apply {
            val etContent = findViewById<EditText>(R.id.etContent)
            findViewById<TextView>(R.id.mTvLeft).onClick { dismissAllowingStateLoss() }
            findViewById<TextView>(R.id.mTvRight).onClick {
                if (mActivity != null && !mActivity.isFinishing) {
                    var reason = etContent?.text?.toString()?.trim()
                    if (reason.isNullOrEmpty()) {
                        reason = ""
                    }
                    if (TextUtils.isEmpty(reason)) {
                        "请输入举报理由~".toast()
                        return@onClick
                    }
                    mMusicBiz.musicReport(mMusicId, reason, object : BaseRequestStateListener {
                        override fun requesting() {}
                        override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                            if (mActivity == null || mActivity.isFinishing) {
                                return
                            }
                            "举报成功~".toast()
                            dismissAllowingStateLoss()
                        }

                        override fun requestFail(type: String?, code: Int, msg: String?) {
                            if (mActivity == null || mActivity.isFinishing) {
                                return
                            }
                            msg?.toast()
                            dismissAllowingStateLoss()
                        }
                    })
                }
            }
        }
    }

    companion object {

        private const val PARAM_ID = "PARAM_ID"

        fun getInstance(id: String): HnMusicReportDialog =
                HnMusicReportDialog(
                        DialogBuilder()
                                .setWidth(280)
                                .setHeight(180)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_music_report)
                ).apply { arguments = Bundle().apply { putString(PARAM_ID, id) } }
    }
}