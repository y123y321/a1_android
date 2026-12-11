package com.yuyin.live.ui.skill.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnOrderDetailModel;
import com.reslibrarytwo.model.HnOrderSubmitModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeDiamondActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.config.HnSkillConstans;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderCommentDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderReasonDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderAgainDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderRechargeDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderStateDialog;
import com.yuyin.live.utils.HnUserUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnSkillOrderDownDetailActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mTvOrderCancelRes)
    TextView mTvOrderCancelRes;
    @BindView(R.id.mRlCancelReason)
    RelativeLayout mRlCancelReason;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;
    @BindView(R.id.mTvState)
    TextView mTvState;
    @BindView(R.id.mIvSkillImg)
    FrescoImageView mIvSkillImg;
    @BindView(R.id.mTvSkillName)
    TextView mTvSkillName;
    @BindView(R.id.mTvOrderNumber)
    TextView mTvOrderNumber;
    @BindView(R.id.mTvUnderTime)
    TextView mTvUnderTime;




    @BindView(R.id.mTvCancel)
    TextView mTvCancel;
    @BindView(R.id.mTvRefund)
    TextView mTvRefund;
    @BindView(R.id.mTvSure)
    TextView mTvSure;
    @BindView(R.id.mTvAppeal)
    TextView mTvAppeal;
    @BindView(R.id.mTvAgain)
    TextView mTvAgain;
    @BindView(R.id.mTvComment)
    TextView mTvComment;
    @BindView(R.id.mTvSureServer)
    TextView mTvSureServer;
    @BindView(R.id.mTvRefundAdvance)
    TextView mTvRefundAdvance;
    @BindView(R.id.mTvHaveComm)
    TextView mTvHaveComm;

    @BindView(R.id.mTvPayPrice)
    TextView mTvPayPrice;
    @BindView(R.id.mTvStartServerHint)
    TextView mTvStartServerHint;
    @BindView(R.id.mRefresh)
    SwipeRefreshLayout mRefresh;
    @BindView(R.id.mTvRemark)
    TextView mTvRemark;

    @BindView(R.id.mTvAccompanyType)
    TextView mTvAccompanyType;
    @BindView(R.id.mTvAccompanyTime)
    TextView mTvAccompanyTime;
    @BindView(R.id.mTvFinishTime)
    TextView mTvFinishTime;
    @BindView(R.id.mLlFinishTime)
    RelativeLayout mLlFinishTime;

    @BindView(R.id.mTvStartTime)
    TextView mTvStartTime;
    @BindView(R.id.mLlStartTime)
    RelativeLayout mLlStartTime;
    @BindView(R.id.mTvPay)
    TextView mTvPay;

    @BindView(R.id.mTvRefundType)
    TextView mTvRefundType;
    @BindView(R.id.mTvRefundPrice)
    TextView mTvRefundPrice;
    @BindView(R.id.mTvRefundReason)
    TextView mTvRefundReason;
    @BindView(R.id.llReturn)
    LinearLayout llReturn;
    @BindView(R.id.tvOrderNum)
    TextView tvOrderNum;

    private String mOrderId;
    private int mOrderStep = 0;

    private HnSkillBiz mSkillBiz;
    private HnOrderDetailModel.DBean mBean;

    private CountDownTimer mCountDownTimer;

    public static void luncher(Context activity, String orderId, String userId) {
        try {
            activity.startActivity(new Intent(activity, HnSkillOrderDownDetailActivity.class)
                    .putExtra("orderId", orderId)
                    .putExtra("userId", userId));
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_order_down_detail;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mOrderId = getIntent().getStringExtra("orderId");
        setShowBack(true);
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        setTitle(R.string.order_down_detail);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        mLoadingLayout.setEmptyText(getString(R.string.now_no_order_detail));

        mRefresh.setColorSchemeResources(R.color.main_color_theme);
        mRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                if (mRefresh == null) return;
                getInitData();
            }
        });
        //获取会话扩展实例

    }


    @Override
    public void getInitData() {
        mSkillBiz.getOrderDetail(mOrderId);
    }

    @OnClick({R.id.mTvUserName, R.id.mTvCancel, R.id.mTvSure, R.id.mTvAgain, R.id.mTvComment,R.id.mTvPay,R.id.mTvHaveComm,
           R.id.mTvAppeal, R.id.mTvOrderNumber, R.id.mTvSureServer, R.id.mTvRefundAdvance,R.id.mIvSkillImg,R.id.mTvRefund})
    public void onViewClicked(View view) {
        if (mBean == null) return;
        switch (view.getId()) {
            case R.id.mTvRefund:
                HnOrderRefundActivity.luncer(HnSkillOrderDownDetailActivity.this, mBean, mOrderId);
                break;
            case R.id.mTvUserName:
            case R.id.mIvSkillImg:
                HnUserHomeActivity.luncher(this,mBean.getUser_id());
                break;
            case R.id.mTvHaveComm:
                HnSkillOrderCommentDialog.newInstance(mBean.getOrder_id(),
                        mBean.getUser_avatar(),
                        mBean.getUser_nickname(),
                        mBean.getSkill_name(),
                        mBean.getSkill_id(), true).show(getSupportFragmentManager(), "");
                break;
            case R.id.mTvPay:
                if (HnUserControl.getInstance().userTechnicianCoinEnough(mBean .getOrder_coin())) {
                    HnSkillSureOrderAgainDialog.newInstance(mBean.getOrder_coin()).setOnSureClickListener(new HnSkillSureOrderAgainDialog.OnSureClickListener() {
                        @Override
                        public void sure() {
                            mSkillBiz.orderPay(mBean.getOrder_id(), -1);
                        }
                    }).show(getSupportFragmentManager(), "");
                    return;
                } else {
                    mSkillBiz.orderPay(mBean.getOrder_id(), -1);
                }

                break;
            case R.id.mTvOrderNumber:
                HnUserUtil.copy(mBean.getOrder_number(), this);
                break;

            case R.id.mTvAgain:
                HnSkillSureOrderActivity.luncher(this, mBean.getUser_id(), mBean.getTechnician_id());
                break;
            case R.id.mTvComment:
                HnSkillOrderCommentDialog.newInstance(mBean.getOrder_id(),
                        mBean.getUser_avatar(),
                        mBean.getUser_nickname(),
                        mBean.getSkill_name(),
                        mBean.getSkill_id(), false).setOnSubmitClickListener(new HnSkillOrderCommentDialog.OnSubmitClickListener() {
                    @Override
                    public void submit() {
                        getInitData();
                    }
                }).show(getSupportFragmentManager(), "");
                break;
            case R.id.mTvCancel:
                HnSkillOrderReasonDialog.newInstance("",HnSkillOrderReasonDialog.ReasonCancel).setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String reason) {
                        mSkillBiz.getOrderCancel(mOrderId,reason,HnSkillConstans.ORDER_WaitPay.equals(mBean.getOrder_status()));
                    }
                }).show(getSupportFragmentManager(),"");
                break;
            case R.id.mTvSure:
                switch (mBean.getOrder_status()) {
                    case HnSkillConstans.ORDER_Running://进行中
                        hintWaitInputResult();
                        break;
                    case HnSkillConstans.ORDER_WaitUserSure:
                        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                mSkillBiz.getOrderUserConfirmFinish(mOrderId);
                            }
                        })
                                .setContent("您的订单对方已点击完成陪伴，请您及时确认。若Ta未提供足够的陪伴时长，请及时联系客服反馈，若您未操作，则该订单将于7天后自动确认完成")
                                .showDialog();

                        break;
                    case HnSkillConstans.ORDER_CheckReject:
                        break;
                }

                break;
            case R.id.mTvAppeal:
                mSkillBiz.getOrderUserRejectAccounting(mOrderId);
                break;
            case R.id.mTvSureServer:
                mSkillBiz.getOrderAcceptStart(mOrderId);
                break;
            case R.id.mTvRefundAdvance:
                mSkillBiz.getOrderRefundStart(mOrderId);
                break;
        }
    }


    /**
     * 等待填写结果
     */
    private void hintWaitInputResult() {
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                mSkillBiz.getOrderUserFinish(mOrderId, -1);
            }
        })
                .setContent("确认结束后金额将打款至Ta的账户")
                .showDialog();
    }


    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.OrderDetail.equals(type)) {

            refreshComplete();
            HnOrderDetailModel model = (HnOrderDetailModel) obj;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getOrder_id())) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            } else {
                mOrderId = model.getD().getOrder_id();
                mBean = model.getD();
                setMessage();
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            }
        } else if (mSkillBiz.OrderCancel.equals(type)
                || mSkillBiz.OrderUserRejectAccounting.equals(type)
        ) {
            getInitData();
        } else if (mSkillBiz.OrderAcceptStart.equals(type)
                || mSkillBiz.OrderRefundStart.equals(type)) {
            changeMsgState(false, mSkillBiz.OrderAcceptStart.equals(type) ? true : false, HnSkillConstans.ORDER_AdvancedApply);
            getInitData();
        } else if (mSkillBiz.OrderUserConfirmFinish.equals(type) || mSkillBiz.OrderUserFinish.equals(type)) {
            if (mSkillBiz.OrderUserFinish.equals(type)) {
                setTipDialog("交易成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                changeMsgState(false, true, HnSkillConstans.ORDER_Running);
            } else {
                changeMsgState(false, true, HnSkillConstans.ORDER_WaitUserSure);
            }

            getInitData();
        }else if (mSkillBiz.OrderPay.equals(type)) {
            HnOrderSubmitModel model = (HnOrderSubmitModel) obj;
            if ("1".equals(model.getD().getOrder_status())) {
                //支付成功后，修改订单状态
                getInitData();
                HnSkillSureOrderStateDialog.newInstance(true, mBean.getUser_nickname()).setOnSureClickListener(new HnSkillSureOrderStateDialog.OnSureClickListener() {
                    @Override
                    public void sureClick(boolean success) {
                        if (mBean != null) {
                            HnChatActivity.luncher(HnSkillOrderDownDetailActivity.this, new HnChatFriendMsgBean(mBean.getUser_id(),
                                    mBean.getUser_avatar(),
                                    mBean.getUser_nickname()), false);
                        }
                    }
                }).show(getSupportFragmentManager(), "");
            } else {
                HnSkillSureOrderRechargeDialog.newInstance(model.getD()).setOnRechargeSuccessClickListener(new HnSkillSureOrderRechargeDialog.OnRechargeSuccessClickListener() {
                    @Override
                    public void rechargeSuccess(String orderId) {
                        mSkillBiz.orderPay(orderId,-1);
                    }

                    @Override
                    public void rechargeToDetail(String orderId) {

                    }
                }).show(getSupportFragmentManager(), "");
            }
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
        } else if (mSkillBiz.OrderCancel.equals(type) || mSkillBiz.OrderAcceptStart.equals(type) || mSkillBiz.OrderUserConfirmFinish.equals(type)
                || mSkillBiz.OrderRefundStart.equals(type) || mSkillBiz.OrderUserRejectAccounting.equals(type)) {
            HnToastUtils.showToastShort(msg);
        } else if (mSkillBiz.OrderPay.equals(type)) {
            if (HnServiceErrorUtil.USER_DIAMOND_NOT_ENOUGH == code || HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                       openActivity(HnRechargeDiamondActivity.class);
                    }
                }).setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        code,
                        msg,
                        String.format("%1s不足, 是否前去充值", HnAppConfigUtil.getDiamondName())))
                        .showDialog();
            } else {
                HnToastUtils.showToastShort(msg);
            }
        }  else {
            HnToastUtils.showCenterToast( msg);
        }
    }

    public void refreshComplete() {
        if (isFinishing()) return;
        if (mRefresh != null) {
            mRefresh.setRefreshing(false);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (mBean != null)
            EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChangeOrderState, mOrderId, mBean.getOrder_status()));
    }

    private void setMessage() {
        if (isFinishing() || tvOrderNum == null) return;
        if (mBean == null) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        }
        if (HnSkillConstans.isRefund(mBean.getOrder_status())) {
            HnOrderRefundDetailActivity.luncher(this, mOrderId, true);
            finish();
            return;
        }

        tvOrderNum.setText(mBean.getOrder_count() + "");

        mTvRemark.setText(TextUtils.isEmpty(mBean.getOrder_remark())?"-":mBean.getOrder_remark());

        mTvUserName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));
        FrescoExtKt.setControllerDefUrl(mIvSkillImg, mBean.getUser_avatar());
        mTvSkillName.setText(mBean.getSkill_name());

        mTvRefundType.setText("all".equals(mBean.getRefund_category()) ? R.string.full_refund : R.string.rebates);
        mTvRefundPrice.setText(String.format("%1s%2s",mBean.getRefund_coin(),HnAppConfigUtil.getDiamondName()));
        mTvRefundReason.setText(mBean.getRefund_reason());

        mTvPayPrice.setText(mBean.getOrder_coin() + HnAppConfigUtil.getDiamondName());
        mTvOrderNumber.setText(mBean.getOrder_number());

        if(TextUtils.isEmpty(mBean.getOrder_create_time())||"0".equals(mBean.getOrder_create_time())){
            mTvUnderTime.setText("-");
        }else {
            mTvUnderTime.setText(HnDateUtils.dateFormat(mBean.getOrder_create_time(), "yyyy-MM-dd HH:mm"));
        }

        if(TextUtils.isEmpty(mBean.getOrder_start_time())||"0".equals(mBean.getOrder_start_time())){
            mTvStartTime.setText("-");
        }else {
            mTvStartTime.setText(HnDateUtils.dateFormat(mBean.getOrder_start_time(), "yyyy-MM-dd HH:mm"));
        }

        if(TextUtils.isEmpty(mBean.getOrder_finish_time())||"0".equals(mBean.getOrder_finish_time())){
            mTvFinishTime.setText("-");
        }else {
            mTvFinishTime.setText(HnDateUtils.dateFormat(mBean.getOrder_finish_time(), "yyyy-MM-dd HH:mm"));
        }
        mTvAccompanyType.setText(mBean.getOrder_accompany_type());
        mTvAccompanyTime.setText(mBean.getOrder_skill_unit());

        mTvState.setText(HnSkillConstans.getOrderList(mBean.getOrder_status(), true));
        setOrderState(mBean.getOrder_status());
    }

    private void setOrderState(String state) {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);


        mTvStartServerHint.setVisibility(View.GONE);
        mRlCancelReason.setVisibility(View.GONE);
        mTvSure.setVisibility(View.GONE);
        mTvAgain.setVisibility(View.GONE);
        mTvComment.setVisibility(View.GONE);
        mTvCancel.setVisibility(View.GONE);
        mTvAppeal.setVisibility(View.GONE);
        mTvSureServer.setVisibility(View.GONE);
        mTvRefundAdvance.setVisibility(View.GONE);
        mTvPay.setVisibility(View.GONE);
        mTvHaveComm.setVisibility(View.GONE);

        mLlFinishTime.setVisibility(View.VISIBLE);
        mLlStartTime.setVisibility(View.GONE);
        mRlCancelReason.setVisibility(View.GONE);
        mTvRefund.setVisibility(View.GONE);

        llReturn.setVisibility(View.GONE);

        switch (state) {
            case HnSkillConstans.ORDER_WaitPay://待付款
                mLlFinishTime.setVisibility(View.GONE);
                mOrderStep = 0;
                mTvCancel.setVisibility(View.VISIBLE);
                mTvPay.setVisibility(View.VISIBLE);
                break;
            case HnSkillConstans.ORDER_WaitTake://待接单
                mLlFinishTime.setVisibility(View.GONE);
                mOrderStep = 1;
                mTvCancel.setVisibility(View.VISIBLE);
                break;
            case HnSkillConstans.ORDER_WaitServe://待服务
            case HnSkillConstans.ORDER_AdvancedApply:
                mOrderStep = 2;
                mTvRefund.setVisibility(View.VISIBLE);
                mLlStartTime.setVisibility(View.VISIBLE);
                if (HnSkillConstans.ORDER_AdvancedApply.equals(state)) {
                    mTvStartServerHint.setVisibility(View.VISIBLE);
                    mTvSureServer.setVisibility(View.VISIBLE);
                    mTvRefundAdvance.setVisibility(View.VISIBLE);
                }

                break;
            case HnSkillConstans.ORDER_Running://进行中
            case HnSkillConstans.ORDER_CheckReject:
            case HnSkillConstans.ORDER_WaitUserSure:
                mOrderStep = 3;
                mTvRefund.setVisibility(View.VISIBLE);
                mLlStartTime.setVisibility(View.VISIBLE);
                if (HnSkillConstans.ORDER_Running.equals(state)) {
                    mTvSure.setVisibility(View.VISIBLE);
                    mTvSure.setText(R.string.sure_over);

                } else if (HnSkillConstans.ORDER_WaitUserSure.equals(state)) {
                    mTvPayPrice.setText(String.format("%1s%2s", HnUtils.setTwoPoint(mBean.getOrder_finish_coin()), HnAppConfigUtil.getDiamondName()));
//                    mTvAppeal.setVisibility(View.VISIBLE);
                    mTvSure.setVisibility(View.VISIBLE);
                    mTvSure.setText(R.string.sure_over);
                } else if (HnSkillConstans.ORDER_CheckReject.equals(state)) {
                    mTvPayPrice.setText(HnUtils.setTwoPoint(mBean.getOrder_finish_coin()) + HnAppConfigUtil.getDiamondName());

                }
                break;
            case HnSkillConstans.ORDER_Cancel://已取消
                mTvPayPrice.setText(String.format("0%1s", HnAppConfigUtil.getDiamondName()));


                mRlCancelReason.setVisibility(View.VISIBLE);
                mTvOrderCancelRes.setText(mBean.getOrder_cancel_desc());
                break;
            case HnSkillConstans.ORDER_Refuse://已拒绝
                mTvPayPrice.setText(String.format("0%1s", HnAppConfigUtil.getDiamondName()));
                llReturn.setVisibility(View.VISIBLE);
                break;
            case HnSkillConstans.ORDER_WaitComment://已完成
            case HnSkillConstans.ORDER_Finish:
            default:
                mTvPayPrice.setText(HnUtils.setTwoPoint(mBean.getOrder_finish_coin()) + HnAppConfigUtil.getDiamondName());
                mOrderStep = 4;
                mTvAgain.setVisibility(View.VISIBLE);
                mLlStartTime.setVisibility(View.VISIBLE);
                if (HnSkillConstans.ORDER_WaitComment.equals(state)) {
                    mTvComment.setVisibility(View.VISIBLE);
                } else {
                    mTvHaveComm.setVisibility(View.VISIBLE);
                }
                break;
        }


    }


    @Override
    protected void onDestroy() {
        super.onDestroy();

        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void changeState(EventBusBean event) {
        if (HnSkillConstans.EventBus_SubmitResult.equals(event.getType())
        ||HnSkillConstans.EventBus_ChatChangeState.equals(event.getType())) {
            if(mActivityOnResume)return;
            getInitData();
        }
    }


    private void changeMsgState(boolean isAgain, boolean accept, String orderState) {
        EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChatChangeState, ""));

    }
}
