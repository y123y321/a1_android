package com.hn.library.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

import com.orhanobut.hawk.Hawk;

/**
 * 监测键盘
 */

public class HnKeyboardUtil implements ViewTreeObserver.OnGlobalLayoutListener {
    Activity mContext;
    /**
     * 虚拟键盘高度
     */
    int virtualKeyboardHeight;
    /**
     * 屏幕高度
     */
    int screenHeight;
    /**
     * 屏幕6分之一的高度，作用是防止获取到虚拟键盘的高度
     */
    int screenHeight6;
    View rootView;

    public HnKeyboardUtil(Activity context) {
        this.mContext = context;
        /**
         * 获取屏幕的高度,该方式的获取不包含虚拟键盘
         */
        screenHeight = mContext.getResources().getDisplayMetrics().heightPixels;
        screenHeight6 = screenHeight / 4;
       /* if(screenHeight6>Hawk.get("soft_input_height", HnDimenUtil.dp2px(context, 280))){
            screenHeight6=Hawk.get("soft_input_height", HnDimenUtil.dp2px(context, 280));
        }*/
        rootView = mContext.getWindow().getDecorView();
    }

    /**
     * @param listener
     */
    public void setOnKeyboardChangeListener(final KeyboardChangeListener listener) {
        this.listener=listener;
        if(listener==null){
            rootView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            return;
        }
        rootView.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    private KeyboardChangeListener listener;
    @Override
    public void onGlobalLayout() {
        if(listener==null)return;
        rootView.post(new Runnable() {
            @Override
            public void run() {
                Rect rect = new Rect();
                /**
                 * 获取屏幕底部坐标
                 */
                rootView.getWindowVisibleDisplayFrame(rect);
                /**
                 * 获取键盘的高度
                 */
                int heightDifference = screenHeight - rect.bottom;
                if (heightDifference < screenHeight6) {
                    virtualKeyboardHeight = heightDifference;
                    if (listener != null) {
                        listener.onKeyboardHide();
                    }
                } else {
                    if (listener != null) {
                        listener.onKeyboardShow(heightDifference - virtualKeyboardHeight);
                    }
                }
            }
        });
    }

    /**
     * 软键盘状态切换监听
     */
    public interface KeyboardChangeListener {
        /**
         * 键盘弹出
         *
         * @param keyboardHight 键盘高度
         */
        void onKeyboardShow(int keyboardHight);
        /**
         * 键盘隐藏
         */
        void onKeyboardHide();
    }

}
