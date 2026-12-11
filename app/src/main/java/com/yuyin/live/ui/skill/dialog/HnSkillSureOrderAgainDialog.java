package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.control.HnUserControl;
import com.yuyin.live.R;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述 :再次确认支付
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSkillSureOrderAgainDialog extends AppCompatDialogFragment {

    @BindView(R.id.mTvPrice)
    TextView mTvPrice;
    @BindView(R.id.mTvResidue)
    TextView mTvResidue;

    private BaseActivity mActivity;
    private static HnSkillSureOrderAgainDialog dialog;


    public static HnSkillSureOrderAgainDialog newInstance(String needPrice) {
        dialog = new HnSkillSureOrderAgainDialog();
        Bundle bundle = new Bundle();
        bundle.putString("needPrice", needPrice);
        dialog.setArguments(bundle);
        return dialog;
    }

    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();

    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        String mNeedPrice = getArguments().getString("needPrice");

        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order_again, null);
        mUnbinder = ButterKnife.bind(this, view);
        mTvPrice.setText(mNeedPrice);
        try {
            String str1=String.format("当前余额：<font color=\"#FF3737\">%1s", HnUserControl.getInstance().getUserDiamond());
            mTvResidue.setText(Html.fromHtml(str1));
        }catch (Exception e){
            mTvResidue.setText(String.format("银石余额：%1s", HnUserControl.getInstance().getUserDiamond()));
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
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
            super.show(manager, "sureOrderRecharge");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }




    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }


    public HnSkillSureOrderAgainDialog setOnSureClickListener(OnSureClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnSureClickListener listener;


    @OnClick({R.id.mIvClose, R.id.mTvPay})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:

                break;

            case R.id.mTvPay:
                if(listener!=null){
                    listener.sure();
                }

                break;
        }
        dialogDismiss();
    }




    public interface OnSureClickListener {
        void sure();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);

    }






}
