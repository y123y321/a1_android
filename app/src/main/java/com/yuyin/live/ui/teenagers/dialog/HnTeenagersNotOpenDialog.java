package com.yuyin.live.ui.teenagers.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.teenagers.activity.HnTeenagersNotOpenHintActivity;

/**
 * 类描述：青少年模式未开启
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnTeenagersNotOpenDialog extends DialogFragment implements View.OnClickListener {

    private BaseActivity mActivity;


    public static HnTeenagersNotOpenDialog getInstance() {
        HnTeenagersNotOpenDialog dialog = new HnTeenagersNotOpenDialog();
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = View.inflate(mActivity, R.layout.dialog_teenagers_not_open, null);


        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        //初始化组件
        initView(view);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.78f);
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void initView(View view) {
        ((TextView) view.findViewById(R.id.tvTeenagersGuide)).setText(getString(R.string.teenagers_guide_tips, HnAppConfigUtil.getAppName()));

        view.findViewById(R.id.mTvKnow).setOnClickListener(this);
        view.findViewById(R.id.mTvGoto).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvKnow:
                break;
            case R.id.mTvGoto:
                HnTeenagersNotOpenHintActivity.luncher(getActivity(), true);
                break;
        }
        dismissAllowingStateLoss();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (listener != null)
            listener.onDismiss();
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

    private OnDismissListener listener;

    public HnTeenagersNotOpenDialog setOnDismissListener(OnDismissListener listener) {
        this.listener = listener;
        return this;
    }

    public interface OnDismissListener {
        void onDismiss();
    }
}

