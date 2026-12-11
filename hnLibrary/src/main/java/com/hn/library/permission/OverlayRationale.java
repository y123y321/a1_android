package com.hn.library.permission;

import android.content.Context;
import android.content.DialogInterface;

import com.hn.library.R;
import com.hn.library.dialog.AlertDialog;
import com.hn.library.dialog.CommDialog;
import com.hn.library.utils.HnUiUtils;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;

/**
 */

public class OverlayRationale implements Rationale<Void> {
    private HnCheckPermissionUtil.OnCheckPermissionListener mListener;

    public OverlayRationale(HnCheckPermissionUtil.OnCheckPermissionListener mListener) {
        this.mListener = mListener;
    }

    @Override
    public void showRationale(Context context, Void data, final RequestExecutor executor) {

        CommDialog.newInstance(context).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {
                if (mListener != null) mListener.rationale(false);
                executor.cancel();
            }

            @Override
            public void rightClick() {
                if (mListener != null) mListener.rationale(true);
                executor.execute();
            }
        }).setCanceledOnOutside(false)
                .setContent("开启显示悬浮窗权限").showDialog();

    }
}
