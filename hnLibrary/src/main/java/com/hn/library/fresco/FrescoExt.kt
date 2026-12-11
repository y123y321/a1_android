package com.hn.library.fresco

import android.content.Context
import android.graphics.drawable.Drawable
import android.net.Uri
import android.text.TextUtils
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DecodeFormat
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import com.bumptech.glide.request.target.SimpleTarget
import com.bumptech.glide.request.transition.Transition
import com.facebook.common.util.UriUtil
import com.facebook.drawee.backends.pipeline.Fresco
import com.facebook.drawee.controller.BaseControllerListener
import com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder
import com.facebook.drawee.drawable.ScalingUtils
import com.facebook.imagepipeline.common.ResizeOptions
import com.facebook.imagepipeline.image.ImageInfo
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor
import com.facebook.imagepipeline.request.ImageRequestBuilder
import com.hn.library.HnBaseApplication
import com.hn.library.R
import com.hn.library.config.NetConstant
import com.hn.library.glide.GlideCircleTransform
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnUiUtils
import com.opensource.svgaplayer.utils.AnimationTargetSize
import java.io.File

/**
 * 类描述：图片加载 Fresco扩展类
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */


const val Width_Size_Max = 120f
const val Width_Size_Default = 50f
const val Width_Size_Min = 30f
const val Blur_Iterations = 8
const val Blur_Radius = 100
private var mRandom = java.util.Random()
private val mPlaceImage = arrayOf<Int>(
    R.drawable.icon_def_place_one,
    R.drawable.icon_def_place_two,
    R.drawable.icon_def_place_three,
    R.drawable.icon_def_place_four
)

fun FrescoImageView.setSizedController(builder: PipelineDraweeControllerBuilder) {
    val request = builder.imageRequest ?: return
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
        // Fresco 2.4 rejects oversized GIFs via maxDimensionPx; it does not resize them.
        controller = builder
            .setImageRequest(ImageRequestBuilder.fromRequest(request)
                .setResizeOptions(ResizeOptions(targetWidth, targetHeight))
                .build())
            .setOldController(controller)
            .build()
    }
}


/**
 * 设置网络图片
 * ResizeOptions 40
 * @param url 图片地址
 */
fun FrescoImageView.setControllerDefUrl(url: String?) {
    if (hierarchy != null && mPlaceImage.isNotEmpty()) {
        hierarchy.fadeDuration = 300
        hierarchy.setPlaceholderImage(
            mPlaceImage[mRandom.nextInt(mPlaceImage.size)],
            ScalingUtils.ScaleType.CENTER_CROP
        )
        hierarchy.setFailureImage(
            mPlaceImage[mRandom.nextInt(mPlaceImage.size)],
            ScalingUtils.ScaleType.CENTER_CROP
        )
    }
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}


fun FrescoImageView.setControllerDefUrlCenterInside(url: String?) {
    if (hierarchy != null) {
        hierarchy.actualImageScaleType = ScalingUtils.ScaleType.CENTER_INSIDE
    }
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

/**
 * 设置网络图片  设置修改大小
 * @param url 图片地址
 * @param resize 图片大小，尽量不超过100
 */
fun FrescoImageView.setControllerDefUrl(url: String?, resize: Float = Width_Size_Default) {
    if (hierarchy != null && mPlaceImage.isNotEmpty()) {
        hierarchy.fadeDuration = 300
        hierarchy.setPlaceholderImage(
            mPlaceImage[mRandom.nextInt(mPlaceImage.size)],
            ScalingUtils.ScaleType.CENTER_CROP
        )
        hierarchy.setFailureImage(
            mPlaceImage[mRandom.nextInt(mPlaceImage.size)],
            ScalingUtils.ScaleType.CENTER_CROP
        )
    }
    controller = Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setImageDecodeOptions(
                    FrescoImageDecodeOptionsBuilder().setForceStaticImage(true).build()
                )
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(false)
        .setOldController(controller)
        .build()
}

fun FrescoImageView.setControllerDefUrl(url: String?, width: Float, height: Float) {
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMax(url)
            )
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), width),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), height)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

/**
 * 设置res图片
 * ResizeOptions 40
 * @param res 图片地址
 */
fun FrescoImageView.setControllerDefRes(res: Int) {

    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithResourceId(res)
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

/**
 * 设置res图片
 * ResizeOptions 40
 * @param res 图片地址
 */
fun FrescoImageView.setControllerDefRes(res: Int, resize: Float = Width_Size_Min) {
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithResourceId(res)
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

/**
 * 设置sd卡图片
 * ResizeOptions 40
 * @param url 图片地址
 */
fun FrescoImageView.setControllerDefFile(url: String?) {
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(Uri.parse("file://$url"))
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

fun FrescoImageView.setControllerDefFile(url: String?, width: Float, height: Float) {
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(Uri.parse("file://$url"))
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), width),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), height)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

/**
 * 设置静态图片
 * 冬天网络图片强制转换成静态
 */
fun FrescoImageView.setControllerDefStatic(url: String?) {
    controller = Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setImageDecodeOptions(
                    FrescoImageDecodeOptionsBuilder().setForceStaticImage(true).build()
                )
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(false)
        .setOldController(controller)
        .build()
}

/**
 * 设置静态图片
 * 冬天网络图片强制转换成静态
 */
fun FrescoImageView.setControllerDefStatic(url: String, resize: Float = Width_Size_Min) {
    controller = Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setImageDecodeOptions(
                    FrescoImageDecodeOptionsBuilder().setForceStaticImage(true).build()
                )
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(false)
        .setOldController(controller)
        .build()
}


/**
 * 设置大图
 * 如礼物等
 */
fun FrescoImageView.setControllerOriginal(url: String?) {
//    if (hierarchy != null && mPlaceImage.isNotEmpty()) {
//        hierarchy.fadeDuration = 300
//        hierarchy.setFailureImage(mPlaceImage[mRandom.nextInt(mPlaceImage.size)], ScalingUtils.ScaleType.CENTER_CROP)
//    }
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriBig(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Max),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Max)
                    )
                )
                .build()
        )
        .setOldController(controller)
        .setAutoPlayAnimations(true)
    )
}

/**
 * 设置大图
 * @param resize
 */
fun FrescoImageView.setControllerOriginal(url: String?, resize: Float = Width_Size_Default) {
    if (hierarchy != null && mPlaceImage.isNotEmpty()) {
        hierarchy.fadeDuration = 300
        hierarchy.setFailureImage(
            mPlaceImage[mRandom.nextInt(mPlaceImage.size)],
            ScalingUtils.ScaleType.CENTER_CROP
        )
    }
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriBig(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize)
                    )
                )
                .build()
        )
        .setOldController(controller)
        .setAutoPlayAnimations(true)
    )
}

fun FrescoImageView.setControllerMax(url: String) {
    if (hierarchy != null && mPlaceImage.isNotEmpty()) {
        hierarchy.fadeDuration = 300
        hierarchy.setFailureImage(
            mPlaceImage[mRandom.nextInt(mPlaceImage.size)],
            ScalingUtils.ScaleType.CENTER_CROP
        )
    }
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriBig(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .build()
        )
        .setOldController(controller)
        .setAutoPlayAnimations(true)
    )
}

/**
 * 设置网络图片  设置修改大小   无占位图
 * @param url 图片地址
 * @param resize 图片大小，尽量不超过100
 */
fun FrescoImageView.setControllerDefUrlNoPlace(url: String, resize: Float = Width_Size_Default) {
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), resize)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

/**
 * 设置网络图片  设置修改大小   无占位图
 * @param url 图片地址
 * @param resize 图片大小，尽量不超过100
 */
fun FrescoImageView.setControllerDefUrlNoPlace(url: String?) {
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}
//####################################################  高斯模糊  ###################################################################
/**
 * 设置高斯模糊
 */
fun FrescoImageView.setControllerBlur(url: String, iterations: Int = 4, blurRadius: Int = 1) {
    controller = Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(
                NetConstant.setImageUriMid(
                    NetConstant.setImageUrl(
                        url
                    )
                )
            )
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Max),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Max)
                    )
                )
                .setPostprocessor(IterativeBoxBlurPostProcessor(iterations, blurRadius))
                .build()
        )
        .setOldController(controller)
        .build()
}

/**
 * 设置高斯模糊
 */
fun FrescoImageView.setControllerBlurFile(url: String, iterations: Int = 8, blurRadius: Int = 100) {
    controller = Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithSource(Uri.parse("file://$url"))
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .setPostprocessor(IterativeBoxBlurPostProcessor(iterations, blurRadius))
                .build()
        )
        .setOldController(controller)
        .build()
}

/**
 * 设置高斯模糊
 */
fun FrescoImageView.setControllerBlurRes(res: Int, iterations: Int = 8, blurRadius: Int = 100) {
    controller = Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithResourceId(res)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), Width_Size_Default)
                    )
                )
                .setPostprocessor(IterativeBoxBlurPostProcessor(iterations, blurRadius))
                .build()
        )
        .setOldController(controller)
        .build()
}


//###################################################房间 ##################################################################
private fun FrescoImageView.setRoomGiftImage(uri: Uri) {
    // Clear the previous owner before waiting for a recycled view's target size.
    controller = null
    AnimationTargetSize.withSize(this) { width, height ->
        controller = RoomImageController(this, uri, width, height, false, true, null)
    }
}

fun FrescoImageView.setControllerRoomGift(url: String?) {
    hierarchy?.apply {
        fadeDuration = 300
        setPlaceholderImage(mPlaceImage[mRandom.nextInt(mPlaceImage.size)], ScalingUtils.ScaleType.CENTER_CROP)
        setFailureImage(mPlaceImage[mRandom.nextInt(mPlaceImage.size)], ScalingUtils.ScaleType.CENTER_CROP)
    }
    setControllerRoomGiftNoPlace(url)
}

fun FrescoImageView.setControllerRoomGiftNoPlace(url: String?) {
    setRoomGiftImage(NetConstant.setImageUriMid(NetConstant.setImageUrl(url)))
}

fun FrescoImageView.setControllerRoomGiftOriginal(url: String?) {
    setRoomGiftImage(NetConstant.setImageUriBig(NetConstant.setImageUrl(url)))
}

fun FrescoImageView.setControllerRoomGiftMax(url: String?) {
    setRoomGiftImage(NetConstant.setImageUriMax(url))
}

fun FrescoImageView.setControllerRoomGiftCenterInside(url: String?) {
    hierarchy?.actualImageScaleType = ScalingUtils.ScaleType.CENTER_INSIDE
    setControllerRoomGiftNoPlace(url)
}

/**
 * 设置房间头像
 * ResizeOptions20
 * @param url 图片地址
 */
fun FrescoImageView.setControllerRoomHead(url: String?) {
    val tag = getTag(R.id.tag_room_seat_item)
    if (controller != null && tag != null && !TextUtils.isEmpty(tag.toString()) && tag == url) {
        return
    }
    setTag(R.id.tag_room_seat_item, url)
    setRoomImageController(NetConstant.setImageUriMin(url))
}

private fun FrescoImageView.setRoomImageController(
    uri: Uri,
    listener: BaseControllerListener<ImageInfo>? = null
) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { width, height ->
        val request = ImageRequestBuilder.newBuilderWithSource(uri)
            .setResizeOptions(ResizeOptions(width, height))
            .setProgressiveRenderingEnabled(true)
            .build()
        controller = RoomImageController.create(this, request, true, listener)
    }
}

/**
 * 设置房间头饰
 * ResizeOptions20
 * @param url 图片地址
 */
fun FrescoImageView.setControllerHeadWear(url: String) {

    val tag = getTag(R.id.tag_room_seat_item)
    if (controller != null && tag != null && !TextUtils.isEmpty(tag.toString()) && tag == url) {
        return
    }
    setTag(R.id.tag_room_seat_item, url)
    setRoomImageController(NetConstant.setImageUriMid(NetConstant.setImageUrl(url)),
        object : BaseControllerListener<ImageInfo>() {
            override fun onFailure(id: String?, throwable: Throwable?) {
                if (getTag(R.id.tag_room_seat_item) == url) {
                    setTag(R.id.tag_room_seat_item, null)
                    setControllerNull()
                }
            }
        })
}

fun FrescoImageView.setControllerRoomBg(res: Int) {
    setSizedController(Fresco.newDraweeControllerBuilder()
        .setImageRequest(
            ImageRequestBuilder.newBuilderWithResourceId(res)
                .setProgressiveRenderingEnabled(true)
                .setResizeOptions(
                    ResizeOptions(
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), 270f),
                        HnDimenUtil.dp2px(HnBaseApplication.getContext(), 480f)
                    )
                )
                .build()
        )
        .setAutoPlayAnimations(true)
        .setOldController(controller)
    )
}

//############################################## 缓存 ########################################################


/**
 * 清除全部缓存
 */
fun clearCacheAll() {
    try {
        getImagePipeline()?.clearMemoryCaches() //内存，包括已解码和未解码
//        getImagePipeline()?.clearCaches() //内存，包括已解码和未解码
    } catch (e: Exception) {
    }
}

fun FrescoImageView.setControllerNull() {
    AnimationTargetSize.cancel(this)
    controller = null
}

/**
 * 清除单个缓存
 */
fun FrescoImageView.clearCacheUrl() {
    evictImageCompletely()
}

/** Explicitly evicts both memory and disk copies. Never use from ordinary view recycling. */
fun FrescoImageView.evictImageCompletely() {
    val tag = getTag(R.id.tag_room_seat_item)
    if (tag != null && !TextUtils.isEmpty(tag.toString())) {
        var uri = NetConstant.setImageUriMid(tag.toString());
        getImagePipeline()?.evictFromMemoryCache(uri)
        getImagePipeline()?.evictFromCache(uri)
    }
    setTag(R.id.tag_room_seat_item, "")
}

fun clearCacheRes(res: Int) {
    var uri = UriUtil.getUriForResourceId(res)
    getImagePipeline()?.evictFromMemoryCache(uri)
    getImagePipeline()?.evictFromCache(uri)
}


//##################################################### 本地Gif图 ######################################################################
fun setGlideGif(context: Context?, imageView: ImageView?, res: Int) {
    if (context == null || imageView == null) return
    AnimationTargetSize.cancel(imageView)
    AnimationTargetSize.withSize(imageView) { targetWidth, targetHeight ->
        try {
            Glide.with(HnUiUtils.getContext())
                .load(res)
                .apply(
                    RequestOptions()
                        .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                )
                .override(targetWidth, targetHeight)
                .into(imageView)
        } catch (e: Exception) {
        }
    }
}

fun ImageView.setGlideGif(res: Int) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
        try {
            Glide.with(HnUiUtils.getContext())
                .load(res)
                .apply(RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                .override(targetWidth, targetHeight)
                .into(this)
        } catch (e: Exception) {
        }
    }
}


fun ImageView.setGlideFile(res: String) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
        try {
            Glide.with(HnUiUtils.getContext())
                .load(File(res))
                .apply(
                    RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                        .skipMemoryCache(false)
                )
                .dontAnimate()
                .override(targetWidth, targetHeight)
                .into(this)
        } catch (e: Exception) {
        }
    }
}

//取消闪烁
fun ImageView.setGlideFileSelf(res: String) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
//    if (res.endsWith(".gif")) {
//        Glide.with(HnUiUtils.getContext()).asGif().placeholder(R.drawable.icon_room_bg_nomal_1).load(File(res)).into(this)
//        return
//    }
//    viewTreeObserver?.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
//        override fun onGlobalLayout() {
//            try {
//                background = BitmapDrawable(context.resources, BitmapFactory.decodeFile(res, BitmapFactory.Options().apply option@{
//                    inPurgeable = true
//                    inInputShareable = true
//                    inPreferredConfig = Bitmap.Config.RGB_565
//                    inJustDecodeBounds = true
//                    var simpleSize = 1
//                    if (outWidth > width || outHeight > height) {
//                        val halfWidth = width / 2
//                        val halfHeight = height / 2
//                        while (halfWidth / inSampleSize >= width || halfHeight / inSampleSize >= height) {
//                            simpleSize *= 2
//                        }
//                    }
//                    inSampleSize = simpleSize
//                    inJustDecodeBounds = false
//                }))
//            } catch (e: Exception) {
//            }
//            viewTreeObserver?.removeOnGlobalLayoutListener(this)
//        }
//    })

        Glide.with(HnUiUtils.getContext())
            .load(File(res))
            .apply(RequestOptions()
                .diskCacheStrategy(DiskCacheStrategy.NONE)
                .format(DecodeFormat.PREFER_RGB_565)
                .skipMemoryCache(true)
                .encodeQuality(10))
            .dontAnimate()
            .override(targetWidth, targetHeight)
            .into(object : SimpleTarget<Drawable>() {
                override fun onResourceReady(resource: Drawable, transition: Transition<in Drawable>?) {
//                background = resource
                        setImageDrawable(resource)
                }
            })

    }
}

//取消闪烁
fun ImageView.setGlideUrlSelf(url: String) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
//    if (url.endsWith(".gif")) {
//        Glide.with(HnUiUtils.getContext()).asGif().placeholder(R.drawable.icon_room_bg_nomal_1).load(NetConstant.setImageUrl(url)).into(this)
//        return
//    }
        try {
            Glide.with(HnUiUtils.getContext())
                .load(NetConstant.setImageUrl(url))
                .apply(RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE)
                    .format(DecodeFormat.PREFER_RGB_565)
                    .skipMemoryCache(true)
                    .encodeQuality(30))
                .dontAnimate()
                .override(targetWidth, targetHeight)
                .into(object : SimpleTarget<Drawable>() {
                    override fun onResourceReady(
                        resource: Drawable,
                        transition: Transition<in Drawable>?
                    ) {
//                    background = resource
                        setImageDrawable(resource)
                    }
                })
        } catch (e: Exception) {
        }
    }
}

//取消闪烁
fun ImageView.setGlideUrlSelf(res: Int) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
        try {
            Glide.with(HnUiUtils.getContext())
                .load(res)
                .apply(RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE)
                    .format(DecodeFormat.PREFER_RGB_565)
                    .skipMemoryCache(true)
                    .encodeQuality(30))
                .dontAnimate()
                .override(targetWidth, targetHeight)
                .into(object : SimpleTarget<Drawable>() {
                    override fun onResourceReady(
                        resource: Drawable,
                        transition: Transition<in Drawable>?
                    ) {
//                    background = resource
                        setImageDrawable(resource)
                    }
                })
        } catch (e: Exception) {
        }
    }
}

/**
 * 动态发布表情
 */
fun ImageView.setGlideUrl(url: String) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
        try {
            Glide.with(HnUiUtils.getContext())
                .load(NetConstant.setImageUrl(url))
                .apply(
                    RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                        .skipMemoryCache(false)
                )
                .placeholder(R.drawable.icon_dynamic_mood)
                .error(R.drawable.icon_dynamic_mood)
                .dontAnimate()
                .override(targetWidth, targetHeight)
                .into(this)
        } catch (e: Exception) {
        }
    }
}

fun ImageView.setGlideUrlCircle(url: String?) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
        try {
            Glide.with(HnUiUtils.getContext())
                .load(NetConstant.setImageUrl(url))
                .apply(
                    RequestOptions()
                        .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                        .skipMemoryCache(false)
                        .transform(GlideCircleTransform(HnBaseApplication.getContext()))
                )
                .dontAnimate()
                .override(targetWidth, targetHeight)
                .into(this)
        } catch (e: Exception) {
        }
    }
}

fun ImageView.setGlideUrlCircle(url: Int) {
    AnimationTargetSize.cancel(this)
    AnimationTargetSize.withSize(this) { targetWidth, targetHeight ->
        try {
            Glide.with(HnUiUtils.getContext())
                .load(url)
                .apply(
                    RequestOptions()
                        .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                        .skipMemoryCache(false)
                        .transform(GlideCircleTransform(HnBaseApplication.getContext()))
                )
                .dontAnimate()
                .override(targetWidth, targetHeight)
                .into(this)
        } catch (e: Exception) {
        }
    }
}
