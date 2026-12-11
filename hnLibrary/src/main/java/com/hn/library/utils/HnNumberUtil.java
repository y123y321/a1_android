package com.hn.library.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 计算加减乘除
 */

public class HnNumberUtil {
    public HnNumberUtil() {
    }

    public static double scaleHalfUp(double value, int scale) {
        return scale(value, scale, RoundingMode.HALF_UP);
    }

    public static double scale(double value, int scale, RoundingMode mode) {
        return (new BigDecimal(String.valueOf(value))).setScale(scale, mode).doubleValue();
    }

    public static double add(double value1, double value2) {
        return (new BigDecimal(String.valueOf(value1))).add(new BigDecimal(String.valueOf(value2))).doubleValue();
    }

    public static double add(double value1, double value2, int scale) {
        return scaleHalfUp(add(value1, value2), scale);
    }

    public static double subtract(double value1, double value2) {
        return (new BigDecimal(String.valueOf(value1))).subtract(new BigDecimal(String.valueOf(value2))).doubleValue();
    }

    public static double subtract(double value1, double value2, int scale) {
        return scaleHalfUp(subtract(value1, value2), scale);
    }

    public static double multiply(double value1, double value2) {
        return (new BigDecimal(String.valueOf(value1))).multiply(new BigDecimal(String.valueOf(value2))).doubleValue();
    }

    public static double multiply(double value1, double value2, int scale) {
        return scaleHalfUp(multiply(value1, value2), scale);
    }

    public static double divide(double value1, double value2, int scale, RoundingMode roundingMode) {
        return (new BigDecimal(String.valueOf(value1))).divide(new BigDecimal(String.valueOf(value2)), scale, roundingMode).doubleValue();
    }

    public static double divide(double value1, double value2, int scale) {
        return divide(value1, value2, scale, RoundingMode.HALF_UP);
    }

    public static double distance(double lat1, double lon1, double lat2, double lon2) {
        double theta = lon1 - lon2;
        double dist = Math.sin(deg2rad(lat1)) * Math.sin(deg2rad(lat2)) + Math.cos(deg2rad(lat1)) * Math.cos(deg2rad(lat2)) * Math.cos(deg2rad(theta));
        dist = Math.acos(dist);
        dist = rad2deg(dist);
        double miles = dist * 60.0D * 1.1515D * 1.609344D * 1000.0D;
        return miles;
    }

    public static double deg2rad(double degree) {
        return degree / 180.0D * 3.141592653589793D;
    }

    public static double rad2deg(double radian) {
        return radian * 180.0D / 3.141592653589793D;
    }

    public static int tryParse(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            return 0;
        }
    }
}
