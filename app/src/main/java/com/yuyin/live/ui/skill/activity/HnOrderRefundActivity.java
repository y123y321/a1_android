package com.yuyin.live.ui.skill.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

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
import com.hn.library.config.HnSkillConstans;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnOrderDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderReasonDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillRefundOrderTypeDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillRefundSelectCoinDialog;

import org.greenrobot.eventbus.EventBus;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnOrderRefundActivity extends BaseActivity {
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mTvSkillPrice)
    TextView mTvSkillPrice;
    @BindView(R.id.mTvCoinName)
    TextView mTvCoinName;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mTvId)
    TextView mTvId;
    @BindView(R.id.mTvRefundType)
    TextView mTvRefundType;
    @BindView(R.id.mTvRefundCoin)
    HnSkinTextView mTvRefundCoin;
    @BindView(R.id.mTvReason)
    TextView mTvReason;
    @BindView(R.id.mEtRemark)
    EditText mEtRemark;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;


    private int mRemarkNum = 50;
    private HnOrderDetailModel.DBean mBean;
    private String mOrderId;
    private boolean mRefundAll = true, mChangeRefund = false;
    private int mRefundCoin = 0;
    private int mAllCoin = 0;
    private String mReason;

    public static void luncer(Activity activity, HnOrderDetailModel.DBean bean, String orderId) {
        luncer(activity, bean, orderId, false);
    }

    public static void luncer(Activity activity, HnOrderDetailModel.DBean bean, String orderId, boolean change) {
        activity.startActivity(new Intent(activity, HnOrderRefundActivity.class).putExtra("bean", bean)
                .putExtra("orderId", orderId).putExtra("change", change));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_order_refund;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.refund);
        setShowBack(true);
       setMainColorTitleBar();
        mOrderId = getIntent().getStringExtra("orderId");
        mChangeRefund = getIntent().getBooleanExtra("change", false);
        mBean = getIntent().getParcelableExtra("bean");
        mTvRemarkNum.setText("（0/" + mRemarkNum + ")");
        mEtRemark.addTextChangedListener(mTextWatcher);
        try {
            mAllCoin = Integer.parseInt(mBean.getOrder_coin());
        } catch (Exception e) {
            mAllCoin = 0;
        }

    }

    private void setRefundType() {
        mTvRefundType.setText(mRefundAll ? R.string.full_refund : R.string.rebates);
        mTvRefundCoin.setRightDrawable(mRefundAll ? 0 : R.drawable.icon_mine_next);
        if (mRefundAll) {
            mRefundCoin=mAllCoin;
            mTvRefundCoin.setText(mAllCoin + HnAppConfigUtil.getDiamondName());
        } else {
            mTvRefundCoin.setText(0 + HnAppConfigUtil.getDiamondName());
        }
    }

    @Override
    public void getInitData() {
        if(mBean==null){
            finish();
        return;
        }
        try{
            FrescoExtKt.setControllerDefUrl(mIvImg, mBean.getUser_avatar());
            mTvName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));

            mTvId.setText(String.format("%1s  %2s",mBean.getOrder_accompany_type(),mBean.getOrder_skill_unit()));
            mTvSkillPrice.setText(mBean.getOrder_coin());
            mTvCoinName.setText(HnAppConfigUtil.getDiamondName() );
            mTvRefundCoin.setText(mAllCoin + HnAppConfigUtil.getDiamondName());
            setRefundType();
        }catch (Exception e){
            e.printStackTrace();
        }
    }


    @OnClick({R.id.mIvImg, R.id.mTvRefundType, R.id.mTvRefundCoin, R.id.mRlReason, R.id.mTvSubmit})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvImg:
                break;
            case R.id.mTvRefundType:
                HnSkillRefundOrderTypeDialog.newInstance(mRefundAll).setOnItemClickListener(new HnSkillRefundOrderTypeDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(boolean all) {
                        mRefundAll = all;

                        setRefundType();
                    }
                }).show(getSupportFragmentManager(), "");
                break;
            case R.id.mTvRefundCoin:
                if (mRefundAll) return;
                HnSkillRefundSelectCoinDialog.newInstance(mAllCoin).setOnSureDialogListener(new HnSkillRefundSelectCoinDialog.OnSureDialogListener() {
                    @Override
                    public void sureClick(int coin) {
                        mRefundCoin = coin;
                        mTvRefundCoin.setText(mRefundCoin + HnAppConfigUtil.getDiamondName());
                    }
                }).show(getSupportFragmentManager(), "");
                break;
            case R.id.mRlReason:
                HnSkillOrderReasonDialog.newInstance(mReason, HnSkillOrderReasonDialog.ReasonRefund).setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String reason) {
                        mReason = reason;
                        mTvReason.setText(mReason);
                    }
                }).show(getSupportFragmentManager(), "");
                break;
            case R.id.mTvSubmit:
                refund();
                break;
        }
    }

    private void refund() {
        if (TextUtils.isEmpty(mReason)) {
            HnToastUtils.showToastShort("请选择退款原因");
            return;
        }

        HnHashMap map = new HnHashMap();
        map.put("order_id", mOrderId);
        map.put("refund_coin", mRefundCoin + "");
        map.put("refund_result", mReason);
        if (!TextUtils.isEmpty(mEtRemark.getText().toString()) &&! TextUtils.isEmpty(mEtRemark.getText().toString().trim())) {
            map.put("refund_remark", mEtRemark.getText().toString().trim());
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_REFUND))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        if (mChangeRefund) {
                            EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_RefundRefuse_Apply, mOrderId));
                        }
                        setTipDialog("申请成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                            @Override
                            public void onTipDisMiss() {
                                if (isFinishing()) return;
                                if (!mChangeRefund) {
                                    HnOrderRefundDetailActivity.luncher(HnOrderRefundActivity.this, mOrderId, true);
                                    HnAppManager.getInstance().finishActivity(HnSkillOrderDownDetailActivity.class);
                                }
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

    /**
     * 创建人：Mr.Xu
     * 方法描述：字数监听
     */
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
