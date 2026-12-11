package com.yuyin.live.room.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;

import com.google.gson.Gson;
import com.hn.library.writelog.HnWriteLogSDCard;

import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/** Bounded room IM parser. Parsing never runs on the UI thread. */
public final class RoomImMessageDispatcher {
    public interface Callback<T> {
        void onMessage(String type, T entity);
        void onDropped(String type, String reason);
    }

    private static final int CAPACITY = 200;
    private static final Gson GSON = new Gson();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final AtomicInteger generation = new AtomicInteger();
    private final ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<>(CAPACITY);
    private final ThreadPoolExecutor worker = new ThreadPoolExecutor(1, 1, 30,
            TimeUnit.SECONDS, queue, runnable -> new Thread(() -> {
        Process.setThreadPriority(Process.THREAD_PRIORITY_BACKGROUND);
        runnable.run();
    }, "RoomImDispatcher"), (runnable, executor) -> {
        if (!(runnable instanceof PendingTask)) return;
        PendingTask<?> incoming = (PendingTask<?>) runnable;
        if (incoming.important) {
            PendingTask<?> replace = null;
            for (Runnable queuedRunnable : executor.getQueue()) {
                if (queuedRunnable instanceof PendingTask && !((PendingTask<?>) queuedRunnable).important) {
                    replace = (PendingTask<?>) queuedRunnable;
                    break;
                }
            }
            if (replace != null && executor.getQueue().remove(replace)) {
                replace.drop("REPLACED_BY_IMPORTANT");
                try {
                    executor.execute(incoming);
                    return;
                } catch (RejectedExecutionException ignored) {
                    // Fall through and report the incoming message as rejected.
                }
            }
        }
        incoming.drop(incoming.important ? "REJECTED_IMPORTANT" : "DROPPED_DISPLAY_QUEUE_FULL");
    });

    public <T> void dispatch(String content, Class<T> type, Callback<T> callback) {
        if (content == null || type == null || callback == null) return;
        final String messageType;
        try {
            messageType = RoomGiftMessageParser.readMessageType(content);
        } catch (Exception e) {
            callback.onDropped("", "INVALID_JSON");
            return;
        }
        final PendingTask<T> task = new PendingTask<>(generation.get(), messageType,
                isImportant(messageType), content, type, callback);
        try {
            worker.execute(task);
        } catch (RejectedExecutionException e) {
            task.drop(task.important ? "REJECTED_IMPORTANT" : "DROPPED_DISPLAY_QUEUE_FULL");
        }
    }

    public void cancelPending() {
        generation.incrementAndGet();
        for (Iterator<Runnable> it = queue.iterator(); it.hasNext(); ) {
            Runnable queued = it.next();
            if (!(queued instanceof PendingTask)) continue;
            PendingTask<?> task = (PendingTask<?>) queued;
            it.remove();
            task.drop("CANCELED_LIFECYCLE");
        }
    }

    public int queuedCount() {
        return queue.size();
    }

    private static boolean isImportant(String type) {
        if (type == null) return false;
        String value = type.toLowerCase();
        return value.contains("gift") || value.contains("seat") || value.contains("mic")
                || value.contains("control") || value.contains("pk") || value.contains("red_envelope");
    }

    private final class PendingTask<T> implements Runnable {
        private final int taskGeneration;
        private final String messageType;
        private final boolean important;
        private final String content;
        private final Class<T> targetType;
        private final Callback<T> callback;

        private PendingTask(int taskGeneration, String messageType, boolean important,
                            String content, Class<T> targetType, Callback<T> callback) {
            this.taskGeneration = taskGeneration;
            this.messageType = messageType;
            this.important = important;
            this.content = content;
            this.targetType = targetType;
            this.callback = callback;
        }

        @Override
        public void run() {
            if (generation.get() != taskGeneration) {
                drop("CANCELED_LIFECYCLE");
                return;
            }
            try {
                T entity = GSON.fromJson(content, targetType);
                if (entity == null) {
                    drop("PARSE_FAILED");
                    return;
                }
                main.post(() -> {
                    if (generation.get() == taskGeneration) callback.onMessage(messageType, entity);
                });
            } catch (Exception e) {
                HnWriteLogSDCard.writeLog(RoomImMessageDispatcher.class.getSimpleName(), e.toString());
                drop("PARSE_FAILED");
            }
        }

        private void drop(String reason) {
            main.post(() -> callback.onDropped(messageType, reason));
        }
    }
}
