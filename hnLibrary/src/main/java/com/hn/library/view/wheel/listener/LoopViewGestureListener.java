package com.hn.library.view.wheel.listener;

import android.view.MotionEvent;

import com.hn.library.view.wheel.WheelPickView;


/**
 * 手势监听
 */
public final class LoopViewGestureListener extends android.view.GestureDetector.SimpleOnGestureListener {

    private final WheelPickView wheelView;


    public LoopViewGestureListener(WheelPickView wheelView) {
        this.wheelView = wheelView;
    }

    @Override
    public final boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        wheelView.scrollBy(velocityY);
        return true;
    }
}
