package com.yuyin.live.room.dialog.radio;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;


/**
 * 类描述：举报成功
 * Version:  1.0.0
 */
public class HnRoomGuardSuccessDialog extends AppCompatDialogFragment {

    private static HnRoomGuardSuccessDialog sDialog;

    private BaseActivity mActivity;

    private int mGuardLv = 1;

    public static HnRoomGuardSuccessDialog newInstance() {
        if (sDialog == null)
            sDialog = new HnRoomGuardSuccessDialog();
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    public void setGuardLv(int lv) {
        this.mGuardLv = lv;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {


        View view = View.inflate(mActivity, R.layout.dialog_room_guard_success, null);
        ImageView mIvImage = view.findViewById(R.id.mIvImage);
        switch (mGuardLv) {
            case 1:
                mIvImage.setImageResource(R.drawable.icon_guard_success_lv1);
                break;
            case 2:
                mIvImage.setImageResource(R.drawable.icon_guard_success_lv2);
                break;
            case 3:
                mIvImage.setImageResource(R.drawable.icon_guard_success_lv3);
                break;
        }
        mIvImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialogDismiss();
            }
        });

        Dialog dialog = new Dialog(mActivity, R.style.PXDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (mActivity.getWindowManager().getDefaultDisplay().getHeight());
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "guardSuccess");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}
