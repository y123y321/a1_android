package com.yuyin.live.track;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.View;

import androidx.core.view.ViewCompat;

import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.yuyin.live.track.util.CacheUtils;
import com.yuyin.live.track.util.FileUtil;
import com.yuyin.live.track.util.ImageUtil;

import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;

/**
 * @ClassName: HnTrackingConstant
 * @Author: TTKJ-A
 * @Date: 2021/3/18 9:53
 * @Description:
 */
public class HnUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler{

    private static final String TAG = "UncaughtException";
    private static final String CACHE_PATH = "tiantong";

    private final Thread.UncaughtExceptionHandler mDefaultHandler;
    private final Handler mHandler;
    private Context mContext;
    private SimpleDateFormat mDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmdd");
    private String mFilenamePrefix;

    private HnUncaughtExceptionHandler(){
        mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        HandlerThread handlerThread = new HandlerThread(TAG);
        handlerThread.start();
        mHandler = new Handler(handlerThread.getLooper());
        generateFilenamePrefix();
    }

    private static class Holder {
        private static final HnUncaughtExceptionHandler INSTANCE = new HnUncaughtExceptionHandler();
    }

    public static HnUncaughtExceptionHandler getInstance() {
        return Holder.INSTANCE;
    }

    public void init(Context context) {
        mContext = context.getApplicationContext();
    }

    public void start() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void stop() {
        Thread.setDefaultUncaughtExceptionHandler(mDefaultHandler);
    }

    @Override
    public void uncaughtException(Thread t, Throwable e){
        //让log和图片统一文件名 每次生成新的文件名
        generateFilenamePrefix();
        //异步保存崩溃截图在华为emui10.0上会失效 已改成同步
        if (NetConstant.SERVER_IS_TEST) {
            saveCrashScreenshot();
        }
        //保存崩溃信息
        CacheUtils.saveObject((Serializable) Log.getStackTraceString(e), getCrashCacheFile());
        //保存埋点数据
        post(new Runnable() {
            @Override
            public void run() {
//                HnToastUtils.showCenterToast("正在记录Crash");
            }
        });
        postDelay(new Runnable() {
            @Override
            public void run() {
                if (mDefaultHandler != null) {
                    mDefaultHandler.uncaughtException(t, e);
                }
            }
        }, 2000);
    }

    private void post(Runnable r) {
        mHandler.post(r);
    }

    private void postDelay(Runnable r, long delayMillis) {
        mHandler.postDelayed(r, delayMillis);
    }

    public static final String FOLDER_NAME = "tianTongCrash";

    public File getCrashCacheDir() {
        File dir = new File(HnUiUtils.getContext().getExternalFilesDir(null) + "/" + FOLDER_NAME);
        if (!dir.exists()) {
            dir.mkdir();
        }
        return dir;
    }

    private File getCrashCacheFile() {
        File file = new File(getCrashCacheDir(), String.format("%s.log", mFilenamePrefix));
        HnLogUtils.e(TAG,file.getAbsolutePath());
        return file;
    }

    private File getCrashCacheScreenshotFile(int num) {
        File file = new File(getCrashCacheDir(), String.format("%s_%d.png", mFilenamePrefix, num));
        HnLogUtils.e(TAG,file.getAbsolutePath());
        return file;
    }

    public void clearCacheHistory() {
        FileUtil.deleteDirectory(getCrashCacheDir());
    }

    private void generateFilenamePrefix() {
        mFilenamePrefix = "crash_" + mDateFormat.format(System.currentTimeMillis());
    }

    public void saveCrashScreenshot() {
        try {
            Class<?> wmgClass = Class.forName("android.view.WindowManagerGlobal");
            Object wmgInstance = wmgClass.getMethod("getInstance").invoke(null);
            Method getViewRootNames = wmgClass.getMethod("getViewRootNames");
            Method getRootView = wmgClass.getMethod("getRootView", String.class);
            String[] rootViewNames = (String[]) getViewRootNames.invoke(wmgInstance);
            if (rootViewNames != null) {
                for (int i = 0; i < rootViewNames.length; i++) {
                    View rootView = (View) getRootView.invoke(wmgInstance, rootViewNames[i]);
                    if (rootView != null) {
                        if (!ViewCompat.isLaidOut(rootView)) {
                            Log.d(TAG, "View尚未绘制完成，可能无法成功截取图片");
                        }
                        Bitmap bitmap = Bitmap.createBitmap(rootView.getWidth(), rootView.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmap);
                        rootView.draw(canvas);

                        File output = getCrashCacheScreenshotFile(i);
                        ImageUtil.bitmap2File(bitmap, 100, output);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
