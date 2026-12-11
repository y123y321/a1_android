package com.yuyin.live.ui.fansgroup.dialog;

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
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnFansGroupBiz;


/**
 * 创建粉丝团
 */
public class HnFansGroupCreateDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static final int MAX_COUNT = 4;
    private static HnFansGroupCreateDialog sDialog;
    private BaseActivity mActivity;
    private HnFansGroupBiz mFansBiz;

    public static HnFansGroupCreateDialog newInstance() {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnFansGroupCreateDialog();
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
        mFansBiz = new HnFansGroupBiz(mActivity);
        mFansBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_fans_group_create, null);
        view.findViewById(R.id.ivCancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        EditText mEdSign = view.findViewById(R.id.mEdSign);
        TextView mTvNum = view.findViewById(R.id.mTvNum);

        mTvNum.setText("0/" + MAX_COUNT);
        initEditListener(mEdSign,mTvNum);

        view.findViewById(R.id.tvSave).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mEdSign != null){
                    saveMessage(mEdSign,mEdSign.getText().toString());
                }
            }
        });
        return initDialog(view);
    }

    private void saveMessage(EditText mEdSign, String content) {
        if (mEdSign == null || mActivity == null || mFansBiz == null) return;
//        if (TextUtils.isEmpty(content)){
//            HnToastUtils.showBottomToast("请输入粉丝团名");
//            return;
//        }
        HnUtils.hideSoftInputFrom(mEdSign, mActivity);
        dismissAllowingStateLoss();
        mFansBiz.setFansGroupName(content);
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
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = HnUtils.dip2px(mActivity,278.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "createFansGroupDialog");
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
        if (mActivity == null || mActivity.isFinishing() || mFansBiz == null){
            return;
        }
        if (mFansBiz.FansGroupSetName.equals(type)){
            HnToastUtils.showBottomToast("设置成功！");
            if (onFansNameSetListener != null){
                onFansNameSetListener.onSet(response);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mFansBiz == null){
            return;
        }
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }

    private OnFansNameSetListener onFansNameSetListener;
    public HnFansGroupCreateDialog setOnFansNameSetListener(OnFansNameSetListener onFansNameSetListener) {
        this.onFansNameSetListener = onFansNameSetListener;
        return this;
    }
    public interface OnFansNameSetListener{
        void onSet(String name);
    }
}
