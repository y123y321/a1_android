package com.hn.library.anim.danmaku;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/**
 */

public class SDSimpleLooper  implements ISDLooper {
    private static final int MSG_WHAT = 1990;
    private Runnable mRunnable;
    private long mPeriod;
    private boolean mIsRunning;
    private boolean mIsCancelled;
    private Handler mHandler;

    public SDSimpleLooper() {
        this(Looper.getMainLooper());
    }

    public SDSimpleLooper(Looper looper) {
        this.mIsRunning = false;
        this.mIsCancelled = false;
        this.mHandler = new Handler(looper) {
            public void handleMessage(Message msg) {
                SDSimpleLooper var2 = SDSimpleLooper.this;
                synchronized(SDSimpleLooper.this) {
                    if(!SDSimpleLooper.this.mIsCancelled) {
                        if(SDSimpleLooper.this.mRunnable != null) {
                            SDSimpleLooper.this.mRunnable.run();
                            SDSimpleLooper.this.sendMessageDelayed(SDSimpleLooper.this.mPeriod);
                        } else {
                            SDSimpleLooper.this.stop();
                        }

                    }
                }
            }
        };
    }

    public synchronized boolean isRunning() {
        return this.mIsRunning;
    }

    public synchronized void setPeriod(long period) {
        if(period <= 0L) {
            period = 300L;
        }

        this.mPeriod = period;
    }

    public ISDLooper start(Runnable runnable) {
        this.start(0L, 300L, runnable);
        return this;
    }

    public ISDLooper start(long period, Runnable runnable) {
        this.start(0L, period, runnable);
        return this;
    }

    public synchronized ISDLooper start(long delay, long period, Runnable runnable) {
        this.stop();
        this.mIsRunning = true;
        this.mIsCancelled = false;
        this.mRunnable = runnable;
        this.setPeriod(period);
        this.sendMessageDelayed(delay);
        return this;
    }

    private void sendMessageDelayed(long delay) {
        Message msg = this.mHandler.obtainMessage(1990);
        this.mHandler.sendMessageDelayed(msg, delay);
    }

    public synchronized ISDLooper stop() {
        this.mHandler.removeMessages(1990);
        this.mIsRunning = false;
        this.mIsCancelled = true;
        return this;
    }
}
