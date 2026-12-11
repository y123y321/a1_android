package com.yuyin.live.ui.gift.biganim;

import android.graphics.Bitmap;
import android.text.TextUtils;

import com.hn.library.svga.CancelableTask;
import com.hn.library.svga.SvgaTerminalReason;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/** Immutable playback identity plus resources owned by one big-gift attempt. */
public final class BigGiftPlaySession {
    private final long generation;
    private final HnBigGiftBean entity;
    private final String roomId;
    private final BigGiftPlayListener listener;
    private final AtomicBoolean finished = new AtomicBoolean(false);
    private volatile CancelableTask loadTask = CancelableTask.NONE;
    private volatile String temporaryFile;
    private volatile Bitmap leftBitmap;
    private volatile Bitmap rightBitmap;

    BigGiftPlaySession(long generation, HnBigGiftBean entity, String roomId,
                       BigGiftPlayListener listener) {
        this.generation = generation;
        this.entity = entity;
        this.roomId = roomId;
        this.listener = listener;
    }

    public long getGeneration() {
        return generation;
    }

    public HnBigGiftBean getEntity() {
        return entity;
    }

    public String getRoomId() {
        return roomId;
    }

    BigGiftPlayListener getListener() {
        return listener;
    }

    boolean finishOnce() {
        return finished.compareAndSet(false, true);
    }

    public boolean isFinished() {
        return finished.get();
    }

    void setLoadTask(CancelableTask loadTask) {
        this.loadTask = loadTask == null ? CancelableTask.NONE : loadTask;
    }

    void cancelLoad() {
        loadTask.cancel();
        loadTask = CancelableTask.NONE;
    }

    void setTemporaryFile(String path) {
        temporaryFile = path;
    }

    void setBitmaps(Bitmap left, Bitmap right) {
        leftBitmap = left;
        rightBitmap = right;
    }

    Bitmap getLeftBitmap() {
        return leftBitmap;
    }

    Bitmap getRightBitmap() {
        return rightBitmap;
    }

    void releaseOwnedResources(SvgaTerminalReason reason) {
        cancelLoad();
        recycle(leftBitmap);
        recycle(rightBitmap);
        leftBitmap = null;
        rightBitmap = null;
        if (!TextUtils.isEmpty(temporaryFile)) {
            File file = new File(temporaryFile);
            if (file.exists() && !file.delete()) {
                file.deleteOnExit();
            }
            temporaryFile = null;
        }
    }

    private static void recycle(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) bitmap.recycle();
    }
}
