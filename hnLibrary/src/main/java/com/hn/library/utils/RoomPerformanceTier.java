package com.hn.library.utils;

import android.app.ActivityManager;
import android.content.Context;

/** Resource budget selected once per process for room media. */
public enum RoomPerformanceTier {
    LOW(4, 8L * 1024L * 1024L, 1),
    MEDIUM(8, 16L * 1024L * 1024L, 2),
    HIGH(12, 24L * 1024L * 1024L, 2);

    private final int avatarEntryBudget;
    private final long avatarBytesBudget;
    private final int normalGiftConcurrency;

    RoomPerformanceTier(int avatarEntryBudget, long avatarBytesBudget, int normalGiftConcurrency) {
        this.avatarEntryBudget = avatarEntryBudget;
        this.avatarBytesBudget = avatarBytesBudget;
        this.normalGiftConcurrency = normalGiftConcurrency;
    }

    public int getAvatarEntryBudget() {
        return avatarEntryBudget;
    }

    public long getAvatarBytesBudget() {
        return avatarBytesBudget;
    }

    public int getNormalGiftConcurrency() {
        return normalGiftConcurrency;
    }

    public static RoomPerformanceTier detect(Context context) {
        int memoryClass = 0;
        try {
            ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
            if (manager != null) memoryClass = manager.getMemoryClass();
        } catch (Throwable ignored) {
        }
        int cpuCount = Runtime.getRuntime().availableProcessors();
        if (memoryClass > 0 && memoryClass <= 256) return LOW;
        if ((memoryClass > 0 && memoryClass <= 384) || cpuCount <= 4) return MEDIUM;
        return HIGH;
    }
}
