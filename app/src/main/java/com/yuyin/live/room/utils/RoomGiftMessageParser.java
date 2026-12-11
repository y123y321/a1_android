package com.yuyin.live.room.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;

import java.lang.ref.WeakReference;
import java.io.StringReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class RoomGiftMessageParser {
    static final int MAX_MESSAGES_PER_DRAIN = 4;
    private static final Gson GSON = new Gson();
    private static final Executor WORKER = new ThreadPoolExecutor(0, 1, 30,
            TimeUnit.SECONDS, new ArrayBlockingQueue<>(200), runnable -> new Thread(() -> {
                Process.setThreadPriority(Process.THREAD_PRIORITY_BACKGROUND);
                runnable.run();
            }, "RoomGiftParser"));

    public interface Callback {
        void onGiftMessage(HnRoomImGiftMsgEntity entity);

        default void onDropped(String reason) {
        }
    }

    /** Reads only the discriminator, without materializing the message tree. */
    public static String readMessageType(String content) throws Exception {
        JsonReader reader = new JsonReader(new StringReader(content));
        reader.beginObject();
        String type = null;
        while (reader.hasNext()) {
            String name = reader.nextName();
            if ("type".equals(name)) {
                type = reader.nextString();
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        reader.close();
        return type;
    }

    private final Executor worker;
    private final Executor main;
    private final Callback callback;
    private final AtomicInteger generation = new AtomicInteger();
    private final Object pendingLock = new Object();
    private final Queue<PendingGift> pendingGifts = new ArrayDeque<>();
    private boolean mainDrainScheduled;

    public RoomGiftMessageParser(Callback callback) {
        this(WORKER, new Handler(Looper.getMainLooper())::post, callback);
    }

    RoomGiftMessageParser(Executor worker, Executor main, Callback callback) {
        this.worker = worker;
        this.main = main;
        this.callback = callback;
    }

    public void parse(String content) {
        int requestGeneration = generation.get();
        WeakReference<RoomGiftMessageParser> owner = new WeakReference<>(this);
        // Queued messages must not keep a destroyed Fragment alive.
        try {
            worker.execute(() -> {
                if (!isCurrent(owner, requestGeneration)) return;
                try {
                    HnRoomImGiftMsgEntity entity = GSON.fromJson(content, HnRoomImGiftMsgEntity.class);
                    if (entity == null || entity.getData() == null) return;
                    RoomGiftMessageParser parser = owner.get();
                    if (parser != null) {
                        parser.enqueueForMainThread(entity, requestGeneration);
                    }
                } catch (Exception e) {
                    HnWriteLogSDCard.writeLog(RoomGiftMessageParser.class.getSimpleName(), e.toString());
                }
            });
        } catch (RejectedExecutionException e) {
            callback.onDropped("REJECTED_QUEUE_FULL");
        }
    }

    public void cancelPending() {
        generation.incrementAndGet();
        synchronized (pendingLock) {
            pendingGifts.clear();
        }
    }

    private void enqueueForMainThread(HnRoomImGiftMsgEntity entity, int requestGeneration) {
        boolean shouldSchedule;
        synchronized (pendingLock) {
            if (generation.get() != requestGeneration) return;
            if (pendingGifts.size() >= 200) {
                pendingGifts.poll();
                callback.onDropped("DROPPED_QUEUE_FULL");
            }
            pendingGifts.offer(new PendingGift(entity, requestGeneration));
            shouldSchedule = !mainDrainScheduled;
            if (shouldSchedule) {
                mainDrainScheduled = true;
            }
        }
        if (shouldSchedule) {
            scheduleMainDrain();
        }
    }

    private void scheduleMainDrain() {
        WeakReference<RoomGiftMessageParser> owner = new WeakReference<>(this);
        main.execute(() -> {
            RoomGiftMessageParser parser = owner.get();
            if (parser != null) {
                parser.drainMainThreadBatch();
            }
        });
    }

    private void drainMainThreadBatch() {
        int delivered = 0;
        while (delivered < MAX_MESSAGES_PER_DRAIN) {
            PendingGift pending;
            synchronized (pendingLock) {
                pending = pendingGifts.poll();
                if (pending == null) {
                    mainDrainScheduled = false;
                    return;
                }
            }
            if (generation.get() == pending.generation) {
                callback.onGiftMessage(pending.entity);
                delivered++;
            }
        }

        synchronized (pendingLock) {
            if (pendingGifts.isEmpty()) {
                mainDrainScheduled = false;
                return;
            }
        }
        // Re-post behind input and render work instead of monopolizing one main-loop turn.
        scheduleMainDrain();
    }

    private static boolean isCurrent(WeakReference<RoomGiftMessageParser> owner, int generation) {
        RoomGiftMessageParser parser = owner.get();
        return parser != null && parser.generation.get() == generation;
    }

    private static final class PendingGift {
        private final HnRoomImGiftMsgEntity entity;
        private final int generation;

        private PendingGift(HnRoomImGiftMsgEntity entity, int generation) {
            this.entity = entity;
            this.generation = generation;
        }
    }
}
