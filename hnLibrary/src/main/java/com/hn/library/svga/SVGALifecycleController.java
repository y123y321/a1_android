package com.hn.library.svga;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.view.HnHeadWearContainerView;
import com.opensource.svgaplayer.SVGAImageView;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/** Pauses SVGA drawing while a window is stopped and resumes animations gradually. */
public final class SVGALifecycleController {
    private static final long DEFAULT_RESUME_DELAY_MS = 300L;
    private static final long RESUME_INTERVAL_MS = 120L;
    private static final long RETRY_DELAY_MS = 180L;
    private static final int MAX_RESUME_RETRIES = 12;

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final List<PausedTarget> pausedTargets = new ArrayList<>();
    private int resumeGeneration;

    public void pauseRunningAnimations(View root) {
        cancelPendingResume();
        pausedTargets.clear();
        collectAndPause(root);
    }

    public void resumeAnimations() {
        resumeAnimations(DEFAULT_RESUME_DELAY_MS);
    }

    public void resumeAnimations(long initialDelayMs) {
        cancelPendingResume();
        if (pausedTargets.isEmpty()) return;
        int generation = resumeGeneration;
        mainHandler.postDelayed(
                () -> resumeNext(0, generation),
                Math.max(0L, initialDelayMs)
        );
    }

    public void release() {
        cancelPendingResume();
        for (PausedTarget target : pausedTargets) {
            View view = target.view.get();
            if (view instanceof HnHeadWearContainerView) {
                ((HnHeadWearContainerView) view).release();
            }
        }
        pausedTargets.clear();
    }

    private void collectAndPause(View view) {
        if (view == null) return;
        if (view instanceof HnHeadWearContainerView) {
            HnHeadWearContainerView headWear = (HnHeadWearContainerView) view;
            headWear.pauseAnim();
            pausedTargets.add(PausedTarget.headWear(headWear));
            return;
        }
        if (view instanceof SVGAImageView) {
            SVGAImageView svgaImageView = (SVGAImageView) view;
            if (svgaImageView.isAnimating()) {
                // Keep the drawable and current frame. Clearing here caused a blank
                // view when the first foreground resume happened before attachment.
                svgaImageView.stopAnimation(false);
                pausedTargets.add(PausedTarget.svga(svgaImageView));
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                collectAndPause(group.getChildAt(i));
            }
        }
    }

    private void resumeNext(int index, int generation) {
        if (generation != resumeGeneration) return;
        if (index >= pausedTargets.size()) {
            removeCompletedTargets();
            return;
        }
        PausedTarget target = pausedTargets.get(index);
        tryResume(target, generation);
        mainHandler.postDelayed(
                () -> resumeNext(index + 1, generation),
                RESUME_INTERVAL_MS
        );
    }

    private void tryResume(PausedTarget target, int generation) {
        if (generation != resumeGeneration || target.completed) return;
        View view = target.view.get();
        if (view == null) {
            target.completed = true;
            return;
        }
        if (!view.isAttachedToWindow() || !view.isShown()) {
            if (target.retryCount++ < MAX_RESUME_RETRIES) {
                mainHandler.postDelayed(() -> tryResume(target, generation), RETRY_DELAY_MS);
            } else {
                target.completed = true;
            }
            return;
        }
        if (view instanceof HnHeadWearContainerView) {
            ((HnHeadWearContainerView) view).resumeAnim();
        } else if (view instanceof SVGAImageView) {
            SVGAImageView svga = (SVGAImageView) view;
            if (svga.getDrawable() != null && !svga.isAnimating()) {
                svga.startAnimation();
            }
        }
        target.completed = true;
    }

    private void removeCompletedTargets() {
        for (int i = pausedTargets.size() - 1; i >= 0; i--) {
            if (pausedTargets.get(i).completed || pausedTargets.get(i).view.get() == null) {
                pausedTargets.remove(i);
            }
        }
    }

    private void cancelPendingResume() {
        resumeGeneration++;
        mainHandler.removeCallbacksAndMessages(null);
    }

    private static final class PausedTarget {
        final WeakReference<View> view;
        int retryCount;
        boolean completed;

        private PausedTarget(View view) {
            this.view = new WeakReference<>(view);
        }

        static PausedTarget headWear(HnHeadWearContainerView view) {
            return new PausedTarget(view);
        }

        static PausedTarget svga(SVGAImageView view) {
            return new PausedTarget(view);
        }
    }
}
