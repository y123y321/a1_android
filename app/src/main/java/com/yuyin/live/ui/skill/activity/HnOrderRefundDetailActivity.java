package com.yuyin.live.ui.skill.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.core.content.ContextCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnOrderDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.config.HnSkillConstans;
import com.yuyin.live.utils.HnUserUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import butterknife.BindView;
import butterknife.OnClick;

public class HnOrderRefundDetailActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvOrderCancel)
    TextView mTvOrderCancel;
    @BindView(R.id.mTvOrderCancelRes)
    TextView mTvOrderCancelRes;
    @BindView(R.id.mTvRight)
    TextView mTvRight;
    @BindView(R.id.mTvLeft)
    SuperTextView mTvLeft;
    @BindView(R.id.mTvSkillName)
    TextView mTvSkillName;
    @BindView(R.id.mTvPayPrice)
    TextView mTvPayPrice;
    @BindView(R.id.mTvStartTime)
    TextView mTvStartTime;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;
    @BindView(R.id.mIvSkillImg)
    FrescoImageView mIvSkillImg;
    @BindView(R.id.mTvRefundType)
    TextView mTvRefundType;
    @BindView(R.id.mTvRefundReason)
    TextView mTvRefundReason;
    @BindView(R.id.mTvReasonRemark)
    TextView mTvReasonRemark;
    @BindView(R.id.mTvRefundPrice)
    TextView mTvRefundPrice;
    @BindView(R.id.mRlWaitSure)
    RelativeLayout mRlWaitSure;
    @BindView(R.id.mTvUpdataTime)
    TextView mTvUpdataTime;
    @BindView(R.id.mTvOrderNumber)
    TextView mTvOrderNumber;
    @BindView(R.id.mTvUnderTime)
    TextView mTvUnderTime;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mRefresh)
    SwipeRefreshLayout mRefresh;

    @BindView(R.id.mTvRemark)
    TextView mTvRemark;
    @BindView(R.id.mTvFinishTime)
    TextView mTvFinishTime;
    @BindView(R.id.mTvAccompanyType)
    TextView mTvAccompanyType;
    @BindView(R.id.mTvAccompanyTime)
    TextView mTvAccompanyTime;
    @BindView(R.id.mTvState)
    TextView mTvState;
    @BindView(R.id.mTvCancelRefund)
    TextView mTvCancelRefund;
    @BindView(R.id.mViewLine)
    View mViewLine;

    @BindView(R.id.mRlRefuseReason)
    RelativeLayout mRlRefuseReason;
    @BindView(R.id.mTvRefuseReason)
    TextView mTvRefuseReason;
    @BindView(R.id.mTvRefuseRemark)
    TextView mTvRefuseRemark;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mRlAppeal)
    RelativeLayout mRlAppeal;
    @BindView(R.id.mTvAppeal)
    TextView mTvAppeal;
    @BindView(R.id.tvOrderNum)
    TextView tvOrderNum;

    private String mOrderId;
    private boolean mIsUser = true;
    private HnSkillBiz mSkillBiz;
    private HnOrderDetailModel.DBean mBean;

    private CountDownTimer mCountDownTimer;

    public static void luncher(Context activity, String orderId, boolean isUser) {
        activity.startActivity(new Intent(activity, HnOrderRefundDetailActivity.class)
                .putExtra("orderId", orderId).putExtra("isUser", isUser));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_order_refund_detail;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
       setMainColorTitleBar();
        setShowBack(true);
        setTitle(R.string.refund_dispose);
        mOrderId = getIntent().getStringExtra("orderId");
        mIsUser = getIntent().getBooleanExtra("isUser", true);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);


        mRefresh.setColorSchemeResources(R.color.main_color_theme);
        mRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                if (mRefresh == null) return;
                getInitData();
            }
        });
    }




    @Override
    public void getInitData() {
        mSkillBiz.getOrderDetail(mOrderId);
    }


    @OnClick({R.id.mTvRight, R.id.mTvLeft, R.id.mTvOrderNumber,R.id.mTvCancelRefund})
    public void onViewClicked(View view) {
        if (mBean == null) return;
        switch (view.getId()) {
            case R.id.mTvCancelRefund:
                mSkillBiz.getOrderCancelRefund(mOrderId);
                break;
            case R.id.mTvRight:
                if (mIsUser) {
                    HnOrderRefundActivity.luncer(this, mBean, mOrderId, true);
                } else {
                    mSkillBiz.getOrderAcceptRefund(mOrderId);
                }
                break;
            case R.id.mTvLeft:
                if (mIsUser) {
                    HnOrderAppealActivity.luncher(this, mOrderId);
                } else {
                    HnOrderRefuseRefundActivity.luncher(this, mOrderId);
                }

                break;
            case R.id.mTvOrderNumber:
                HnUserUtil.copy(mBean.getOrder_number(), this);
                break;
        }
    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.OrderDetail.equals(type)) {
            refreshComplete();
            done();
            HnOrderDetailModel model = (HnOrderDetailModel) obj;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getOrder_id())) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            } else {
                mBean = model.getD();
                setMessage();
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            }
        } else if (mSkillBiz.OrderAcceptRefund.equals(type)) {
            getInitData();
        } else if (mSkillBiz.OrderCancelRefund.equals(type)) {
            done();
            setTipDialog("取消成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    if (isFinishing()) return;
                    HnSkillOrderDownDetailActivity.luncher(HnOrderRefundDetailActivity.this, mOrderId,mBean.getUser_id());
                    finish();
                }
            });
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.OrderDetail.equals(type)) {
            refreshComplete();
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            HnToastUtils.showToastShort(msg);
        } else if (mSkillBiz.OrderAcceptRefund.equals(type)) {
            HnToastUtils.showToastShort(msg);
        } else if (mSkillBiz.OrderCancelRefund.equals(type)) {
            HnToastUtils.showToastShort(msg);
        }
    }

    public void refreshComplete() {
        if (isFinishing()) return;
        if (mRefresh != null) {
            mRefresh.setRefreshing(false);
        }
    }

    private void setMessage() {
        if (isFinishing() || tvOrderNum == null) return;
        if (mBean == null) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        }

        if (!HnSkillConstans.isRefund(mBean.getOrder_status())) {
            if (mIsUser) {
                HnSkillOrderDownDetailActivity.luncher(this, mOrderId,mBean.getUser_id());
            } else {
                HnSkillOrderReceivingDetailActivity.luncher(this, mOrderId,mBean.getUser_id());
            }
            finish();
            return;
        }

        tvOrderNum.setText(mBean.getOrder_count() + "");

        mTvUpdataTime.setText(HnDateUtils.dateFormat(mBean.getRefund_update_time(), "yyyy-MM-dd HH:mm"));
        mTvRefundType.setText("all".equals(mBean.getRefund_category()) ? R.string.full_refund : R.string.rebates);
        mTvRefundReason.setText(mBean.getRefund_reason());
        mTvReasonRemark.setText(TextUtils.isEmpty(mBean.getRefund_remark())?"-":mBean.getRefund_remark());
        mTvRefundPrice.setText(String.format("%1s%2s",mBean.getRefund_coin(),HnAppConfigUtil.getDiamondName()));

        mTvRemark.setText(TextUtils.isEmpty(mBean.getOrder_remark())?"-":mBean.getOrder_remark());
        mTvUserName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));
        FrescoExtKt.setControllerDefUrl(mIvSkillImg, mBean.getUser_avatar());
        mTvSkillName.setText(mBean.getSkill_name());

        mTvPayPrice.setText(String.format("%1s%2s",mBean.getOrder_coin() , HnAppConfigUtil.getDiamondName()));
        mTvOrderNumber.setText(mBean.getOrder_number());

        if(TextUtils.isEmpty(mBean.getOrder_create_time()) || "0".equals(mBean.getOrder_create_time())){
            mTvUnderTime.setText("-");
        }else {
            mTvUnderTime.setText(HnDateUtils.dateFormat(mBean.getOrder_create_time(), "yyyy-MM-dd HH:mm"));
        }

        if(TextUtils.isEmpty(mBean.getOrder_start_time()) || "0".equals(mBean.getOrder_start_time())){
            mTvStartTime.setText("-");
        }else {
            mTvStartTime.setText(HnDateUtils.dateFormat(mBean.getOrder_start_time(), "yyyy-MM-dd HH:mm"));
        }

        if(TextUtils.isEmpty(mBean.getOrder_finish_time()) || "0".equals(mBean.getOrder_finish_time())){
            mTvFinishTime.setText("-");
        }else {
            mTvFinishTime.setText(HnDateUtils.dateFormat(mBean.getOrder_finish_time(), "yyyy-MM-dd HH:mm"));
        }
        mTvAccompanyType.setText(mBean.getOrder_accompany_type());
        mTvAccompanyTime.setText(mBean.getOrder_skill_unit());
        mTvState.setText(HnSkillConstans.getOrderList(mBean.getOrder_status(), true));
        setRefundState(mBean.getRefund_status());
    }

    private void setRefundState(String refundStatus) {
        mRlRefuseReason.setVisibility(View.GONE);
        mTvHint.setVisibility(View.GONE);
        mRlAppeal.setVisibility(View.GONE);
        mTvOrderCancel.setVisibility(View.VISIBLE);
        mTvOrderCancelRes.setVisibility(View.VISIBLE);
        mViewLine.setVisibility(View.VISIBLE);
        mTvLeft.setVisibility(View.GONE);
        mTvRight.setVisibility(View.GONE);
        stopCountDown();
        if (mIsUser) {
            mTvCancelRefund.setVisibility(View.VISIBLE);
        }else {
            mTvCancelRefund.setVisibility(View.GONE);
        }
        if (mIsUser) {
            //老板
            switch (refundStatus) {
                case HnSkillConstans.REFUND_Wait://等待处理
                    mTvOrderCancel.setText("你已发起申请退款，等待对对方处理");
                    startCountDown(mBean.getOrder_count_down_duration(), "还剩", "，若超时未处理钱款将原路返还");

                    mTvHint.setVisibility(View.VISIBLE);
                    break;
                case HnSkillConstans.REFUND_Deny://拒绝
                    mTvOrderCancel.setText("对方已拒绝你的申请退款");
                    startCountDown(mBean.getOrder_count_down_duration(), "还剩", "，请及时处理神");

                    mRlRefuseReason.setVisibility(View.VISIBLE);
                    mTvRefuseReason.setText( mBean.getRefund_refuse_reason());
                    mTvRefuseRemark.setText( TextUtils.isEmpty(mBean.getRefund_refuse_remark())?"-":mBean.getRefund_refuse_remark());

                    mTvLeft.setVisibility(View.VISIBLE);
                    mTvLeft.setText("申诉");
                    mTvRight.setVisibility(View.VISIBLE);
                    mTvRight.setText("修改申请");
                    break;
                case HnSkillConstans.REFUND_Appeal://申诉
                    mTvOrderCancel.setText("订单申诉中");
                    mTvOrderCancelRes.setText("双方协商失败，请等待官方处理");
                    mTvOrderCancel.setVisibility(View.GONE);
                    mTvOrderCancelRes.setVisibility(View.GONE);
                    mViewLine.setVisibility(View.GONE);
                    mRlAppeal.setVisibility(View.VISIBLE);
                    mTvAppeal.setText("双方协商失败，请等待官方处理");
                    mTvCancelRefund.setVisibility(View.GONE);
                    break;
                case HnSkillConstans.REFUND_Pass://通过
                    mTvOrderCancel.setText("退款成功");
                    mTvOrderCancelRes.setText("金额已原路返回，如有疑问请联系在线客服");
                    mTvCancelRefund.setVisibility(View.GONE);
                    break;
                case HnSkillConstans.REFUND_Admin://官方介入
                    mTvOrderCancel.setVisibility(View.GONE);
                    mTvOrderCancelRes.setVisibility(View.GONE);
                    mViewLine.setVisibility(View.GONE);
                    mRlAppeal.setVisibility(View.VISIBLE);
                    mTvAppeal.setText("申诉成功");
                    mTvOrderCancel.setText("申诉结果");
                    mTvOrderCancelRes.setText("双方通过申诉，由官方介入完成该笔订单");
                    mTvCancelRefund.setVisibility(View.GONE);

                    break;
            }
        } else {//陪陪

            switch (refundStatus) {
                case HnSkillConstans.REFUND_Wait://等待处理
                    mTvOrderCancel.setText("退款申请处理");
                    startCountDown(mBean.getOrder_count_down_duration(), "还剩", "，若超时未处理钱款将退给用户");

                    mTvLeft.setVisibility(View.VISIBLE);
                    mTvLeft.setText("拒绝退款");
                    mTvRight.setVisibility(View.VISIBLE);
                    mTvRight.setText("同意退款");
                    break;
                case HnSkillConstans.REFUND_Deny://拒绝
                    mTvOrderCancel.setText("已拒绝退款申请，等待用户处理中");
                    startCountDown(mBean.getOrder_count_down_duration(), "还剩", "，若超时未处理钱款将原路返还");

                    mRlRefuseReason.setVisibility(View.VISIBLE);
                    mTvRefuseReason.setText( mBean.getRefund_refuse_reason());
                    mTvRefuseRemark.setText( TextUtils.isEmpty(mBean.getRefund_refuse_remark())?"-":mBean.getRefund_refuse_remark());

                    mTvLeft.setVisibility(View.GONE);
                    mTvRight.setVisibility(View.GONE);

                    break;
                case HnSkillConstans.REFUND_Appeal://申诉
                    mTvOrderCancel.setText("订单申诉中");
                    mTvOrderCancelRes.setText("双方协商失败，请等待官方处理");
                    mTvOrderCancel.setVisibility(View.GONE);
                    mTvOrderCancelRes.setVisibility(View.GONE);
                    mViewLine.setVisibility(View.GONE);
                    mRlAppeal.setVisibility(View.VISIBLE);
                    mTvAppeal.setText("双方协商失败，请等待官方处理");
                    mTvCancelRefund.setVisibility(View.GONE);
                    break;
                case HnSkillConstans.REFUND_Pass://通过
                    mTvOrderCancel.setText("已同意退款申请");
                    mTvOrderCancelRes.setText("金额已退还用户，如有疑问请联系在线客服");

                    break;
                case HnSkillConstans.REFUND_Admin://官方介入
                    mTvOrderCancel.setText("申诉结果");
                    mTvOrderCancelRes.setText("双方通过申诉，由官方介入完成该笔订单");
                    mTvOrderCancel.setVisibility(View.GONE);
                    mTvOrderCancelRes.setVisibility(View.GONE);
                    mViewLine.setVisibility(View.GONE);
                    mRlAppeal.setVisibility(View.VISIBLE);
                    mTvAppeal.setText("申诉成功");
                    mTvCancelRefund.setVisibility(View.GONE);
                    break;
            }
        }

    }

    @Override
    protected void onStop() {
        super.onStop();
        if (mBean != null)
            EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChangeOrderState, mOrderId, mBean.getOrder_status()));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void changeState(EventBusBean event) {
        if (HnSkillConstans.EventBus_RefundRefuse_Apply.equals(event.getType())) {
            if(mActivityOnResume)return;
            getInitData();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCountDown();
        EventBus.getDefault().unregister(this);
    }

    private String mCountDownTime = "11时59分";
    private SpannableString mSpannableString;

    private void startCountDown(long time, String left, String right) {
        stopCountDown();
        mCountDownTimer = new CountDownTimer(time * 1000, 30 * 1000) {
            public void onTick(long millisUntilFinished) {
                if (mTvOrderCancelRes != null) {
                    mCountDownTime = HnDateUtils.getHourNoSec(millisUntilFinished / 1000 + "");
                    mSpannableString = new SpannableString(left + mCountDownTime + right);
                    mSpannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(HnOrderRefundDetailActivity.this,
                            R.color.comm_text_color_order_price)), left.length(), (left + mCountDownTime).length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    mTvOrderCancelRes.setText(mSpannableString);
                }
            }

            public void onFinish() {
                if (isFinishing()) return;
                getInitData();
            }
        };
        mCountDownTimer.start();
    }

    private void stopCountDown() {
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
    }

}
