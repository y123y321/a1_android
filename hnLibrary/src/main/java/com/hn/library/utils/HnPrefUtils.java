package com.hn.library.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

import com.hn.library.config.NetConstant;

/**
 * 项目名称：
 * 类描述：SharedPreferences工具类
 * 修改备注：
 * Version:  1.0.0
 */
public class HnPrefUtils {

    public static final String PREF_NAME = "config";

    private static SharedPreferences sp;

    public static void init(Context context) {
        sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        return sp.getBoolean(key, defaultValue);
    }

    public static void setBoolean(String key, boolean value) {
        sp.edit().putBoolean(key, value).commit();
    }

    public static String getString(String key, String defaultValue) {
        return sp.getString(key, defaultValue);
    }

    public static void setString(String key, String value) {
        sp.edit().putString(key, value).commit();
    }

    public static int getInt(String key, int defaultValue) {
        return sp.getInt(key, defaultValue);
    }

    public static void setInt(String key, int value) {
        sp.edit().putInt(key, value).commit();
    }


    public static long getLong(String key, long defaultValue) {
        return sp.getLong(key, defaultValue);
    }

    public static void setLong(String key, long value) {
        sp.edit().putLong(key, value).commit();
    }

    public static void setLongAsync(String key, long value) {
        sp.edit().putLong(key, value).apply();
    }

    public static void setStrings(String[] keys, String[] values) {
        SharedPreferences.Editor editor = sp.edit();
        for (int i = 0; i < keys.length; i++) {
            editor.putString(keys[i], values[i]);
        }
        editor.commit();
    }

    public static void removeValue(String key) {
        sp.edit().remove(key).commit();
    }


    @SuppressLint("CommitPrefEdits")
    public static void setUserSession(String id, String sign, String token, String keyId) {
        SharedPreferences.Editor edit = sp.edit();
        edit.putString(NetConstant.User.UID, id);
        edit.putString(NetConstant.User.TOKEN, token);
        edit.putString(NetConstant.User.USER_IMSIG, sign);
        edit.putString(NetConstant.User.KEY_ID, keyId);
        edit.commit();
    }
}
