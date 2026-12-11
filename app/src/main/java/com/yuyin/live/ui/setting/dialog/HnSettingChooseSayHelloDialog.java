package com.yuyin.live.ui.setting.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;


/**
 * 首页玩柚底部弹窗
 */

public class HnSettingChooseSayHelloDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static HnSettingChooseSayHelloDialog dialog;

    public static HnSettingChooseSayHelloDialog newInstance() {
        dialog = new HnSettingChooseSayHelloDialog();
        Bundle bundle = new Bundle();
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
        View view = View.inflate(mActivity, R.layout.dialog_bottom_setting_choose_say_hello, null);
        TextView tvText = view.findViewById(R.id.tvText);
        TextView tvSound = view.findViewById(R.id.tvSound);
        view.findViewById(R.id.tvCancel).setOnClickListener(v -> dismissAllowingStateLoss());
        tvText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (onSelectListener != null){
                    onSelectListener.onText();
                }
            }
        });

        tvSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (onSelectListener != null){
                    onSelectListener.onSound();
                }
            }
        });

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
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

    public interface OnSelectListener{
        void onText();
        void onSound();
    }
    private OnSelectListener onSelectListener;
    public HnSettingChooseSayHelloDialog setOnSelectListener(OnSelectListener onSelectListener) {
        this.onSelectListener = onSelectListener;
        return this;
    }
}