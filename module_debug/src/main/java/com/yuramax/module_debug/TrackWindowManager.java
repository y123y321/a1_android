package com.yuramax.module_debug;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.Gravity;

import com.hjq.permissions.OnPermission;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.xtoast.draggable.SpringDraggable;
import com.yuramax.module_debug.dialog.DebugWindow;
import com.yuramax.module_debug.dialog.TrackWindow;

import java.util.List;

/**
 * author : weijun
 * e-mail : 1301892339@qq.com
 * time   : 2020/10/07
 * desc   :
 * version: 1.0
 */
public class TrackWindowManager {

    @SuppressLint("StaticFieldLeak")
    private static TrackWindow xToast;

    public synchronized static void showDebugWindow(Activity activity) {
        XXPermissions.with(activity)
                .permission(Permission.SYSTEM_ALERT_WINDOW)
                .request(new OnPermission() {
                    @Override
                    public void hasPermission(List<String> granted, boolean all) {
                        if (all) {
                            TrackWindowManager.show(activity);
                        } else {
//                            ToastUtils.show("获取权限成功，部分权限未正常授予");
                        }
                    }

                    @Override
                    public void noPermission(List<String> denied, boolean quick) {
                        if (quick) {
//                            ToastUtils.show("被永久拒绝授权，请手动授予权限");
                            // 如果是被永久拒绝就跳转到应用权限系统设置页面
                            XXPermissions.gotoPermissionSettings(activity);
                        } else {
//                            ToastUtils.show("获取权限失败");
                        }
                    }
                });
    }

    public synchronized static void show(Activity activity){
        if (xToast != null){
            if (!xToast.isShow()){
                build(activity);
            }
        }else {
            build(activity);
        }
    }

    private synchronized static void build(Activity activity){
        xToast = new TrackWindow(activity);
        xToast.setWidth(ScreenUtils.getScreenWidth(activity) - 100);
        xToast.setHeight(Gravity.END | Gravity.BOTTOM);
        xToast.setXOffset(100);
        xToast.setYOffset(100);
        xToast.setDraggable(new SpringDraggable());
        xToast.show();
    }

    public synchronized static void cancel(){
        if (xToast != null){
            if (xToast.isShow()){
                xToast.cancel();
            }
        }
    }
}
