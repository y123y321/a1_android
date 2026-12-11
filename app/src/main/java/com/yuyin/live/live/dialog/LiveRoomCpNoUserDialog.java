package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;


/**
 * 直播间没有cp弹窗
 */

public class LiveRoomCpNoUserDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static LiveRoomCpNoUserDialog dialog;

    public static LiveRoomCpNoUserDialog newInstance() {
        if (dialog == null){
            dialog = new LiveRoomCpNoUserDialog();
        }
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_live_room_cp_no_user, null);
        return initDialog(view);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) HnUtils.dp2px(mActivity.getResources(),286);
        window.setAttributes(params);
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}