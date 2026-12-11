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
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnOrderDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.config.HnSkillConstans;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderCommentDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderReasonDialog;
import com.yuyin.live.utils.HnUserUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnSkillOrderReceivingDetailActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;
    @BindView(R.id.mTvState)
    TextView mTvState;
    @BindView(R.id.mIvSkillImg)
    FrescoImageView mIvSkillImg;
    @BindView(R.id.mTvSkillName)
    TextView mTvSkillName;
    @BindView(R.id.mTvIncome)
    TextView mTvIncome;
    @BindView(R.id.mTvOrderNumber)
    TextView mTvOrderNumber;
    @BindView(R.id.mTvUnderTime)
    TextView mTvUnderTime;
    @BindView(R.id.mTvRefuse)
    TextView mTvRefuse;
    @BindView(R.id.mTvTakeOrder)
    TextView mTvTakeOrder;
    @BindView(R.id.mTvToServer)
    TextView mTvToServer;
    @BindView(R.id.mTvSubmitResult)
    TextView mTvSubmitResult;
    @BindView(R.id.mTvChangeResult)
    TextView mTvChangeResult;
    @BindView(R.id.mTvHaveComm)
    TextView mTvHaveComm;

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
    @BindView(R.id.tvRefruseOrder)
    TextView tvRefruseOrder;

    @BindView(R.id.mTvRefundType)
    TextView mTvRefundType;
    @BindView(R.id.mTvRefundPrice)
    TextView mTvRefundPrice;
    @BindView(R.id.mTvRefundReason)
    TextView mTvRefundReason;
    @BindView(R.id.llReturn)
    LinearLayout llReturn;
    @BindView(R.id.rlDownTime)
    RelativeLayout rlDownTime;

    @BindView(R.id.tvOrderNum)
    TextView tvOrderNum;
    private String mOrderId;
    private int mOrderStep = 0;


    private HnSkillBiz mSkillBiz;
    private HnOrderDetailModel.DBean mBean;
    private CountDownTimer mCountDownTimer;


    public static void luncher(Context activity, String orderId, String userId) {
        activity.startActivity(new Intent(activity, HnSkillOrderReceivingDetailActivity.class)
                .putExtra("orderId", orderId).putExtra("userId", userId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_order_receiving_detail;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        mOrderId = getIntent().getStringExtra("orderId");
        setShowBack(true);
        setTitle(R.string.order_receiving_detail);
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

    @OnClick({R.id.mTvUserName, R.id.mTvRefuse, R.id.mTvTakeOrder,  R.id.mTvOrderNumber,R.id.mTvHaveComm,R.id.mIvSkillImg,
            R.id.mTvToServer, R.id.mTvSubmitResult,  R.id.mTvChangeResult,R.id.tvRefruseOrder})
    public void onViewClicked(View view) {
        if (mBean == null) return;
        switch (view.getId()) {
            case R.id.mIvSkillImg:
            case R.id.mTvUserName:
                HnUserHomeActivity.luncher(this,mBean.getUser_id());
                break;
            case R.id.mTvHaveComm:
                HnSkillOrderCommentDialog.newInstance(mBean.getOrder_id(),
                        mBean.getUser_avatar(),
                        mBean.getUser_nickname(),
                        mBean.getSkill_name(),
                        mBean.getSkill_id(), true).show(getSupportFragmentManager(), "");
                break;

            case R.id.mTvSubmitResult:
            case R.id.mTvChangeResult:
                mSkillBiz.orderApplyFinish(mOrderId, -1);
//                HnOrderSubmitResultActivity.luncher(this, mOrderId, mBean);
                break;
            case R.id.mTvToServer:
                mSkillBiz.getOrderSendStart(mOrderId);
                break;
            case R.id.mTvOrderNumber:
                HnUserUtil.copy(mBean.getOrder_number(), this);
                break;

            case R.id.mTvRefuse:
//                mSkillBiz.getOrderRefuse(mOrderId);
                break;
            case R.id.mTvTakeOrder:
                mSkillBiz.getOrderAccept(mOrderId);
                break;
            case R.id.tvRefruseOrder:
                HnSkillOrderReasonDialog
                        .newInstance("",HnSkillOrderReasonDialog.ReasonSkillCancel)
                        .setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                            @Override
                            public void sureClick(String reason) {
                                if (mSkillBiz != null && mBean != null){
                                    mSkillBiz.getOrderRefuse(mBean.getOrder_id(), reason);
                                }
                            }
                        })
                        .show(getSupportFragmentManager(),"");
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
        } else if (mSkillBiz.OrderRefuse.equals(type) ) {
            getInitData();
            changeMsgState(false, mSkillBiz.OrderRefuse.equals(type) ? false : true, HnSkillConstans.ORDER_WaitTake);
        }else if(mSkillBiz.OrderAccept.equals(type)){
            getInitData();
            changeMsgState(false, mSkillBiz.OrderRefuse.equals(type) ? false : true, HnSkillConstans.ORDER_WaitTake);

            if(mBean!=null){
                HnChatActivity.luncher(HnSkillOrderReceivingDetailActivity.this, new HnChatFriendMsgBean(mBean.getUser_id(),
                        mBean.getUser_avatar(),
                        mBean.getUser_nickname()), false);
            }
        } else if (mSkillBiz.OrderSendStart.equals(type)) {
            getInitData();
            changeMsgState(false, true, HnSkillConstans.ORDER_WaitServe);
        } else if (mSkillBiz.OrderApplyFinish.equals(type)) {
            getInitData();
            HnToastUtils.showToastShort("提交成功，等待老板确认");
            changeMsgState(false, true, HnSkillConstans.ORDER_Running);
        }else if (mSkillBiz.OrderCancel.equals(type)){
            getInitData();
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
        } else if (mSkillBiz.OrderRefuse.equals(type) || mSkillBiz.OrderAccept.equals(type)
                || mSkillBiz.OrderSendStart.equals(type)) {
            HnToastUtils.showToastShort(msg);
        } else if (mSkillBiz.OrderApplyFinish.equals(type)) {
            if (!TextUtils.isEmpty(msg)){
                HnToastUtils.showBottomToast(msg);
            }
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
        if (HnSkillConstans.isRefund(mBean.getOrder_status())) {
            HnOrderRefundDetailActivity.luncher(this, mOrderId, false);
            finish();
            return;
        }
        mTvRemark.setText(TextUtils.isEmpty(mBean.getOrder_remark())?"-":mBean.getOrder_remark());

        tvOrderNum.setText(mBean.getOrder_count() + "");

        mTvUserName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));
        FrescoExtKt.setControllerDefUrl(mIvSkillImg, mBean.getUser_avatar());
        mTvSkillName.setText(mBean.getSkill_name());

        mTvRefundType.setText("all".equals(mBean.getRefund_category()) ? R.string.full_refund : R.string.rebates);
        mTvRefundPrice.setText(String.format("%1s%2s",mBean.getRefund_coin(),HnAppConfigUtil.getDiamondName()));
        mTvRefundReason.setText(mBean.getRefund_reason());

        mTvIncome.setText(HnUtils.setTwoPoint(mBean.getOrder_dot()) + HnAppConfigUtil.getDotName());
        mTvOrderNumber.setText(mBean.getOrder_number());
        if (TextUtils.isEmpty(mBean.getOrder_create_time()) || "0".equals(mBean.getOrder_create_time())){
            mTvUnderTime.setText("-");
        }else {
            mTvUnderTime.setText(HnDateUtils.dateFormat(mBean.getOrder_create_time(), "yyyy-MM-dd HH:mm"));
        }
        if (TextUtils.isEmpty(mBean.getOrder_start_time()) || "0".equals(mBean.getOrder_start_time())){
            mTvStartTime.setText("-");
        }else {
            mTvStartTime.setText(HnDateUtils.dateFormat(mBean.getOrder_start_time(), "yyyy-MM-dd HH:mm"));
        }
        if (TextUtils.isEmpty(mBean.getOrder_finish_time()) || "0".equals(mBean.getOrder_finish_time())){
            mTvFinishTime.setText("-");
        }else {
            mTvFinishTime.setText(HnDateUtils.dateFormat(mBean.getOrder_finish_time(), "yyyy-MM-dd HH:mm"));
        }

        mTvAccompanyType.setText(mBean.getOrder_accompany_type());
        mTvAccompanyTime.setText(mBean.getOrder_skill_unit());

        mTvState.setText(HnSkillConstans.getOrderList(mBean.getOrder_status(), false));
        setOrderState(mBean.getOrder_status());
    }

    private void setOrderState(String state) {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);

        mTvTakeOrder.setVisibility(View.GONE);
        mTvRefuse.setVisibility(View.GONE);
        mTvToServer.setVisibility(View.GONE);
        mTvSubmitResult.setVisibility(View.GONE);
        mTvChangeResult.setVisibility(View.GONE);
        mTvHaveComm.setVisibility(View.GONE);

        mLlFinishTime.setVisibility(View.GONE);
        mLlStartTime.setVisibility(View.GONE);
        tvRefruseOrder.setVisibility(View.GONE);
        llReturn.setVisibility(View.GONE);

        switch (state) {
            case HnSkillConstans.ORDER_WaitTake://待接单

                mOrderStep = 0;

//                mTvRefuse.setVisibility(View.VISIBLE);
                mTvTakeOrder.setVisibility(View.VISIBLE);
                tvRefruseOrder.setVisibility(View.VISIBLE);

                break;
            case HnSkillConstans.ORDER_WaitServe://待服务
            case HnSkillConstans.ORDER_AdvancedApply:
                if (HnSkillConstans.ORDER_AdvancedApply.equals(state)) {
                }

                mOrderStep = 1;
                mTvToServer.setVisibility(View.VISIBLE);

                break;
            case HnSkillConstans.ORDER_Running://进行中
            case HnSkillConstans.ORDER_WaitUserSure:
            case HnSkillConstans.ORDER_CheckReject:
                mLlStartTime.setVisibility(View.VISIBLE);


                mOrderStep = 2;

                if(HnSkillConstans.ORDER_Running.equals(state)){


                }
                if (HnSkillConstans.ORDER_CheckReject.equals(state)) {
                    mTvChangeResult.setVisibility(View.VISIBLE);
                    mTvIncome.setText(String.format("%1s%2s",HnUtils.setTwoPoint(mBean.getOrder_get_dot()) , HnAppConfigUtil.getDotName()));
                } else if (HnSkillConstans.ORDER_WaitUserSure.equals(state)) {
                    mTvIncome.setText(String.format("%1s%2s",HnUtils.setTwoPoint(mBean.getOrder_get_dot()) , HnAppConfigUtil.getDotName()));
                } else {
                    mTvSubmitResult.setVisibility(View.VISIBLE);
                }

                break;
            case HnSkillConstans.ORDER_Cancel://已取消
                mTvIncome.setText(String.format("0%1s",HnAppConfigUtil.getDotName()));
                mLlFinishTime.setVisibility(View.VISIBLE);
//               (String.format("原因：%1s" ,mBean.getOrder_cancel_desc()));
                break;
            case HnSkillConstans.ORDER_Refuse://已拒绝
                mLlFinishTime.setVisibility(View.VISIBLE);
                mTvIncome.setText(String.format("0%1s",HnAppConfigUtil.getDotName()));
                llReturn.setVisibility(View.VISIBLE);
                break;
            case HnSkillConstans.ORDER_WaitComment://已完成
            case HnSkillConstans.ORDER_Finish:
            default:
                mLlFinishTime.setVisibility(View.VISIBLE);
                mLlStartTime.setVisibility(View.VISIBLE);

                if (HnSkillConstans.ORDER_WaitComment.equals(state)) {
                    mTvHaveComm.setVisibility(View.GONE);
                }else {
                    mTvHaveComm.setVisibility(View.VISIBLE);
                }
                mTvIncome.setText(String.format("%1s%2s",HnUtils.setTwoPoint(mBean.getOrder_get_dot()) , HnAppConfigUtil.getDotName()));
                mOrderStep = 3;


                break;


        }


    }

    @Override
    protected void onStop() {
        super.onStop();
        if (mBean != null)
            EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChangeOrderState, mOrderId, mBean.getOrder_status()));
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
//            changeMsgState(false, true, HnSkillConstans.ORDER_Running);
        }
    }




    private void changeMsgState(boolean isAgain, boolean accept, String orderState) {
        EventBus.getDefault().post(new EventBusBean(0,HnSkillConstans.EventBus_ChatChangeState,""));

    }

}
