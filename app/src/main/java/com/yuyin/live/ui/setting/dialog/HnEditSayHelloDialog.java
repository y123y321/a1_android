package com.yuyin.live.ui.setting.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEditBiz;
import com.hn.library.ext.ExtKt;

public class HnEditSayHelloDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static final int MAX_COUNT = 20;
    private static HnEditSayHelloDialog sDialog;
    private BaseActivity mActivity;

    private HnEditBiz mEditBiz;

    public static HnEditSayHelloDialog newInstance() {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnEditSayHelloDialog();
        }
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
        mEditBiz = new HnEditBiz(mActivity);
        mEditBiz.setListener(this);

        View view = View.inflate(mActivity, R.layout.dialog_edit_say_hello, null);
        ImageView ivClose = view.findViewById(R.id.ivClose);
        TextView tvComplete = view.findViewById(R.id.tvComplete);
        TextView mTvNum = view.findViewById(R.id.mTvNum);
        EditText mEdSign = view.findViewById(R.id.mEdSign);

        mTvNum.setText(mEdSign.getText().toString().length() + "/" + MAX_COUNT);
        mEdSign.addTextChangedListener(new TextWatcher() {
            private CharSequence temp;
            private int editStart = 0;
            private int editEnd = 0;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { temp = s; }
            @Override
            public void afterTextChanged(Editable s) {
                editStart = mEdSign.getSelectionStart();
                editEnd = mEdSign.getSelectionEnd();
                if (temp.length() <= MAX_COUNT){
                    mTvNum.setText(temp.length() + "/" + MAX_COUNT);
                }
                if (temp.length() > MAX_COUNT) {
                    try {
                        s.delete(editStart - 1, editEnd);
                        int tempSelection = editStart;
                        mEdSign.setText(s);
                        mEdSign.setSelection(tempSelection);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        if (ivClose != null) {
            ExtKt.onClick(ivClose,1000,imageView -> {
                dismissAllowingStateLoss();
                return null;
            });
        }
        if (tvComplete != null){
            ExtKt.onClick(tvComplete,1000,textView -> {
                saveMessage(mEdSign,mEdSign.getText().toString());
                return null;
            });
        }
        return initDialog(view);
    }

    private void saveMessage(EditText mEdSign, String content) {
        if (mEdSign == null || mActivity == null || mEditBiz == null) return;
        HnUtils.hideSoftInputFrom(mEdSign, mActivity);
        if (onEditSayHelloDismissListener != null){
            onEditSayHelloDismissListener.onDismiss(content);
        }
        dismissAllowingStateLoss();
//        mEditBiz.editUserSayHiContent(content.trim());
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width =  (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.5);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "editSayHello");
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
        if (mActivity == null || mActivity.isFinishing()) return;
        if (mEditBiz.EditSayHiContent.equals(type)) {
            mActivity.setTipDialog(HnUiUtils.getString(R.string.save_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> {


            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showCenterToast(msg);
        }
    }

    public HnEditSayHelloDialog setOnEditSayHelloDismissListener(OnEditSayHelloDismissListener onEditSayHelloDismissListener) {
        this.onEditSayHelloDismissListener = onEditSayHelloDismissListener;
        return this;
    }
    public OnEditSayHelloDismissListener onEditSayHelloDismissListener;
    public interface OnEditSayHelloDismissListener{
        void onDismiss(String content);
    }

}