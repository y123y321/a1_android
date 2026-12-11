package com.hn.library.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;

/**
 */

public class HnDialogUtil {
    public HnDialogUtil() {
    }


    public static void setDialogTopAlignLeft(Dialog dialog, View view, int marginBottom, int marginLeft) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 83;
                int[] location = getLocationOnScreen(view);
                int x = location[0] + marginLeft;
                int y = getScreenHeight() - location[1] + marginBottom;
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogTopAlignCenter(Dialog dialog, View view, int marginBottom, int marginLeft) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 81;
                int[] location = getLocationOnScreen(view);
                int x = location[0] - getScreenWidth() / 2 + view.getWidth() / 2 + marginLeft;
                int y = getScreenHeight() - location[1] + marginBottom;
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogTopAlignRight(Dialog dialog, View view, int marginBottom, int marginRight) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 85;
                int[] location = getLocationOnScreen(view);
                int x = getScreenWidth() - location[0] - view.getWidth() + marginRight;
                int y = getScreenHeight() - location[1] + marginBottom;
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogBottomAlignLeft(Dialog dialog, View view, int marginTop, int marginLeft) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 51;
                int[] location = getLocationOnScreen(view);
                int x = location[0] + marginLeft;
                int y = location[1] + view.getHeight() + marginTop - getActivityStatusBarHeight(view.getContext());
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogBottomAlignCenter(Dialog dialog, View view, int marginTop, int marginLeft) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 49;
                int[] location = getLocationOnScreen(view);
                int x = location[0] - getScreenWidth() / 2 + view.getWidth() / 2 + marginLeft;
                int y = location[1] + view.getHeight() + marginTop - getActivityStatusBarHeight(view.getContext());
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogBottomAlignRight(Dialog dialog, View view, int marginTop, int marginRight) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 53;
                int[] location = getLocationOnScreen(view);
                int x = getScreenWidth() - location[0] - view.getWidth() + marginRight;
                int y = location[1] + view.getHeight() + marginTop - getActivityStatusBarHeight(view.getContext());
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogLeftAlignTop(Dialog dialog, View view, int marginRight, int marginTop) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 53;
                int[] location = getLocationOnScreen(view);
                int x = getScreenWidth() - location[0] + marginRight;
                int y = location[1] + marginTop - getActivityStatusBarHeight(view.getContext());
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogLeftAlignCenter(Dialog dialog, View view, int marginRight, int marginTop) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 21;
                int[] location = getLocationOnScreen(view);
                int x = getScreenWidth() - location[0] + marginRight;
                int y = location[1] - getScreenHeight() / 2 + view.getHeight() / 2 - getActivityStatusBarHeight(view.getContext()) / 2 + marginTop;
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogLeftAlignBottom(Dialog dialog, View view, int marginRight, int marginBottom) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 85;
                int[] location = getLocationOnScreen(view);
                int x = getScreenWidth() - location[0] + marginRight;
                int y = getScreenHeight() - location[1] - view.getHeight() + marginBottom;
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogRightAlignTop(Dialog dialog, View view, int marginLeft, int marginTop) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 51;
                int[] location = getLocationOnScreen(view);
                int x = location[0] + view.getWidth() + marginLeft;
                int y = location[1] + marginTop - getActivityStatusBarHeight(view.getContext());
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogRightAlignCenter(Dialog dialog, View view, int marginLeft, int marginTop) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 19;
                int[] location = getLocationOnScreen(view);
                int x = location[0] + view.getWidth() + marginLeft;
                int y = location[1] - getScreenHeight() / 2 + view.getHeight() / 2 - getActivityStatusBarHeight(view.getContext()) / 2 + marginTop;
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static void setDialogRightAlignBottom(Dialog dialog, View view, int marginLeft, int marginBottom) {
        if (dialog != null && view != null) {
            WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
            if (params != null) {
                params.gravity = 83;
                int[] location = getLocationOnScreen(view);
                int x = location[0] + view.getWidth() + marginLeft;
                int y = getScreenHeight() - location[1] - view.getHeight() + marginBottom;
                params.x = x;
                params.y = y;
                dialog.getWindow().setAttributes(params);
            }
        }

    }

    public static int[] getLocationOnScreen(View view) {
        int[] location = new int[]{0, 0};
        if (view != null) {
            view.getLocationOnScreen(location);
        }

        return location;
    }

    public static int getScreenHeight() {
        DisplayMetrics metrics = getDisplayMetrics();
        return metrics.heightPixels;
    }

    public static int getScreenWidth() {
        DisplayMetrics metrics = getDisplayMetrics();
        return metrics.widthPixels;
    }


    public static DisplayMetrics getDisplayMetrics() {
        return HnUiUtils.getResources().getDisplayMetrics();
    }

    public static int getActivityStatusBarHeight(Context activity) {
        return activity == null ? getStatusBarHeight() : (!(activity instanceof Activity) ? getStatusBarHeight() : (isStatusBarVisible((Activity) activity) ? getStatusBarHeight() : 0));
    }

    public static boolean isStatusBarVisible(Activity activity) {
        return activity == null ? false : (activity.getWindow().getAttributes().flags & 1024) == 0;
    }

    public static int getStatusBarHeight() {
        int result = 0;
        int resourceId = HnUiUtils.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId > 0) {
            result = HnUiUtils.getResources().getDimensionPixelSize(resourceId);
        }

        return result;
    }

    /**
     *
     *  继承Dialog
     *  SDDialogUtil.setDialogTopAlignCenter(dialog, v, 10, 0);
     *  dialog.show();
     *
     *
     *
     */
}
