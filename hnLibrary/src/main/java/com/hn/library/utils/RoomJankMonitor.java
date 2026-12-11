package com.hn.library.utils;

import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;

/** Lightweight frame monitor; avoids adding a runtime dependency on JankStats. */
public final class RoomJankMonitor implements Choreographer.FrameCallback {
    private static final long FRAME_BUDGET_NS = 16_666_667L;
    private static final long REPORT_INTERVAL_MS = 10_000L;
    private static final RoomJankMonitor INSTANCE = new RoomJankMonitor();
    private long lastFrameNs;
    private long jankFrames;
    private long totalFrames;
    private long lastReportMs;

    private RoomJankMonitor() { }

    public static void start() {
        Choreographer.getInstance().removeFrameCallback(INSTANCE);
        Choreographer.getInstance().postFrameCallback(INSTANCE);
    }

    @Override
    public void doFrame(long frameTimeNanos) {
        if (lastFrameNs != 0) {
            totalFrames++;
            if (frameTimeNanos - lastFrameNs > FRAME_BUDGET_NS) jankFrames++;
        }
        lastFrameNs = frameTimeNanos;
        long now = SystemClock.uptimeMillis();
        if (now - lastReportMs >= REPORT_INTERVAL_MS) {
            if (jankFrames > 0) {
                Log.i("RoomJank", "frames=" + totalFrames + ", jank=" + jankFrames);
            }
            lastReportMs = now;
            jankFrames = 0;
            totalFrames = 0;
        }
        Choreographer.getInstance().postFrameCallback(this);
    }
}
