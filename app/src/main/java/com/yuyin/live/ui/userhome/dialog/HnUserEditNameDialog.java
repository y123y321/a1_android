package com.yuyin.live.ui.userhome.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEditBiz;


public class HnUserEditNameDialog extends DialogFragment implements BaseRequestStateListener {

    private static final int MAX_COUNT = 8;
    private BaseActivity mActivity;
    private HnEditBiz mEditBiz;

    public static HnUserEditNameDialog newInstance(String name) {
        HnUserEditNameDialog dialog = new HnUserEditNameDialog();
        Bundle bundle = new Bundle();
        bundle.putString("name",name);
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
        mEditBiz = new HnEditBiz(mActivity);
        mEditBiz.setListener(this);

        View rootView = View.inflate(mActivity, R.layout.dialog_edit_user_name, null);
        TextView mTvNum = rootView.findViewById(R.id.mTvNum);
        EditText mEdSign = rootView.findViewById(R.id.mEdSign);
        mEdSign.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                return (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER);
            }
        });
        if (getArguments() != null){
            if (!TextUtils.isEmpty(getArguments().getString("name",""))){
                mEdSign.setText(getArguments().getString("name",""));
            }
        }

        rootView.findViewById(R.id.ivCancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        rootView.findViewById(R.id.tvSave).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mEdSign != null){
                    saveMessage(mEdSign,mEdSign.getText().toString());
                }
            }
        });

        mTvNum.setText(mEdSign.getText().toString().length() + "/" + MAX_COUNT);
        initEditListener(mEdSign,mTvNum);

        return initDialog(rootView);
    }

    private void saveMessage(EditText mEdSign, String content) {
        if (mEdSign == null || mActivity == null || mEditBiz == null) return;
        if (TextUtils.isEmpty(content)){
            HnToastUtils.showBottomToast("请输入您的昵称");
            return;
        }
        HnUtils.hideSoftInputFrom(mEdSign, mActivity);
        dismissAllowingStateLoss();
        mEditBiz.editUserName(content);
    }

    private void initEditListener(EditText mEdSign, TextView mTvNum) {
        if (mEdSign == null || mTvNum == null) return;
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
                if (mTvNum != null){
                    if (temp.length() <= MAX_COUNT){
                        mTvNum.setText(temp.length() + "/" + MAX_COUNT);
                    }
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
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        params.height = HnUtils.dip2px(mActivity,278.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "editNameDialog");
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
        if (mActivity == null || mActivity.isFinishing() || mEditBiz == null) return;
        if (HnEditBiz.EditName.equals(type)){
            HnToastUtils.showBottomToast("保存成功！");
            if (onSaveNameListener != null){
                onSaveNameListener.onSaveName(response);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mEditBiz == null) return;
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }

    public interface OnSaveNameListener{
        void onSaveName(String name);
    }
    private OnSaveNameListener onSaveNameListener;

    public HnUserEditNameDialog setOnSaveNameListener(OnSaveNameListener onSaveNameListener) {
        this.onSaveNameListener = onSaveNameListener;
        return this;
    }
}
