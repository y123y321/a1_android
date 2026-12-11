package com.yeyinglove.cheng.extra.ui.game

import android.graphics.drawable.Animatable
import android.net.Uri
import android.os.Bundle
import android.view.View
import com.facebook.drawee.backends.pipeline.Fresco
import com.facebook.drawee.controller.BaseControllerListener
import com.facebook.imagepipeline.common.ResizeOptions
import com.facebook.imagepipeline.image.ImageInfo
import com.facebook.imagepipeline.request.ImageRequestBuilder
import com.hn.library.utils.HnUtils
import com.yeyinglove.cheng.extra.base.ViewBindingBottomSheetDialog
import com.yeyinglove.cheng.extra.databinding.SceneCapsuleToysRuleDialogBinding

class CapsuleToysRuleDialog(private val url: String) :
    ViewBindingBottomSheetDialog<SceneCapsuleToysRuleDialogBinding>() {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        canceledOnTouchOutside = true
        val screenWidth = HnUtils.getWidthInPx(sceneContext)
        binding.rootView.layoutParams = binding.rootView.layoutParams.also {
            it.height = (screenWidth * 1.2).toInt()
        }
        binding.bgIv.layoutParams = binding.bgIv.layoutParams.also {
            it.height = (screenWidth * 1.2).toInt()
        }

        binding.contentSdv.controller = Fresco.newDraweeControllerBuilder()
            .setOldController(binding.contentSdv.controller)
            .setImageRequest(
                ImageRequestBuilder.newBuilderWithSource(Uri.parse(url))
                    .setResizeOptions(ResizeOptions(Int.MAX_VALUE, Int.MAX_VALUE, 9999f))
                    .build()
            )
            .setControllerListener(object : BaseControllerListener<ImageInfo>() {
                override fun onFinalImageSet(
                    id: String?,
                    imageInfo: ImageInfo?,
                    animatable: Animatable?
                ) {
                    binding.mZLoadingView.visibility = View.GONE
                    if (imageInfo == null || imageInfo.width == 0) return
                    //动态计算图片控件的高度
                    val screenWidth = binding.contentSdv.measuredWidth
                    val lp = binding.contentSdv.layoutParams.apply {
                        width = screenWidth
                        height = screenWidth * imageInfo.height / imageInfo.width
                    }
                    binding.contentSdv.layoutParams = lp
                }
            })
            .build()

//        binding.webView.also {
//            it.setBackgroundColor(Color.TRANSPARENT)
//            it.settings.useWideViewPort = true
//            it.settings.loadWithOverviewMode = true
//            it.settings.javaScriptEnabled = true
//        }
//        binding.webView.loadUrl(url)
    }

//    override fun onResume() {
//        super.onResume()
//        binding.webView.onResume()
//    }
//
//    override fun onPause() {
//        super.onPause()
//        binding.webView.onPause()
//    }
//
//    override fun onDestroyView() {
//        binding.webView.destroy()
//        super.onDestroyView()
//    }
}