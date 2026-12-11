package com.yuyin.live.ui.account.dailog;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;

/**
 * 类描述：提现手续费确认
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnWithdrawChargeDialog extends DialogFragment implements View.OnClickListener {

    private BaseActivity mActivity;

    private TextView mTvCharge;
    private TextView mTvHintContent;

    public static HnWithdrawChargeDialog getInstance(String charge, String hint) {
        HnWithdrawChargeDialog dialog = new HnWithdrawChargeDialog();
        Bundle bundle = new Bundle();
        bundle.putString("charge", charge);
        bundle.putString("hint", hint);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = View.inflate(mActivity, R.layout.dialog_with_draw_charge, null);
        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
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

        mTvCharge = (TextView) view.findViewById(R.id.mTvCharge);
        mTvHintContent = (TextView) view.findViewById(R.id.mTvHintContent);
        mTvCharge.setText("本次提现手续费¥" + getArguments().getString("charge"));
        mTvHintContent.setText("手续费说明：" + getArguments().getString("hint"));
        view.findViewById(R.id.mTvLeft).setOnClickListener(this);
        view.findViewById(R.id.mTvRight).setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvLeft:
                break;
            case R.id.mTvRight:
                if(listener!=null)listener.sureClick();
                break;
        }
        dismiss();
    }

    private DialogClickListener listener;

    public HnWithdrawChargeDialog setOnDialogCLickListener(DialogClickListener listener) {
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
            super.show(manager, "serviceCharge");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }



}

