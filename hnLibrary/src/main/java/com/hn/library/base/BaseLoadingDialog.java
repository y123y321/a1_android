package com.hn.library.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;

import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnLoadingDialog;
import com.hn.library.utils.HnUtils;

public class BaseLoadingDialog {

    private static BaseLoadingDialog mLoading;

    private HnLoadingDialog mLoadingDialog;

    public static BaseLoadingDialog getInstance() {
        if (mLoading == null) {
            synchronized (HnUserControl.class) {
                if (mLoading == null) {
                    mLoading = new BaseLoadingDialog();
                }
            }
        }
        return mLoading;
    }

    /**
     * 显示执行进度状态
     */
    public void showDoing(Activity activity, String TAG, DialogInterface.OnCancelListener listener) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            if (mLoadingDialog != null && mLoadingDialog.isShowing()) {
                mLoadingDialog.setOnCancelListener(null);
                mLoadingDialog.dismiss();
            }
            if (mLoadingDialog != null) {
                mLoadingDialog = null;
            }
            mLoadingDialog = HnUtils.progressLoading(activity, TAG, listener);
            mLoadingDialog.show();
        } catch (Exception e) {
            Log.e("", "");
        }

    }

    /**
     * 隐藏加载状态或执行状态
     */
    public void done() {
        if (mLoadingDialog != null && mLoadingDialog.isShowing()) {
            mLoadingDialog.setOnCancelListener(null);
            mLoadingDialog.dismiss();
            mLoadingDialog = null;
        }
    }

}
