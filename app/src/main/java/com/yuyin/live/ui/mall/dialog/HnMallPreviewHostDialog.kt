package com.yuyin.live.ui.mall.dialog

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.RelativeLayout
import android.widget.TextView
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerRoomHead
import com.hn.library.utils.HnLogUtils
import com.opensource.svgaplayer.SVGAImageView
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.loadSVGAWithSecret
import com.hn.library.ext.onClick
import com.hn.library.ext.setSVGACallBack
import com.hn.library.ext.visible
import java.io.File

/**
 * @Author: weijun
 * @Date: 2021/9/8 10:13
 * @Description:
 */
class HnMallPreviewHostDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mUrl by lazy { arguments?.getString(PARAM_URL, "") ?: "" }
    private val mId by lazy { arguments?.getString(PARAM_ID, "") ?: "" }

    private var mDecrypt = ""

    override fun initView(rootView: View?) {
        if (TextUtils.isEmpty(mUrl) || TextUtils.isEmpty(mId)){
            dismissAllowingStateLoss()
            return
        }
        mDecrypt = ""
        rootView?.apply {
            findViewById<RelativeLayout>(R.id.rlRoot)?.onClick { dismissAllowingStateLoss() }
            val tvLoading = findViewById<TextView>(R.id.tvLoadingText)
            val mSVGARoomHostBg = findViewById<SVGAImageView>(R.id.mSVGARoomHostBg)

            findViewById<FrescoImageView>(R.id.mIvHost).setControllerRoomHead(HnUserControl.getInstance().userAvatar)
            mSVGARoomHostBg?.apply {
                setSVGACallBack {
                    try {
                        if (!TextUtils.isEmpty(mDecrypt)) {
                            val file = File(mDecrypt)
                            if (file.exists()) {
                                file.delete()
                                HnLogUtils.e("svga文件删除")
                            }
                        }
                    } catch (e: Exception) {
                    }
                }
                mDecrypt = loadSVGAWithSecret(mSVGARoomHostBg, mUrl, complete = { videoItem ->
                    tvLoading.visible(false)
                    mSVGARoomHostBg.visible(true)
                    setVideoItem(videoItem)
                    stepToFrame(0, true)
                }, error = {
                    tvLoading.text = "出错啦，请稍后重试"
                })
            }
        }
    }

    companion object{

        private const val PARAM_URL = "PARAM_URL"
        private const val PARAM_ID = "PARAM_ID"

        fun getInstance(giftId: String, url: String):HnMallPreviewHostDialog =
                HnMallPreviewHostDialog(
                        DialogBuilder()
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_mall_preview_host)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_URL, url)
                        putString(PARAM_ID, giftId)
                    }
                }
    }
}