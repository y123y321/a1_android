package com.yuyin.live.room.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.tencent.qgame.animplayer.AnimConfig;
import com.tencent.qgame.animplayer.AnimView;
import com.tencent.qgame.animplayer.inter.IAnimListener;
import com.tencent.qgame.animplayer.util.ScaleType;
import com.yuyin.live.R;

import java.util.Locale;

/** Activity entry with a self-updating countdown. */
public class MoonDropEntryView extends RelativeLayout {
    private static final String DROP_ANIMATION_ASSET = "moon_drop_ani.mp4";
    private TextView countdownView;
    private AnimView dropAnimationView;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private long startTimeSeconds;
    private long endTimeSeconds;
    private long serverTimeOffsetMillis;
    private boolean active;
    private boolean countdownToEnd;
    private boolean animationPlayed;
    private boolean playAnimationAtStart;
    private int animationGeneration;
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            if (render()) {
                handler.postDelayed(this, 1000L);
            }
        }
    };

    public MoonDropEntryView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        countdownView = findViewById(R.id.moon_drop_countdown);
        updateCountdown(0L);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startTicker();
    }

    @Override
    protected void onDetachedFromWindow() {
        stopTicker();
        stopDropAnimation();
        super.onDetachedFromWindow();
    }

    /**
     * Sets the activity time window. {@code serverTimeSeconds} is the server
     * timestamp from the message envelope and is used to compensate for local
     * clock drift.
     */
    public void setTimeWindow(long startTimeSeconds, long endTimeSeconds,
                              long serverTimeSeconds, boolean active) {
        long safeStartTime = Math.max(0L, startTimeSeconds);
        long safeEndTime = Math.max(0L, endTimeSeconds);
        resetAnimationIfWindowChanged(safeStartTime, safeEndTime, false);
        this.startTimeSeconds = safeStartTime;
        this.endTimeSeconds = safeEndTime;
        this.serverTimeOffsetMillis = serverTimeSeconds > 0L
                ? serverTimeSeconds * 1000L - System.currentTimeMillis()
                : 0L;
        this.active = active;
        this.countdownToEnd = false;
        render();
        if (isAttachedToWindow()) startTicker();
    }

    /**
     * Shows the entry for an already-started rabbit bonus and counts down to
     * the rabbit's end time. The envelope timestamp is used to compensate for
     * device clock drift.
     */
    public void showUntil(long endTimeSeconds, long serverTimeSeconds) {
        long safeEndTime = Math.max(0L, endTimeSeconds);
        resetAnimationIfWindowChanged(1L, safeEndTime, true);
        this.startTimeSeconds = 1L;
        this.endTimeSeconds = safeEndTime;
        this.serverTimeOffsetMillis = serverTimeSeconds > 0L
                ? serverTimeSeconds * 1000L - System.currentTimeMillis()
                : 0L;
        this.active = true;
        this.countdownToEnd = true;
        if (this.endTimeSeconds <= 0L) {
            stopTicker();
            hideEntry();
            return;
        }
        render();
        if (isAttachedToWindow()) startTicker();
    }

    /**
     * Schedules the entry for a rabbit window. It remains hidden before the
     * rabbit appears, becomes visible at the start time, and counts down to
     * the end time.
     */
    public void showDuringWindow(long startTimeSeconds, long endTimeSeconds,
                                 long serverTimeSeconds) {
        long safeStartTime = Math.max(0L, startTimeSeconds);
        long safeEndTime = Math.max(0L, endTimeSeconds);
        boolean windowChanged = resetAnimationIfWindowChanged(
                safeStartTime, safeEndTime, true);
        this.startTimeSeconds = safeStartTime;
        this.endTimeSeconds = safeEndTime;
        this.serverTimeOffsetMillis = serverTimeSeconds > 0L
                ? serverTimeSeconds * 1000L - System.currentTimeMillis()
                : 0L;
        this.active = true;
        this.countdownToEnd = true;
        if (windowChanged) {
            long nowSeconds = serverTimeSeconds > 0L
                    ? serverTimeSeconds : System.currentTimeMillis() / 1000L;
            playAnimationAtStart = safeStartTime > nowSeconds
                    && safeEndTime > safeStartTime;
        }
        if (this.startTimeSeconds <= 0L || this.endTimeSeconds <= this.startTimeSeconds) {
            stopTicker();
            hideEntry();
            return;
        }
        render();
        if (isAttachedToWindow()) startTicker();
    }

    /** Backwards-compatible helper for the initial HTTP countdown. */
    public void setRemainingMillis(long remainingMillis) {
        if (remainingMillis <= 0L) {
            resetAnimationIfWindowChanged(0L, 0L, false);
            startTimeSeconds = 0L;
            endTimeSeconds = 0L;
            stopTicker();
            hideEntry();
            return;
        }
        long seconds = Math.max(0L, (remainingMillis + 999L) / 1000L);
        long now = System.currentTimeMillis() / 1000L;
        setTimeWindow(now + seconds, 0L, now, false);
    }

    private void startTicker() {
        stopTicker();
        if (!render()) return;
        handler.post(ticker);
    }

    private void stopTicker() {
        handler.removeCallbacks(ticker);
    }

    /** @return true while the time window should continue ticking. */
    private boolean render() {
        long nowSeconds = (System.currentTimeMillis() + serverTimeOffsetMillis) / 1000L;
        if (startTimeSeconds <= 0L) {
            stopTicker();
            return false;
        }
        if (endTimeSeconds > 0L && nowSeconds >= endTimeSeconds) {
            stopTicker();
            hideEntry();
            return false;
        }

        if (countdownToEnd) {
            if (nowSeconds < startTimeSeconds) {
                hideEntry();
                return true;
            }
            showEntry(playAnimationAtStart);
            updateCountdown(Math.max(0L, endTimeSeconds - nowSeconds));
            return true;
        }

        showEntry(false);
        if (active || (startTimeSeconds > 0L && nowSeconds >= startTimeSeconds)) {
            updateActiveState();
        } else if (startTimeSeconds > 0L) {
            updateCountdown(Math.max(0L, startTimeSeconds - nowSeconds));
        }
        return true;
    }

    private boolean resetAnimationIfWindowChanged(long startTimeSeconds, long endTimeSeconds,
                                                   boolean countdownToEnd) {
        if (this.startTimeSeconds == startTimeSeconds
                && this.endTimeSeconds == endTimeSeconds
                && this.countdownToEnd == countdownToEnd) {
            return false;
        }
        stopDropAnimation();
        animationPlayed = false;
        playAnimationAtStart = false;
        return true;
    }

    private void showEntry(boolean playAnimation) {
        setVisibility(VISIBLE);
        if (playAnimation) {
            playDropAnimationOnce();
        }
    }

    private void hideEntry() {
        setVisibility(GONE);
        stopDropAnimation();
    }

    private void playDropAnimationOnce() {
        if (animationPlayed || !isAttachedToWindow()) return;
        AnimView animationView = getRootView().findViewById(R.id.moon_drop_animation);
        if (animationView == null) return;

        animationPlayed = true;
        dropAnimationView = animationView;
        int generation = ++animationGeneration;
        animationView.setVisibility(VISIBLE);
        animationView.setLoop(1);
        animationView.setMute(true);
        animationView.setScaleType(ScaleType.FIT_CENTER);
        animationView.setAnimListener(new IAnimListener() {
            @Override
            public boolean onVideoConfigReady(AnimConfig config) {
                return true;
            }

            @Override
            public void onVideoStart() {
            }

            @Override
            public void onVideoRender(int frameIndex, AnimConfig config) {
            }

            @Override
            public void onVideoComplete() {
                finishDropAnimation(animationView, generation);
            }

            @Override
            public void onVideoDestroy() {
                finishDropAnimation(animationView, generation);
            }

            @Override
            public void onFailed(int errorType, String errorMsg) {
                finishDropAnimation(animationView, generation);
            }
        });
        try {
            animationView.startPlay(getContext().getAssets(), DROP_ANIMATION_ASSET);
        } catch (RuntimeException ignored) {
            finishDropAnimation(animationView, generation);
        }
    }

    private void finishDropAnimation(AnimView animationView, int generation) {
        if (generation != animationGeneration) return;
        animationView.setVisibility(GONE);
        if (dropAnimationView == animationView) {
            dropAnimationView = null;
        }
    }

    private void stopDropAnimation() {
        AnimView animationView = dropAnimationView;
        dropAnimationView = null;
        animationGeneration++;
        if (animationView == null) return;
        animationView.stopPlay();
        animationView.setVisibility(GONE);
    }

    private void updateActiveState() {
        if (countdownView != null) countdownView.setText("生效中");
    }

    private void updateCountdown(long totalSeconds) {
        if (countdownView == null) return;
        long hours = totalSeconds / 3600L;
        long minutes = (totalSeconds % 3600L) / 60L;
        long seconds = totalSeconds % 60L;
        countdownView.setText(String.format(Locale.US, "%02d:%02d:%02d", hours, minutes, seconds));
    }
}
