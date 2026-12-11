package com.yuyin.live.ui.gift.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;

/**
 * 礼物弹窗引导
 */
public class HnGiftGuideDialog extends AppCompatDialogFragment  {

    private static HnGiftGuideDialog sDialog;

    private BaseActivity mActivity;

    public static HnGiftGuideDialog newInstance(int[] location, int height) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnGiftGuideDialog();
        }
        args.putIntArray("location",location);
        args.putInt("height",height);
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
        int[] location = getArguments().getIntArray("location");
        int height = getArguments().getInt("height",0);
        if (location == null){
            dismissAllowingStateLoss();
        }
        View view = View.inflate(mActivity, R.layout.dialog_gift_guide, null);
        RelativeLayout rlTop = view.findViewById(R.id.rlTop);
        RelativeLayout rlGuide33 = view.findViewById(R.id.rlGuide33);

        if (rlGuide33 != null){
            rlGuide33.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    LinearLayout.LayoutParams rlTop_param = (LinearLayout.LayoutParams) rlTop.getLayoutParams();
                    if (location != null){
                        rlTop_param.height = height - rlGuide33.getHeight();
                    }
                    rlTop.setLayoutParams(rlTop_param);
                    rlGuide33.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        }

        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });

        Dialog dialog = new Dialog(mActivity, R.style.PXTransDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width =  (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = mActivity.getWindowManager().getDefaultDisplay().getHeight();
        alertWindow.setAttributes(params);

        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "giftGuideDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }
}
