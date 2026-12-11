package com.yuyin.live.ui.community.dialog;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.reslibrarytwo.model.BaseResponseModel;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.yuyin.live.R;
import com.lzy.okgo.OkGo;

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

public class HnCommunityReportDialog extends DialogFragment implements View.OnClickListener {

    private BaseActivity mActivity;

    private TextView tvCancle;
    private TextView tvSure;
    private HnEditText mEtContent;
    private String mPostId;

    public static HnCommunityReportDialog getInstance(String postId) {
        HnCommunityReportDialog dialog = new HnCommunityReportDialog();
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

        View view = View.inflate(mActivity, R.layout.dialog_report_user_layout, null);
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
        tvCancle = (TextView) view.findViewById(R.id.tv_cancle);
        tvCancle.setOnClickListener(this);
        tvSure = (TextView) view.findViewById(R.id.tv_ok);
        tvSure.setOnClickListener(this);
        mEtContent = (HnEditText) view.findViewById(R.id.mEtContent);
        view.findViewById(R.id.mIvClose).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_cancle:
            case R.id.mIvClose:
                dismiss();
                break;
            case R.id.tv_ok:
                if (TextUtils.isEmpty(mPostId)) {
                    if (listener != null) listener.sureClick("举报已受理，请等待官方处理", true);
                    dismiss();
                } else if (TextUtils.isEmpty(mEtContent.getText().toString())
                        || TextUtils.isEmpty(mEtContent.getText().toString().trim())) {
                    if (listener != null)
                        listener.sureClick(HnUiUtils.getString(R.string.input_report_content), false);
                } else {
                    addCommunityReport(mEtContent.getText().toString().trim());
                }
                break;
        }
    }

    private DialogClickListener listener;

    public HnCommunityReportDialog setOnDialogCLickListener(DialogClickListener listener) {
        this.listener = listener;
        return this;
    }

    public interface DialogClickListener {
        void sureClick(String content, boolean success);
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


    /**
     * 动态举报
     */
    private synchronized void addCommunityReport(String content) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", mPostId);
        param.put("report_content", content);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_REPORT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        if (listener != null) listener.sureClick("举报已受理，请等待官方处理", true);
                        if (isAdded()) dismiss();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        if (listener != null) listener.sureClick(msg, false);
                        if (isAdded()) dismiss();
                    }
                });

    }

}

