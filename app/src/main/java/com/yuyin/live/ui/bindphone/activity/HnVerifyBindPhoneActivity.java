package com.yuyin.live.ui.bindphone.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.hn.library.view.HnSendVerifyCodeButton;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;
import com.yuyin.live.R;
import com.yuyin.live.widget.HnButtonTextWatcher;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 验证已绑定的手机号
 */

public class HnVerifyBindPhoneActivity extends BaseActivity {
    @BindView(R.id.mTvPhone)
    TextView mTvPhone;
    @BindView(R.id.mTvNext)
    TextView mTvNext;
    @BindView(R.id.mEtYzm)
    HnEditText mEtYzm;
    @BindView(R.id.mBtnSendCode)
    HnSendVerifyCodeButton mBtnSendCode;

    private HnButtonTextWatcher mWatcher;
    private EditText[] mEts;

    @Override
    public int getContentViewId() {
        return R.layout.activity_verify_bind_phone;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.judge_phone);
        setMainColorTitleBar();
        mBtnSendCode.setEnble(true);

        mEts = new EditText[]{mEtYzm};
        mWatcher = new HnButtonTextWatcher(mTvNext, mEts);
        mEtYzm.addTextChangedListener(mWatcher);
        try {
            if (HnUserControl.getInstance().isHavePhone() && HnUserControl.getInstance().getPhone().length() > 7) {
                StringBuilder sb = new StringBuilder(HnUserControl.getInstance().getPhone());
                sb.replace(3, 7, "****");
                mTvPhone.setText(sb.toString());
            }
        } catch (Exception e) {
        }
        ChatUiUtils.saveKeyboardHeight(this);
    }

    @Override
    public void getInitData() {

    }


    @OnClick({R.id.mBtnSendCode, R.id.mTvNext})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mBtnSendCode:
                if (mBtnSendCode.getIsStart()) return;
                sendSMS();

                break;
            case R.id.mTvNext:
                if (TextUtils.isEmpty(mEtYzm.getText().toString().trim())) {
                   HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.log_input_yzm));

                    return;
                }
                judgePhone(mEtYzm.getText().toString().trim());
                break;
        }
    }

    /**
     * * 发送验证码
     */
    private void sendSMS() {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_VERIFYCODE_CHANGEPHONE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        mBtnSendCode.startCountDownTimer();
                       HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.send_sms_success_notice_receive));

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                       HnToastUtils.showCenterToast(  msg);
                    }
                });
    }

    private void judgePhone(String code) {
        HnHashMap map = new HnHashMap();
        map.put("code", code);
        OkGo.<HnWithdrawServiceChargeModel>post(NetConstant.setHttpUrl(HnUrl.USER_BIND_JUDGECHANGEPHONE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnWithdrawServiceChargeModel>() {
                    @Override
                    public void onRequestSuccess(HnWithdrawServiceChargeModel model, String response) {
                        HnBindPhoneActivity.luncher(HnVerifyBindPhoneActivity.this, false, model.getD().getCheck_flg());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                       HnToastUtils.showCenterToast(  msg);
                    }
                });
    }
}
