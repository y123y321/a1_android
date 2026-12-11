package com.yuyin.live.ui.eggfrenzy.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEggBiz;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：金蛋
 * Version:  1.0.0
 */
public class HnEggSettingDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static HnEggSettingDialog sDialog;
    @BindView(R.id.mIvState)
    ImageView mIvState;


    private BaseActivity mActivity;
    private String  mFlg;
    private HnEggBiz mEggBiz;

    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnEggSettingDialog newInstance( String flg) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnEggSettingDialog();
        args.putString("flg", flg);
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

        mFlg = getArguments().getString("flg");

        mEggBiz = new HnEggBiz(mActivity);
        mEggBiz.setListener(this);

        View view = View.inflate(mActivity, R.layout.dialog_egg_setting, null);
        mUnbinder=ButterKnife.bind(this, view);

        setState();

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.58);
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void setState() {
        if (mIvState == null) return;
        mIvState.setSelected("Y".equals(mFlg) ? true : false);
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
        sDialog = null;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "eggFrenzy");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mEggBiz == null) return;
        if (mEggBiz.UserEggSetAllRoomHint.equals(type)) {
            if ("Y".equals(mFlg)) {
                mFlg = "N";
            } else {
                mFlg = "Y";
            }
            setState();
            if (mListener != null) mListener.success(mFlg);
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mEggBiz == null) return;
        HnToastUtils.showToastShort(msg);
    }


    private OnSettingSuccessListener mListener;


    @OnClick({R.id.mIvClose, R.id.mIvState})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mIvState:
                mEggBiz.setWinningHint("Y".equals(mFlg) ? "N" : "Y");
                break;
        }
    }

    public interface OnSettingSuccessListener {
        void success(String flg);
    }


    public HnEggSettingDialog setOnSettingSuccessListener(OnSettingSuccessListener listener) {
        this.mListener = listener;
        return this;
    }
}
