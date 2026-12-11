package com.hn.library.network;

import com.hn.library.config.ConfigProvider;

import java.io.IOException;

/** Process-wide gate for requests that must wait for the NetGuard SDK. */
public final class NetworkDefenseGate {
    public enum State { NOT_STARTED, INITIALIZING, INITIALIZED, BYPASSED, FAILED }

    private static final Object LOCK = new Object();
    private static State state = State.NOT_STARTED;
    private static int errorCode;
    private static Throwable failure;

    private NetworkDefenseGate() {
    }

    public static void begin() {
        synchronized (LOCK) {
            if (state == State.NOT_STARTED) {
                state = State.INITIALIZING;
            }
        }
    }

    public static void markReady() {
        synchronized (LOCK) {
            state = State.INITIALIZED;
            errorCode = 0;
            failure = null;
            LOCK.notifyAll();
        }
    }

    public static void markBypassed() {
        synchronized (LOCK) {
            state = State.BYPASSED;
            errorCode = 0;
            failure = null;
            LOCK.notifyAll();
        }
    }

    /** Returns false when Config.kt intentionally disables NetGuard. */
    public static boolean isShieldEnabled() {
        String appId = ConfigProvider.Companion.getConfig().getNetGuardAppId();
        return appId != null && !appId.trim().isEmpty();
    }

    public static void markFailed(int code, Throwable cause) {
        synchronized (LOCK) {
            state = State.FAILED;
            errorCode = code;
            failure = cause;
            LOCK.notifyAll();
        }
    }

    public static State getState() {
        synchronized (LOCK) {
            return state;
        }
    }

    /** Waits for SDK readiness; an empty AppId deliberately allows direct traffic. */
    public static void awaitReady(long timeoutMs) throws IOException {
        if (!isShieldEnabled()) {
            return;
        }
        long deadline = System.currentTimeMillis() + Math.max(0L, timeoutMs);
        synchronized (LOCK) {
            while (state == State.NOT_STARTED || state == State.INITIALIZING) {
                long remaining = deadline - System.currentTimeMillis();
                if (remaining <= 0L) {
                    throw new IOException("Network defense initialization timed out");
                }
                try {
                    LOCK.wait(remaining);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    throw new IOException("Network defense initialization interrupted", interrupted);
                }
            }
            if (state == State.INITIALIZED || state == State.BYPASSED) {
                return;
            }
            String message = "Network defense initialization failed, error=" + errorCode;
            if (failure != null && failure.getMessage() != null) {
                message += ": " + failure.getMessage();
            }
            throw new IOException(message, failure);
        }
    }
}
