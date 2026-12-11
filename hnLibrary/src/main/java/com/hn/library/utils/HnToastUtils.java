package com.hn.library.utils;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.Gravity;
import android.widget.Toast;

import com.hn.library.HnBaseApplication;

import java.lang.reflect.Field;


/**
 * 项目名称：
 * 类描述： Toast工具类
 * 修改备注：
 * Version:  1.0.0
 */
public class HnToastUtils {
    private  Toast mToast;

    private static  HnToastUtils mToastUtils;

    private  static Field sField_TN;
    private  static  Field sField_TN_Handler;

    private static HnToastUtils getInstance(){
        if (mToastUtils == null) {
            synchronized (HnToastUtils.class) {
                if (mToastUtils == null) {
                    mToastUtils = new HnToastUtils();
                }
            }
        }
        return mToastUtils;
    }
    static {
        try {
            sField_TN = Toast.class.getDeclaredField("mTN");
            sField_TN.setAccessible(true);
            sField_TN_Handler = sField_TN.getType().getDeclaredField("mHandler");
            sField_TN_Handler.setAccessible(true);
        } catch (Exception e) {
        }
    }

    public static void hook(Toast toast) {
        try {
            Object tn = sField_TN.get(toast);
            Handler preHandler = (Handler) sField_TN_Handler.get(tn);
            sField_TN_Handler.set(tn, new SafelyHandlerWarpper(preHandler));
        } catch (Exception e) {
        }
    }


    /**
     * 传入string类型  时间短
     *
     * @param msg
     */
    public static synchronized void showToastShort(String msg) {
       showToastShort((CharSequence) msg);
    }

    public static synchronized void showToastShort(CharSequence msg) {
       showCenterToast(msg);
    }

    private static synchronized void cancel(){
        if (getInstance().mToast != null){
            getInstance().mToast.cancel();
            getInstance().mToast = null;
        }
    }

    /**
     * 指定显示在屏幕中间的Toast
     */
    public static synchronized void showCenterToast(String msg) {
        showCenterToast((CharSequence) msg);
    }

    public static synchronized void showCenterToast(CharSequence msg) {
        if ("-1".contentEquals(msg == null ? "" : msg)) {
            return;
        }
        cancel();
        if (getInstance().mToast == null) {
            getInstance().initToast();
            hook(getInstance().mToast);
        }
        if (getInstance().mToast == null) {
            return;
        }
        getInstance().mToast.setGravity(Gravity.CENTER,0,0);
        getInstance().mToast.setText(msg);
        getInstance().mToast.show();

    }
    public static synchronized void showCenterToast(int msg) {
        if ("-1".equals(msg)) {
            return;
        }
        cancel();
        if (getInstance().mToast == null) {
            getInstance().initToast();
            hook(getInstance().mToast);
        }
        if (getInstance().mToast == null) {
            return;
        }
        getInstance().mToast.setGravity(Gravity.CENTER,0,0);
        getInstance().mToast.setText(msg);
        getInstance().mToast.show();

    }
    /**
     * 指定显示在屏幕中间的Toast
     */
    public static synchronized void showBottomToast(String msg) {
       showCenterToast(msg);
    }


    private  void initToast() {
//        View view = LayoutInflater.from(HnBaseApplication.getContext()).inflate(R.layout.layout_custom_toast, null);
//        mTvToast = view.findViewById(R.id.mTvToast);
        try {
            mToast = Toast.makeText(HnBaseApplication.getContext(), null, Toast.LENGTH_SHORT);
        } catch (Exception e) {

        }
//        mToast.setView(view);
//        mToast.setGravity(Gravity.FILL_HORIZONTAL | Gravity.B, 0, 0);
    }

  static class SafelyHandlerWarpper extends Handler {

        private Handler impl;

        public SafelyHandlerWarpper(Handler impl) {
            this.impl = impl;
        }

        @Override
        public void dispatchMessage(Message msg) {
            try {
                super.dispatchMessage(msg);
            } catch (Exception e) {
            }
        }

        @Override
        public void handleMessage(Message msg) {
            impl.handleMessage(msg);//需要委托给原Handler执行
        }
    }

}
