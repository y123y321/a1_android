package com.yuyin.live.room.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnDimenUtil;
import com.yuyin.live.R;



/**
 * 类描述：举报成功
 * Version:  1.0.0
 */
public class HnRoomReportSuccessDialog extends AppCompatDialogFragment {

    private static HnRoomReportSuccessDialog sDialog;

    private BaseActivity mActivity;


    public static HnRoomReportSuccessDialog newInstance() {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnRoomReportSuccessDialog();
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {


        View view = View.inflate(mActivity, R.layout.dialog_room_report_success, null);


        Dialog dialog = new Dialog(mActivity, R.style.PXDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = HnDimenUtil.dp2px(mActivity,160);
        params.height = HnDimenUtil.dp2px(mActivity,136);
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismiss();
            sDialog = null;
        }
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "reportSuccess");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}
