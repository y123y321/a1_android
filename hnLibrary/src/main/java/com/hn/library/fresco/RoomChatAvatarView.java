package com.hn.library.fresco;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;

import androidx.annotation.Nullable;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.hn.library.config.NetConstant;
import com.opensource.svgaplayer.utils.AnimationTargetSize;

/** Visibility-aware avatar loading, used only by room message rows. */
public class RoomChatAvatarView extends FrescoImageView {
    private final Rect visibleRect = new Rect();
    private final ViewTreeObserver.OnPreDrawListener visibilityListener = () -> {
        updatePlayback();
        return true;
    };
    private ViewTreeObserver observedTree;
    private String avatarUrl;
    private Boolean animated;
    private Boolean animationRequest;
    private long requestGeneration;
    private boolean attached;
    private boolean requestFailed;

    public RoomChatAvatarView(Context context) {
        super(context);
    }

    public RoomChatAvatarView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public RoomChatAvatarView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void bindAvatar(@Nullable String url) {
        if (!TextUtils.equals(avatarUrl, url) || requestFailed) {
            clearAvatar();
            avatarUrl = url;
        }
        updatePlayback();
    }

    public void clearAvatar() {
        avatarUrl = null;
        animated = null;
        animationRequest = null;
        requestFailed = false;
        releaseController();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        attached = true;
        observedTree = getViewTreeObserver();
        observedTree.addOnPreDrawListener(visibilityListener);
        updatePlayback();
    }

    @Override
    protected void onDetachedFromWindow() {
        attached = false;
        if (observedTree != null && observedTree.isAlive()) {
            observedTree.removeOnPreDrawListener(visibilityListener);
        }
        observedTree = null;
        updatePlayback();
        super.onDetachedFromWindow();
    }

    @Override
    protected void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        updatePlayback();
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        updatePlayback();
    }

    private boolean isAvatarVisible() {
        return attached && getWindowVisibility() == VISIBLE && isShown()
                && visibleRect != null && getGlobalVisibleRect(visibleRect)
                && !visibleRect.isEmpty();
    }

    private void updatePlayback() {
        if (TextUtils.isEmpty(avatarUrl)) return;
        // Once the content is confirmed static, keep its ordinary Fresco request unchanged.
        if (Boolean.FALSE.equals(animated) && animationRequest != null) return;
        boolean allowAnimation = isAvatarVisible();
        if (animationRequest != null && animationRequest == allowAnimation) return;
        releaseController();
        animationRequest = allowAnimation;
        final long generation = requestGeneration;
        final String url = avatarUrl;
        AnimationTargetSize.withSize(this, (width, height) -> {
            if (generation != requestGeneration) return;
            ImageRequestBuilder request = ImageRequestBuilder.newBuilderWithSource(
                            NetConstant.setImageUriMid(NetConstant.setImageUrl(url)))
                    .setProgressiveRenderingEnabled(true)
                    .setResizeOptions(new ResizeOptions(width, height))
                    .setImageDecodeOptions(ImageDecodeOptions.newBuilder()
                            .setForceStaticImage(!allowAnimation)
                            .build());
            // Only first-frame bitmaps may be cached; animated entities belong to this view.
            if (allowAnimation) request.disableMemoryCache();
            submitAvatarRequest(request.build(), new BaseControllerListener<ImageInfo>() {
                @Override
                public void onFinalImageSet(String id, ImageInfo imageInfo, Animatable animatable) {
                    if (generation != requestGeneration) {
                        if (animatable != null) animatable.stop();
                        return;
                    }
                    if (allowAnimation) {
                        // Inspect the decoded content, since a GIF may have a .jpg URL.
                        animated = animatable != null;
                        if (animatable != null && isAvatarVisible()) animatable.start();
                    }
                }

                @Override
                public void onFailure(String id, Throwable throwable) {
                    if (generation == requestGeneration) requestFailed = true;
                }
            });
        });
    }

    protected void submitAvatarRequest(ImageRequest request, BaseControllerListener<ImageInfo> listener) {
        setController(RoomImageController.create(this, request, false, listener));
    }

    private void releaseController() {
        requestGeneration++;
        AnimationTargetSize.cancel(this);
        if (getController() != null && getController().getAnimatable() != null) {
            getController().getAnimatable().stop();
        }
        setController(null);
    }
}
