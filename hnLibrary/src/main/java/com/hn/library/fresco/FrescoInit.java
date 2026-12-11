package com.hn.library.fresco;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;

import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.MemoryTrimType;
import com.facebook.common.memory.MemoryTrimmable;
import com.facebook.common.memory.MemoryTrimmableRegistry;
import com.facebook.common.memory.NoOpMemoryTrimmableRegistry;
import com.facebook.common.util.ByteConstants;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;

import java.io.File;

public class FrescoInit {


    public static ImagePipelineConfig getImagePipelineConfig(Context context) {
        return configureCaches(context);
    }

    /**
     * Configures disk and memory cache not to exceed common limits
     */
    private static ImagePipelineConfig configureCaches(Context context) {
        final int MAX_HEAP_SIZE = (int) Runtime.getRuntime().maxMemory();//分配的可用内存
        final int MAX_MEMORY_CACHE_SIZE = MAX_HEAP_SIZE / 7;//使用的缓存数量
        final int MAX_MEMORY_CACHE_SIZE_2 = MAX_HEAP_SIZE / 10;//使用的缓存数量
        String IMAGE_PIPELINE_CACHE_DIR ="tianTongImgCache";//默认图所放路径的文件夹名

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
//                    imagePipeline.clearCaches();
                }
            }
        });

        //修改内存图片缓存数量
//        Supplier<MemoryCacheParams> mSupplierMemoryCacheParams = new Supplier<MemoryCacheParams>() {
//            @Override
//            public MemoryCacheParams get() {
//                return new MemoryCacheParams(
//                        MAX_MEMORY_CACHE_SIZE, // Max total size of elements in the cache
//                        200,                     // Max entries in the cache
//                        MAX_MEMORY_CACHE_SIZE_2, // Max total size of elements in eviction queue
//                        200,                     // Max length of eviction queue
//                        2 * ByteConstants.MB);
//            }
//        };

        Supplier<MemoryCacheParams> mSupplierMemoryCacheParams = new Supplier<MemoryCacheParams>() {
            @Override
            public MemoryCacheParams get() {
                return new MemoryCacheParams(
                        60 * ByteConstants.MB, // Max total size of elements in the cache
                        200,                     // Max entries in the cache
                        20 * ByteConstants.MB, // Max total size of elements in eviction queue
                        200,                     // Max length of eviction queue
                        2 * ByteConstants.MB);
            }
        };

        Supplier<MemoryCacheParams> memoryCacheConfigL2 = new Supplier<MemoryCacheParams>() {
            @Override
            public MemoryCacheParams get() {
                return new MemoryCacheParams(
                        /* 未解码图片缓存最大值,以字节为单位 */
                        15 * ByteConstants.MB,
                        /* 未解码缓存图片最大数量 */
                        200,
                        /* 缓存中准备清除但尚未被删除的容器大小(驱逐器) */
                        15 * ByteConstants.MB,
                        /* 驱逐器中的图片数量 */
                        200,
                        /* 缓存中单个图片最大值 */
                        ByteConstants.MB);
            }
        };

        //默认图片的磁盘配置
        DiskCacheConfig diskCacheConfig = DiskCacheConfig.newBuilder(context)
                .setBaseDirectoryPath(new File(HnUiUtils.getContext().getExternalFilesDir(null) + "/image/"))
                .setBaseDirectoryName(IMAGE_PIPELINE_CACHE_DIR)
                /* 默认缓存的最大值 */
                .setMaxCacheSize(500 * ByteConstants.MB)
                /* 低磁盘空间时，缓存的最大值 */
                .setMaxCacheSizeOnLowDiskSpace(300 * ByteConstants.MB)
                /* 非常低磁盘空间时，缓存的最大值 */
                .setMaxCacheSizeOnVeryLowDiskSpace(100 * ByteConstants.MB)
                /* 磁盘配置的版本 */
//                .setVersion(1)
                .build();


        //缓存图片配置
        ImagePipelineConfig.Builder configBuilder = ImagePipelineConfig.newBuilder(context)
                .setBitmapMemoryCacheParamsSupplier(mSupplierMemoryCacheParams)
                .setEncodedMemoryCacheParamsSupplier(memoryCacheConfigL2)
                .setDiskCacheEnabled(true)
                .setMainDiskCacheConfig(diskCacheConfig)
                .setDownsampleEnabled(true) // 允许解码时调整图片大小
                .setResizeAndRotateEnabledForNetwork(true)    // 对图片进行自动缩放
                .setBitmapsConfig(Bitmap.Config.RGB_565) //  //图片设置RGB_565，减小内存开销  fresco默认情况下是RGB_8888
                .setMemoryTrimmableRegistry(memoryTrimmableRegistry);
        return configBuilder.build();
    }

}
