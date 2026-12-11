package com.yuyin.live.room.dialog.team;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;


/**
 * 类描述：修改房间标签
 * Version:  1.0.0
 */
public class HnRoomTeamDogfallDialog extends AppCompatDialogFragment {

    private static HnRoomTeamDogfallDialog sDialog;


    private BaseActivity mActivity;


    public static HnRoomTeamDogfallDialog newInstance() {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnRoomTeamDogfallDialog();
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
        View view = View.inflate(mActivity, R.layout.dialog_room_team_dogfall, null);
        view.findViewById(R.id.mIvClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialogDismiss();
            }
        });

        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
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
    public void dismiss() {
        super.dismiss();
        sDialog = null;
    }

    public void  showDialog(FragmentManager manager, String tag){
        if(isAdded()){
            dialogDismiss();
        }
        show(manager,tag);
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
