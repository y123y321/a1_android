package com.yuyin.live.room.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnEditText;
import com.yuyin.live.R;


/**
 */
public class HnEditChatPwdDialog extends AppCompatDialogFragment implements View.OnClickListener, DialogInterface.OnKeyListener {

    private static HnEditChatPwdDialog sDialog;

    private Activity mActivity;
    private HnEditText mEtTitle;

    public static HnEditChatPwdDialog newInstance() {

        if (sDialog == null)
            sDialog = new HnEditChatPwdDialog();
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = View.inflate(mActivity, R.layout.dialog_edit_chat_pwd, null);

        mEtTitle = view.findViewById(R.id.mEtTitle);
        view.findViewById(R.id.mTvSure).setOnClickListener(this);
        view.findViewById(R.id.mTvCancel).setOnClickListener(this);

        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        alertWindow.setAttributes(params);
        dialog.setOnKeyListener(this);
        return dialog;
    }

    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.mTvSure:
                if (TextUtils.isEmpty(mEtTitle.getText().toString().trim())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_room_pwd));
                    return;
                } else {
                    HnUtils.hideSoftInputFrom(mEtTitle, mActivity);
                    if (mListener != null) mListener.onSure(mEtTitle.getText().toString().trim());
                    dialogDismiss();
                }
                break;
            case R.id.mTvCancel:
                if (mListener != null) mListener.onCancle();
                dialogDismiss();
                break;
        }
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
    public void onDestroyView() {
        super.onDestroyView();
    }

    private OnSureListener mListener;

    public interface OnSureListener {
        void onSure(String password);

        void onCancle();
    }

    public HnEditChatPwdDialog setOnSureListener(OnSureListener listener) {
        this.mListener = listener;
        return sDialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    @Override
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == KeyEvent.KEYCODE_BACK) {
            return true;
        }
        return false;
    }
}
