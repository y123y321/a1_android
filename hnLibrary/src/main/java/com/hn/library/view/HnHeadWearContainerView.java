package com.hn.library.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.hn.library.R;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.svga.AvatarFrameLoader;
import com.hn.library.svga.SvgaTaskPriority;
import com.hn.library.svga.SvgaTerminalReason;
import com.hn.library.utils.HnLogUtils;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.opensource.svgaplayer.utils.AnimationTargetSize;

import java.util.Locale;

/** Supports PNG/GIF and SVGA avatar frames without re-decoding on temporary lifecycle changes. */
public class HnHeadWearContainerView extends FrameLayout {
    private static final float MAX_SVGA_DP = 96f;

    private enum SvgaState {
        IDLE,
        LOADING,
        READY,
        PAUSED,
        ERROR,
        RELEASED
    }

    private FrescoImageView mIvHeadWear;
    private SVGAImageView mSVGAHeadWear;
    private String mSvgaUrl;
    private String mStaticFrameSource;
    private int mSvgaRequestId;
    private int mDecodeRequestId;
    private int mLastErrorRequestId = -1;
    private SvgaTerminalReason mLastErrorReason = SvgaTerminalReason.FAILED;
    private boolean mRetryOnWindowVisible;
    private int mTransientRetryCount;
    private boolean isDetached;
    private SvgaState mSvgaState = SvgaState.IDLE;
    private AvatarFrameLoader.Request mLoadRequest;
    private AvatarFrameLoader.Lease mLease;
    private AvatarFrameLoader.Lease mDecodedLease;
    private final Runnable mForegroundRecoveryRunnable = this::resumeRoomForeground;

    public HnHeadWearContainerView(@NonNull Context context) {
        super(context);
        init();
    }

    public HnHeadWearContainerView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public HnHeadWearContainerView(@NonNull Context context, @Nullable AttributeSet attrs,
                                   int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_head_wear_container, this, true);
        mIvHeadWear = findViewById(R.id.mIvWear);
        mSVGAHeadWear = findViewById(R.id.mSVGAWear);
        mSVGAHeadWear.setTrimTrailingEmptyFrames(true);
        mSVGAHeadWear.setClearsAfterDetached(false);
        mSVGAHeadWear.setClearsAfterStop(false);
    }

    public void loadUrl(String userFrameSource, String userAvatarFrameSvga) {
        HnLogUtils.d("user_frame_source：" + userFrameSource
                + "，user_avatar_frame_svga：" + userAvatarFrameSvga);
        if (TextUtils.isEmpty(userFrameSource) && TextUtils.isEmpty(userAvatarFrameSvga)) {
            unbind();
            setVisibility(INVISIBLE);
            return;
        }
        mStaticFrameSource = userFrameSource;
        setVisibility(VISIBLE);
        if (isSvgaUrl(userAvatarFrameSvga)) {
            loadSVGAUrl(userAvatarFrameSvga);
        } else {
            loadFrescoUrl(userFrameSource);
        }
    }

    private boolean isSvgaUrl(String url) {
        if (TextUtils.isEmpty(url)) return false;
        String path = url;
        int query = path.indexOf('?');
        if (query >= 0) path = path.substring(0, query);
        int fragment = path.indexOf('#');
        if (fragment >= 0) path = path.substring(0, fragment);
        return path.toLowerCase(Locale.US).endsWith(".svga");
    }

    public void loadFrescoUrl(String userFrameSource) {
        mStaticFrameSource = userFrameSource;
        resetSvgaSelection();
        mSVGAHeadWear.setVisibility(View.GONE);
        mIvHeadWear.setVisibility(View.VISIBLE);
        if (TextUtils.isEmpty(userFrameSource)) {
            clearFrescoImage();
            return;
        }
        HnLogUtils.d("加载（PNG/GIF）头像边框：" + userFrameSource);
        FrescoExtKt.setControllerHeadWear(mIvHeadWear, userFrameSource);
    }

    public void loadFrescoRes(int resId) {
        mStaticFrameSource = null;
        resetSvgaSelection();
        clearFrescoImage();
        mSVGAHeadWear.setVisibility(View.GONE);
        mIvHeadWear.setVisibility(View.VISIBLE);
        if (resId == 0) {
            mIvHeadWear.setImageResource(0);
            return;
        }
        FrescoExtKt.setControllerDefRes(mIvHeadWear, resId);
    }

    public FrescoImageView getIvHeadWear() {
        return mIvHeadWear;
    }

    /** Explicit cache eviction. Normal seat recycling should use {@link #unbind()}. */
    public void clearFrescoCacheUrl() {
        FrescoExtKt.clearCacheUrl(mIvHeadWear);
        unbind();
    }

    /** Backward-compatible non-evicting clear. */
    public void clearFrescoUrl() {
        unbind();
    }

    public void unbind() {
        clearFrescoImage();
        mSvgaUrl = null;
        mStaticFrameSource = null;
        mRetryOnWindowVisible = false;
        mTransientRetryCount = 0;
        mLastErrorRequestId = -1;
        mLastErrorReason = SvgaTerminalReason.FAILED;
        releaseSvgaBinding(true);
        if (mSvgaState != SvgaState.RELEASED) mSvgaState = SvgaState.IDLE;
        setTag(null);
    }

    /** Permanently releases this view instance. */
    public void release() {
        if (mSvgaState == SvgaState.RELEASED) return;
        unbind();
        mSvgaState = SvgaState.RELEASED;
    }

    private void clearFrescoImage() {
        mIvHeadWear.setTag(R.id.tag_room_seat_item, null);
        FrescoExtKt.setControllerNull(mIvHeadWear);
    }

    private void resetSvgaSelection() {
        mSvgaUrl = null;
        releaseSvgaBinding(true);
        if (mSvgaState != SvgaState.RELEASED) mSvgaState = SvgaState.IDLE;
        setTag(null);
    }

    private void releaseSvgaBinding(boolean invalidateRequest) {
        if (invalidateRequest) mSvgaRequestId++;
        if (mLoadRequest != null) {
            mLoadRequest.cancel();
            mLoadRequest = null;
        }
        AnimationTargetSize.cancel(mSVGAHeadWear);
        mSVGAHeadWear.stopAnimation(false);
        mSVGAHeadWear.clearAnimation();
        // Do not call SVGAImageView.clear(): shared leases may be used by other seats.
        mSVGAHeadWear.setImageDrawable(null);
        if (mLease != null) {
            mLease.release();
            mLease = null;
        }
        if (mDecodedLease != null) {
            mDecodedLease.release();
            mDecodedLease = null;
        }
    }

    public void loadSVGAUrl(String userAvatarFrameSvga) {
        if (TextUtils.isEmpty(userAvatarFrameSvga) || mSvgaState == SvgaState.RELEASED) {
            if (TextUtils.isEmpty(userAvatarFrameSvga)) unbind();
            return;
        }
        boolean sameUrl = userAvatarFrameSvga.equals(mSvgaUrl);
        if (sameUrl && mSvgaState == SvgaState.LOADING) return;
        if (sameUrl && mLease != null && mSVGAHeadWear.getDrawable() != null) {
            resumeAnim();
            return;
        }

        if (!sameUrl) {
            mSvgaUrl = userAvatarFrameSvga;
            mTransientRetryCount = 0;
            releaseSvgaBinding(true);
        } else {
            releaseSvgaBinding(false);
        }
        mRetryOnWindowVisible = false;
        clearFrescoImage();
        mIvHeadWear.setVisibility(View.GONE);
        mSVGAHeadWear.setVisibility(View.VISIBLE);
        setTag(userAvatarFrameSvga);
        mSvgaState = SvgaState.LOADING;
        final int requestId = ++mSvgaRequestId;
        final String requestedUrl = userAvatarFrameSvga;
        mDecodeRequestId = requestId;
        HnLogUtils.d("加载（SVGA）格式头像边框：" + requestedUrl);
        decodeSvga(requestedUrl, new SVGAParser.ParseCompletion() {
            @Override
            public void onComplete(@NonNull SVGAVideoEntity videoItem) {
                AvatarFrameLoader.Lease lease = takeDecodedLease(videoItem);
                if (requestId != mSvgaRequestId
                        || mSvgaState == SvgaState.RELEASED
                        || !requestedUrl.equals(mSvgaUrl)) {
                    lease.release();
                    return;
                }
                mLoadRequest = null;
                if (mLease != null) mLease.release();
                mLease = lease;
                mSVGAHeadWear.setVideoItem(lease.getVideoItem());
                if (isDetached || !isAttachedToWindow() || !isShown()) {
                    mSvgaState = SvgaState.PAUSED;
                    mSVGAHeadWear.stopAnimation(false);
                } else {
                    mSVGAHeadWear.startAnimation();
                    mSvgaState = SvgaState.READY;
                }
            }

            @Override
            public void onError() {
                if (requestId != mSvgaRequestId) return;
                mLoadRequest = null;
                SvgaTerminalReason reason = mLastErrorRequestId == requestId
                        ? mLastErrorReason : SvgaTerminalReason.FAILED;
                mLastErrorRequestId = -1;
                mLastErrorReason = SvgaTerminalReason.FAILED;
                mSvgaState = SvgaState.ERROR;
                mRetryOnWindowVisible = isRecoverableFailure(reason)
                        && mTransientRetryCount < 1;
                if (!TextUtils.isEmpty(mStaticFrameSource)) {
                    showStaticFallback();
                    return;
                }
                setTag(null);
                mSVGAHeadWear.setVisibility(View.GONE);
                mIvHeadWear.setVisibility(View.GONE);
                HnLogUtils.d("头像框 SVGA 加载失败，reason=" + reason + "，url=" + requestedUrl);
            }
        });
    }

    /** Shows the static frame without discarding the failed SVGA selection. */
    private void showStaticFallback() {
        clearFrescoImage();
        mSVGAHeadWear.setVisibility(View.GONE);
        mIvHeadWear.setVisibility(View.VISIBLE);
        FrescoExtKt.setControllerHeadWear(mIvHeadWear, mStaticFrameSource);
    }

    private boolean isRecoverableFailure(SvgaTerminalReason reason) {
        return reason == SvgaTerminalReason.REJECTED
                || reason == SvgaTerminalReason.TIMEOUT
                || reason == SvgaTerminalReason.FAILED
                || reason == SvgaTerminalReason.PARSE_FAILED
                || reason == SvgaTerminalReason.CANCELED;
    }

    private AvatarFrameLoader.Lease takeDecodedLease(SVGAVideoEntity videoItem) {
        AvatarFrameLoader.Lease lease = mDecodedLease;
        mDecodedLease = null;
        return lease != null ? lease : AvatarFrameLoader.Lease.owned(videoItem);
    }

    /** Overridable for instrumentation tests. */
    protected void decodeSvga(String url, SVGAParser.ParseCompletion callback) {
        final int decodeRequestId = mDecodeRequestId;
        mLoadRequest = AvatarFrameLoader.getInstance().load(
                mSVGAHeadWear,
                url,
                MAX_SVGA_DP,
                SvgaTaskPriority.VISIBLE,
                getContext().getClass().getSimpleName(),
                new AvatarFrameLoader.Callback() {
                    @Override
                    public void onComplete(@NonNull AvatarFrameLoader.Lease lease) {
                        mDecodedLease = lease;
                        callback.onComplete(lease.getVideoItem());
                    }

                    @Override
                    public void onError() {
                        callback.onError();
                    }

                    @Override
                    public void onError(@NonNull SvgaTerminalReason reason) {
                        mLastErrorRequestId = decodeRequestId;
                        mLastErrorReason = reason;
                        callback.onError();
                    }
                });
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        isDetached = false;
        resumeRoomForeground();
    }

    @Override
    protected void onDetachedFromWindow() {
        isDetached = true;
        pauseAnim();
        super.onDetachedFromWindow();
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == View.VISIBLE) {
            post(this::resumeRoomForeground);
        } else {
            pauseAnim();
        }
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed && !isDetached) {
            post(this::resumeRoomForeground);
        }
    }

    @Override
    protected void onVisibilityChanged(@NonNull View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        if (changedView == this && visibility == VISIBLE) {
            resumeRoomForeground();
        }
    }

    public void pauseAnim() {
        if (mSvgaState == SvgaState.RELEASED || mSVGAHeadWear == null) return;
        if (mSVGAHeadWear.isAnimating()) mSVGAHeadWear.stopAnimation(false);
        if (mLease != null && mSVGAHeadWear.getDrawable() != null) {
            mSvgaState = SvgaState.PAUSED;
        }
    }

    public void resumeAnim() {
        if (mSvgaState == SvgaState.RELEASED || TextUtils.isEmpty(mSvgaUrl)) return;
        if (isDetached || !isAttachedToWindow() || !isShown()) {
            if (mLease != null) mSvgaState = SvgaState.PAUSED;
            return;
        }
        if (mRetryOnWindowVisible && mSvgaState == SvgaState.ERROR) {
            mRetryOnWindowVisible = false;
            mTransientRetryCount++;
            loadSVGAUrl(mSvgaUrl);
            return;
        }
        if (mSVGAHeadWear.getDrawable() == null && mLease != null) {
            mSVGAHeadWear.setVideoItem(mLease.getVideoItem());
        }
        if (mSVGAHeadWear.getDrawable() != null) {
            if (!mSVGAHeadWear.isAnimating()) mSVGAHeadWear.startAnimation();
            mSvgaState = SvgaState.READY;
        } else if (mSvgaState != SvgaState.LOADING) {
            loadSVGAUrl(mSvgaUrl);
        }
    }

    /** Restores avatar frames only in the current room window. */
    public static void resumeViewsOnRoomForeground(View root) {
        if (root == null) return;
        if (root instanceof HnHeadWearContainerView) {
            HnHeadWearContainerView view = (HnHeadWearContainerView) root;
            view.removeCallbacks(view.mForegroundRecoveryRunnable);
            view.post(view.mForegroundRecoveryRunnable);
            // Window visibility can settle after Activity.onResume/onWindowFocusChanged.
            view.postDelayed(view.mForegroundRecoveryRunnable, 240L);
            return;
        }
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                resumeViewsOnRoomForeground(group.getChildAt(i));
            }
        }
    }

    private void resumeRoomForeground() {
        if (mSvgaState == SvgaState.RELEASED) return;
        if (!TextUtils.isEmpty(mStaticFrameSource)
                && mIvHeadWear.getController() == null
                && isAttachedToWindow()
                && isShown()) {
            if (TextUtils.isEmpty(mSvgaUrl)) {
                loadFrescoUrl(mStaticFrameSource);
            } else if (mSvgaState == SvgaState.ERROR) {
                showStaticFallback();
            }
        }
        resumeAnim();
    }

    public void startAnim() {
        resumeAnim();
    }

    public void stopAnim() {
        pauseAnim();
    }

    public void stopAndClearAnim() {
        unbind();
        mSVGAHeadWear.setVisibility(GONE);
    }
}
