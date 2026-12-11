package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderReasonDialog;
import com.hn.library.config.HnSkillConstans;

import org.greenrobot.eventbus.EventBus;

import butterknife.BindView;
import butterknife.OnClick;

public class HnOrderRefuseRefundActivity extends BaseActivity {
    @BindView(R.id.mTvReason)
    TextView mTvReason;
    @BindView(R.id.mEtRemark)
    EditText mEtRemark;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    private int mRemarkNum = 50;

    private String mOrderId;
    private String mReason;
    public static void luncher(Activity activity,String orderId){
        activity.startActivity(new Intent(activity,HnOrderRefuseRefundActivity.class).putExtra("orderId",orderId));
    }
    @Override
    public int getContentViewId() {
        return R.layout.activity_order_refuse_refund;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mOrderId=getIntent().getStringExtra("orderId");
        setShowBack(true);
        setTitle(R.string.refuse_refund);
      setMainColorTitleBar();
        ChatUiUtils.saveKeyboardHeight(this);
        mTvRemarkNum.setText("（0/" + mRemarkNum + ")");
        mEtRemark.addTextChangedListener(mTextWatcher);
    }

    @Override
    public void getInitData() {

    }


    @OnClick({R.id.mTvReason, R.id.mTvSubmit})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvReason:
                HnSkillOrderReasonDialog.newInstance(mReason,HnSkillOrderReasonDialog.ReasonRefuseRefund).setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String reason) {
                        mReason=reason;
                        mTvReason.setText(mReason);
                    }
                }).show(getSupportFragmentManager(),"");
                break;
            case R.id.mTvSubmit:
                refuse();

                break;
        }
    }
    private void refuse() {
        if (TextUtils.isEmpty(mReason)) {
            HnToastUtils.showToastShort("请选择拒绝退款原因");
            return;
        }


        HnHashMap map = new HnHashMap();
        map.put("order_id", mOrderId);
        map.put("refuse_reason", mReason );
        if (!TextUtils.isEmpty(mEtRemark.getText().toString())&&!TextUtils.isEmpty(mEtRemark.getText().toString().trim())) {
//            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.input_refuse_refund_remark));
//            return;
            map.put("refuse_remark", mEtRemark.getText().toString().trim());
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_REFUSEREFUND))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_RefundRefuse_Apply,mOrderId));
                        setTipDialog("提交成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                            @Override
                            public void onTipDisMiss() {
                                if (isFinishing()) return;
                                finish();
                            }
                        });
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });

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
            editStart = mEtRemark.getSelectionStart();
            editEnd = mEtRemark.getSelectionEnd();
            if (temp.length() <= mRemarkNum)
                mTvRemarkNum.setText("（" + temp.length() + "/" + mRemarkNum + ")");
            if (temp.length() > mRemarkNum) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEtRemark.setText(s);
                    mEtRemark.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
        }
    };

}
