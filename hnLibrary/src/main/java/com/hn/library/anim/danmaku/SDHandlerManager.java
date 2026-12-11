package com.hn.library.anim.danmaku;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/**
 */

public class SDHandlerManager {
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static Handler backgroundHandler;
    private static final HandlerThread HANDLER_THREAD = new HandlerThread("handlehread");
    private static boolean isHandlerThreadStarted = false;

    public SDHandlerManager() {
    }

    public static final Handler getMainHandler() {
        return MAIN_HANDLER;
    }

    public static final Handler getBackgroundHandler() {
        startBackgroundHandler();
        return backgroundHandler;
    }

    public static final void startBackgroundHandler() {
        Class var0 = SDHandlerManager.class;
        synchronized(SDHandlerManager.class) {
            if(!isHandlerThreadStarted) {
                HANDLER_THREAD.start();
                backgroundHandler = new Handler(HANDLER_THREAD.getLooper());
                isHandlerThreadStarted = true;
            }

        }
    }

    public static final void stopBackgroundHandler() {
        Class var0 = SDHandlerManager.class;
        synchronized(SDHandlerManager.class) {
            if(isHandlerThreadStarted) {
                HANDLER_THREAD.quit();
                backgroundHandler = null;
                isHandlerThreadStarted = false;
            }

        }
    }

    public static final void post(Runnable r) {
        if(r != null) {
            if(Looper.getMainLooper() == Looper.myLooper()) {
                r.run();
            } else {
                getMainHandler().post(r);
            }

        }
    }

    public static final void postDelayed(Runnable r, long delayMillis) {
        if(r != null) {
            getMainHandler().postDelayed(r, delayMillis);
        }
    }

    public static final void postBack(Runnable r) {
        if(r != null) {
            getBackgroundHandler().post(r);
        }
    }

    public static final void postDelayedBack(Runnable r, long delayMillis) {
        if(r != null) {
            getBackgroundHandler().postDelayed(r, delayMillis);
        }
    }

    public static final void remove(Runnable r) {
        if(r != null) {
            getMainHandler().removeCallbacks(r);
            getBackgroundHandler().removeCallbacks(r);
        }
    }
}
