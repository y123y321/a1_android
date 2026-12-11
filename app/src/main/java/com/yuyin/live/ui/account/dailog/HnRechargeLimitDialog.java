package com.yuyin.live.ui.account.dailog;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.Gravity;
import android.view.View;

import androidx.core.content.ContextCompat;

import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.OnClick;

public class HnRechargeLimitDialog extends TxBaseDialogFragment {


    @BindView(R.id.mTvContent)
    QMUISpanTouchFixTextView mTvContent;


    public static HnRechargeLimitDialog newInstance() {
        return new HnRechargeLimitDialog();
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_recharge_limit;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXCenterDialog)
                .setGravity(Gravity.CENTER)
                .setHeight(PARAMS_WrapContent)
                .setWidth(76)
                .setCanCancel(false)
                .setOutCancel(false)
                .setKeyIntercept(true)
                ;
    }

    @Override
    public void initView(View view) {

        mTvContent.setMovementMethodDefault();
        mTvContent.setNeedForceEventToParent(false);
        mTvContent.setText(generateSp(HnUiUtils.getString(R.string.big_r_recharge_hint),"《大额充值协议》"));


    }
    private SpannableString generateSp(String text,String text1) {
        SpannableString sp = new SpannableString(text);
        try {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(getActivity(), R.color.comm_text_color_main),
                    ContextCompat.getColor(getActivity(), R.color.comm_text_color_main),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getActivity() == null) return;
                    if(mCallBack!=null)mCallBack.callBack("2","","");
                }
            }, text.indexOf(text1), text.indexOf(text1) + text1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        } catch (Exception e) {
        }
        return sp;
    }

    @Override
    public void initData() {
    }


    @OnClick({R.id.mTvCancel,R.id.mTvSure})
    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                if(mCallBack!=null)mCallBack.callBack("0","","");
                break;
            case R.id.mTvSure:
               if(mCallBack!=null)mCallBack.callBack("1","","");
                break;
        }
        dismissDialog();
    }
}
