package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 确认订单弹窗
 */
public class HnSkillSureOrderHintDialog extends AppCompatDialogFragment {

    private static HnSkillSureOrderHintDialog sDialog;
    @BindView(R.id.mTvContent)
    TextView mTvContent;
    private BaseActivity mActivity;
    private Unbinder mUnbinder;
    private String mOrderId;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnSkillSureOrderHintDialog newInstance(String orderId, int text) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnSkillSureOrderHintDialog();
        args.putString("orderId", orderId);
        args.putInt("text", text);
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

        mOrderId = getArguments().getString("orderId");
        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order_hint, null);
        mUnbinder = ButterKnife.bind(this, view);
        mTvContent.setText(getArguments().getInt("text",0));

        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "sureOrderHint");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @OnClick({R.id.mTvCancel, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                break;
            case R.id.mTvSure:
                if (listener != null) listener.sureClick(mOrderId);
                break;
        }
        dialogDismiss();
    }

    public HnSkillSureOrderHintDialog setOnSureClickListener(OnSureClickListener listener) {
        this.listener = listener;
        return this;
    }

    private OnSureClickListener listener;

    public interface OnSureClickListener {
        void sureClick(String orderId);
    }
}
