package com.yuyin.live.ui.account.dailog;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.OnClick;

public class HnRechargeTaoBaoCopyIdDialog extends TxBaseDialogFragment {


    @BindView(R.id.mTvContent)
    TextView mTvContent;


    public static HnRechargeTaoBaoCopyIdDialog newInstance() {
        return new HnRechargeTaoBaoCopyIdDialog();
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_recharge_taobao_copy_id;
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

        mTvContent.setText(HnUserControl.getInstance().getUserNumber());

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
