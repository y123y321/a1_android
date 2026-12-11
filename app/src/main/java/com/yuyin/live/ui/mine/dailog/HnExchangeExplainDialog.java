package com.yuyin.live.ui.mine.dailog;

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
 * 兑换说明
 */
public class HnExchangeExplainDialog extends DialogFragment {

    private BaseActivity mActivity;
    private static HnExchangeExplainDialog dialog;

    public static HnExchangeExplainDialog newInstance(String exchangeRule) {
        dialog = new HnExchangeExplainDialog();
        Bundle b = new Bundle();
        b.putString("data", exchangeRule);
        dialog.setArguments(b);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View rootView = View.inflate(mActivity, R.layout.dialog_exchange_explain, null);
        TextView mTvContent = rootView.findViewById(R.id.mTvContent);
        Bundle b = getArguments();
        mTvContent.setText(b.getString("data"));


        rootView.findViewById(R.id.mIvFinish).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });


        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(rootView);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = HnDimenUtil.dp2px(mActivity, 280);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            //setCancelable(false);
            super.show(manager, "exchangeExplainDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }


//    @Override
//    public boolean isCancelable() {
//        return false;
//    }
}
