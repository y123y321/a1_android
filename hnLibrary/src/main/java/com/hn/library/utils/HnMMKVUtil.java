//package com.hn.library.utils;
//
//import android.content.Context;
//import android.content.SharedPreferences;
//
//import com.orhanobut.hawk.Hawk;
//import com.tencent.mmkv.MMKV;
//
//import java.util.ArrayList;
//import java.util.List;
//
///**
//
//public class HnMMKVUtil {
//
//    private static MMKV mKv;
//
//    public static void init(Context context) {
//        MMKV.initialize(context);
//        mKv = MMKV.defaultMMKV();
//    }
//
//
//    public static boolean getBoolean(String key, boolean defaultValue) {
//        return mKv.decodeBool(key, defaultValue);
//    }
//
//    public static void setBoolean(String key, boolean value) {
//        mKv.encode(key, value);
//    }
//
//
//
//    public static String getString(String key, String defaultValue) {
//        return mKv.decodeString(key, defaultValue);
//    }
//
//    public static void setString(String key, String value) {
//        mKv.encode(key, value);
//    }
//
//    public static int getInt(String key, int defaultValue) {
//        return mKv.decodeInt(key, defaultValue);
//    }
//
//    public static void setInt(String key, int value) {
//        mKv.encode(key, value);
//    }
//
//
//    public static long getLong(String key, long defaultValue) {
//        return mKv.decodeLong(key, defaultValue);
//    }
//
//    public static void setLong(String key, long value) {
//        mKv.encode(key, value);
//    }
//
//
//    public static void removeValue(String key) {
//        mKv.removeValueForKey(key);
//    }
//    public static boolean containsKey(String key){
//        return  mKv.containsKey(key);
//    }
//
//}
