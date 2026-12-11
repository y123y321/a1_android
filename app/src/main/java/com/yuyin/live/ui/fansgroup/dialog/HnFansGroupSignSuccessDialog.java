package com.yuyin.live.ui.fansgroup.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.bumptech.glide.Glide;
import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;


/**
 * 粉丝团签到成功
 */
public class HnFansGroupSignSuccessDialog extends AppCompatDialogFragment {

    private static HnFansGroupSignSuccessDialog sDialog;
    private BaseActivity mActivity;

    public static HnFansGroupSignSuccessDialog newInstance(String giftLogo, String giftName, String giftNum) {
        Bundle args = new Bundle();
        if (sDialog == null) {
            sDialog = new HnFansGroupSignSuccessDialog();
        }
        args.putString("giftLogo", giftLogo);
        args.putString("giftName", giftName);
        args.putString("giftNum", giftNum);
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
        View view = View.inflate(mActivity, R.layout.dialog_fans_group_sign_success, null);
        if (getArguments() != null) {
            Glide.with(mActivity)
                    .load(getArguments().getString("giftLogo", ""))
                    .into((ImageView) view.findViewById(R.id.ivGiftLogo));
            ((TextView) view.findViewById(R.id.tvGiftNum)).setText(
                    getArguments().getString("giftName", "") + "*" + getArguments().getString("giftNum", "")
            );
        }
        return initDialog(view);
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXTransDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = HnUtils.dip2px(mActivity, 148.0f);
        params.height = HnUtils.dip2px(mActivity, 148.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "signFansGroupDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        if (getFragmentManager() != null) {
            super.onDismiss(dialog);
            if (listener != null) {
                listener.dismiss();
            }
        }
    }

    private OnDismissListener listener;

    public void setListener(OnDismissListener listener) {
        this.listener = listener;
    }

    public interface OnDismissListener {
        void dismiss();
    }

}
