package com.hn.library.userguide.hightlight.util;

import android.util.Log;

/**
 */
public class L
{
    private static final String TAG = "GuideHighLight";
    private static boolean debug = true;

    public static void e(String msg)
    {
        if (debug)
            Log.e(TAG, msg);
    }

}
