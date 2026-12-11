package com.hn.library.anim.danmaku;

/**
 */

public abstract class SDDelayRunnable implements Runnable {
    public SDDelayRunnable() {
    }

    public final void runDelay(long delay) {
        this.removeDelay();
        SDHandlerManager.postDelayed(this, delay);
    }

    public final void runImmediately() {
        this.removeDelay();
        this.run();
    }

    public final void runDelayOrImmediately(long delay) {
        if(delay > 0L) {
            this.runDelay(delay);
        } else {
            this.runImmediately();
        }

    }

    public final void removeDelay() {
        SDHandlerManager.remove(this);
    }
}
