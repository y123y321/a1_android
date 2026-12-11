package com.hn.library.anim.danmaku;

/**
 */

public interface ISDLooper {
    long DEFAULT_PERIOD = 300L;

    boolean isRunning();

    void setPeriod(long var1);

    ISDLooper start(Runnable var1);

    ISDLooper start(long var1, Runnable var3);

    ISDLooper start(long var1, long var3, Runnable var5);

    ISDLooper stop();
}
