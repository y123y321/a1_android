package com.hn.library.fresco;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTarget;
import com.bumptech.glide.request.target.Target;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.memory.MemoryTrimmable;
import com.facebook.common.memory.MemoryTrimmableRegistry;
import com.facebook.common.memory.NoOpMemoryTrimmableRegistry;
import com.facebook.common.util.ByteConstants;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.hn.library.HnBaseApplication;
import com.hn.library.R;
import com.hn.library.config.NetConstant;
import com.hn.library.glide.GlideCircleTransform;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.opensource.svgaplayer.utils.AnimationTargetSize;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Random;

import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：图片初始化 缓存
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class FrescoConfig {
    private static final int MAX_HEAP_SIZE = (int) Runtime.getRuntime().maxMemory();//分配的可用内存
    public static final int MAX_MEMORY_CACHE_SIZE = MAX_HEAP_SIZE / 8;//使用的缓存数量
    private static final String IMAGE_PIPELINE_CACHE_DIR = "TTImageCache";//默认图所放路径的文件夹名


    @SuppressLint("StaticFieldLeak")
    private static ImagePipelineConfig sImagePipelineConfig;


    public static ImagePipelineConfig getImagePipelineConfig(Context context) {
        if (sImagePipelineConfig == null) {
            sImagePipelineConfig = configureCaches(context);
        }
        return sImagePipelineConfig;
    }

    /**
     * Configures disk and memory cache not to exceed common limits
     */
    private static ImagePipelineConfig configureCaches(Context context) {

        ImagePipelineConfig.Builder configBuilder = null;

        // 当内存紧张时采取的措施
        MemoryTrimmableRegistry memoryTrimmableRegistry = NoOpMemoryTrimmableRegistry.getInstance();
        memoryTrimmableRegistry.registerMemoryTrimmable(new MemoryTrimmable() {
            @Override
            public void trim(MemoryTrimType trimType) {
                final double suggestedTrimRatio = trimType.getSuggestedTrimRatio();
                if (MemoryTrimType.OnCloseToDalvikHeapLimit.getSuggestedTrimRatio() == suggestedTrimRatio
                        || MemoryTrimType.OnSystemLowMemoryWhileAppInBackground.getSuggestedTrimRatio() == suggestedTrimRatio
                        || MemoryTrimType.OnSystemLowMemoryWhileAppInForeground.getSuggestedTrimRatio() == suggestedTrimRatio
                ) {
                    // 清除内存缓存
                    ImagePipeline imagePipeline = Fresco.getImagePipeline();
                    imagePipeline.clearMemoryCaches(); //内存，包括已解码和未解码
                    imagePipeline.clearDiskCaches();   //删除文件
                    imagePipeline.clearCaches();
                }
            }
        });

        //修改内存图片缓存数量
        Supplier<MemoryCacheParams> mSupplierMemoryCacheParams = new Supplier<MemoryCacheParams>() {
            @Override
            public MemoryCacheParams get() {
//                MemoryCacheParams bitmapCacheParams = new MemoryCacheParams(
//                        300 * ByteConstants.MB, // Max total size of elements in the cache
//                        200,                     // Max entries in the cache
//                        300 * ByteConstants.MB, // Max total size of elements in eviction queue
//                        200,                     // Max length of eviction queue
//                        3 * ByteConstants.MB);
                MemoryCacheParams bitmapCacheParams = new MemoryCacheParams(
                        FrescoConfig.MAX_MEMORY_CACHE_SIZE, // Max total size of elements in the cache
                        Integer.MAX_VALUE,                     // Max entries in the cache
                        FrescoConfig.MAX_MEMORY_CACHE_SIZE, // Max total size of elements in eviction queue
                        Integer.MAX_VALUE,                     // Max length of eviction queue
                        Integer.MAX_VALUE);
                return bitmapCacheParams;
            }
        };

        Supplier<MemoryCacheParams> memoryCacheConfigL2 = new Supplier<MemoryCacheParams>() {
            @Override
            public MemoryCacheParams get() {
                return new MemoryCacheParams(
                        /* 未解码图片缓存最大值,以字节为单位 */
                        10 * ByteConstants.MB,
                        /* 未解码缓存图片最大数量 */
                        200,
                        /* 缓存中准备清除但尚未被删除的容器大小(驱逐器) */
                        10 * ByteConstants.MB,
                        /* 驱逐器中的图片数量 */
                        200,
                        /* 缓存中单个图片最大值 */
                        3 * ByteConstants.MB);
            }
        };

        //默认图片的磁盘配置
        DiskCacheConfig diskCacheConfig = DiskCacheConfig.newBuilder(context)
                .setBaseDirectoryPath(Environment.getExternalStorageDirectory().getAbsoluteFile())
                .setBaseDirectoryName(IMAGE_PIPELINE_CACHE_DIR)
                /* 默认缓存的最大值 */
                .setMaxCacheSize(300 * ByteConstants.MB)
                /* 低磁盘空间时，缓存的最大值 */
                .setMaxCacheSizeOnLowDiskSpace(50 * ByteConstants.MB)
                /* 非常低磁盘空间时，缓存的最大值 */
                .setMaxCacheSizeOnVeryLowDiskSpace(30 * ByteConstants.MB)
                /* 磁盘配置的版本 */
//                .setVersion(1)
                .build();


        //缓存图片配置
        configBuilder = ImagePipelineConfig.newBuilder(context)
                .setBitmapMemoryCacheParamsSupplier(mSupplierMemoryCacheParams)
                .setEncodedMemoryCacheParamsSupplier(memoryCacheConfigL2)
                .setMainDiskCacheConfig(diskCacheConfig)
                .setDownsampleEnabled(true) // 允许解码时调整图片大小
                .setResizeAndRotateEnabledForNetwork(true)    // 对图片进行自动缩放
                .setBitmapsConfig(Bitmap.Config.RGB_565) //  //图片设置RGB_565，减小内存开销  fresco默认情况下是RGB_8888
                .setMemoryTrimmableRegistry(memoryTrimmableRegistry);
        return configBuilder.build();
    }


    private static RequestOptions getDefaultOptions(){
        return new RequestOptions()
                .placeholder(R.drawable.icon_def_head_max)
                .error(R.drawable.icon_def_head_max)
                .centerCrop()
                .transform(new GlideCircleTransform(HnUiUtils.getContext()));
    }

    public static void getGlideGifController(Context context, ImageView imageView, String url) {
        if (context == null || imageView == null) return;
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .load(NetConstant.setImageUriMin(url))
                        .apply(getDefaultOptions())
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }







    public static void getGlideGifNoRoundControllerMid(Context context, ImageView imageView, String url) {
        if (context == null || imageView == null) return;
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .load(NetConstant.setImageUriMid(url))
                        .apply(new RequestOptions().centerCrop())
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }


    public static void getGlideGifControllerMin(Context context, ImageView imageView, String url, int dp) {
        if (context == null || imageView == null) return;
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .load(NetConstant.setImageUriMin(url))
                        .apply(
                                new RequestOptions()
                                        .placeholder(R.drawable.icon_def_head_max)
                                        .error(R.drawable.icon_def_head_max)
                                        .centerCrop()
                                        .transform(new RoundedCornersTransformation( HnDimenUtil.dp2px(context, dp), 0))
                        )
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Exception e) {
            }
        });
    }





    public static void getGlideSmallGifControllerMostMin(Context context, ImageView imageView, String url) {
        if (context == null || imageView == null) return;
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .load(NetConstant.setImageUriMin(url))
                        .apply(
                                new RequestOptions()
                                        .placeholder(R.drawable.icon_def_head_max)
                                        .error(R.drawable.icon_def_head_max)
                                        .centerCrop()
                                        .transform(new GlideCircleTransform(HnUiUtils.getContext()))
                        )
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Exception e) {
            }
        });
    }









    public static void getGlideGifController(Context context, ImageView imageView, int url, int dp) {
        if (context == null || imageView == null) return;
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .load(url)
                        .apply(
                                new RequestOptions()
                                        .placeholder(R.drawable.icon_def_place_one)
                                        .error(R.drawable.icon_def_place_one)
                                        .centerCrop()
                                        .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                                        .transform(new RoundedCornersTransformation(HnDimenUtil.dp2px(context, dp), 0))
                        )
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Exception e) {
            }
        });
    }










    public static void getGlideGif(Context context, ImageView imageView, int res) {
        if (context == null || imageView == null) return;
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .load(res)
                        .apply(getGlideDiskCacheOption())
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Exception e) {
            }
        });
    }



    private static RequestOptions getGlideDiskCacheOption(){
        return new RequestOptions()
                .diskCacheStrategy(DiskCacheStrategy.RESOURCE);
    }

    public static void showGifOnce(final FrescoImageView imageView, String url, final FrescoGifListener listener) {
        if (imageView == null) return;
        imageView.setVisibility(View.VISIBLE);
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .asGif()
                        .load(NetConstant.setImageUriMid(url))
                        .apply(getGlideDiskCacheOption())
                        .listener(new RequestListener<GifDrawable>() {
                            @Override
                            public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<GifDrawable> target, boolean isFirstResource) {
                                return false;
                            }

                            @Override
                            public boolean onResourceReady(GifDrawable resource, Object model, Target<GifDrawable> target, DataSource dataSource, boolean isFirstResource) {
                                try {
                                    Field gifStateField = GifDrawable.class.getDeclaredField("state");
                                    gifStateField.setAccessible(true);
                                    Class gifStateClass = Class.forName("com.bumptech.glide.load.resource.gif.GifDrawable$GifState");
                                    Field gifFrameLoaderField = gifStateClass.getDeclaredField("frameLoader");
                                    gifFrameLoaderField.setAccessible(true);
                                    Class gifFrameLoaderClass = Class.forName("com.bumptech.glide.load.resource.gif.GifFrameLoader");
                                    Field gifDecoderField = gifFrameLoaderClass.getDeclaredField("gifDecoder");
                                    gifDecoderField.setAccessible(true);
                                    Class gifDecoderClass = Class.forName("com.bumptech.glide.gifdecoder.GifDecoder");
                                    Object gifDecoder = gifDecoderField.get(gifFrameLoaderField.get(gifStateField.get(resource)));
                                    Method getDelayMethod = gifDecoderClass.getDeclaredMethod("getDelay", int.class);
                                    getDelayMethod.setAccessible(true);
                                    //设置只播放一次
                                    resource.setLoopCount(1);
                                    //获得总帧数
                                    int count = resource.getFrameCount();
                                    int delay = 0;
                                    for (int i = 0; i < count; i++) {
                                        //计算每一帧所需要的时间进行累加
                                        delay += (int) getDelayMethod.invoke(gifDecoder, i);
                                    }
                                    imageView.postDelayed(new Runnable() {
                                        @Override
                                        public void run() {
                                            if (listener != null) {
                                                listener.onStop();
                                            }
                                        }
                                    }, delay + 500);
                                    return false;
                                } catch (NoSuchFieldException | InvocationTargetException | NoSuchMethodException | IllegalAccessException | ClassNotFoundException e) {
                                    e.printStackTrace();
                                }
                                return false;
                            }
                        })
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Throwable e) {
                if (listener != null) {
                    listener.onStop();
                }
            }
        });
    }
    public static void getGlideGifNoRoundControllerMin(Context context, ImageView imageView, String url) {
        if (context == null || imageView == null) return;
        AnimationTargetSize.cancel(imageView);
        AnimationTargetSize.withSize(imageView, (targetWidth, targetHeight) -> {
            try {
                Glide.with(HnUiUtils.getContext())
                        .load(NetConstant.setImageUriMin(url))
                        .apply(new RequestOptions().centerCrop())
                        .override(targetWidth, targetHeight)
                        .into(imageView);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }



}
