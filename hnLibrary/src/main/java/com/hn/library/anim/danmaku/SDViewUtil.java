package com.hn.library.anim.danmaku;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

import com.hn.library.utils.HnUiUtils;



public class SDViewUtil {
    public SDViewUtil() {
    }



    public static boolean replaceView(ViewGroup parent, View child) {
        return addView(parent, child, (ViewGroup.LayoutParams)null, true);
    }

    public static boolean addView(ViewGroup parent, View child) {
        return addView(parent, child, (ViewGroup.LayoutParams)null, false);
    }

    private static boolean addView(ViewGroup parent, View child, ViewGroup.LayoutParams params, boolean removeAllViews) {
        if(parent != null && child != null && child.getParent() != parent) {
            if(removeAllViews) {
                parent.removeAllViews();
            }
            removeView(child);
            if(params != null) {
                parent.addView(child, params);
            } else {
                parent.addView(child);
            }
            return true;
        } else {
            return false;
        }
    }


    public static void removeView(View view) {
        try {
            if(view == null) {
                return;
            }
            ViewParent viewParent = view.getParent();
            if(viewParent == null) {
                return;
            }
            if(!(viewParent instanceof ViewGroup)) {
                return;
            }
            ViewGroup parent = (ViewGroup)viewParent;
            parent.removeView(view);
        } catch (Exception var3) {
            var3.printStackTrace();
        }

    }


    public static boolean setInvisible(View view) {
        if(view == null) {
            return false;
        } else if(isInvisible(view)) {
            return true;
        } else {
            view.setVisibility(View.INVISIBLE);
            return true;
        }
    }
    public static boolean isInvisible(View view) {
        return view == null?false:view.getVisibility() == View.INVISIBLE;
    }



    public static void resetView(View view) {
        if(view != null) {
            view.setAlpha(1.0F);
            view.setRotation(0.0F);
            view.setRotationX(0.0F);
            view.setRotationY(0.0F);
            view.setTranslationX(0.0F);
            view.setTranslationY(0.0F);
            view.setScaleX(1.0F);
            view.setScaleY(1.0F);
        }

    }


    public static int getStatusBarHeight() {
        int result = 0;
        int resourceId = HnUiUtils.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if(resourceId > 0) {
            result = HnUiUtils.getResources().getDimensionPixelSize(resourceId);
        }

        return result;
    }

    public static int getActivityStatusBarHeight(Context activity) {
        return activity == null?getStatusBarHeight():(!(activity instanceof Activity)?getStatusBarHeight():(isStatusBarVisible((Activity)activity)?getStatusBarHeight():0));
    }

    public static boolean isStatusBarVisible(Activity activity) {
        return activity == null?false:(activity.getWindow().getAttributes().flags & 1024) == 0;
    }







}
