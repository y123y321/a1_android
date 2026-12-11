package com.opensource.svgaplayer.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

import com.opensource.svgaplayer.R;

import java.util.ArrayList;
import java.util.List;

/** Resolves content dimensions in pixels before allocating animation frames. */
public final class AnimationTargetSize {
    private AnimationTargetSize() {}

    public interface Callback {
        void onSizeReady(int width, int height);
    }

    public static void withSize(View target, Callback callback) {
        if (target == null) return;
        int width = dimension(target, true);
        int height = dimension(target, false);
        if (width > 0 && height > 0) {
            callback.onSizeReady(width, height);
        } else {
            PendingSize pending = new PendingSize(target, callback);
            pendingSizes(target).add(pending);
            target.getViewTreeObserver().addOnPreDrawListener(pending);
            target.addOnAttachStateChangeListener(pending);
        }
    }

    public static void cancel(View target) {
        if (target == null) return;
        Object tag = target.getTag(R.id.animation_target_pending_sizes);
        if (tag instanceof List) {
            for (Object pending : new ArrayList<>((List<?>) tag)) {
                ((PendingSize) pending).remove();
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static List<PendingSize> pendingSizes(View target) {
        List<PendingSize> pending = (List<PendingSize>) target.getTag(R.id.animation_target_pending_sizes);
        if (pending == null) {
            pending = new ArrayList<>();
            target.setTag(R.id.animation_target_pending_sizes, pending);
        }
        return pending;
    }

    private static int dimension(View view, boolean horizontal) {
        int padding = horizontal ? view.getPaddingLeft() + view.getPaddingRight()
                : view.getPaddingTop() + view.getPaddingBottom();
        ViewGroup.LayoutParams params = view.getLayoutParams();
        int requested = params == null ? 0 : horizontal ? params.width : params.height;
        int measured = horizontal ? view.getWidth() : view.getHeight();
        if (!view.isLayoutRequested() && measured > padding) return measured - padding;
        if (requested > padding) return requested - padding;
        if (view.getParent() instanceof View && (requested == ViewGroup.LayoutParams.MATCH_PARENT
                || (!view.isLayoutRequested() && requested == ViewGroup.LayoutParams.WRAP_CONTENT))) {
            // Empty wrap-content views have no intrinsic size until decoding. Use the
            // available parent content bounds instead of loading the original asset.
            int parentSize = dimension((View) view.getParent(), horizontal);
            int margins = 0;
            if (params instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams mp = (ViewGroup.MarginLayoutParams) params;
                margins = horizontal ? mp.leftMargin + mp.rightMargin : mp.topMargin + mp.bottomMargin;
            }
            return Math.max(0, parentSize - margins - padding);
        }
        return 0;
    }

    private static final class PendingSize implements ViewTreeObserver.OnPreDrawListener,
            View.OnAttachStateChangeListener {
        private final View target;
        private final Callback callback;
        private ViewTreeObserver observer;
        private boolean active = true;
        private boolean observing = true;

        PendingSize(View target, Callback callback) {
            this.target = target;
            this.callback = callback;
            this.observer = target.getViewTreeObserver();
        }

        @Override
        public boolean onPreDraw() {
            if (!active) return true;
            int width = dimension(target, true);
            int height = dimension(target, false);
            if (width > 0 && height > 0) {
                remove();
                callback.onSizeReady(width, height);
            }
            return true;
        }

        private void remove() {
            active = false;
            pendingSizes(target).remove(this);
            removeObserver();
            target.removeOnAttachStateChangeListener(this);
        }

        private void removeObserver() {
            if (observer != null && observer.isAlive()) observer.removeOnPreDrawListener(this);
            if (target.getViewTreeObserver().isAlive()) {
                target.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            observer = null;
            observing = false;
        }

        @Override
        public void onViewAttachedToWindow(View view) {
            if (active && !observing) {
                observer = target.getViewTreeObserver();
                observer.addOnPreDrawListener(this);
                observing = true;
            }
        }

        @Override
        public void onViewDetachedFromWindow(View view) {
            // Recycler views may detach before their first layout. Keep the request
            // on the view, but release the old window's observer until reattachment.
            removeObserver();
        }
    }
}
