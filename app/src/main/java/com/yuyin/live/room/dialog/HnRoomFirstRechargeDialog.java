package com.yuyin.live.room.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;

import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * Version:  1.0.0
 * <p>
 * 房间内提示首次充值
 */
public class HnRoomFirstRechargeDialog extends AppCompatDialogFragment {

    private static HnRoomFirstRechargeDialog sDialog;
    private BaseActivity mActivity;
    private String mUrl;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomFirstRechargeDialog newInstance(String url) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnRoomFirstRechargeDialog();
        args.putString("url", url);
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
        mUrl = getArguments().getString("url");

        View view = View.inflate(mActivity, R.layout.dialog_room_first_recharge, null);
        mUnbinder=ButterKnife.bind(this, view);


        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.86);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.9);
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismiss();
            sDialog = null;
        }
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "firstRecharge");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }



    @OnClick({R.id.mTvCancel, R.id.mTvGo})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                break;
            case R.id.mTvGo:
                HnWebActivity.luncher(getActivity(), HnUiUtils.getString(R.string.app_name), mUrl, HnWebActivity.Activity);
                break;
        }
        dialogDismiss();
    }
}
