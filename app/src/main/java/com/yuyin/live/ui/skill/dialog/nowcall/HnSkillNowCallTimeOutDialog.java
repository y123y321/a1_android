package com.yuyin.live.ui.skill.dialog.nowcall;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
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
 * 超时未选择
 * Version:  1.0.0
 */

public class HnSkillNowCallTimeOutDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static HnSkillNowCallTimeOutDialog dialog;

    public static HnSkillNowCallTimeOutDialog newInstance(String content) {
        dialog = new HnSkillNowCallTimeOutDialog();
        Bundle bundle = new Bundle();
        bundle.putString("content",content);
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
        String content = getArguments().getString("content");
        View view = View.inflate(mActivity, R.layout.dialog_skill_new_call_time_out, null);
        view.findViewById(R.id.mTvSure).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        TextView tvContent = view.findViewById(R.id.tv1);
        if (!TextUtils.isEmpty(content)){
            tvContent.setText(content);
        }else {
            tvContent.setText("超时未选择");
        }
        return initDialog(view);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderUnSelect");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (onTimeOutListener != null){
            onTimeOutListener.timeOut();
        }
    }

    public interface OnTimeOutListener{
        void timeOut();
    }
    private OnTimeOutListener onTimeOutListener;
    public HnSkillNowCallTimeOutDialog setOnTimeOutListener(OnTimeOutListener onTimeOutListener) {
        this.onTimeOutListener = onTimeOutListener;
        return this;
    }
}
