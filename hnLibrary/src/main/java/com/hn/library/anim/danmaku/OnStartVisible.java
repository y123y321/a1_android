package com.hn.library.anim.danmaku;

import android.animation.Animator;
import android.view.View;

/**
 */

public class OnStartVisible extends SDAnimatorListener {
    public OnStartVisible() {
    }

    public OnStartVisible(View target) {
        super(target);
    }

    public void onAnimationStart(Animator animation) {
        super.onAnimationStart(animation);
        View target = this.getTarget();
        if(target != null && target.getVisibility() !=View.VISIBLE) {
            target.setVisibility(View.VISIBLE);
        }

    }
}
