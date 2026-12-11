package com.hn.library.permission;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;

import com.hn.library.R;
import com.hn.library.dialog.AlertDialog;
import com.hn.library.dialog.CommDialog;
import com.hn.library.utils.HnUiUtils;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.runtime.Permission;

import java.util.List;

/**
 */

public class RuntimeRationale implements Rationale<List<String>> {

    @Override
    public void showRationale(Context context, List<String> permissions, final RequestExecutor executor) {
        List<String> permissionNames = Permission.transformText(context, permissions);
        String message = context.getString(R.string.message_permission_rationale,
                TextUtils.join("\n", permissionNames));
        CommDialog.newInstance(context).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {
                executor.cancel();
            }

            @Override
            public void rightClick() {
                executor.execute();
            }
        }).setCanceledOnOutside(false)
                .setContent(message).showDialog();
    }
}
