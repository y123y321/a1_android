package com.yuyin.live;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.hn.library.config.ConfigProvider;

import net.kaka888.netguard.Shield;

import java.util.ArrayList;
import java.util.List;

/** Initializes the game shield once per process; callers may retry after failure. */
public final class NetGuardInitializer {
    private static final String TAG = "NetGuard";
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final List<Completion> COMPLETIONS = new ArrayList<>();
    private static boolean initializing;
    private static boolean initialized;
    private static int generation;

    private NetGuardInitializer() {
    }

    public interface Completion {
        void onComplete(int result, Throwable error);
    }

    /** Returns whether the current config enables the game shield. */
    public static boolean isEnabled() {
        String configuredKey = ConfigProvider.Companion.getConfig().getNetGuardAppId();
        return configuredKey != null && !configuredKey.trim().isEmpty();
    }

    /** Called after privacy consent. Completion runs on the main thread. */
    public static void initializeAsync(Completion completion) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            MAIN.post(() -> initializeAsync(completion));
            return;
        }
        if (initialized) {
            deliver(completion, Shield.ERROR_INIT_SUCCESS, null);
            return;
        }
        if (completion != null) {
            COMPLETIONS.add(completion);
        }
        if (initializing) {
            return;
        }

        String configuredKey = ConfigProvider.Companion.getConfig().getNetGuardAppId();
        String key = configuredKey == null ? "" : configuredKey.trim();
        if (key.isEmpty()) {
            initialized = true;
            Log.i(TAG, "Game shield key is empty; SDK disabled");
            notifyCompletions(Shield.ERROR_INIT_SUCCESS, null);
            return;
        }

        initializing = true;
        int attempt = ++generation;
        try {
            // The SDK manages its verification page independently of the API client.
            Shield.InitAsync(null, key, result -> {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    complete(attempt, result, null);
                } else {
                    MAIN.post(() -> complete(attempt, result, null));
                }
            });
        } catch (Throwable error) {
            complete(attempt, -1, error);
        }
    }

    private static void complete(int attempt, int result, Throwable error) {
        if (!initializing || attempt != generation) {
            return;
        }
        initializing = false;
        if (result == Shield.ERROR_INIT_SUCCESS) {
            initialized = true;
            Log.i(TAG, "Game shield initialized");
        } else {
            Log.e(TAG, "Game shield initialization failed, error=" + result, error);
        }
        notifyCompletions(result, error);
    }

    private static void notifyCompletions(int result, Throwable error) {
        List<Completion> waiting = new ArrayList<>(COMPLETIONS);
        COMPLETIONS.clear();
        for (Completion completion : waiting) {
            deliver(completion, result, error);
        }
    }

    private static void deliver(Completion completion, int result, Throwable error) {
        if (completion != null) {
            try {
                completion.onComplete(result, error);
            } catch (RuntimeException callbackError) {
                Log.e(TAG, "Game shield completion failed", callbackError);
            }
        }
    }
}
