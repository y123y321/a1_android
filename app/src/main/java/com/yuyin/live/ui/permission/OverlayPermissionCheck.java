package com.yuyin.live.ui.permission;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.RequiresApi;

import com.hn.library.config.HnConstants;
import com.yanzhenjie.permission.overlay.setting.LSettingPage;
import com.yanzhenjie.permission.overlay.setting.MSettingPage;
import com.yanzhenjie.permission.source.ActivitySource;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class OverlayPermissionCheck {

    private static OverlayPermissionCheck INSTANCE;

    private static final int MODE_ASK = 4;
    private static final int MODE_COMPAT = 5;
    private static final String OP_SYSTEM_ALERT_WINDOW = "OP_SYSTEM_ALERT_WINDOW";
    private static final String CHECK_OP_NO_THROW = "checkOpNoThrow";
    private int mTargetSdkVersion;
    private AppOpsManager mAppOpsManager;
    private String mPackageName;
    private Context mContext;

    public static OverlayPermissionCheck getInstance() {
        if (INSTANCE == null) {
            synchronized (OverlayPermissionCheck.class) {
                if (INSTANCE == null) {
                    INSTANCE = new OverlayPermissionCheck();
                }
            }
        }
        return INSTANCE;
    }

    public void toOpenOverly(Activity activity){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//            window.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
            MSettingPage settingPage = new MSettingPage(new ActivitySource(activity));
            settingPage.start(HnConstants.IntegerNum.Permission_Type_OVERLAY);
        } else {
//            window.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);
            LSettingPage settingPage = new LSettingPage(new ActivitySource(activity));
            settingPage.start(HnConstants.IntegerNum.Permission_Type_ALERT_WINDOW);
        }
    }

    /**
     * 再次验证
     * @param activity
     * @return
     */
    public boolean checkRequestResult(Activity activity){
        mContext=activity;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (canDrawOverlays() && tryDisplayDialog(activity)) {
                return true;
            } else {
                return false;
            }
        } else {
            if (tryDisplayDialog(activity)) {
               return true;
            } else {
                return false;
            }
        }
    }

    /**
     * 初次验证
     * @param activity
     * @return
     */
    public  boolean checkPermission(Activity activity){
        mContext=activity;
        if (canDrawOverlays() && tryDisplayDialog(activity)) {
            return true;
        } else {
          return false;
        }
    }
    static boolean tryDisplayDialog(Context context) {
        Dialog dialog = new Dialog(context, com.yanzhenjie.permission.R.style.Permission_Theme_Dialog_Transparent);
        Window window = dialog.getWindow();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            window.setType(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY);
        } else {
            window.setType(WindowManager.LayoutParams.TYPE_SYSTEM_ALERT);
        }
        try {
            dialog.show();
        } catch (Exception e) {
            return false;
        } finally {
            if (dialog.isShowing()) dialog.dismiss();
        }
        return true;
    }
    public final boolean canDrawOverlays() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (getTargetSdkVersion(getContext()) >= Build.VERSION_CODES.M) {
                return Settings.canDrawOverlays(getContext());
            }

            return reflectionOps(OP_SYSTEM_ALERT_WINDOW);
        }
        return true;
    }
    public int getTargetSdkVersion(Context context) {
        if (mTargetSdkVersion < Build.VERSION_CODES.ICE_CREAM_SANDWICH) {
            mTargetSdkVersion = context.getApplicationInfo().targetSdkVersion;
        }
        return mTargetSdkVersion;
    }
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private boolean reflectionOps(String opFieldName) {
        int uid = getContext().getApplicationInfo().uid;
        try {
            Class<AppOpsManager> appOpsClass = AppOpsManager.class;
            Method method = appOpsClass.getMethod(CHECK_OP_NO_THROW, Integer.TYPE, Integer.TYPE, String.class);
            Field opField = appOpsClass.getDeclaredField(opFieldName);
            int opValue = (int) opField.get(Integer.class);
            int result = (int) method.invoke(getAppOpsManager(), opValue, uid, getPackageName());
            return result == AppOpsManager.MODE_ALLOWED || result == MODE_ASK || result == MODE_COMPAT;
        } catch (Throwable e) {
            return true;
        }
    }
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private AppOpsManager getAppOpsManager() {
        if (mAppOpsManager == null) {
            mAppOpsManager = (AppOpsManager) getContext().getSystemService(Context.APP_OPS_SERVICE);
        }
        return mAppOpsManager;
    }
    public String getPackageName() {
        if (mPackageName == null) {
            mPackageName = getContext().getApplicationContext().getPackageName();
        }
        return mPackageName;
    }

    public  Context getContext(){
        return mContext;
    }
}
