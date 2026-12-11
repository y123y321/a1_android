package com.hn.library.utils;

import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;

import com.hn.library.BuildConfig;
import com.hn.library.fresco.FrescoImageView;

import java.util.HashMap;
import java.util.Map;

/** Debug-only sections for matching gift receipt to binding and drawing stalls. */
public final class RoomPerformanceTrace {
    private static final Map<String, Long> LAST_LOG = new HashMap<>();

    private RoomPerformanceTrace() { }

    public static long begin(String section) {
        if (!BuildConfig.DEBUG) return 0;
        Trace.beginSection(section);
        return SystemClock.elapsedRealtimeNanos();
    }

    public static void end(String section, long started) {
        end(section, started, null);
    }

    public static void end(String section, long started, View view) {
        if (!BuildConfig.DEBUG) return;
        long elapsed = SystemClock.elapsedRealtimeNanos() - started;
        Trace.endSection();
        if (elapsed < 8_000_000L) return;
        String key = section + ":" + (view == null ? 0 : view.getId());
        long now = SystemClock.uptimeMillis();
        synchronized (LAST_LOG) {
            Long last = LAST_LOG.get(key);
            if (last != null && now - last < 1000) return;
            LAST_LOG.put(key, now);
        }
        String detail = "";
        if (view != null) {
            String id = Integer.toHexString(view.getId());
            if (view.getId() != View.NO_ID) {
                try {
                    id = view.getResources().getResourceEntryName(view.getId());
                } catch (android.content.res.Resources.NotFoundException ignored) { }
            }
            detail = " view=" + id + " size=" + view.getWidth() + "x" + view.getHeight();
            if (view instanceof FrescoImageView) {
                Object controller = ((FrescoImageView) view).getController();
                detail += " controller=" + (controller == null ? "none" : controller.getClass().getSimpleName());
            }
        }
        Log.w("RoomGiftPerf", section + " ms=" + elapsed / 1_000_000f + detail);
    }
}
