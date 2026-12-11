package com.yuyin.live.ui.mall.dialog

import android.content.DialogInterface
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import com.hn.library.ext.*
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.HnLogUtils
import com.hn.library.view.group.HnRelativeLayout
import com.opensource.svgaplayer.SVGACallback
import com.opensource.svgaplayer.SVGAImageView
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import java.io.File

/**
 * @Author: weijun
 * @Date: 2021/9/8 10:13
 * @Description:
 */
class HnMallPreviewDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mUrl by lazy { arguments?.getString(PARAM_URL, "") ?: "" }
    private val mId by lazy { arguments?.getString(PARAM_ID, "") ?: "" }
    private val mIsNeedCache by lazy { arguments?.getBoolean(PARAM_IS_NEED_CACHE, false) ?: false }
    private var mDecrypt = ""
    private  var mSVGAImage : SVGAImageView? =null

    override fun initView(rootView: View?) {
        if (TextUtils.isEmpty(mUrl) || TextUtils.isEmpty(mId)){
            dismissAllowingStateLoss()
            return
        }
        mDecrypt = ""
        rootView?.apply {
            findViewById<RelativeLayout>(R.id.rlRoot)?.onClick { dismissAllowingStateLoss() }
            val tvLoading = findViewById<TextView>(R.id.tvLoadingText)
            mSVGAImage= findViewById<SVGAImageView>(R.id.mSVGAImage)
            val mIvImage = findViewById<FrescoImageView>(R.id.mIvImage)
            val hrlRoot = findViewById<HnRelativeLayout>(R.id.hrlRoot)

            if (mUrl.endsWith(".svga")){

                mSVGAImage?.apply {
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    callback = object :SVGACallback{
                        override fun onFinished() {
                            try {
                                dismissAllowingStateLoss()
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
                        override fun onPause() {}
                        override fun onRepeat() {}
                        override fun onStep(frame: Int, percentage: Double) {}
                    }
                    post {
                        if (mIsNeedCache){
                            mDecrypt = loadSVGAWithSecret(this, mUrl, complete = { videoItem ->
                                tvLoading.visible(false)
                                mSVGAImage?.visible(true)
                                setVideoItem(videoItem)
                                stepToFrame(0, true)
                            }, error = {
                                tvLoading.text = "出错啦，请稍后重试"
                            })
                        } else {
                            loadSVGAWithCache(this, mUrl, complete = { videoItem ->
                                tvLoading.visible(false)
                                mSVGAImage?.visible(true)
                                setVideoItem(videoItem)
                                stepToFrame(0, true)
                            }, error = {
                                tvLoading.text = "出错啦，请稍后重试"
                            })
                        }
                    }

                }

            } else {
                tvLoading.visible(false)
                hrlRoot.visible(true)
                mIvImage.setControllerOriginal(mUrl)
            }
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        mSVGAImage?.stopAnim(true)
    }

    companion object{

        private const val PARAM_URL = "PARAM_URL"
        private const val PARAM_ID = "PARAM_ID"
        private const val PARAM_IS_NEED_CACHE = "PARAM_IS_NEED_CACHE" // true：需要缓存

        fun getInstance(giftId: String, url: String, isNeedCache: Boolean):HnMallPreviewDialog =
                HnMallPreviewDialog(
                        DialogBuilder()
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_mall_preview)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_URL, url)
                        putString(PARAM_ID, giftId)
                        putBoolean(PARAM_IS_NEED_CACHE, isNeedCache)
                    }
                }
    }
}
