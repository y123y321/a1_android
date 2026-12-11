package com.yuyin.live;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;

import androidx.multidex.MultiDex;

import android.webkit.WebView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.bumptech.glide.Glide;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.fm.openinstall.OpenInstall;
import com.hn.library.HnBaseApplication;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoInit;
import com.hn.library.launchstarter.TaskDispatcher;
import com.hn.library.svga.AvatarFrameLoader;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.RoomJankMonitor;
import com.hn.library.utils.anr.ANRError;
import com.hn.library.utils.anr.ANRWatchDog;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.hn.library.im.HnImInit;
import com.opensource.svgaplayer.SVGAParser;
import com.tencent.bugly.crashreport.CrashReport;
import com.yuyin.live.track.HnUncaughtExceptionHandler;
import com.yuyin.live.foreground.ForegroundCallbacks;
import com.orhanobut.hawk.Hawk;
import com.yuyin.live.task.InitBuglyTask;
import com.yuyin.live.task.InitMiitTask;
import com.yuyin.live.task.InitPushTask;
import com.yuyin.live.task.InitUMTask;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 类描述：自定义全局 application 主要进全局引用,行存储全局变量,全局配置/设置,初始化等相关工作
 * 修改时间：2017/3/6 16:16
 * 修改备注：
 * Version:  1.0.0
 */
public class HnApplication extends HnBaseApplication {
    private static final long ANR_REPORT_INTERVAL_MS = 10 * 60 * 1000L;
    private final String PackageName = BuildConfig.APPLICATION_ID;
    private final AtomicBoolean anrWatchDogStarted = new AtomicBoolean(false);
    private volatile long lastAnrReportTime;

    public static HnApplication application;
    public static boolean aliFaceInitStatus = false;//阿里云实名认证SDK初始化状态

    /**
     * 程序入口
     */
    @Override
    public void onCreate() {
        super.onCreate();
        application = this;
        initSvgaParser();
        RoomJankMonitor.start();
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            String processName = getProcessName();
            try {
                WebView.setDataDirectorySuffix(processName);
            } catch (Throwable e) {
            }
        }


        /**上下文*/
        ForegroundCallbacks.init(this);
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {
            // Initialize game shield in the main process after privacy consent.
            if (shouldInit() && NetGuardInitializer.isEnabled()) {
                NetGuardInitializer.initializeAsync(null);
            }
            initOkGo();
            initImAndOpenInstall();
            synchronizedInitOther();
        }
        //push_close
        try {
            //https://segmentfault.com/a/1190000019373275
//            if (RomUtil.isOppo() && HeytapPushManager.isSupportPush(HnUiUtils.getContext())) {
//                Class clazz = Class.forName("java.lang.Daemons$FinalizerWatchdogDaemon");
//                Method method = clazz.getSuperclass().getDeclaredMethod("stop");
//                method.setAccessible(true);
//                Field field = clazz.getDeclaredField("INSTANCE");
//                field.setAccessible(true);
//                method.invoke(field.get(null));
//            }
        } catch (Throwable e) {
        }

        startAnrWatchDog();
//        DoraemonKit.install(application,"507899115047337bd71b8d1de02beade");
    }

    private void initSvgaParser() {
        SVGAParser.Companion.configureTaskExecutors(2, 16, 1, 8, 1, 24);
        SVGAParser.Companion.shareParser().init(this);
    }

    private void initArouter() {
        Hawk.init(getApplicationContext()).setLogInterceptor(message -> {
        }).build();
        //Arouter  路由框架配置
        if (HnLogUtils.LOG_DEBUG) {      // 这两行必须写在init之前，否则这些配置在init过程中将无效
            ARouter.openLog();     // 打印日志
            ARouter.openDebug();   // 开启调试模式(如果在InstantRun模式下运行，必须开启调试模式！线上版本需要关闭,否则有安全风险)
        }
        ARouter.init(this); // 尽可能早，推荐在Application中初始化
    }

    public void startAnrWatchDog() {
        if (!HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)
                || !shouldInit()
                || !anrWatchDogStarted.compareAndSet(false, true)) {
            return;
        }
        int timeout = HnLogUtils.LOG_DEBUG && NetConstant.SERVER_IS_TEST ? 3000 : 5000;
        new ANRWatchDog(timeout)
                .setIgnoreDebugger(HnLogUtils.LOG_DEBUG)
                .setReportAllThreads()
                .setANRListener(this::reportDetectedAnr)
                .start();
    }

    private void reportDetectedAnr(ANRError error) {
        ForegroundCallbacks callbacks = ForegroundCallbacks.get();
        if (callbacks == null || callbacks.isBackground()) {
            return;
        }
        long now = SystemClock.elapsedRealtime();
        if (lastAnrReportTime != 0 && now - lastAnrReportTime < ANR_REPORT_INTERVAL_MS) {
            return;
        }
        lastAnrReportTime = now;
        try {
            CrashReport.postCatchedException(error, Looper.getMainLooper().getThread());
        } catch (Throwable throwable) {
            HnLogUtils.e("ANRWatchDog", "Bugly report failed: " + throwable.getMessage());
        }

        if (HnLogUtils.LOG_DEBUG) {
            HnLogUtils.e("ANRWatchDog", "ANR detected: " + error.getMessage());
            HnWriteLogSDCard.writeLog("ANR出现 userId：" + HnUserControl.getInstance().getUserId(),
                    error.getMessage(), error);
        }
    }

    private void initUncaughtHandler() {
        HnUncaughtExceptionHandler.getInstance().init(this);
        HnUncaughtExceptionHandler.getInstance().start();
    }

    public void initImAndOpenInstall() {
//        HnMMKVUtil.init(this);
        initArouter();
        initFresco();
//        OpenInstall.init(this);
        HnImInit.start(this);
    }

    private void synchronizedInitOther() {
        TaskDispatcher.init(this);
        TaskDispatcher dispatcher = TaskDispatcher.createInstance();
        dispatcher
                .addTask(new InitUMTask())
                .addTask(new InitBuglyTask())
                .addTask(new InitMiitTask())
                .addTask(new InitPushTask())
                .start();
        dispatcher.await();
    }

    private void initFresco() {
        Fresco.initialize(this, FrescoInit.getImagePipelineConfig(this));
    }


    /**
     * 反射 禁止弹窗
     */
    private void disableAPIDialog() {
        if (Build.VERSION.SDK_INT < 28) return;
        try {
            Class clazz = Class.forName("android.app.ActivityThread");
            Method currentActivityThread = clazz.getDeclaredMethod("currentActivityThread");
            currentActivityThread.setAccessible(true);
            Object activityThread = currentActivityThread.invoke(null);
            Field mHiddenApiWarningShown = clazz.getDeclaredField("mHiddenApiWarningShown");
            mHiddenApiWarningShown.setAccessible(true);
            mHiddenApiWarningShown.setBoolean(activityThread, true);
        } catch (Exception e) {
        }
    }


    private boolean shouldInit() {
        ActivityManager am = ((ActivityManager) getSystemService(Context.ACTIVITY_SERVICE));
        if (am == null) {
            return false;
        }
        List<ActivityManager.RunningAppProcessInfo> processInfos = am.getRunningAppProcesses();
        if (processInfos == null) {
            return false;
        }
        String mainProcessName = getPackageName();
        int myPid = android.os.Process.myPid();
        for (ActivityManager.RunningAppProcessInfo info : processInfos) {
            if (info.pid == myPid && mainProcessName.equals(info.processName)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);

        MultiDex.install(base);
    }


    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        if (level == ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN) {
            return;
        }
        AvatarFrameLoader.getInstance().onTrimMemory(level);
        if (level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL
                || level == ComponentCallbacks2.TRIM_MEMORY_COMPLETE) {
            clearRebuildableImageMemory(level);
        } else if (level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW
                || level == ComponentCallbacks2.TRIM_MEMORY_RUNNING_MODERATE
                || level == ComponentCallbacks2.TRIM_MEMORY_BACKGROUND
                || level == ComponentCallbacks2.TRIM_MEMORY_MODERATE) {
            trimImageMemory(level);
        }
    }


    @Override
    public void onLowMemory() {
        super.onLowMemory();
        AvatarFrameLoader.getInstance().onLowMemory();
        clearRebuildableImageMemory(ComponentCallbacks2.TRIM_MEMORY_COMPLETE);
    }

    private void trimImageMemory(int level) {
        try {
            if (!HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {
                return;
            }
            Glide.get(this).trimMemory(level);
        } catch (Throwable e) {
            HnLogUtils.e("HnApplication", "trim image memory failed: " + e.getMessage());
        }
    }

    private void clearRebuildableImageMemory(int level) {
        try {
            if (!HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) return;
            Glide.get(this).clearMemory();
            Fresco.getImagePipeline().clearMemoryCaches();
            Glide.get(this).trimMemory(level);
        } catch (Throwable e) {
            HnLogUtils.e("HnApplication", "clear image memory failed: " + e.getMessage());
        }
    }

    public static Context getAppContext() {
        return application.getApplicationContext();
    }
}
