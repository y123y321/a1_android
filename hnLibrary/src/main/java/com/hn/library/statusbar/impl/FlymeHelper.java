package com.hn.library.statusbar.impl;

import android.app.Activity;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.statusbar.IStatusBarFontHelper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Properties;

/**
 */
public class FlymeHelper implements IStatusBarFontHelper {

    /**
     * 设置状态栏图标为深色和魅族特定的文字风格
     * 可以用来判断是否为Flyme用户
     *
     * @param isFontColorDark 是否把状态栏字体及图标颜色设置为深色
     * @return boolean 成功执行返回true
     */
    @Override
    public boolean setStatusBarLightMode(Activity activity, boolean isFontColorDark) {
        boolean result = false;
        if (!getSystem()) {
            return false;
        }
        result = FlymeUtil.setStatusBarDarkIcon(activity, isFontColorDark);

        return result;
    }

    private static int SYSTEM_UI_FLAG_LIGHT_STATUS_BAR = 0;

    /**
     * 设置状态栏颜色
     *
     * @param view
     * @param dark
     */
    private static void setStatusBarDarkIcon(View view, boolean dark) {
        int oldVis = view.getSystemUiVisibility();
        int newVis = oldVis;
        if (dark) {
            newVis |= SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
        } else {
            newVis &= ~SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
        }
        if (newVis != oldVis) {
            view.setSystemUiVisibility(newVis);
        }
    }

    public static boolean getSystem() {
        boolean isFlyme = false;
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.N_MR1) {
            if (getMeizuFlymeOSFlag().toLowerCase().contains("flyme")) {
                isFlyme = true;//魅族
            }
            return isFlyme;
        } else {
            try {
                Properties prop = new Properties();
                prop.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
                if (getMeizuFlymeOSFlag().toLowerCase().contains("flyme")) {
                    isFlyme = true;//魅族
                }
            } catch (Exception e) {
                e.printStackTrace();
                return isFlyme;
            } finally {
                return isFlyme;
            }
        }
    }

    private static String getSystemProperty(String key, String defaultValue) {
        try {
            Class<?> clz = Class.forName("android.os.SystemProperties");
            Method get = clz.getMethod("get", String.class, String.class);
            return (String) get.invoke(clz, key, defaultValue);
        } catch (Exception e) {
        }
        return defaultValue;
    }


    public static String getMeizuFlymeOSFlag() {
        return getSystemProperty("ro.build.display.id", "");
    }


}
