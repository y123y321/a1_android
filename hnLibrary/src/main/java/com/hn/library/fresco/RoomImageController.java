package com.hn.library.fresco;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.animated.gif.GifImage;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.request.ImageRequest;

/** Keeps Fresco's hierarchy while Glide decodes room GIF frames off the UI thread. */
public final class RoomImageController implements DraweeController {
    public static DraweeController create(FrescoImageView view, ImageRequest request,
            boolean autoPlay, @Nullable BaseControllerListener<ImageInfo> listener) {
        final DraweeController[] initial = new DraweeController[1];
        initial[0] = Fresco.newDraweeControllerBuilder().setImageRequest(request)
                .setAutoPlayAnimations(false)
                .setControllerListener(new BaseControllerListener<ImageInfo>() {
                    @Override public void onFinalImageSet(String id, ImageInfo info, Animatable animation) {
                        if (info instanceof CloseableAnimatedImage
                                && ((CloseableAnimatedImage) info).getImage() instanceof GifImage) {
                            // Let Fresco complete its callback before replacing its controller.
                            // Static images and animated WebP keep their existing loading path.
                            view.post(() -> {
                                if (view.getController() != initial[0]) return;
                                if (animation != null) animation.stop();
                                view.setController(new RoomImageController(view, request.getSourceUri(),
                                        request.getResizeOptions().width, request.getResizeOptions().height,
                                        false, autoPlay, listener));
                            });
                        } else {
                            if (autoPlay && animation != null) animation.start();
                            if (listener != null) listener.onFinalImageSet(id, info, animation);
                        }
                    }

                    @Override public void onFailure(String id, Throwable error) {
                        if (listener != null) listener.onFailure(id, error);
                    }
                }).build();
        return initial[0];
    }

    private final RequestManager requests;
    private final FrescoImageView view;
    private final Uri uri;
    private final int width, height;
    private final boolean staticFrame, autoPlay;
    private final BaseControllerListener<ImageInfo> listener;
    private GenericDraweeHierarchy hierarchy;
    private Target<?> target;
    private Drawable drawable;
    private boolean attached, visible = true, showingStaticFrame;
    private long generation;
    private String description;

    public RoomImageController(FrescoImageView view, Uri uri, int width, int height,
                               boolean staticFrame, boolean autoPlay,
                               @Nullable BaseControllerListener<ImageInfo> listener) {
        this.view = view;
        this.uri = uri;
        this.width = Math.max(1, width);
        this.height = Math.max(1, height);
        this.staticFrame = staticFrame;
        this.autoPlay = autoPlay;
        this.listener = listener;
        requests = Glide.with(view.getContext().getApplicationContext());
    }

    @Override public void onAttach() {
        if (attached) return;
        attached = true;
        visible = view.getWindowVisibility() == android.view.View.VISIBLE && view.isShown();
        final long requestGeneration = ++generation;
        // Animated resources are owned by the view, never shared with other room surfaces.
        RequestOptions options = new RequestOptions().override(width, height).dontTransform()
                .skipMemoryCache(!staticFrame).diskCacheStrategy(DiskCacheStrategy.DATA);
        if (staticFrame) {
            CustomTarget<Bitmap> next = new CustomTarget<Bitmap>(width, height) {
                @Override public void onResourceReady(@NonNull Bitmap bitmap,
                        @Nullable Transition<? super Bitmap> transition) {
                    display(new BitmapDrawable(view.getResources(), bitmap), requestGeneration);
                }
                @Override public void onLoadCleared(@Nullable Drawable placeholder) { }
                @Override public void onLoadFailed(@Nullable Drawable error) { fail(requestGeneration); }
            };
            target = next;
            requests.asBitmap().load(uri).apply(options).into(next);
        } else {
            CustomTarget<Drawable> next = new CustomTarget<Drawable>(width, height) {
                @Override public void onResourceReady(@NonNull Drawable resource,
                        @Nullable Transition<? super Drawable> transition) {
                    display(resource, requestGeneration);
                }
                @Override public void onLoadCleared(@Nullable Drawable placeholder) { }
                @Override public void onLoadFailed(@Nullable Drawable error) { fail(requestGeneration); }
            };
            target = next;
            requests.load(uri).apply(options).into(next);
        }
    }

    private void display(Drawable resource, long requestGeneration) {
        if (!attached || generation != requestGeneration || hierarchy == null) return;
        drawable = resource;
        showingStaticFrame = false;
        hierarchy.setImage(resource, 1f, true);
        Animatable animation = getAnimatable();
        if (animation != null && autoPlay && visible) animation.start();
        if (listener != null) listener.onFinalImageSet("room-image", null, animation);
    }

    private void fail(long requestGeneration) {
        if (!attached || generation != requestGeneration) return;
        Exception error = new IllegalStateException("Room image load failed");
        if (hierarchy != null) hierarchy.setFailure(error);
        if (listener != null) listener.onFailure("room-image", error);
    }

    @Override public void onDetach() {
        attached = false;
        generation++;
        Animatable animation = getAnimatable();
        if (animation != null) animation.stop();
        // Remove the drawable before Glide returns its bitmap buffers to the pool.
        if (hierarchy != null) hierarchy.reset();
        drawable = null;
        if (target != null) {
            requests.clear(target);
            target = null;
        }
    }

    @Override public void onViewportVisibilityHint(boolean visible) {
        if (this.visible == visible) return;
        this.visible = visible;
        Animatable animation = getAnimatable();
        if (animation != null) {
            if (attached && visible && autoPlay) animation.start();
            else if (!visible) {
                animation.stop();
                replaceWithStaticFrame();
            }
        } else if (attached && visible && showingStaticFrame) {
            reloadDynamic();
        }
    }

    private void replaceWithStaticFrame() {
        if (!attached || showingStaticFrame || drawable == null) return;
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        drawable = new BitmapDrawable(view.getResources(), bitmap);
        showingStaticFrame = true;
        if (hierarchy != null) hierarchy.setImage(drawable, 1f, true);
    }

    private void reloadDynamic() {
        showingStaticFrame = false;
        if (target != null) requests.clear(target);
        final long requestGeneration = ++generation;
        CustomTarget<Drawable> next = new CustomTarget<Drawable>(width, height) {
            @Override public void onResourceReady(@NonNull Drawable resource,
                    @Nullable Transition<? super Drawable> transition) {
                display(resource, requestGeneration);
            }
            @Override public void onLoadCleared(@Nullable Drawable placeholder) { }
            @Override public void onLoadFailed(@Nullable Drawable error) { fail(requestGeneration); }
        };
        target = next;
        requests.load(uri).apply(new RequestOptions().override(width, height).dontTransform()
                .skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.DATA)).into(next);
    }

    @Override public DraweeHierarchy getHierarchy() { return hierarchy; }
    @Override public void setHierarchy(@Nullable DraweeHierarchy value) {
        if (hierarchy != null) hierarchy.reset();
        hierarchy = (GenericDraweeHierarchy) value;
        if (hierarchy != null && drawable != null) hierarchy.setImage(drawable, 1f, true);
    }
    @Override public Animatable getAnimatable() {
        return drawable instanceof Animatable ? (Animatable) drawable : null;
    }
    @Override public boolean onTouchEvent(MotionEvent event) { return false; }
    @Override public void setContentDescription(String value) { description = value; }
    @Override public String getContentDescription() { return description; }
    @Override public boolean isSameImageRequest(DraweeController other) { return other == this; }
}
