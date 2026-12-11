package com.hn.library.anim.danmaku;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;

import java.lang.ref.WeakReference;

/**
 */

public abstract class SDAnimatorListener extends AnimatorListenerAdapter {
    private WeakReference<View> mTarget;

    public SDAnimatorListener() {
    }

    public SDAnimatorListener(View target) {
        this.setTarget(target);
    }

    public SDAnimatorListener setTarget(View target) {
        if(target != null) {
            this.mTarget = new WeakReference(target);
        } else {
            this.mTarget = null;
        }

        return this;
    }

    public View getTarget() {
        return this.mTarget != null?(View)this.mTarget.get():null;
    }

    public void onAnimationStart(Animator animation) {
        super.onAnimationStart(animation);
        if(animation instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator)animation;
            Object objectTarget = objectAnimator.getTarget();
            if(objectTarget instanceof View && this.getTarget() == null) {
                this.setTarget((View)objectTarget);
            }
        }

    }
}
