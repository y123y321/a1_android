package com.yuyin.live.foreground;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.login.activity.HnGuideActivity;
import com.yuyin.live.HnSplashActivity;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.live.LiveRoomActivity;
import com.yuyin.live.room.activity.HnRoomActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import org.greenrobot.eventbus.EventBus;

import java.util.List;

/**
 */

public class ForegroundCallbacks implements Application.ActivityLifecycleCallbacks {

    public static final long CHECK_DELAY = 300;
    private static ForegroundCallbacks instance;


    private volatile boolean foreground = false;
    private boolean paused = true;
    private Handler handler = new Handler();
    private Runnable check;
    private long counts = 0;
    private ActivityManager manager;

    public static ForegroundCallbacks init(Application application) {
        if (instance == null) {
            instance = new ForegroundCallbacks();
            application.registerActivityLifecycleCallbacks(instance);
        }
        return instance;
    }

    public static ForegroundCallbacks get(Application application) {
        if (instance == null) {
            init(application);
        }
        return instance;
    }

    public static ForegroundCallbacks get(Context ctx) {
        if (instance == null) {
            Context appCtx = ctx.getApplicationContext();
            if (appCtx instanceof Application) {
                init((Application) appCtx);
            }

        }
        return instance;
    }

    public static ForegroundCallbacks get() {
        if (instance == null) {

        }
        return instance;
    }

    public boolean isForeground() {
        return foreground;
    }

    public boolean isBackground() {
        return !foreground;
    }


    @Override
    public void onActivityResumed(Activity activity) {
//        if (activity instanceof HnSplashActivity
//                || activity instanceof HnLoginActivity
//                || activity instanceof HnGuideActivity
//                || activity instanceof HnFirstEditMessageActivity
//                || activity instanceof HnSelectSexActivity
//                || activity instanceof HnSkillHintActivity
//                || activity instanceof HnSkillHintEarCallActivity
//                || activity instanceof HnGetUserHeadActivity
//                || activity instanceof HnRoomEnterActivity
//                || activity instanceof HnRoomInviteDialogActivity
//                || activity instanceof HnRoomActivity
//                || activity instanceof HnRoomAddMusicActivity
//                || activity instanceof HnRoomMusicActivity
//                || activity instanceof HnBindPhoneHintActivity
//                || activity instanceof HnCancelAccountSuccessActivity
//                || activity instanceof HnRoomExitCollectActivity
//                || activity instanceof LiveRoomActivity
//                || activity instanceof HnCallVoiceActivity
//                || activity instanceof HnRoomPkSearchActivity
//                || activity instanceof HnRoomAlchemicalResultActivity
//                || activity instanceof HnRoomRankActivity
//                || HnAppManager.getInstance().getActivity(HnRoomRankActivity.class) != null
//        ) {
//
//        } else {
//            FloatingView.get().attach(activity);
//        }
        if (activity instanceof HnMainActivity){
            FloatingView.get().attach(activity);
        }else if (activity instanceof HnLoginActivity || activity instanceof HnRoomEnterActivity || activity instanceof HnRoomActivity || activity instanceof LiveRoomActivity
                || HnAppManager.getInstance().getActivity(HnRoomActivity.class) != null || HnAppManager.getInstance().getActivity(LiveRoomActivity.class) != null) {
            //进入房间，或者从房间进入其他页面
        } else {
            FloatingView.get().attach(activity);
        }
        if (!(activity instanceof HnWebActivity)) {
            HnPrefUtils.setBoolean(HnConstants.Setting.Web_Activity_Show, false);
        }

        //获取Activity弱引用
        ForegroundActivityManager.getInstance().setCurrentActivity(activity);
        //设置当前Active状态为true
        ForegroundActivityManager.getInstance().setActive(true);


        paused = false;
        boolean wasBackground = !foreground;
        foreground = true;

        cancelBackgroundCheck();

        if (wasBackground) {
            startService(shouldSkipService(activity), false);
        }

    }

    @Override
    public void onActivityPaused(final Activity activity) {
//        if (activity instanceof HnSplashActivity
//                || activity instanceof HnLoginActivity
//                || activity instanceof HnGuideActivity
//                || activity instanceof HnFirstEditMessageActivity
//                || activity instanceof HnSelectSexActivity
//                || activity instanceof HnRoomEnterActivity
//                || activity instanceof HnRoomActivity
//                || activity instanceof HnRoomInviteDialogActivity
//                || activity instanceof HnRoomAddMusicActivity
//                || activity instanceof HnRoomMusicActivity
//                || activity instanceof HnSkillHintActivity
//                || activity instanceof HnSkillHintEarCallActivity
//                || activity instanceof HnGetUserHeadActivity
//                || activity instanceof HnBindPhoneHintActivity
//                || activity instanceof HnCancelAccountSuccessActivity
//                || activity instanceof HnRoomExitCollectActivity
//                || activity instanceof LiveRoomActivity
//                || activity instanceof HnCallVoiceActivity
//                || activity instanceof HnRoomPkSearchActivity
//                || activity instanceof HnRoomAlchemicalResultActivity
//                || activity instanceof HnRoomRankActivity
//                || HnAppManager.getInstance().getActivity(HnRoomRankActivity.class) != null
//        ) {
//        } else {
//            FloatingView.get().detach(activity);
//        }
        if(!(activity instanceof HnMainActivity)){
            RedEnvelopeFloatingView.getInstance().detach(activity);
        }

        if (activity instanceof HnLoginActivity || activity instanceof HnRoomEnterActivity || activity instanceof HnRoomActivity || activity instanceof LiveRoomActivity){

        } else {
            FloatingView.get().detach(activity);
        }
        ForegroundActivityManager.getInstance().setActive(false);
        paused = true;
        cancelBackgroundCheck();

        final boolean skipService = shouldSkipService(activity);
        handler.postDelayed(check = new Runnable() {
            @Override
            public void run() {
                if (check != this) return;
                check = null;
                if (foreground && paused) {
                    foreground = false;
                    startService(skipService, true);

                }
            }
        }, CHECK_DELAY);

    }


    @Override
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        ForegroundActivityManager.getInstance().setCurrentActivity(activity);
    }

    @Override
    public void onActivityStarted(Activity activity) {
        counts++;
    }

    @Override
    public void onActivityStopped(Activity activity) {
        try {
            counts--;
            if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {
                if (manager == null) {
                    manager = (ActivityManager) HnUiUtils.getContext().getSystemService(Context.ACTIVITY_SERVICE);
                }
                if (manager == null) {
                    return;
                }
                List<ActivityManager.RunningTaskInfo> runningTasks = manager.getRunningTasks(1);
                if (runningTasks.isEmpty()) return;
                String currentPackageName = runningTasks.get(0).topActivity.getPackageName();
                String currentClassName = runningTasks.get(0).topActivity.getClassName();
                String packageName = activity.getPackageName();
                HnLogUtils.e("onActivityStopped", "packageName：" + packageName + "，currentClassName：" + currentClassName + "，currentPackageName：" + currentPackageName);
                if (!TextUtils.isEmpty(packageName)) {
                    if (!packageName.equals(currentPackageName)) {
                        HnToastUtils.showBottomToast(HnUiUtils.getResources().getString(R.string.app_running_in_background, HnAppConfigUtil.getAppName()));
                    }
                }
            } else {
                if (counts <= 0 && !(activity instanceof HnWebActivity)
                        && !HnPrefUtils.getBoolean(HnConstants.Setting.Web_Activity_Show, false)) {
                    HnToastUtils.showBottomToast(HnUiUtils.getResources().getString(R.string.app_running_in_background, HnAppConfigUtil.getAppName()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
//
    }

    private void cancelBackgroundCheck() {
        if (check != null) {
            handler.removeCallbacks(check);
            check = null;
        }
    }

    private static boolean shouldSkipService(Activity activity) {
        return activity instanceof HnSplashActivity
                || activity instanceof HnLoginActivity
                || activity instanceof HnGuideActivity;
    }

    private synchronized void startService(boolean skipService, boolean isBackground) {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {
            Hawk.put(HnConstants.Setting.APP_In_Background, isBackground);
            try {
                if (skipService) {
                    return;
                }
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Start_Service, null));

            } catch (Exception e) {
            }
        }


    }


}
