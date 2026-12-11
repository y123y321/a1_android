package com.hn.library.svga;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;

import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.RoomPerformanceTier;
import com.hn.library.utils.RoomResourcePressure;
import com.opensource.svgaplayer.SVGACache;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.opensource.svgaplayer.utils.AnimationTargetSize;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicBoolean;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/**
 * Process-level loader for small avatar-frame SVGAs.
 *
 * It coalesces identical decodes, keeps a bounded decoded cache and returns a
 * reference-counted lease. Callers must release the lease without clearing the
 * shared {@link SVGAVideoEntity} from an individual view.
 */
public final class AvatarFrameLoader implements ComponentCallbacks2 {
    private static final String TAG = "AvatarFrameLoader";
    private static final AvatarFrameLoader INSTANCE = new AvatarFrameLoader();

    private final Object lock = new Object();
    private final LinkedHashMap<String, CacheEntry> cache =
            new LinkedHashMap<>(16, 0.75f, true);
    private final Map<String, PendingDecode> pendingDecodes = new LinkedHashMap<>();
    private final AtomicLong memoryHits = new AtomicLong();
    private final AtomicLong diskHits = new AtomicLong();
    private final AtomicLong networkLoads = new AtomicLong();
    private final AtomicLong decodeStarts = new AtomicLong();
    private final AtomicLong joinedRequests = new AtomicLong();
    private final AtomicLong failures = new AtomicLong();
    private volatile String lastFailureReason;
    private volatile RoomPerformanceTier performanceTier = RoomPerformanceTier.HIGH;
    private final RoomResourcePressure resourcePressure = new RoomResourcePressure();
    private volatile int maxEntryCount = RoomPerformanceTier.HIGH.getAvatarEntryBudget();
    private volatile long maxMemoryBytes = RoomPerformanceTier.HIGH.getAvatarBytesBudget();

    private long cachedBytes;
    private Context applicationContext;
    private boolean callbacksRegistered;

    private AvatarFrameLoader() {
    }

    public static AvatarFrameLoader getInstance() {
        return INSTANCE;
    }

    public Request load(@NonNull View target, @NonNull String url, float maxDp,
                        @NonNull Callback callback) {
        return load(target, url, maxDp, SvgaTaskPriority.VISIBLE, "", callback);
    }

    public Request load(@NonNull View target, @NonNull String url, float maxDp,
                        @NonNull SvgaTaskPriority priority, String roomSessionId,
                        @NonNull Callback callback) {
        Request request = new Request(this, target, callback, priority,
                roomSessionId == null ? "" : roomSessionId);
        if (TextUtils.isEmpty(url)) {
            failRequest(request, SvgaTerminalReason.INVALID_INPUT);
            return request;
        }
        ensureCallbacks(target.getContext());
        AnimationTargetSize.withSize(target, (width, height) -> {
            if (request.isCancelled()) return;
            refreshPressure();
            if (!resourcePressure.shouldLoad(priority)) {
                failRequest(request, SvgaTerminalReason.REJECTED);
                logRequest("rejected", request, SvgaTerminalReason.REJECTED);
                return;
            }
            int maxPx = HnDimenUtil.dp2px(target.getContext(), maxDp);
            float scale = Math.min(1f, maxPx / (float) Math.max(width, height));
            int frameWidth = Math.max(1, (int) (width * scale));
            int frameHeight = Math.max(1, (int) (height * scale));
            request.key = buildKey(url, frameWidth, frameHeight);
            acquire(request, url, frameWidth, frameHeight);
        });
        return request;
    }

    /** Refreshes transient pressure after a room returns from a floating window. */
    public void onRoomForeground() {
        synchronized (lock) {
            resourcePressure.onForeground(pendingDecodes.size() / 24f);
        }
    }

    private void refreshPressure() {
        synchronized (lock) {
            resourcePressure.update(pendingDecodes.size() / 24f, false);
        }
    }

    public String stats() {
        synchronized (lock) {
            return "hits=" + memoryHits.get()
                    + ", diskHits=" + diskHits.get()
                    + ", networkLoads=" + networkLoads.get()
                    + ", joins=" + joinedRequests.get()
                    + ", decodes=" + decodeStarts.get()
                    + ", failures=" + failures.get()
                    + ", lastFailure=" + lastFailureReason
                    + ", tier=" + performanceTier
                    + ", pressure=" + resourcePressure.getState()
                    + ", entries=" + cache.size()
                    + ", bytes=" + cachedBytes;
        }
    }

    private void ensureCallbacks(Context context) {
        synchronized (lock) {
            if (callbacksRegistered) return;
            applicationContext = context.getApplicationContext();
            performanceTier = RoomPerformanceTier.detect(applicationContext);
            maxEntryCount = performanceTier.getAvatarEntryBudget();
            maxMemoryBytes = performanceTier.getAvatarBytesBudget();
            applicationContext.registerComponentCallbacks(this);
            callbacksRegistered = true;
        }
    }

    private void acquire(Request request, String url, int frameWidth, int frameHeight) {
        CacheEntry hit;
        synchronized (lock) {
            if (request.isCancelled()) return;
            hit = cache.get(request.key);
            if (hit != null) {
                hit.refCount++;
                memoryHits.incrementAndGet();
            } else {
                PendingDecode pending = pendingDecodes.get(request.key);
                if (pending != null) {
                    pending.requests.add(request);
                    joinedRequests.incrementAndGet();
                    return;
                }
                PendingDecode created = new PendingDecode(request.key, url, frameWidth,
                        frameHeight, request.target.getContext(), request.priority);
                created.requests.add(request);
                pendingDecodes.put(request.key, created);
                resourcePressure.update(pendingDecodes.size() / 24f, false);
                decodeStarts.incrementAndGet();
                SVGACache.INSTANCE.onCreate(request.target.getContext().getApplicationContext());
                if (isDiskCached(url)) {
                    diskHits.incrementAndGet();
                } else {
                    networkLoads.incrementAndGet();
                }
                decode(created);
                return;
            }
        }
        deliver(request, Lease.shared(this, hit));
    }

    private void decode(PendingDecode pending) {
        try {
            SVGAParser parser = new SVGAParser(pending.context);
            parser.setFrameSize(pending.frameWidth, pending.frameHeight);
            pending.cancelAction = parser.decodeFromURL(new URL(pending.url), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NonNull SVGAVideoEntity videoItem) {
                    completeDecode(pending, videoItem);
                }

                @Override
                public void onError() {
                    failDecode(pending);
                }
            }, null, SVGAParser.TASK_TYPE_AVATAR, pending.priority.getValue());
            if (pending.cancelRequested && pending.cancelAction != null) {
                pending.cancelAction.invoke();
            }
        } catch (Throwable error) {
            failDecode(pending);
        }
    }

    private void completeDecode(PendingDecode pending, SVGAVideoEntity entity) {
        List<Request> active = activeRequests(pending);
        if (active.isEmpty()) {
            entity.clear();
            return;
        }

        if (entity.hasAudio()) {
            // Audio playback state cannot be shared safely. The first requester
            // owns this entity; remaining requesters receive independent decodes.
            deliver(active.get(0), Lease.owned(entity));
            for (int i = 1; i < active.size(); i++) {
                decodeOwned(active.get(i), pending.url, pending.frameWidth, pending.frameHeight);
            }
            log("audio fallback", pending.key);
            return;
        }

        CacheEntry entry = new CacheEntry(pending.key, entity, entity.approximateMemoryBytes());
        synchronized (lock) {
            cache.put(pending.key, entry);
            cachedBytes += entry.bytes;
            entry.refCount += active.size();
            trimUnusedLocked(false);
        }
        for (Request request : active) {
            deliver(request, Lease.shared(this, entry));
        }
        resourcePressure.recordSuccess();
        log("decoded", pending.key);
    }

    private void decodeOwned(Request request, String url, int frameWidth, int frameHeight) {
        if (request.isCancelled()) return;
        decodeStarts.incrementAndGet();
        try {
            SVGAParser parser = new SVGAParser(request.target.getContext());
            parser.setFrameSize(frameWidth, frameHeight);
            request.cancelAction = parser.decodeFromURL(new URL(url), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NonNull SVGAVideoEntity videoItem) {
                    if (request.isCancelled()) {
                        videoItem.clear();
                    } else {
                        deliver(request, Lease.owned(videoItem));
                    }
                }

                @Override
                public void onError() {
                    failRequest(request);
                }
            }, null, SVGAParser.TASK_TYPE_AVATAR, request.priority.getValue());
            if (request.isCancelled() && request.cancelAction != null) {
                request.cancelAction.invoke();
            }
        } catch (Throwable error) {
            failRequest(request);
        }
    }

    private List<Request> activeRequests(PendingDecode pending) {
        synchronized (lock) {
            PendingDecode current = pendingDecodes.remove(pending.key);
            List<Request> active = new ArrayList<>();
            if (current != pending) return active;
            for (Request request : pending.requests) {
                if (!request.isCancelled()) active.add(request);
            }
            return active;
        }
    }

    private void failDecode(PendingDecode pending) {
        List<Request> requests;
        synchronized (lock) {
            PendingDecode current = pendingDecodes.remove(pending.key);
            if (current != pending) return;
            requests = new ArrayList<>(pending.requests);
        }
        lastFailureReason = "parse_error";
        resourcePressure.recordFailure();
        for (Request request : requests) failRequest(request, SvgaTerminalReason.PARSE_FAILED);
        log("decode failed", pending.key);
    }

    private void failRequest(Request request) {
        failRequest(request, SvgaTerminalReason.FAILED);
    }

    private void failRequest(Request request, @NonNull SvgaTerminalReason reason) {
        failures.incrementAndGet();
        lastFailureReason = reason.name();
        logRequest("terminal", request, reason);
        request.target.post(() -> {
            if (request.isCancelled() || !request.tryFinish()) return;
            request.callback.onError(reason);
        });
    }

    private void deliver(Request request, Lease lease) {
        request.target.post(() -> {
            if (request.isCancelled() || !request.tryFinish()) {
                lease.release();
                return;
            }
            request.delivered = true;
            request.callback.onComplete(lease);
        });
    }

    private void release(CacheEntry entry) {
        synchronized (lock) {
            if (entry.refCount > 0) entry.refCount--;
            trimUnusedLocked(false);
        }
    }

    private void cancelRequest(Request request) {
        Function0<Unit> cancelAction = request.cancelAction;
        if (cancelAction != null) cancelAction.invoke();
        synchronized (lock) {
            if (TextUtils.isEmpty(request.key)) return;
            PendingDecode pending = pendingDecodes.get(request.key);
            if (pending == null) return;
            pending.requests.remove(request);
            if (!pending.requests.isEmpty()) return;
            pendingDecodes.remove(request.key);
            pending.cancelRequested = true;
            Function0<Unit> pendingCancel = pending.cancelAction;
            if (pendingCancel != null) pendingCancel.invoke();
            resourcePressure.update(pendingDecodes.size() / 24f, false);
            log("canceled unused decode", pending.key);
        }
    }

    private void trimUnusedLocked(boolean removeAllUnused) {
        Iterator<Map.Entry<String, CacheEntry>> iterator = cache.entrySet().iterator();
        while (iterator.hasNext()) {
            CacheEntry entry = iterator.next().getValue();
            boolean overLimit = cache.size() > maxEntryCount || cachedBytes > maxMemoryBytes;
            if (entry.refCount == 0 && (removeAllUnused || overLimit)) {
                iterator.remove();
                cachedBytes -= entry.bytes;
                entry.entity.clear();
            }
        }
    }

    private String buildKey(String url, int width, int height) {
        return url + "#" + width + "x" + height;
    }

    private void log(String event, String key) {
        HnLogUtils.d(TAG + " " + event + " " + key + " " + stats());
    }

    private void logRequest(String event, Request request, SvgaTerminalReason reason) {
        HnLogUtils.d(TAG + " " + event
                + " roomSessionId=" + request.roomSessionId
                + " resourceKey=" + request.key
                + " priority=" + request.priority
                + " terminalReason=" + reason
                + " pressure=" + resourcePressure.getState());
    }

    private boolean isDiskCached(String url) {
        try {
            return SVGACache.INSTANCE.isCached(SVGACache.INSTANCE.buildCacheKey(new URL(url)));
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    public void onTrimMemory(int level) {
        if (level == ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN) return;
        resourcePressure.onTrimMemory(level);
        synchronized (lock) {
            if (level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW
                    || level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL
                    || level == ComponentCallbacks2.TRIM_MEMORY_COMPLETE) {
                trimUnusedLocked(true);
            }
        }
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
    }

    @Override
    public void onLowMemory() {
        resourcePressure.onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_COMPLETE);
        synchronized (lock) {
            trimUnusedLocked(true);
        }
    }

    public interface Callback {
        void onComplete(@NonNull Lease lease);

        void onError();

        default void onError(@NonNull SvgaTerminalReason reason) {
            onError();
        }
    }

    public static final class Request {
        private final AvatarFrameLoader owner;
        private final View target;
        private final Callback callback;
        private final SvgaTaskPriority priority;
        private final String roomSessionId;
        private final AtomicBoolean terminal = new AtomicBoolean(false);
        private volatile boolean cancelled;
        private volatile boolean delivered;
        private volatile Function0<Unit> cancelAction;
        private String key;

        private Request(AvatarFrameLoader owner, View target, Callback callback,
                        SvgaTaskPriority priority,
                        String roomSessionId) {
            this.owner = owner;
            this.target = target;
            this.callback = callback;
            this.priority = priority;
            this.roomSessionId = roomSessionId;
        }

        public void cancel() {
            cancelled = true;
            terminal.compareAndSet(false, true);
            if (!delivered) AnimationTargetSize.cancel(target);
            owner.cancelRequest(this);
        }

        private boolean tryFinish() {
            return terminal.compareAndSet(false, true);
        }

        public boolean isCancelled() {
            return cancelled;
        }
    }

    public static final class Lease {
        private final AvatarFrameLoader owner;
        private final CacheEntry entry;
        private SVGAVideoEntity ownedEntity;
        private boolean released;

        private Lease(AvatarFrameLoader owner, CacheEntry entry, SVGAVideoEntity ownedEntity) {
            this.owner = owner;
            this.entry = entry;
            this.ownedEntity = ownedEntity;
        }

        private static Lease shared(AvatarFrameLoader owner, CacheEntry entry) {
            return new Lease(owner, entry, null);
        }

        public static Lease owned(SVGAVideoEntity entity) {
            return new Lease(null, null, entity);
        }

        public SVGAVideoEntity getVideoItem() {
            return entry != null ? entry.entity : ownedEntity;
        }

        public boolean isShared() {
            return entry != null;
        }

        public void release() {
            if (released) return;
            released = true;
            if (entry != null) {
                owner.release(entry);
            } else if (ownedEntity != null) {
                ownedEntity.clear();
                ownedEntity = null;
            }
        }
    }

    private static final class CacheEntry {
        final String key;
        final SVGAVideoEntity entity;
        final long bytes;
        int refCount;

        CacheEntry(String key, SVGAVideoEntity entity, long bytes) {
            this.key = key;
            this.entity = entity;
            this.bytes = bytes;
        }
    }

    private static final class PendingDecode {
        final String key;
        final String url;
        final int frameWidth;
        final int frameHeight;
        final Context context;
        final SvgaTaskPriority priority;
        final List<Request> requests = new ArrayList<>();
        volatile Function0<Unit> cancelAction;
        volatile boolean cancelRequested;

        PendingDecode(String key, String url, int frameWidth, int frameHeight, Context context,
                      SvgaTaskPriority priority) {
            this.key = key;
            this.url = url;
            this.frameWidth = frameWidth;
            this.frameHeight = frameHeight;
            this.context = context.getApplicationContext();
            this.priority = priority;
        }
    }
}
