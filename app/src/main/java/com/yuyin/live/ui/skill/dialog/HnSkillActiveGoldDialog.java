package com.yuyin.live.ui.skill.dialog;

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

public class HnSkillActiveGoldDialog extends AppCompatDialogFragment {

    private static HnSkillActiveGoldDialog sDialog;
    private BaseActivity mActivity;

    public static HnSkillActiveGoldDialog newInstance(String level) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnSkillActiveGoldDialog();
        }
        args.putString("level", level);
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
        if (getArguments() == null){
            dismissAllowingStateLoss();
        }
        View view = View.inflate(mActivity, R.layout.dialog_skill_active_gold, null);
        view.findViewById(R.id.tvIKnow).setOnClickListener(v -> dismissAllowingStateLoss());
        ((TextView)view.findViewById(R.id.tv)).setText("目前仅对" + getArguments().getString("level","") + "及以上等级达人开放哦");
        return initDialog(view);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.8);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "activeGoldDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}
