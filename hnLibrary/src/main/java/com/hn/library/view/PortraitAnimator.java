package com.hn.library.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import com.hn.library.R;

/**
 * \
 * 圆形波浪动画
 */
public class PortraitAnimator {
    private static final int ANIM_DELAY = 1050;
    private static final int MSG_FORCE_STOP = 1;
    private static final int MSG_START = 0;
    private static final String TAG = "PortraitAnimator";
    private Animation mAnimLayer1;
    private Animation mAnimLayer2;
    private Context mContext;
    private PortraitAnimationHandler mHandler;
    private boolean mIsRunning = false;
    private View mLayer1;
    private View mLayer2;
    private PortraitAnimationRunnable mRunnable;

    public PortraitAnimator(Context paramContext, View paramView1, View paramView2) {
        this.mContext = paramContext;
        this.mHandler = new PortraitAnimationHandler(this.mContext.getMainLooper());
        this.mRunnable = new PortraitAnimationRunnable();
        this.mLayer1 = paramView1;
        this.mLayer2 = paramView2;
        initAnimation();
    }

    private void initAnimation() {
        this.mAnimLayer1 = AnimationUtils.loadAnimation(this.mContext, R.anim.chat_room_portrait_anim_layer2);
        this.mAnimLayer2 = AnimationUtils.loadAnimation(this.mContext, R.anim.chat_room_portrait_anim_layer2);
    }

    public void forceStop() {
        this.mHandler.sendEmptyMessage(1);
    }

    public void startAnimation() {
        if (!this.mIsRunning) {
            this.mIsRunning = true;
            this.mHandler.post(this.mRunnable);
            this.mHandler.postDelayed(new Runnable() {
                                          public void run() {
                                              forceStop();
                                          }
                                      }
                    , 1000L);
        }
    }

    private class PortraitAnimationRunnable implements Runnable {
        private PortraitAnimationRunnable() {
        }

        public void run() {
            PortraitAnimator.this.mLayer1.setVisibility(View.VISIBLE);
            PortraitAnimator.this.mLayer2.setVisibility(View.VISIBLE);
            PortraitAnimator.this.mLayer1.startAnimation(PortraitAnimator.this.mAnimLayer1);
            PortraitAnimator.this.mLayer2.startAnimation(PortraitAnimator.this.mAnimLayer2);
        }
    }

    private class PortraitAnimationHandler extends Handler {
        private PortraitAnimationHandler(Looper arg2) {
            super();
        }

        private void forceStop() {
            mIsRunning = false;
            PortraitAnimator.this.mLayer1.clearAnimation();
            PortraitAnimator.this.mLayer2.clearAnimation();
            PortraitAnimator.this.mLayer1.setVisibility(View.GONE);
            PortraitAnimator.this.mLayer2.setVisibility(View.GONE);
            PortraitAnimator.this.mHandler.removeCallbacks(PortraitAnimator.this.mRunnable);
        }

        public void handleMessage(Message paramMessage) {
            if (paramMessage.what != 0) {
                if (paramMessage.what == 1)
                    forceStop();
            } else if (!PortraitAnimator.this.mIsRunning) {
                forceStop();
                PortraitAnimator.this.mHandler.post(PortraitAnimator.this.mRunnable);
                PortraitAnimator.this.mHandler.postDelayed(new Runnable() {
                                                               public void run() {
//
                                                                   forceStop();
                                                               }
                                                           }
                        , 1000L);
            }
        }
    }
}

