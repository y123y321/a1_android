package com.yuyin.live.floatingview;

import android.view.View;

/**
 * 悬浮窗view回调
 */
public interface OnFloatingViewCallback {

    void onCallBack(View parentView);

    void onViewClick();
}
