package com.hn.library.fresco;

import android.graphics.drawable.Animatable;

import androidx.annotation.Nullable;
import android.text.TextUtils;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.hn.library.config.NetConstant;
import com.opensource.svgaplayer.utils.AnimationTargetSize;

public class FrescoGifController {
    private GifListener listener;
    private int loopCount = -1;
    private int currentCount = 0;
    private boolean visibleShowAgain = false;
    private boolean hasShow = false;

    public abstract static class GifListener{
        public abstract void onStart();
        public abstract void onStop();
    }




    public FrescoGifController setListener(GifListener listener){
        this.listener = listener;
        return this;
    }
    public void removeListener(){
        this.listener = null;
    }

    public void release(FrescoImageView view) {
        removeListener();
        currentCount = 0;
        hasShow = false;
        if (view != null) {
            view.setController(null);
        }
    }

    public FrescoGifController setLoopCount(int loopCount){
        this.loopCount = loopCount;
        return this;
    }
    // 设置 Gif 在屏幕上再次可见是否再次播放，默认 false
    public FrescoGifController setVisibleShowAgain(boolean visibleShowAgain){
        this.visibleShowAgain = visibleShowAgain;
        return this;
    }

    public void showGif(FrescoImageView view,String url){
        if (view == null || TextUtils.isEmpty(url) || !isViewUsable(view)) {
            if (view != null) {
                view.setController(null);
            }
            hasShow = false;
            notifyStop();
            return;
        }
        AnimationTargetSize.cancel(view);
        AnimationTargetSize.withSize(view, (targetWidth, targetHeight) ->
                showGif(view, url, targetWidth, targetHeight));
    }

    private void showGif(FrescoImageView view, String url, int targetWidth, int targetHeight) {
        if (view == null || TextUtils.isEmpty(url) || !isViewUsable(view)){
            if (view != null) {
                view.setController(null);
            }
            hasShow = false;
            notifyStop();
            return ;
        }
        DraweeController oldController = view.getController();
        view.setController(null);

        final DraweeController controller = Fresco.newDraweeControllerBuilder()
                .setImageRequest(ImageRequestBuilder.newBuilderWithSource(NetConstant.setImageUriMid(url))
                        .setResizeOptions(new ResizeOptions(targetWidth, targetHeight))
                        .build())
                .setControllerListener(new BaseControllerListener<Object>() {
                    @Override
                    public void onFinalImageSet(String id, @Nullable Object info, @Nullable final Animatable anim) {
                        if (!isViewUsable(view)) {
                            if (anim != null) {
                                anim.stop();
                            }
                            view.setController(null);
                            notifyStop();
                            return;
                        }
                        if (anim != null) {
//                            try {
//                                AnimatedDrawable2 drawable = (AnimatedDrawable2) anim;
//                                drawable.setAnimationListener(new BaseAnimationListener() {
//                                    @Override
//                                    public void onAnimationStart(AnimatedDrawable2 drawable) {
//                                        if (listener != null){
//                                            listener.onStart();
//                                        }
//                                    }
//
//                                    @Override
//                                    public void onAnimationStop(AnimatedDrawable2 drawable) {
//                                        currentCount = 0;
//                                        if (listener != null){
//                                            listener.onStop();
//                                        }
//                                    }
//
//                                    @Override
//                                    public void onAnimationRepeat(AnimatedDrawable2 drawable) {
//                                      /*  currentCount++;
//                                        if (listener != null){
//                                            listener.onRepeat(anim,currentCount);
//                                        }
//                                        if (currentCount >= loopCount){
//                                            anim.stop();
//                                        }*/
//                                        anim.stop();
//                                    }
//
//                                });
//                            }catch (Throwable e){
//                                HnLogUtils.e(e.getMessage());
//                            }
//                            anim.start();
                            if (!hasShow || visibleShowAgain){
//                                anim.start();
                                notifyStart();
                            }
                            hasShow = true;
                        }

                    }
                })
                .setOldController(oldController)
                .setAutoPlayAnimations(true)
                .build();
        view.setController(controller);
    }

    private boolean isViewUsable(FrescoImageView view) {
        return view != null && (view.getWindowToken() != null || view.getParent() != null);
    }

    private void notifyStart() {
        if (listener != null) {
            listener.onStart();
        }
    }

    private void notifyStop() {
        currentCount = 0;
        if (listener != null) {
            listener.onStop();
        }
    }

   /* public void startGif(String url,Context context){
        new FrescoGifController()
                // 设置 Gif 资源，也可以传入 url
                .setGif(url)
                // 设置 Gif 播放回调，包括开始、结束、第几次重复完成
                .setListener(new FrescoGifController.GifListener() {
                    @Override
                    public void onStart(Animatable anim) {
                        System.out.println("Gif Start");
                    }

                    @Override
                    public void onStop(Animatable anim) {
                        System.out.println("Gif stop");
                    }

                    @Override
                    public void onRepeat(Animatable anim,int currentCount) {
                        System.out.println("Gif Repeat"+currentCount);
                    }

                })
                // 设置 SimpleDraweeView
                .setView(view)
                // 设置重复次数
                .setLoopCount(1)
                // 设置 Gif 在屏幕上再次可见是否再次播放，默认 false
                .setVisibleShowAgain(true)
                // 展示
                .showGif(context);
    }*/

}
