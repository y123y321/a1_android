package com.yuyin.live.ui.account.dailog;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.OnClick;

public class HnWithdrawErrorDialog extends TxBaseDialogFragment {


    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.mTvCancel)
    SuperTextView mTvCancel;
    @BindView(R.id.mTvSure)
    SuperTextView mTvSure;

    public static HnWithdrawErrorDialog newInstance(String content,boolean needTwo) {
        HnWithdrawErrorDialog dialog = new HnWithdrawErrorDialog();
        Bundle bundle = new Bundle();
        bundle.putString("content", content);
        bundle.putBoolean("needTwo", needTwo);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_with_draw_error;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXCenterDialog)
                .setGravity(Gravity.CENTER)
                .setHeight(PARAMS_WrapContent)
                .setWidth(76)
                .setCanCancel(false)
                .setKeyIntercept(true)
                ;
    }

    @Override
    public void initView(View view) {
        String content = getArguments().getString("content");
        boolean needTwo = getArguments().getBoolean("needTwo",false);
        mTvContent.setText(content);
        if(needTwo){
            mTvCancel.setText("我要修改");
            mTvSure.setVisibility(View.VISIBLE);
        }else {
            mTvSure.setVisibility(View.GONE);
        }
    }


    @Override
    public void initData() {
    }


    @OnClick({R.id.mTvCancel,R.id.mTvSure})
    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:

                break;
            case R.id.mTvSure:
               if(mCallBack!=null)mCallBack.callBack("","","");
                break;
        }
        dismissDialog();
    }
}
