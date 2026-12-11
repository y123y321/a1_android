package com.hn.library.anim.danmaku;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;

/**
 */

public interface ISDAnim{
    ISDAnim setTarget(View var1);

    View getTarget();

    ISDAnim setDuration(long var1);

    long getDuration();

    ISDAnim setRepeatCount(int var1);

    int getRepeatCount();

    ISDAnim setInterpolator(TimeInterpolator var1);

    TimeInterpolator getInterpolator();

    ISDAnim setStartDelay(long var1);

    long getStartDelay();

    ISDAnim addListener(Animator.AnimatorListener var1);

    ISDAnim removeListener(Animator.AnimatorListener var1);

    ISDAnim clearListener();

    void start();

    boolean isRunning();

    boolean isStarted();

    void cancel();
}
