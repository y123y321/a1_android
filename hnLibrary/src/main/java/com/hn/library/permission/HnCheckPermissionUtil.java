package com.hn.library.permission;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

import com.hn.library.BuildConfig;
import com.hn.library.R;
import com.hn.library.config.HnConstants;
import com.hn.library.dialog.AlertDialog;
import com.hn.library.dialog.CommDialog;
import com.hn.library.utils.HnUiUtils;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.runtime.Permission;

import java.util.List;

/**
 */

public class HnCheckPermissionUtil {

    private static HnCheckPermissionUtil INSTANCE;

    public static HnCheckPermissionUtil getInstance() {
        if (INSTANCE == null)
            INSTANCE = new HnCheckPermissionUtil();
        return INSTANCE;
    }

    /**
     * 检查单个组权限
     *
     * @param context
     * @param strings
     */
    @SuppressLint("WrongConstant")
    public void checkPermission(final Context context, String... strings) {

        AndPermission.with(context)
                .runtime()
                .permission(strings)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (mListener != null) mListener.onGranted();
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        if (context == null) return;
                        List<String> permissionNames = Permission.transformText(context, permissions);
                        String message = context.getString(R.string.message_permission_rationale, TextUtils.join("\n", permissionNames));
                        if (mListener != null) mListener.onDenied(message);

                    }
                }).start();



    }

    /**
     * 检查多个组权限
     *
     * @param context
     * @param strings
     */
    public void checkPermission(final Context context, String[]... strings) {
        AndPermission.with(context)
                .runtime()
                .permission(strings)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (mListener != null) mListener.onGranted();
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        // 这些权限被用户总是拒绝。
                        if (context == null) return;
                        if (mListener != null) mListener.onDenied( String.format(HnUiUtils.getString(R.string.message_permission_always_failed), TextUtils.join("\n",  Permission.transformText(context, permissions))));

                    }
                }).start();

    }

    /**
     * 检查悬浮窗权限
     *
     * @param context
     */
    public void checkOverlayPermissions(Context context) {
        AndPermission.with(context)
                .overlay()
                .rationale(new OverlayRationale(mListener))
                .onGranted(new Action<Void>() {
                    @Override
                    public void onAction(Void data) {
                        if (mListener != null) mListener.onGranted();
                    }
                })
                .onDenied(new Action<Void>() {
                    @Override
                    public void onAction(Void data) {
                        if (mListener != null) mListener.onDenied("");
                    }
                })
                .start();
    }

    /**
     * 检查通知权限
     *
     * @param context
     * @param isShowDialog
     */
    public void checkNotificationPermissions(Context context, boolean isShowDialog) {
        AndPermission.with(context)
                .notification()
                .permission()
                .rationale(new NotifyRationale(isShowDialog, mListener))
                .onGranted(new Action<Void>() {
                    @Override
                    public void onAction(Void data) {
                        if (mListener != null) mListener.onGranted();
                    }
                })
                .onDenied(new Action<Void>() {
                    @Override
                    public void onAction(Void data) {
                        // App不能发送通知。
                        if (mListener != null)
                            mListener.onDenied(HnUiUtils.getString(R.string.message_notification_rationale));
                    }
                })
                .start();
    }

    public interface OnCheckPermissionListener {
        void onGranted();

        void onDenied(String message);

        void rationale(boolean goPeimission);
    }

    private OnCheckPermissionListener mListener;

    public HnCheckPermissionUtil setOnCheckPermissionListener(OnCheckPermissionListener listener) {
        this.mListener = listener;
        return INSTANCE;
    }

    public void removeCheckPermissionListener() {
        this.mListener = null;
    }

    public void showToSettingDialog(final Context context, String message) {
        if(TextUtils.isEmpty(message))message="请允许"+HnUiUtils.getString(R.string.app_name)+"开启权限";
        if(context==null)return;
        CommDialog.newInstance(context).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                if(context==null)return;
                HnPermissionSetting.instence(context).execute();

            }
        }).setContent(message).setCanceledOnOutside(false).showDialog();
    }


}
