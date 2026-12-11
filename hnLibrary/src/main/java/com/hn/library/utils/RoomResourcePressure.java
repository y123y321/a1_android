package com.hn.library.utils;

import android.content.ComponentCallbacks2;

import com.hn.library.svga.SvgaTaskPriority;

/** Shared pressure state used to stop optional room work before an OOM. */
public final class RoomResourcePressure {
    public enum State { NORMAL, PRESSURE, CRITICAL }

    private volatile State state = State.NORMAL;
    private int consecutiveFailures;
    private boolean criticalMemory;

    public synchronized State update(float queueRatio, boolean systemLowMemory) {
        if (systemLowMemory || criticalMemory || queueRatio >= 1f) {
            state = State.CRITICAL;
        } else if (queueRatio >= .75f || consecutiveFailures >= 3) {
            state = State.PRESSURE;
        } else if (queueRatio < .5f && !systemLowMemory) {
            state = State.NORMAL;
        }
        return state;
    }

    public synchronized void recordFailure() {
        consecutiveFailures++;
        if (consecutiveFailures >= 3 && state == State.NORMAL) state = State.PRESSURE;
    }

    public synchronized void recordSuccess() {
        consecutiveFailures = 0;
    }

    public synchronized State onTrimMemory(int level) {
        if (level == ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN) return state;
        if (level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL
                || level == ComponentCallbacks2.TRIM_MEMORY_COMPLETE) {
            criticalMemory = true;
            state = State.CRITICAL;
        } else if (level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW
                || level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_MODERATE
                || level == ComponentCallbacks2.TRIM_MEMORY_BACKGROUND
                || level == ComponentCallbacks2.TRIM_MEMORY_MODERATE) {
            if (!criticalMemory) state = State.PRESSURE;
        }
        return state;
    }

    /**
     * Recalculates transient pressure after the room returns to the foreground.
     * Android trim levels are point-in-time signals; keeping CRITICAL forever
     * after UI_HIDDEN/background transitions would reject all later room work.
     */
    public synchronized State onForeground(float queueRatio) {
        criticalMemory = false;
        if (queueRatio < .5f) {
            consecutiveFailures = 0;
            state = State.NORMAL;
        } else {
            update(queueRatio, false);
        }
        return state;
    }

    public State getState() {
        return state;
    }

    public boolean shouldLoad(SvgaTaskPriority priority) {
        if (state == State.NORMAL) return true;
        if (state == State.CRITICAL) {
            return priority.getValue() <= SvgaTaskPriority.ON_SEAT.getValue();
        }
        // Visible avatar frames are still required UI. Only speculative work
        // is rejected while the process is under transient pressure.
        return priority != SvgaTaskPriority.PRELOAD;
    }
}
