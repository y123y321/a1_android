package com.yuyin.live.room.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import com.hn.library.R;
import com.opensource.svgaplayer.SVGAImageView;

/**
 * \
 * 圆形波浪动画
 */
public class HnSpeakHaloAnimator {
    private SVGAImageView mSvga;

    public HnSpeakHaloAnimator(Context paramContext, SVGAImageView mSvga) {
        this.mSvga = mSvga;
    }

    public void forceStop() {
        if (mSvga != null) {
            mSvga.stopAnimation(false);
            mSvga.setVisibility(View.GONE);
        }
    }

    public void startAnimation() {
        if (mSvga != null && !mSvga.isAnimating()) {
            mSvga.setVisibility(View.VISIBLE);
            mSvga.startAnimation();
            mSvga.postDelayed(new Runnable() {
                @Override
                public void run() {
                    forceStop();
                }
            },2000);
        }
    }

}