package com.yuyin.live.ui.account.dailog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnDimenUtil;
import com.yuyin.live.R;

/**
 * 提现有hint
 */
public class HnWithdrawHintDialog extends DialogFragment {

    private BaseActivity mActivity;

    public static HnWithdrawHintDialog newInstance(String month_limit_notice, String service_charge) {
        HnWithdrawHintDialog dialog = new HnWithdrawHintDialog();
        Bundle bundle = new Bundle();
        bundle.putString("month_limit_notice",month_limit_notice);
        bundle.putString("service_charge",service_charge);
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
        View rootView = View.inflate(mActivity, R.layout.dialog_with_draw_hint, null);
        if (getArguments() == null){
            dismissAllowingStateLoss();
        }else {
            String month_limit_notice = getArguments().getString("month_limit_notice","");
            String service_charge = getArguments().getString("service_charge","");
            rootView.findViewById(R.id.mTvRight).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissAllowingStateLoss();
                    if (onWithDrawListener != null){
                        onWithDrawListener.withDraw();
                    }
                }
            });
            rootView.findViewById(R.id.mTvLeft).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissAllowingStateLoss();
                }
            });
            ((TextView)rootView.findViewById(R.id.tvHint)).setText(month_limit_notice);
            ((TextView)rootView.findViewById(R.id.tvHintMoney)).setText("本次提现手续费￥" + service_charge);
        }
        return initDialog(rootView);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = HnDimenUtil.dp2px(mActivity, 295);
//        params.height = (mActivity.getWindowManager().getDefaultDisplay().getHeight());
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            setCancelable(false);
            super.show(manager, "withDrawHintDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    private OnWithDrawListener onWithDrawListener;
    public HnWithdrawHintDialog setOnWithDrawListener(OnWithDrawListener onWithDrawListener) {
        this.onWithDrawListener = onWithDrawListener;
        return this;
    }
    public interface OnWithDrawListener{
        void withDraw();
    }
}
