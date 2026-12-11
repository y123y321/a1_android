package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.view.edit.HnSkinTextView;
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
public class HnSkillSureOrderStateDialog extends AppCompatDialogFragment {

    @BindView(R.id.mTvState)
    HnSkinTextView mTvState;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mIvIknow)
    TextView mIvIknow;
    @BindView(R.id.mIvWait)
    TextView mIvWait;
    @BindView(R.id.mIvSure)
    TextView mIvSure;
    private BaseActivity mActivity;
    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnSkillSureOrderStateDialog newInstance(boolean success,String name) {

        Bundle args = new Bundle();
        HnSkillSureOrderStateDialog dialog = new HnSkillSureOrderStateDialog();
        args.putBoolean("success", success);
        args.putString("name", name);
        dialog.setArguments(args);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        boolean mSuccess=getArguments().getBoolean("success",true);
        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order_state, null);
        mUnbinder = ButterKnife.bind(this, view);
        if(mSuccess){
            mTvState.setTopDrawable(R.drawable.icon_skill_sure_order_success);
            mTvState.setText("支付成功");
            mTvHint.setText(String.format("请等待“%1s”联系你呀",getArguments().getString("name")));
            mIvIknow.setVisibility(View.VISIBLE);
            mIvSure.setVisibility(View.GONE);
            mIvWait.setVisibility(View.GONE);
        }else {
            mTvState.setTopDrawable(R.drawable.icon_skill_sure_order_fail);
            mTvState.setText("真的要取消么");
            mTvHint.setText("只差一步了，真的不试试陪伴的感觉嘛");
            mIvIknow.setVisibility(View.GONE);
            mIvSure.setVisibility(View.VISIBLE);
            mIvWait.setVisibility(View.VISIBLE);
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() );
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        dismissAllowingStateLoss();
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
            super.show(manager, "sureOrderState");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    public HnSkillSureOrderStateDialog setOnSureClickListener(OnSureClickListener listener) {
        this.listener = listener;
        return this;
    }

    private OnSureClickListener listener;

    @OnClick({R.id.mIvIknow, R.id.mIvWait, R.id.mIvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvIknow:
                if(listener!=null)listener.sureClick(true);
                break;
            case R.id.mIvWait:
                break;
            case R.id.mIvSure:
                if(listener!=null)listener.sureClick(false);
                break;
        }
        dialogDismiss();
    }

    public interface OnSureClickListener {
        void sureClick(boolean success);
    }
}
