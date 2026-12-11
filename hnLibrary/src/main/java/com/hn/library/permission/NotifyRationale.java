/*
 * Copyright 2018 Zhenjie Yan
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.hn.library.permission;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

import com.hn.library.R;
import com.hn.library.dialog.CommDialog;
import com.hn.library.utils.HnUiUtils;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;

/**
 */
public class NotifyRationale implements Rationale<Void> {
    private boolean isShowDialog = false;
    private HnCheckPermissionUtil.OnCheckPermissionListener mListener;


    public NotifyRationale(boolean isShowDialog, HnCheckPermissionUtil.OnCheckPermissionListener mListener) {
        this.isShowDialog = isShowDialog;
        this.mListener=mListener;
    }

    @Override
    public void showRationale(Context context, Void data, final RequestExecutor executor) {
        mListener.rationale(true);
        if (this.isShowDialog) {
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
                    .setContent(HnUiUtils.getString(R.string.message_notification_rationale)).showDialog();
        }


    }
}