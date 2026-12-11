package com.yuyin.live.ui.account.dailog;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.yuyin.live.R;


/**
 * 类描述：充值选择
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRechargeSelectTypeDialog extends AppCompatDialogFragment implements View.OnClickListener {

    private Activity mActivity;
    private static HnRechargeSelectTypeDialog dialog;

    private String mRechargeId;

    public static HnRechargeSelectTypeDialog newInstance(String rechargeId) {
        dialog = new HnRechargeSelectTypeDialog();
        Bundle bundle = new Bundle();
        bundle.putString("rechargeId", rechargeId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mRechargeId = getArguments().getString("rechargeId");


        View view = View.inflate(mActivity, R.layout.dialog_recharge, null);
        view.findViewById(R.id.mRlAli).setOnClickListener(this);
        view.findViewById(R.id.mRlWx).setOnClickListener(this);

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }


    public HnRechargeSelectTypeDialog setOnSelectListener(OnSelectListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnSelectListener listener;

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mRlAli:
                if(listener!=null)listener.onClick(true);
                break;
            case R.id.mRlWx:
                if(listener!=null)listener.onClick(false);
                break;

        }

        dismiss();

    }



    public interface OnSelectListener {
        void onClick(boolean isAli);
    }



    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "recharge");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }




}
