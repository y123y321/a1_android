package com.yuyin.live.utils;

import com.orhanobut.hawk.Hawk;

import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnHawkUtil {
    public static final String SearchHistory = "SearchHistory";//搜索历史
    public static final String SearchHistoryUser = "SearchHistoryUser";//搜索历史
    public static final String SearchHistoryRoom = "SearchHistoryRoom";//搜索历史
    public static final String SearchSongHistory = "SearchSongHistory";//搜索历史
    public static final String IgnoreHintCollectRoom = "IgnoreHintCollectRoom";//忽略关注房间

    public static <T> void put(String key, T value) {
        Hawk.put(key, value);
    }

    public static List<String> get(String key) {
        return Hawk.get(key, null);
    }
    public static boolean  contains(String key) {
        return Hawk.contains(key);
    }

    public static void insertStrList(String key, String value) {
        List<String> list = Hawk.get(key, null);
        if (list == null || list.size() < 1) {
            list = new ArrayList<>();
            list.add(0, value);
            Hawk.put(key, list);
        } else {
            if (!list.contains(value)) {
                list.add(0, value);
                if (SearchHistory.equals(key)&&list.size() > 10) {
                    list.remove(list.size() - 1);
                }
                Hawk.put(key, list);
            }
        }
    }

    public static void insertHistoryUser(String key, String value) {
        List<String> list = Hawk.get(key, null);
        if (list == null || list.size() < 1) {
            list = new ArrayList<>();
            list.add(0, value);
            Hawk.put(key, list);
        } else {
            if (!list.contains(value)) {
                list.add(0, value);
                if (SearchHistoryUser.equals(key) && list.size() > 10) {
                    list.remove(list.size() - 1);
                }
                Hawk.put(key, list);
            }
        }
    }

    public static void insertHistoryRoom(String key, String value) {
        List<String> list = Hawk.get(key, null);
        if (list == null || list.size() < 1) {
            list = new ArrayList<>();
            list.add(0, value);
            Hawk.put(key, list);
        } else {
            if (!list.contains(value)) {
                list.add(0, value);
                if (SearchHistoryRoom.equals(key) && list.size() > 10) {
                    list.remove(list.size() - 1);
                }
                Hawk.put(key, list);
            }
        }
    }

    public static void removeStrList(String key, String value) {
        List<String> list = Hawk.get(key, null);
        if (list != null && list.size() > 0) {
            if (list.contains(value)) {
                list.remove(value);
                Hawk.put(key, list);
            }
        }
    }

    public static void remove(String key) {
        if (Hawk.contains(key)) {
            Hawk.delete(key);
        }
    }
}
