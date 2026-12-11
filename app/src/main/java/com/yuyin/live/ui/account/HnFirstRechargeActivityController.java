package com.yuyin.live.ui.account;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.dailog.HnFirstRechargeActivityDialog;
import com.yuyin.live.ui.account.model.HnFirstRechargeActivityModel;

import java.util.ArrayList;
import java.util.List;

public final class HnFirstRechargeActivityController {

    private static final String DIALOG_TAG = "firstRechargeActivity";
    private static final Object DISPLAY_LOCK = new Object();

    private final Fragment fragment;
    private final View entryView;
    private final String userId;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable showRunnable = () -> showActivityDialog(true);

    private long continuousStayStartedAtMs;
    private long countdownDelayMs;
    private boolean started;
    private boolean released;
    private boolean requestInFlight;
    private boolean roomPaused;
    private boolean activityAvailable;
    private HnFirstRechargeActivityModel.UnreachedTierBean firstUnreachedTier;
    private final ArrayList<HnFirstRechargeActivityModel.PayWayBean> payWays =
            new ArrayList<>();

    public HnFirstRechargeActivityController(Fragment fragment, View entryView) {
        this.fragment = fragment;
        this.entryView = entryView;
        this.userId = HnUserControl.getInstance().getUserId();
        this.roomPaused = !fragment.isResumed();
        this.entryView.setVisibility(View.GONE);
        this.entryView.setOnClickListener(v -> requestActivity(true));
    }

    public void start() {
        if (started || released) {
            return;
        }
        started = true;
        continuousStayStartedAtMs = SystemClock.elapsedRealtime();
        requestActivity(false);
    }

    public void onRoomResumed() {
        if (!started || released || !roomPaused) {
            return;
        }
        roomPaused = false;
        continuousStayStartedAtMs = SystemClock.elapsedRealtime();
        scheduleAutomaticDialog();
    }

    public void onRoomPaused() {
        if (!started || released) {
            return;
        }
        roomPaused = true;
        handler.removeCallbacks(showRunnable);
    }

    private void requestActivity(boolean manualClick) {
        if (released || requestInFlight) {
            return;
        }
        if (!isCurrentUser()) {
            clearActivityState();
            return;
        }
        requestInFlight = true;
        if (manualClick) {
            handler.removeCallbacks(showRunnable);
            entryView.setEnabled(false);
        }
        OkGo.<HnFirstRechargeActivityModel>post(NetConstant.setHttpUrl(HnUrl.FIRST_RECHARGE_ACTIVITY))
                .tag(this)
                .execute(new JsonCallback<HnFirstRechargeActivityModel>() {
                    @Override
                    public void onRequestSuccess(HnFirstRechargeActivityModel model, String response) {
                        finishRequest();
                        if (released || !isCurrentUser()) {
                            clearActivityState();
                            return;
                        }
                        HnFirstRechargeActivityModel.DBean data = model == null ? null : model.getD();
                        List<HnFirstRechargeActivityModel.UnreachedTierBean> tiers =
                                data == null ? null : data.getUnreached_tiers();
                        boolean available = data != null
                                && "Y".equals(data.getActivity_valid_flg())
                                && tiers != null
                                && !tiers.isEmpty();
                        if (!available) {
                            clearActivityState();
                            if (manualClick) {
                                HnToastUtils.showCenterToast(
                                        R.string.first_recharge_activity_ended);
                            }
                            return;
                        }

                        firstUnreachedTier = tiers.get(0);
                        payWays.clear();
                        if (data.getPayWayList() != null) {
                            payWays.addAll(data.getPayWayList());
                        }
                        activityAvailable = true;
                        countdownDelayMs = secondsToMillis(data.getCountdown_seconds());
                        entryView.setVisibility(View.VISIBLE);
                        handler.removeCallbacks(showRunnable);
                        if (manualClick) {
                            if (showActivityDialog(false)) {
                                markDisplayedToday();
                            }
                            return;
                        }
                        continuousStayStartedAtMs = SystemClock.elapsedRealtime();
                        scheduleAutomaticDialog();
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        finishRequest();
                        if (manualClick && !released && isCurrentUser()) {
                            HnToastUtils.showCenterToast(
                                    R.string.first_recharge_activity_network_error);
                            scheduleAutomaticDialog();
                        }
                    }
                });
    }

    private void scheduleAutomaticDialog() {
        handler.removeCallbacks(showRunnable);
        if (!isCurrentUser()) {
            clearActivityState();
            return;
        }
        if (released || roomPaused || !activityAvailable || hasDisplayedToday()) {
            return;
        }
        long elapsedMs = Math.max(0L,
                SystemClock.elapsedRealtime() - continuousStayStartedAtMs);
        handler.postDelayed(showRunnable, Math.max(0L, countdownDelayMs - elapsedMs));
    }

    private long secondsToMillis(long seconds) {
        if (seconds <= 0L) {
            return 0L;
        }
        if (seconds > Long.MAX_VALUE / 1000L) {
            return Long.MAX_VALUE;
        }
        return seconds * 1000L;
    }

    private void finishRequest() {
        requestInFlight = false;
        if (!released) {
            entryView.setEnabled(true);
        }
    }

    public void release() {
        released = true;
        handler.removeCallbacks(showRunnable);
        OkGo.getInstance().cancelTag(this);
        entryView.setOnClickListener(null);
        clearActivityState();
    }

    private boolean showActivityDialog(boolean automatic) {
        if (released || roomPaused || !activityAvailable || firstUnreachedTier == null
                || !isCurrentUser()
                || !fragment.isAdded()
                || !fragment.isResumed()) {
            return false;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return false;
        }
        FragmentManager fragmentManager = fragment.getChildFragmentManager();
        if (fragmentManager.isStateSaved()) {
            return false;
        }
        if (fragmentManager.findFragmentByTag(DIALOG_TAG) != null) {
            return true;
        }

        synchronized (DISPLAY_LOCK) {
            if (automatic && hasDisplayedToday()) {
                return false;
            }
            try {
                HnFirstRechargeActivityDialog.newInstance(firstUnreachedTier, payWays)
                        .show(fragmentManager, DIALOG_TAG);
                if (automatic) {
                    markDisplayedToday();
                }
                return true;
            } catch (IllegalStateException ignored) {
                // Fragment 状态变化时放弃本次展示，不占用当天自动展示次数。
                return false;
            }
        }
    }

    private void clearActivityState() {
        handler.removeCallbacks(showRunnable);
        activityAvailable = false;
        countdownDelayMs = 0L;
        firstUnreachedTier = null;
        payWays.clear();
        entryView.setVisibility(View.GONE);
    }

    private boolean hasDisplayedToday() {
        return DataTimeUtils.IsToday(HnPrefUtils.getLong(getDailyDisplayKey(), 0));
    }

    private void markDisplayedToday() {
        HnPrefUtils.setLong(getDailyDisplayKey(), System.currentTimeMillis() / 1000L);
    }

    private String getDailyDisplayKey() {
        return HnConstants.Setting.FIRST_RECHARGE_ACTIVITY + "_"
                + (TextUtils.isEmpty(userId) ? "0" : userId);
    }

    private boolean isCurrentUser() {
        return TextUtils.equals(userId, HnUserControl.getInstance().getUserId());
    }
}
