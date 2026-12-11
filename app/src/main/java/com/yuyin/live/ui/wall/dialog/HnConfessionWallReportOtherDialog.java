package com.yuyin.live.ui.wall.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnWallBiz;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：主页面
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnConfessionWallReportOtherDialog extends DialogFragment implements View.OnClickListener, BaseRequestStateListener {

    private BaseActivity mActivity;

    private SuperTextView tvSure;
    private TextView mTvNum;
    private EditText mEtContent;
    private String mPostId;
    private HnWallBiz mWallBiz;
    public static HnConfessionWallReportOtherDialog getInstance(String postId) {
        HnConfessionWallReportOtherDialog dialog = new HnConfessionWallReportOtherDialog();
        Bundle bundle = new Bundle();
        bundle.putString("postId", postId);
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
        mWallBiz = new HnWallBiz(mActivity);
        mWallBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_report_wall_other, null);
        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        //初始化组件
        initView(view);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.9f);
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void initView(View view) {

        mPostId = getArguments().getString("postId");
        tvSure = view.findViewById(R.id.tv_ok);
        mTvNum = view.findViewById(R.id.mTvNum);
        tvSure.setOnClickListener(this);
        mEtContent = view.findViewById(R.id.mEtContent);
        view.findViewById(R.id.mIvClose).setOnClickListener(this);
        mEtContent.addTextChangedListener(mTextWatcher);
    }

    TextWatcher mTextWatcher = new TextWatcher() {
        private CharSequence temp;
        private int editStart;
        private int editEnd;

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            temp = s;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //TextView.setText(s);//将输入的内容实时显示
        }

        @Override
        public void afterTextChanged(Editable s) {
            editStart = mEtContent.getSelectionStart();
            editEnd = mEtContent.getSelectionEnd();
            if (temp.length() <= 100) {
                mTvNum.setText(temp.length() + "/" + 100);
            }
            if (temp.length() > 100) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEtContent.setText(s);
                    mEtContent.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
            if(temp.length()==0){
                tvSure.setSolid(ContextCompat.getColor(mActivity,R.color.comm_bg_ddd));
            }else {
                tvSure.setSolid(ContextCompat.getColor(mActivity,R.color.main_color_theme));
            }
        }
    };

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mEtContent!=null){
            mEtContent.addTextChangedListener(null);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mIvClose:
                dismiss();
                break;
            case R.id.tv_ok:
                if (TextUtils.isEmpty(mPostId)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.report_success));
                    dismiss();
                } else if (TextUtils.isEmpty(mEtContent.getText().toString())
                        || TextUtils.isEmpty(mEtContent.getText().toString().trim())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.input_report_content));
                } else {
                    if(tvSure!=null)tvSure.setEnabled(false);
                    mWallBiz.report(mEtContent.getText().toString().trim(),mPostId);
                }
                break;
        }
    }

    private DialogClickListener listener;

    public HnConfessionWallReportOtherDialog setOnDialogCLickListener(DialogClickListener listener) {
        this.listener = listener;
        return this;
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mWallBiz == null) return;
        if (mWallBiz.WallReport.equals(type)) {
            if(tvSure!=null)tvSure.setEnabled(true);
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.report_success));
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mWallBiz == null) return;
        if(tvSure!=null)tvSure.setEnabled(true);
        HnToastUtils.showToastShort(msg);
    }

    public interface DialogClickListener {
        void sureClick(String content, boolean success);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "wallOtherReport");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }



}

