package com.control;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.core.content.ContextCompat;

import com.control.engine.GlideEngine;
import com.control.engine.ImageCompressEngine;
import com.control.engine.ImageCropEngine;
import com.control.engine.MeBitmapWatermarkEventListener;
import com.control.engine.MeOnCameraInterceptListener;
import com.control.engine.MeOnMediaEditInterceptListener;
import com.control.engine.MeOnPreviewInterceptListener;
import com.control.engine.MeOnRecordAudioInterceptListener;
import com.control.engine.MeOnSelectLimitTipsListener;
import com.control.engine.MeOnVideoThumbnailEventListener;
import com.control.engine.MeSandboxFileEngine;
import com.luck.picture.lib.R;
import com.luck.picture.lib.animators.AnimationType;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.config.SelectModeConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnGridItemSelectAnimListener;
import com.luck.picture.lib.interfaces.OnQueryFilterListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.luck.picture.lib.interfaces.OnSelectAnimListener;
import com.luck.picture.lib.language.LanguageConfig;
import com.yalantis.ucrop.UCrop;

import java.io.File;
import java.util.ArrayList;

public class TxPictureSelectControl {
    private static TxPictureSelectControl mControl;
    public final int SelectModel_All = SelectMimeType.ofAll();
    public final int SelectModel_Image = SelectMimeType.ofImage();
    public final int SelectModel_Audio = SelectMimeType.ofAudio();
    public final int SelectModel_Video = SelectMimeType.ofVideo();

    public static TxPictureSelectControl getInstance() {
        if (mControl == null) {
            synchronized (TxPictureSelectControl.class) {
                if (mControl == null) {
                    mControl = new TxPictureSelectControl();
                }
            }
        }
        return mControl;
    }

    private void selectPictureAll(Context context, int model, int maxSelectNum, int maxSelectVideoNum, boolean needCrop, boolean needCompress, boolean single,
                                  boolean needCamera, boolean needGif,
                                  boolean needCustomCamera, boolean needEdit, boolean needWater, boolean videoThumbnails,
                                  boolean imageAndVideo,
                                  boolean videoAutoPlay, boolean videoLoopAutoPlay, boolean needCustomPath,
                                  ArrayList<LocalMedia> selectData) {
        PictureSelector.create(context)
                .openGallery(model)
//                .setSelectorUIStyle(selectorStyle)
                .setImageEngine(GlideEngine.createGlideEngine())
//                .setVideoPlayerEngine(videoPlayerEngine)
                .setCropEngine(needCrop ? new ImageCropEngine(TxPictureSelectControl.getInstance().buildOptions(1, 1, context)) : null)//裁剪
                .setCompressEngine(needCompress ? new ImageCompressEngine() : null)//压缩
                .setSandboxFileEngine(new MeSandboxFileEngine())//自定义沙盒
                .setCameraInterceptListener(needCustomCamera ? new MeOnCameraInterceptListener() : null)//自定义相机
                .setRecordAudioInterceptListener(new MeOnRecordAudioInterceptListener())//录音回调
                .setSelectLimitTipsListener(new MeOnSelectLimitTipsListener())//拦截提示
                .setEditMediaInterceptListener(needEdit ? new MeOnMediaEditInterceptListener(getSandboxPath(context), TxPictureSelectControl.getInstance().buildOptions(1, 1, context)) : null)
                .setPreviewInterceptListener(new MeOnPreviewInterceptListener())//自定义预览
                .setAddBitmapWatermarkListener(needWater ? new MeBitmapWatermarkEventListener(getSandboxMarkDir(context)) : null)//水印
                .setVideoThumbnailListener(videoThumbnails ? new MeOnVideoThumbnailEventListener(getVideoThumbnailDir(context)) : null)
                .isAutoVideoPlay(videoAutoPlay)//预览视频自动播放
                .isLoopAutoVideoPlay(videoLoopAutoPlay)//预览视频自动循环播放
                .isPageSyncAlbumCount(true)
                .setQueryFilterListener(new OnQueryFilterListener() {
                    @Override
                    public boolean onFilter(LocalMedia media) {
                        return false;
                    }
                })
                .setSelectionMode(single ? SelectModeConfig.SINGLE : SelectModeConfig.MULTIPLE)//单张 多张
                .setLanguage(LanguageConfig.SYSTEM_LANGUAGE)//语言
//                .setQuerySortOrder(sort? MediaStore.MediaColumns.DATE_MODIFIED + " ASC" : "")//升降序
                .setOutputCameraDir(model == SelectMimeType.ofAudio()
                        ? getSandboxAudioOutputPath(needCustomPath, context) : getSandboxCameraOutputPath(needCustomPath, context))
                .setOutputAudioDir(model == SelectMimeType.ofAudio()
                        ? getSandboxAudioOutputPath(needCustomPath, context) : getSandboxCameraOutputPath(needCustomPath, context))
                .setQuerySandboxDir(model == SelectMimeType.ofAudio()
                        ? getSandboxAudioOutputPath(needCustomPath, context) : getSandboxCameraOutputPath(needCustomPath, context))
                .isDisplayTimeAxis(true)//显示资源时间轴
                .isOnlyObtainSandboxDir(false)//查询指定目录
                .isPageStrategy(false)//分页模式
                .isOriginalControl(false)//是否开启原图功能
                .isDisplayCamera(needCamera)//显示or隐藏拍摄
                .isOpenClickSound(false)//是否开启点击声音
                .setSkipCropMimeType(getNotSupportCrop())//跳过裁剪gif
                .isFastSlidingSelect(true)//滑动选择
                .isWithSelectVideoImage(imageAndVideo)//图片视频同选
                .isPreviewFullScreenMode(true)//全屏预览(点击)
                .isVideoPauseResumePlay(true)//视频暂停与继续
                .isPreviewZoomEffect(false)//预览缩放效果
                .isPreviewImage(true)//是否预览图片
                .isPreviewVideo(true)//是否预览视频
                .isPreviewAudio(true)//是否预览音频
                .setGridItemSelectAnimListener(new OnGridItemSelectAnimListener() {
                    //自定义选中动画
                    @Override
                    public void onSelectItemAnim(View view, boolean isSelected) {
                        AnimatorSet set = new AnimatorSet();
                        set.playTogether(
                                ObjectAnimator.ofFloat(view, "scaleX", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F),
                                ObjectAnimator.ofFloat(view, "scaleY", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F)
                        );
                        set.setDuration(350);
                        set.start();
                    }
                })
                .setSelectAnimListener(new OnSelectAnimListener() {

                    @Override
                    public long onSelectAnim(View view) {
                        Animation animation = AnimationUtils.loadAnimation(context, R.anim.ps_anim_modal_in);
                        view.startAnimation(animation);
                        return animation.getDuration();
                    }
                })
//                .setQueryOnlyMimeType(PictureMimeType.ofGIF())
                .isMaxSelectEnabledMask(true)//是否显示蒙层(达到最大可选数量)
                .isDirectReturnSingle(false)//单选模式直接返回
                .setMaxSelectNum(maxSelectNum)
                .setMaxVideoSelectNum(maxSelectVideoNum)
                .setRecyclerAnimationMode(AnimationType.DEFAULT_ANIMATION)
                .isGif(needGif)//是否显示Gif图片
                .setSelectedData(selectData)
                .forResult(new OnResultCallbackListener<LocalMedia>() {
                    @Override
                    public void onResult(ArrayList<LocalMedia> result) {

                    }

                    @Override
                    public void onCancel() {

                    }
                });
    }

    /**
     * 选择多张图片
     *
     * @param context
     * @param maxSelectNum
     * @param needCrop
     * @param needCompress
     * @param needCamera
     * @param needGif
     * @param selectData
     */
    public void selectPictureImage(Context context, int maxSelectNum, boolean needCrop,
                                   boolean needCompress, boolean needCamera, boolean needGif,
                                   ArrayList<LocalMedia> selectData, OnResultCallbackListener listener) {
        PictureSelector.create(context)
                .openGallery(SelectModel_Image)
                .setImageEngine(GlideEngine.createGlideEngine())
                .setCropEngine(needCrop ? new ImageCropEngine(TxPictureSelectControl.getInstance().buildOptions(1, 1, context)) : null)//裁剪
                .setCompressEngine(needCompress ? new ImageCompressEngine() : null)//压缩
                .setSelectLimitTipsListener(new MeOnSelectLimitTipsListener())//拦截提示
                .isPageSyncAlbumCount(true)
                .setSelectionMode(maxSelectNum <= 1 ? SelectModeConfig.SINGLE : SelectModeConfig.MULTIPLE)//单张 多张
                .setLanguage(LanguageConfig.SYSTEM_LANGUAGE)//语言
                .isPageStrategy(false)//分页模式
                .isDisplayCamera(needCamera)//显示or隐藏拍摄
                .setSkipCropMimeType(getNotSupportCrop())//跳过裁剪gif
                .isPreviewZoomEffect(true)//预览缩放效果
                .setGridItemSelectAnimListener(new OnGridItemSelectAnimListener() {
                    //自定义选中动画
                    @Override
                    public void onSelectItemAnim(View view, boolean isSelected) {
                        AnimatorSet set = new AnimatorSet();
                        set.playTogether(
                                ObjectAnimator.ofFloat(view, "scaleX", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F),
                                ObjectAnimator.ofFloat(view, "scaleY", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F)
                        );
                        set.setDuration(350);
                        set.start();
                    }
                })
                .setSelectAnimListener(new OnSelectAnimListener() {

                    @Override
                    public long onSelectAnim(View view) {
                        Animation animation = AnimationUtils.loadAnimation(context, R.anim.ps_anim_modal_in);
                        view.startAnimation(animation);
                        return animation.getDuration();
                    }
                })
                .isMaxSelectEnabledMask(true)//是否显示蒙层(达到最大可选数量)
                .isDirectReturnSingle(false)//单选模式直接返回
                .setMaxSelectNum(maxSelectNum)
                .setRecyclerAnimationMode(AnimationType.DEFAULT_ANIMATION)
                .isGif(needGif)//是否显示Gif图片
                .setSelectedData(selectData)
                .forResult(new OnResultCallbackListener<LocalMedia>() {
                    @Override
                    public void onResult(ArrayList<LocalMedia> result) {
                        if (listener != null) listener.onResult(result);
                    }

                    @Override
                    public void onCancel() {
                        if (listener != null) listener.onCancel();
                    }
                });
    }

    /**
     * 选择单张图片
     *
     * @param context
     * @param needCrop
     * @param needCompress
     * @param needCamera
     * @param needGif
     */
    public void selectPictureImage(Context context, boolean needCrop,
                                   boolean needCompress, boolean needCamera,
                                   boolean needGif, OnResultCallbackSingleListener listener) {
        //自定义选中动画
        PictureSelector.create(context)
                .openGallery(SelectModel_Image)
                .setImageEngine(GlideEngine.createGlideEngine())
                .setCropEngine(needCrop ? new ImageCropEngine(TxPictureSelectControl.getInstance().buildOptions(1, 1, context)) : null)//裁剪
                .setCompressEngine(needCompress ? new ImageCompressEngine() : null)//压缩
                .setSandboxFileEngine(new MeSandboxFileEngine())//自定义沙盒
                .setSelectLimitTipsListener(new MeOnSelectLimitTipsListener())//拦截提示
                .isPageSyncAlbumCount(true)
                .setQueryFilterListener(media -> false)
                .setSelectionMode(SelectModeConfig.SINGLE)//单张 多张
                .setLanguage(LanguageConfig.SYSTEM_LANGUAGE)//语言
                .isPageStrategy(false)//分页模式
                .isDisplayCamera(needCamera)//显示or隐藏拍摄
                .setSkipCropMimeType(getNotSupportCrop())//跳过裁剪gif
                .isPreviewZoomEffect(true)//预览缩放效果
                .setGridItemSelectAnimListener((view, isSelected) -> {
                    AnimatorSet set = new AnimatorSet();
                    set.playTogether(
                            ObjectAnimator.ofFloat(view, "scaleX", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F),
                            ObjectAnimator.ofFloat(view, "scaleY", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F)
                    );
                    set.setDuration(350);
                    set.start();
                })
                .setSelectAnimListener(view -> {
                    Animation animation = AnimationUtils.loadAnimation(context, R.anim.ps_anim_modal_in);
                    view.startAnimation(animation);
                    return animation.getDuration();
                })
                .isMaxSelectEnabledMask(true)//是否显示蒙层(达到最大可选数量)
                .isDirectReturnSingle(false)//单选模式直接返回
                .setRecyclerAnimationMode(AnimationType.DEFAULT_ANIMATION)
                .isGif(needGif)//是否显示Gif图片
                .forResult(new OnResultCallbackListener<LocalMedia>() {
                    @Override
                    public void onResult(ArrayList<LocalMedia> result) {
                        if (listener != null) {
                            if (result.isEmpty()) {
                                listener.onCancel();
                            } else {
                                listener.onResult(result.get(0));
                            }
                        }
                    }

                    @Override
                    public void onCancel() {
                        if (listener != null) listener.onCancel();
                    }
                });
    }
    public void selectPictureImage(Context context, boolean needCrop,int x,int y,
                                   boolean needCompress, boolean needCamera,
                                   boolean needGif, OnResultCallbackSingleListener listener) {
        //自定义选中动画
        PictureSelector.create(context)
                .openGallery(SelectModel_Image)
                .setImageEngine(GlideEngine.createGlideEngine())
                .setCropEngine(needCrop ? new ImageCropEngine(TxPictureSelectControl.getInstance().buildOptions(x, y, context)) : null)//裁剪
                .setCompressEngine(needCompress ? new ImageCompressEngine() : null)//压缩
                .setSandboxFileEngine(new MeSandboxFileEngine())//自定义沙盒
                .setSelectLimitTipsListener(new MeOnSelectLimitTipsListener())//拦截提示
                .isPageSyncAlbumCount(true)
                .setQueryFilterListener(media -> false)
                .setSelectionMode(SelectModeConfig.SINGLE)//单张 多张
                .setLanguage(LanguageConfig.SYSTEM_LANGUAGE)//语言
                .isPageStrategy(false)//分页模式
                .isDisplayCamera(needCamera)//显示or隐藏拍摄
                .setSkipCropMimeType(getNotSupportCrop())//跳过裁剪gif
                .isPreviewZoomEffect(true)//预览缩放效果
                .setGridItemSelectAnimListener((view, isSelected) -> {
                    AnimatorSet set = new AnimatorSet();
                    set.playTogether(
                            ObjectAnimator.ofFloat(view, "scaleX", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F),
                            ObjectAnimator.ofFloat(view, "scaleY", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F)
                    );
                    set.setDuration(350);
                    set.start();
                })
                .setSelectAnimListener(view -> {
                    Animation animation = AnimationUtils.loadAnimation(context, R.anim.ps_anim_modal_in);
                    view.startAnimation(animation);
                    return animation.getDuration();
                })
                .isMaxSelectEnabledMask(true)//是否显示蒙层(达到最大可选数量)
                .isDirectReturnSingle(false)//单选模式直接返回
                .setRecyclerAnimationMode(AnimationType.DEFAULT_ANIMATION)
                .isGif(needGif)//是否显示Gif图片
                .forResult(new OnResultCallbackListener<LocalMedia>() {
                    @Override
                    public void onResult(ArrayList<LocalMedia> result) {
                        if (listener != null) {
                            if (result.isEmpty()) {
                                listener.onCancel();
                            } else {
                                listener.onResult(result.get(0));
                            }
                        }
                    }

                    @Override
                    public void onCancel() {
                        if (listener != null) listener.onCancel();
                    }
                });
    }
    public void selectPictureImage(Context context, boolean needCrop,int x,int y,int w,int h,int compressMax,
                                   boolean needCompress, boolean needCamera,
                                   boolean needGif, OnResultCallbackSingleListener listener) {
        //自定义选中动画
        PictureSelector.create(context)
                .openGallery(SelectModel_Image)
                .setImageEngine(GlideEngine.createGlideEngine())
                .setCropEngine(needCrop ? new ImageCropEngine(TxPictureSelectControl.getInstance().buildOptions(x, y,w,h, context)) : null)//裁剪
                .setCompressEngine(needCompress ? new ImageCompressEngine(compressMax) : null)//压缩
                .setSandboxFileEngine(new MeSandboxFileEngine())//自定义沙盒
                .setSelectLimitTipsListener(new MeOnSelectLimitTipsListener())//拦截提示
                .isPageSyncAlbumCount(true)
                .setQueryFilterListener(media -> false)
                .setSelectionMode(SelectModeConfig.SINGLE)//单张 多张
                .setLanguage(LanguageConfig.SYSTEM_LANGUAGE)//语言
                .isPageStrategy(false)//分页模式
                .isDisplayCamera(needCamera)//显示or隐藏拍摄
                .setSkipCropMimeType(getNotSupportCrop())//跳过裁剪gif
                .isPreviewZoomEffect(true)//预览缩放效果
                .setGridItemSelectAnimListener((view, isSelected) -> {
                    AnimatorSet set = new AnimatorSet();
                    set.playTogether(
                            ObjectAnimator.ofFloat(view, "scaleX", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F),
                            ObjectAnimator.ofFloat(view, "scaleY", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F)
                    );
                    set.setDuration(350);
                    set.start();
                })
                .setSelectAnimListener(view -> {
                    Animation animation = AnimationUtils.loadAnimation(context, R.anim.ps_anim_modal_in);
                    view.startAnimation(animation);
                    return animation.getDuration();
                })
                .isMaxSelectEnabledMask(true)//是否显示蒙层(达到最大可选数量)
                .isDirectReturnSingle(true)//单选模式直接返回
                .setRecyclerAnimationMode(AnimationType.DEFAULT_ANIMATION)
                .isGif(needGif)//是否显示Gif图片
                .forResult(new OnResultCallbackListener<LocalMedia>() {
                    @Override
                    public void onResult(ArrayList<LocalMedia> result) {
                        if (listener != null) {
                            if (result.isEmpty()) {
                                listener.onCancel();
                            } else {
                                listener.onResult(result.get(0));
                            }
                        }
                    }

                    @Override
                    public void onCancel() {
                        if (listener != null) listener.onCancel();
                    }
                });
    }

    public void selectPictureVideo(Context context, boolean needCamera, OnResultCallbackSingleListener listener) {
        PictureSelector.create(context)
                .openGallery(SelectModel_Video)
                .setImageEngine(GlideEngine.createGlideEngine())
//                .setVideoPlayerEngine(videoPlayerEngine)
                .setSandboxFileEngine(new MeSandboxFileEngine())//自定义沙盒
                .setRecordAudioInterceptListener(new MeOnRecordAudioInterceptListener())//录音回调
                .setSelectLimitTipsListener(new MeOnSelectLimitTipsListener())//拦截提示
                .setPreviewInterceptListener(new MeOnPreviewInterceptListener())//自定义预览
                .setVideoThumbnailListener(new MeOnVideoThumbnailEventListener(getVideoThumbnailDir(context)))
                .isAutoVideoPlay(false)//预览视频自动播放
                .isLoopAutoVideoPlay(false)//预览视频自动循环播放
                .isPageSyncAlbumCount(true)
                .setQueryFilterListener(new OnQueryFilterListener() {
                    @Override
                    public boolean onFilter(LocalMedia media) {
                        return false;
                    }
                })
                .setSelectionMode(SelectModeConfig.SINGLE)//单张 多张
                .setLanguage(LanguageConfig.SYSTEM_LANGUAGE)//语言
                .isDisplayTimeAxis(true)//显示资源时间轴
                .isOnlyObtainSandboxDir(false)//查询指定目录
                .isPageStrategy(false)//分页模式
                .isOriginalControl(false)//是否开启原图功能
                .isDisplayCamera(needCamera)//显示or隐藏拍摄
                .setSkipCropMimeType(getNotSupportCrop())//跳过裁剪gif
                .isFastSlidingSelect(false)//滑动选择
                .isVideoPauseResumePlay(true)//视频暂停与继续
                .isPreviewZoomEffect(false)//预览缩放效果
                .setGridItemSelectAnimListener(new OnGridItemSelectAnimListener() {
                    //自定义选中动画
                    @Override
                    public void onSelectItemAnim(View view, boolean isSelected) {
                        AnimatorSet set = new AnimatorSet();
                        set.playTogether(
                                ObjectAnimator.ofFloat(view, "scaleX", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F),
                                ObjectAnimator.ofFloat(view, "scaleY", isSelected ? 1F : 1.12F, isSelected ? 1.12f : 1.0F)
                        );
                        set.setDuration(350);
                        set.start();
                    }
                })
                .setSelectAnimListener(new OnSelectAnimListener() {

                    @Override
                    public long onSelectAnim(View view) {
                        Animation animation = AnimationUtils.loadAnimation(context, R.anim.ps_anim_modal_in);
                        view.startAnimation(animation);
                        return animation.getDuration();
                    }
                })
                .isMaxSelectEnabledMask(true)//是否显示蒙层(达到最大可选数量)
                .isDirectReturnSingle(false)//单选模式直接返回
                .setRecyclerAnimationMode(AnimationType.DEFAULT_ANIMATION)
                .forResult(new OnResultCallbackListener<LocalMedia>() {
                    @Override
                    public void onResult(ArrayList<LocalMedia> result) {
                        if (listener != null) {
                            if (result.isEmpty()) {
                                listener.onCancel();
                            } else {
                                listener.onResult(result.get(0));
                            }
                        }
                    }

                    @Override
                    public void onCancel() {
                        listener.onCancel();
                    }
                });
    }

    public boolean assertValidRequest(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            return !isDestroy(activity);
        } else if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Activity activity = (Activity) contextWrapper.getBaseContext();
                return !isDestroy(activity);
            }
        }
        return true;
    }

    private boolean isDestroy(Activity activity) {
        if (activity == null) {
            return true;
        }
        return activity.isFinishing() || activity.isDestroyed();
    }

    /**
     * 创建自定义输出目录
     *
     * @return
     */
    private String getSandboxPath(Context context) {
        File externalFilesDir = context.getExternalFilesDir("");
        File customFile = new File(externalFilesDir.getAbsolutePath(), "Sandbox");
        if (!customFile.exists()) {
            customFile.mkdirs();
        }
        return customFile.getAbsolutePath() + File.separator;
    }

    /**
     * 创建自定义输出目录
     *
     * @return
     */
    private String getSandboxMarkDir(Context context) {
        File externalFilesDir = context.getExternalFilesDir("");
        File customFile = new File(externalFilesDir.getAbsolutePath(), "Mark");
        if (!customFile.exists()) {
            customFile.mkdirs();
        }
        return customFile.getAbsolutePath() + File.separator;
    }

    /**
     * 创建自定义输出目录
     *
     * @return
     */
    private String getVideoThumbnailDir(Context context) {
        File externalFilesDir = context.getExternalFilesDir("");
        File customFile = new File(externalFilesDir.getAbsolutePath(), "Thumbnail");
        if (!customFile.exists()) {
            customFile.mkdirs();
        }
        return customFile.getAbsolutePath() + File.separator;
    }

    /**
     * 创建相机自定义输出目录
     *
     * @return
     */
    public static String getSandboxCameraOutputPath(boolean custom, Context context) {
        if (custom) {
            File externalFilesDir = context.getExternalFilesDir("");
            File customFile = new File(externalFilesDir.getAbsolutePath(), "Sandbox");
            if (!customFile.exists()) {
                customFile.mkdirs();
            }
            return customFile.getAbsolutePath() + File.separator;
        } else {
            return "";
        }
    }

    /**
     * 创建音频自定义输出目录
     *
     * @return
     */
    private String getSandboxAudioOutputPath(boolean custom, Context context) {
        if (custom) {
            File externalFilesDir = context.getExternalFilesDir("");
            File customFile = new File(externalFilesDir.getAbsolutePath(), "Sound");
            if (!customFile.exists()) {
                customFile.mkdirs();
            }
            return customFile.getAbsolutePath() + File.separator;
        } else {
            return "";
        }
    }

    private UCrop.Options buildOptions(float x, float y, Context context) {
        return buildOptions(x,y,-1,-1,context);
    }
    private UCrop.Options buildOptions(float x, float y, int w,int h,Context context) {
        UCrop.Options options = new UCrop.Options();
        options.setHideBottomControls(true);//是否显示裁剪菜单栏
        options.setFreeStyleCropEnabled(false);//裁剪框or图片拖动
        options.setShowCropFrame(true);//是否显示裁剪边框
        options.setShowCropGrid(true);//是否显示裁剪框网格
        options.setCircleDimmedLayer(false);//圆形头像裁剪模式
        options.withAspectRatio(x, y);
        options.setCropOutputPathDir(TxPictureSelectControl.getInstance().getSandboxPath(context));
        options.isCropDragSmoothToCenter(false);
        options.setSkipCropMimeType(getNotSupportCrop());
//        options.isForbidCropGifWebp(true);//禁止裁剪gif
        options.isForbidSkipMultipleCrop(false);
        options.setMaxScaleMultiplier(100);
        options.setCompressionQuality(80);
        if(w!=-1||h!=-1) {
            options.withMaxResultSize(w,h);
        }


      options.setCompressionFormat(Bitmap.CompressFormat.PNG);
   /*       options.withMaxResultSize(cropConfig.getMaxWidth(), cropConfig.getMaxHeight());
        options.withAspectRatio(cropConfig.getAspectRatioX(), cropConfig.getAspectRatioY()*//*1, 1*//*);
        options.setHideBottomControls(true);*/

        options.setStatusBarColor(ContextCompat.getColor(context, R.color.ps_color_grey));
        options.setToolbarColor(ContextCompat.getColor(context, R.color.ps_color_grey));
        options.setToolbarWidgetColor(ContextCompat.getColor(context, R.color.ps_color_white));
        return options;
    }

    private String[] getNotSupportCrop() {
        //跳过裁剪gif
//        return new String[]{PictureMimeType.ofGIF(), PictureMimeType.ofWEBP()};
        return new String[]{PictureMimeType.ofGIF()};

    }

}
