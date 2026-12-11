package com.yuyin.live.ui.heartbeat.fragment;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.jakewharton.rxbinding2.view.RxView;
import com.reslibrarytwo.model.HnHeartbeatAgainOrderModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.dailog.HnRechargeHearBeatDialog;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.heartbeat.dialog.HnHeartbeatAlertDialog;
import com.yuyin.live.ui.heartbeat.dialog.HnHeartbeatRenewalDialog;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/**
 * 创建日期：2022/3/28 10:02 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：心动通话-老板视角
 */
public class HnCallVoiceBossFragment extends HnCallVoiceFragment {
    //换一位时间为90秒
    private static final int CALL_REPLACE_MAX_DURATION = 90;

    //通话中的时间
    TextView mTvCallingTime;
    //通话结束标题
    TextView mTvCallEndTitle;
    //通话结束提示
    TextView mTvCallEndTips;

    //结束服务状态容器，用来控制显示和隐藏
    ConstraintLayout mContainerCallEndStatus;
    //结束服务按钮
    ConstraintLayout mClCallEndBtn;
    //结束服务按钮的时长
    TextView mTvCallEndTime;
    //继续通话按钮
    ConstraintLayout mClContinueWaitingBtn;
    //货币的数量
    TextView mTvCoin;

    //通话中断状态容器，用来控制显示和隐藏
    ConstraintLayout mContainerCallDroppedStatus;
    //离开按钮
    ImageView mIvLeave;
    //私信按钮
    ImageView mIvChat;
    ImageView mIvChatText;
    ImageView mIvContinueWaitingText;

    //换一位倒计时
    private Disposable mCallReplaceCountdown = null;
    //通话中倒计时
    private Disposable mCallingCountdown = null;
    //结束服务倒计时
    private Disposable mCallEndServiceCountdown = null;


    public void calling() {
        HnLogUtils.e("onCalling....");
        startHeartBeat();
        startCallingCountdown();
        if (mCallVoiceController != null && !mCallVoiceController.isReplaceTechnician()) {
            startCallReplaceCountdown();
        }
    }

    //通话中倒计时时长
    private int mCallingCountdownDuration;

    /**
     * 启动通话中倒计时
     */
    private void startCallingCountdown() {
        mCallingCountdownDuration = mCallingTime;
        mCallingCountdown = createCountdown()
                .subscribe(time -> {
                    mCallingCountdownDuration--;
                    HnLogUtils.d("mCallingCountdownDuration=" + mCallingCountdownDuration + ",mRenewalTime=" + mRenewalTime);
                    setCallingTime(mCallingCountdownDuration);
                    //最后两分钟显示续费弹窗
                    if (mCallingCountdownDuration == mRenewalTime) {
                        HnLogUtils.d("续费弹窗显示");
                        showRenewalDialog(mOrderPrice, mRenewalTime);
                    }
                    if (mCallingCountdownDuration <= 0) {
                        stopCallingCountdown();
                        callEnd();
                    }
                });
    }


    private HnHeartbeatRenewalDialog mRenewalDialog = null;

    /**
     * 显示续费弹窗
     *
     * @param coin 金额
     * @param time 时间
     */
    private void showRenewalDialog(String coin, long time) {
        String timeStr = calculateMinute(time) <= 0 ? "" : calculateMinute(time) + "分钟";
        mRenewalDialog = HnHeartbeatRenewalDialog.getInstance(true, coin, timeStr);
        mRenewalDialog.setOnConfirmListener(new HnHeartbeatRenewalDialog.OnConfirmListener() {
            @Override
            public void onConfirm(boolean isBoss) {
                if (isRechargeCoin()) {
                    rechargeCoin(new HnRechargeHearBeatDialog.OnRechargeListener() {
                        @Override
                        public void onRechargeSuccess(String orderId) {
                            //充值成功
                            if (mConfig != null) {
                                mConfig.setUser_technician_coin(HnUserControl.getInstance().getUserDiamond());
                                HnLogUtils.d("recharge success = user_technician_coin：" + mConfig.getUser_technician_coin());
                            }
                            mCallBiz.renewalVoiceCall(mOrderId);
                        }
                    });
                } else {
                    mCallBiz.renewalVoiceCall(mOrderId);
                }
            }
        });
        mRenewalDialog.show(getChildFragmentManager(), HnHeartbeatRenewalDialog.class.getSimpleName());
    }

    public void closeRenewalDialog() {
        closeDialogFragment(mRenewalDialog);
    }
    public void closeReplaceDialog(){
        closeDialogFragment(mReplaceDialog);
    }
    @Override
    protected void closeCallingDialog() {
        super.closeCallingDialog();
        closeRenewalDialog();
        closeReplaceDialog();
    }

    /**
     * 停止通话中倒计时
     */
    private void stopCallingCountdown() {
        if (mCallingCountdown != null) {
            mCallingCountdown.dispose();
            mCallingCountdown = null;
        }
    }


    private HnHeartbeatAlertDialog mReplaceDialog;

    /**
     * 启动换一位倒计时
     */
    @SuppressLint("CheckResult")
    private void startCallReplaceCountdown() {
        mTvRightButton.setVisibility(View.VISIBLE);
        RxView.clicks(mTvRightButton)
                .subscribe((v) -> {
                    mReplaceDialog = HnHeartbeatAlertDialog.getInstance(HnUiUtils.getString(R.string.change_technician_hint),
                            HnUiUtils.getString(R.string.change_technician_cancel_hint), HnUiUtils.getString(R.string.change_technician_confirm_hint));
                    mReplaceDialog.setOnConfirmListener(new HnHeartbeatAlertDialog.OnConfirmListener() {
                        @Override
                        public void onConfirm() {
                        }

                        @Override
                        public void onCancel() {
                            mCallBiz.changeTechnician(mOrderId);
                        }
                    });
                    mReplaceDialog.show(getChildFragmentManager(), "replaceDialog");
                });
        mTvRightButton.setText("换一位\n" + CALL_REPLACE_MAX_DURATION + "s");
        mCallReplaceCountdown = createCountdown()
                .subscribe(time -> {
                    int seconds = (int) (CALL_REPLACE_MAX_DURATION - time);
                    if (mTvRightButton != null) {
                        mTvRightButton.setText("换一位\n" + seconds + "s");
                    }
                    if (seconds <= 0) {
                        stopCallReplaceCountdown();
                    }
                });
    }

    /**
     * 停止换一位倒计时
     */
    private void stopCallReplaceCountdown() {
        if (mTvRightButton != null) {
            mTvRightButton.setVisibility(View.GONE);
        }
        if (mCallReplaceCountdown != null) {
            mCallReplaceCountdown.dispose();
            mCallReplaceCountdown = null;
        }
    }


    /**
     * 启动结束服务10s倒计时
     */
    private void startCallEndServiceCountdown() {
        stopCallEndServiceCountdown();
        mTvCallEndTime.setText(String.format("（%ss后自动结束）", mAutoEndWaitingTime));
        mCallEndServiceCountdown = createCountdown()
                .subscribe(time -> {
                    int seconds = (int) (mAutoEndWaitingTime - time);
                    mTvCallEndTime.setText(String.format("（%ss后自动结束）", seconds));
                    if (seconds <= 0) {
                        endService();
                    }
                });
    }


    /**
     * 停止结束服务10s倒计时
     */
    private void stopCallEndServiceCountdown() {
        if (mCallEndServiceCountdown != null) {
            mCallEndServiceCountdown.dispose();
            mCallEndServiceCountdown = null;
        }
    }

    @Override
    public void callEnd() {
        closeCallingDialog();
        mPlayWithModel.setCallVoiceStatus(HnHeartbeatCallVoiceActivity.CALL_END_STATUS);
        stopHeartBeatObservable();
        showCallVoiceControlContainer(false);
        HnLogUtils.e("onCallEnd....");
        mTvCallingTime.setText("");
        //显示通话结束文案
        setCallEndTitle(false);
        //显示结束服务状态按钮
        mContainerCallEndStatus.setVisibility(View.VISIBLE);
        mTvCoin.setText(String.format("（%s%s）", mOrderPrice, HnAppConfigUtil.getDiamondName()));
        startCallEndServiceCountdown();
    }


    /**
     * 结束服务
     */
    private void endService() {
        stopCallEndServiceCountdown();
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @SuppressLint("CheckResult")
    @Override
    public void onCallDropped() {
        closeCallingDialog();
        stopCallEndServiceCountdown();
        HnLogUtils.e("onCallDropped....");
        showCallVoiceControlContainer(false);
        stopAllCountdown();
        mTvCallingTime.setText("");
        setCallEndTitle(false);
        mTvCallEndTitle.setText(HnUiUtils.getString(R.string.call_dropped));
        mTvCallEndTips.setText(HnUiUtils.getString(R.string.call_dropped_tips));
        mContainerCallDroppedStatus.setVisibility(View.VISIBLE);
        mTvRightButton.setVisibility(View.VISIBLE);
        mTvRightButton.setText("投诉");
        RxView.clicks(mTvRightButton)
                .subscribe((v) -> {
                    HnWebActivity.luncher(mActivity, "常见问题", HnUserControl.getInstance().getUserInfo().getCustomer_service_url(), HnWebActivity.Help);
                });
    }

    /**
     * 创建倒计时
     */
    private Observable<Long> createCountdown() {
        return Observable.interval(1, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    @Override
    protected int getCallStatusContentViewId() {
        return R.layout.fragment_call_voice_boss;
    }


    @Override
    protected void initCallViews(View callContentView) {
        mTvCallingTime = callContentView.findViewById(R.id.tv_calling_time);
        mTvCallEndTitle = callContentView.findViewById(R.id.tv_call_end_title);
        mTvCallEndTips = callContentView.findViewById(R.id.tv_call_end_tips);

        mContainerCallEndStatus = callContentView.findViewById(R.id.container_call_end_status);
        mClCallEndBtn = callContentView.findViewById(R.id.cl_call_end_btn);
        mTvCallEndTime = callContentView.findViewById(R.id.tv_call_end_time);
        mClContinueWaitingBtn = callContentView.findViewById(R.id.cl_continue_waiting_btn);
        mTvCoin = callContentView.findViewById(R.id.tv_coin);

        mContainerCallDroppedStatus = callContentView.findViewById(R.id.container_call_dropped_status);
        mIvLeave = callContentView.findViewById(R.id.iv_leave);
        mIvChat = callContentView.findViewById(R.id.iv_chat);

        mIvChatText = callContentView.findViewById(R.id.iv_chat_text);
        mIvContinueWaitingText = callContentView.findViewById(R.id.iv_continue_waiting_text);


        initListener();
    }

    @SuppressLint("CheckResult")
    private void initListener() {
        //结束通话
        RxView.clicks(mClCallEndBtn)
                .subscribe((v) -> {
                    endService();
                });

        //继续通话
        RxView.clicks(mClContinueWaitingBtn)
                .subscribe((v) -> {
                    //点击继续通话的时候，关闭自动结束服务按钮的倒计时，防止继续通话接口成功后，页面销毁了
                    stopCallEndServiceCountdown();
                    if (isRechargeCoin()) {
                        rechargeCoin(new HnRechargeHearBeatDialog.OnRechargeListener() {
                            @Override
                            public void onRechargeSuccess(String orderId) {
                                //充值成功
                                if (mConfig != null) {
                                    mConfig.setUser_technician_coin(HnUserControl.getInstance().getUserDiamond());
                                    HnLogUtils.d("recharge success = user_technician_coin：" + mConfig.getUser_technician_coin());
                                }
                                //充值成功，继续通话
                                mCallBiz.againOrder(mOrderId);
                            }
                        });
                    } else {
                        mCallBiz.againOrder(mOrderId);
                    }
                });

        //离开
        RxView.clicks(mIvLeave)
                .subscribe((v) -> {
                    endService();
                });

        //私信
        RxView.clicks(mIvChat)
                .subscribe((v) -> {
                    goToChatPage();
                });
    }


    @Override
    protected void initData() {
        skin(mClContinueWaitingBtn, mIvChat);
        mIvChatText.setImageResource(isSuperOrder ? R.drawable.icon_heartbeat_private_chat_text_super : R.drawable.icon_heartbeat_private_chat_text);
        mIvContinueWaitingText.setImageResource(isSuperOrder ? R.drawable.icon_heartbeat_continue_call_text_super : R.drawable.icon_heartbeat_continue_call_text);

        if (mPlayWithModel != null && mPlayWithModel.getCallVoiceStatus() == HnHeartbeatCallVoiceActivity.CALL_DROPPED_STATUS) {
            onCallDropped();
        } else {
            calling();
        }
    }


    @Override
    public void requestSuccess(String type, String response, Object obj) {
        super.requestSuccess(type, response, obj);
        if (getActivity() == null || getActivity().isFinishing() || mCallBiz == null) {
            return;
        }
        if (mCallBiz.HEARTBEAT_AGAIN_ORDER.equals(type)) {
//            HnToastUtils.showToastShort("继续通话成功");
            HnHeartbeatAgainOrderModel model = (HnHeartbeatAgainOrderModel) obj;
            mOrderId = model.getD().getUser_release_order_id();
            mPlayWithModel.setRelease_order_id(mOrderId);
            clearPlayWith();
            if (mCallVoiceController != null) {
                //继续通话，修改标志位为true，产品说继续通话也不显示
                mCallVoiceController.setReplaceTechnician(true);
                mCallVoiceController.destroyEngineAndCreate(mOrderId);
                mCallVoiceController.showCallFragment();
            }
        } else if (mCallBiz.HEARTBEAT_CHANGE_TECHNICIAN.equals(type)) {
            //关闭心跳
            stopHeartBeatObservable();
            //换一位达人
            if (mCallVoiceController != null) {
                //替换成功后，修改标志位为true，一次订单只有一次换一位的机会
                mCallVoiceController.setReplaceTechnician(true);
                clearPlayWith();
                mCallVoiceController.showCallFragment();
            }
        } else if (mCallBiz.HEARTBEAT_RENEWAL_VOICE_CALL.equals(type)) {
            //续费订单时长成功
//            HnToastUtils.showCenterToast("续费订单时长成功");
            mCallingCountdownDuration += mCallingTime;
        }
    }

    /**
     * 清除陪玩数据，走重新呼叫流程
     */
    private void clearPlayWith() {
        mPlayWithModel.setUser_id("");
        mPlayWithModel.setUser_avatar("");
        mPlayWithModel.setUser_number("");
        mPlayWithModel.setCallVoiceStatus(HnHeartbeatCallVoiceActivity.WAITING_CONNECTION_STATUS);
    }

    /**
     * 是否需要充值银石
     */
    private boolean isRechargeCoin() {
        if (mConfig == null) {
            return true;
        }
        BigDecimal coin = new BigDecimal(mOrderPrice);
        BigDecimal userCoin = new BigDecimal(mConfig.getUser_technician_coin());
//        BigDecimal userCoin = new BigDecimal(HnUserControl.getInstance().getUserDiamond());
        return userCoin.compareTo(coin) < 0;
    }

    /**
     * 充值
     */
    private void rechargeCoin(HnRechargeHearBeatDialog.OnRechargeListener listener) {
        if (mConfig == null) {
            return;
        }
        HnLogUtils.d("user_technician_coin：" + mConfig.getUser_technician_coin());
        BigDecimal coin = new BigDecimal(mOrderPrice);
        BigDecimal userCoin = new BigDecimal(mConfig.getUser_technician_coin());
//        BigDecimal userCoin = new BigDecimal(HnUserControl.getInstance().getUserDiamond());
        String rechargeCoin = coin.subtract(userCoin).multiply(new BigDecimal(mConfig.getMoney_to_coin())).toPlainString();
        HnRechargeHearBeatDialog dialog = HnRechargeHearBeatDialog.getInstance(rechargeCoin, mConfig.getMoney_to_coin());
        dialog.setOnRechargeListener(listener);
        dialog.show(getChildFragmentManager(), HnRechargeHearBeatDialog.class.getSimpleName());
    }


    /**
     * 设置剩余通话时间
     *
     * @param time 时间
     */
    private void setCallingTime(int time) {
        String timeStr = DateUtils.secondToTimeDayWithoutText(time);
        mTvCallingTime.setText("剩余通话时长 " + timeStr);
    }


    /**
     * 设置通话结束标题隐藏和显示
     *
     * @param isGone true 隐藏 false显示
     */
    private void setCallEndTitle(boolean isGone) {
        mTvCallEndTitle.setVisibility(isGone ? View.GONE : View.VISIBLE);
        mTvCallEndTips.setVisibility(isGone ? View.GONE : View.VISIBLE);
    }

    /**
     * 停止所有的倒计时
     */
    private void stopAllCountdown() {
        stopCallReplaceCountdown();
        stopCallingCountdown();
        stopCallEndServiceCountdown();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopAllCountdown();
        stopHeartBeatObservable();
    }
}
