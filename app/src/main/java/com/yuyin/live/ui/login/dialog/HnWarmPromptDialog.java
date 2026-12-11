package com.yuyin.live.ui.login.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.utils.HnDimenUtil;
import com.yuyin.live.R;


/**
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnWarmPromptDialog extends AppCompatDialogFragment implements View.OnClickListener, DialogInterface.OnKeyListener {

    private Activity mActivity;
    private static HnWarmPromptDialog dialog;


    public static HnWarmPromptDialog newInstance() {
        dialog = new HnWarmPromptDialog();
        dialog.setCancelable(false);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {


        View view = View.inflate(mActivity, R.layout.tx_dialog_warm_prompt, null);
        view.findViewById(R.id.mTvAgree).setOnClickListener(this);
        view.findViewById(R.id.mTvNoAgree).setOnClickListener(this);
        view.findViewById(R.id.mIvFinish).setOnClickListener(this);


        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = window.getAttributes();
        params.width = HnDimenUtil.dp2px(mActivity, 279);
        window.setAttributes(params);
        dialog.setOnKeyListener(this);
        return dialog;
    }


    public HnWarmPromptDialog setOnClickDialogListener(OnClickDialogListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnClickDialogListener listener;

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvAgree:
                if (listener != null) listener.sureClick();
                break;
            case R.id.mTvNoAgree:
            case R.id.mIvFinish:
                if (listener != null) listener.cancelClick();
                break;

        }
        dismissAllowingStateLoss();
    }


    public interface OnClickDialogListener {
        void sureClick();

        void cancelClick();
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "warmPromptDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == KeyEvent.KEYCODE_BACK) {
            return true;
        }
        return false;
    }

}
