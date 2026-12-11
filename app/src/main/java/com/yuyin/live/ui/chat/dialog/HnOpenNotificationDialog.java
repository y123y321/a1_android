package com.yuyin.live.ui.chat.dialog;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;

/**
 * 类描述：开启通知设置提示
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnOpenNotificationDialog extends DialogFragment implements View.OnClickListener {

    private BaseActivity mActivity;


    public static HnOpenNotificationDialog getInstance() {
        HnOpenNotificationDialog dialog = new HnOpenNotificationDialog();
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = View.inflate(mActivity, R.layout.dialog_open_notification, null);


        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        //初始化组件
        initView(view);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8f);
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void initView(View view) {

        view.findViewById(R.id.mTvOpen).setOnClickListener(this);
        view.findViewById(R.id.mIvClose).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mIvClose:
                dismissAllowingStateLoss();
                break;
            case R.id.mTvOpen:
                if (listener != null) listener.sureClick();
                dismissAllowingStateLoss();
                break;

        }
    }

    private DialogClickListener listener;

    public HnOpenNotificationDialog setOnDialogCLickListener(DialogClickListener listener) {
        this.listener = listener;
        return this;
    }

    public interface DialogClickListener {
        void sureClick();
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

