package com.yuramax.module_debug.bean;

import android.content.Context;
import android.content.SharedPreferences;
/**
 * author : weijun
 * e-mail : 1301892339@qq.com
 * time   : 2020/10/25
 * desc   : 日志配置
 * version: 1.0
 */
public class LogcatConfig {

    private static SharedPreferences sConfig;

    /**
     * 初始化
     */
    public static void init(Context context) {
        sConfig = context.getSharedPreferences("logcat", Context.MODE_PRIVATE);
    }

    /**
     * 日志过滤等级
     */
    private static final String LOGCAT_LEVEL = "logcat_level";

    public static String getLogcatLevel() {
        if (sConfig != null) {
            return sConfig.getString(LOGCAT_LEVEL, "V");
        } else {
            return "V";
        }
    }

    public static void setLogcatLevel(String level) {
        if (sConfig != null) {
            sConfig.edit().putString(LOGCAT_LEVEL, level).apply();
        }
    }

    /**
     * 搜索关键字
     */
    private static final String LOGCAT_TEXT = "logcat_text";

    public static String getLogcatText() {
        if(sConfig != null) {
            return sConfig.getString(LOGCAT_TEXT, "");
        } else {
            return "";
        }
    }

    public static void setLogcatText(String keyword) {
        if (sConfig != null) {
            sConfig.edit().putString(LOGCAT_TEXT, keyword).apply();
        }
    }
}