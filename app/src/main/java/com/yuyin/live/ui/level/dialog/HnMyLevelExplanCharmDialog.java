package com.yuyin.live.ui.level.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;

public class HnMyLevelExplanCharmDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private static HnMyLevelExplanCharmDialog sDialog;

    public static HnMyLevelExplanCharmDialog newInstance(String text) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnMyLevelExplanCharmDialog();
        }
        args.putString("text",text);
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = View.inflate(mActivity, R.layout.dialog_my_level_explan_charm, null);
        view.findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });

        ((TextView) view.findViewById(R.id.tvContent)).setText(getArguments().getString("text",""));

        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = HnUtils.dip2px(mActivity,280);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.5);
        alertWindow.setAttributes(params);

        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "asdasd");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

}
