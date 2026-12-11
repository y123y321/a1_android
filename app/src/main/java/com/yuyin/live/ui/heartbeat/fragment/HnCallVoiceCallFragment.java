package com.yuyin.live.ui.heartbeat.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.jakewharton.rxbinding2.view.RxView;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.bean.HnAcceptVoiceCallBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.heartbeat.dialog.HnHeartbeatAlertDialog;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceActivity;

import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 创建日期：2022/3/28 10:02 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：心动通话-呼叫流程
 */
public class HnCallVoiceCallFragment extends HnCallVoiceFragment implements BaseRequestStateListener {
    @Override
    protected void initCallViews(View callContentView) {
        mClRoot = callContentView.findViewById(R.id.cl_root);
        mClBossHeadContainer = callContentView.findViewById(R.id.cl_boss_head_container);
        mClNormalHeadContainer = callContentView.findViewById(R.id.cl_normal_head_container);

        mFivBossHead = callContentView.findViewById(R.id.fiv_boss_head);
        mSvgLoveHead = callContentView.findViewById(R.id.svg_love_head);
        mFivNormalHead = callContentView.findViewById(R.id.fiv_normal_head);

        mSvgXindiantu = callContentView.findViewById(R.id.svg_xindiantu);
        mSvgConnectionSuccess = callContentView.findViewById(R.id.svg_connection_success);
        mSvgLoveUp = callContentView.findViewById(R.id.svg_love_up);

        mTvCallTitle = callContentView.findViewById(R.id.tv_call_title);
        mTvCallWaitingTime = callContentView.findViewById(R.id.tv_call_waiting_time);

        mIvCallEnd = callContentView.findViewById(R.id.iv_call_end);
        mTvCallEndTime = callContentView.findViewById(R.id.tv_call_end_time);
        mGroupCallEnd = callContentView.findViewById(R.id.group_call_end);
        mIvContinueWaiting = callContentView.findViewById(R.id.iv_continue_waiting);
        mGroupContinueWaiting = callContentView.findViewById(R.id.group_continue_waiting);
        mIvLeave = callContentView.findViewById(R.id.iv_leave);
        mGroupLeave = callContentView.findViewById(R.id.group_leave);

        mIvLeaveText = callContentView.findViewById(R.id.iv_leave_text);
        mIvContinueWaitingText = callContentView.findViewById(R.id.iv_continue_waiting_text);

        initListener();
    }

    ImageView mIvLeaveText;
    ImageView mIvContinueWaitingText;

    ConstraintLayout mClRoot;
    ConstraintLayout mClBossHeadContainer;
    ConstraintLayout mClNormalHeadContainer;
    //老板的头像
    FrescoImageView mFivBossHead;
    //陪玩的头像占位符
    SVGAImageView mSvgLoveHead;
    //陪玩的头像
    FrescoImageView mFivNormalHead;

    //心电图动画
    SVGAImageView mSvgXindiantu;
    SVGAImageView mSvgConnectionSuccess;
    SVGAImageView mSvgLoveUp;

    //通话标题
    TextView mTvCallTitle;
    //通话等待时长
    TextView mTvCallWaitingTime;

    //通话结束按钮
    ImageView mIvCallEnd;
    //通话结束时长
    TextView mTvCallEndTime;
    //通话结束的容器，用于控制显示于隐藏
    Group mGroupCallEnd;

    //继续等待按钮
    ImageView mIvContinueWaiting;
    //继续等待的容器，用于控制显示于隐藏
    Group mGroupContinueWaiting;

    //现在离开按钮
    FrescoImageView mIvLeave;
    //现在离开的容器，用于控制显示于隐藏
    Group mGroupLeave;

    private boolean isBoss = true;

    //继续呼叫的次数
    private int mContinueCallCount = 0;
    //呼叫等待倒计时
    private Disposable mCallWaitingCountdown = null;
    //结束服务倒计时
    private Disposable mCallEndServiceCountdown = null;


    public static HnCallVoiceCallFragment newInstance() {
        HnCallVoiceCallFragment fragment = new HnCallVoiceCallFragment();
        return fragment;
    }


    public void call() {
        showCallVoiceControlContainer(true);
        String user_avatar = HnUserControl.getInstance().getUserInfo().getUser_avatar();
        String userGender = HnUserControl.getInstance().getUserInfo().getUser_gender();
        //更新头像边框 区别男女
        if (HnConstants.BOY.equals(userGender)) {
            mClBossHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_boss_head_stroke));
        } else {
            mClBossHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_normal_head_stroke));
        }

        //更新头像边框 区别男女
        if (HnConstants.BOY.equals(mPlayWithModel.getUser_gender())) {
            mClNormalHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_boss_head_stroke));
        } else {
            mClNormalHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_normal_head_stroke));
        }

        FrescoExtKt.setControllerDefUrlNoPlace(mFivBossHead, user_avatar, FrescoExtKt.Width_Size_Max);
        playHeadLoveAnimation();
        playXinDianTuAnimation(0);
        mTvCallTitle.setText("正在呼叫对方…");
        //mCallWaitingTime=初次连接时间，mContinueCallWaitingTime=连接成功过或者继续等待的时间
        int maxCallWaitingDuration = mContinueCallCount > 0 || mCallVoiceController.isCallingSuccess() ? mContinueCallWaitingTime : mCallWaitingTime;
        mTvCallWaitingTime.setText(maxCallWaitingDuration + "s");
        startCallWaitingCountdown(maxCallWaitingDuration);
    }

    private int mPointCount;

    /**
     * 开启呼叫等待时长的任务
     *
     * @param maxCallWaitingDuration 最大呼叫等待的时长
     */
    private void startCallWaitingCountdown(int maxCallWaitingDuration) {
        stopCallWaitingCountdown();
        mCallWaitingCountdown = createCountdown()
                .subscribe(time -> {
                    int seconds = (int) (maxCallWaitingDuration - time);
                    mTvCallWaitingTime.setText(seconds + "s");
                    startCallTextAnimation();
                    if (seconds <= 0) {
                        stopCallWaitingCountdown();
                        callFail();
                    }
                });
    }

    private void startCallTextAnimation() {
        if (mPointCount > 3) {
            mPointCount = 0;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < mPointCount; i++) {
            sb.append(".");
        }
        mTvCallTitle.setText("正在呼叫对方" + sb.toString());
        mPointCount++;
    }

    /**
     * 停止呼叫等待时长的任务
     */
    private void stopCallWaitingCountdown() {
        if (mCallWaitingCountdown != null) {
            mCallWaitingCountdown.dispose();
            mCallWaitingCountdown = null;
        }
    }

    /**
     * 加载并播放SVGA动画
     */
    private void loadPlaySVGAAnimation(String fileName, SVGAImageView svgaImageView, boolean isPlay) {
        SVGAUtilKt.loadSVGAFromAssets(svgaImageView, "heartbeat/" + fileName, new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                svgaImageView.setVideoItem(videoItem);
                if (isPlay) {
                    svgaImageView.startAnimation();
                }
                return null;
            }
        }, () -> {
            return null;
        });
    }


    /**
     * 播放成功动画
     *
     * @param user
     */
    private void playSuccessAnimation(HnAcceptVoiceCallBean.User user) {
        mSvgLoveUp.startAnimation();
        mSvgConnectionSuccess.startAnimation();
        mSvgLoveUp.setCallback(new SVGACallback() {
            @Override
            public void onPause() {
            }

            @Override
            public void onFinished() {
                if (mCallVoiceController != null) {
                    updatePlayWithModel();
                    if (mPlayWithModel.getCallVoiceStatus() != HnHeartbeatCallVoiceActivity.CALL_DROPPED_STATUS) {
                        mCallVoiceController.showCallingFragment(user != null);
                    }
                }
            }

            @Override
            public void onRepeat() {
            }

            @Override
            public void onStep(int frame, double percentage) {

            }
        });
        AnimatorSet step1Animator = step1Animator();
        AnimatorSet step2Animator = step2Animator();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(step1Animator, step2Animator);
        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
                super.onAnimationStart(animation);
                mFivNormalHead.setVisibility(View.VISIBLE);
                mSvgLoveHead.setVisibility(View.GONE);
            }
        });
        animatorSet.start();
    }

    private void updatePlayWithModel() {
        if (mUser != null) {
            //填充陪玩数据
            mPlayWithModel.setUser_avatar(mUser.getUser_avatar());
            mPlayWithModel.setUser_gender(mUser.getUser_gender());
            mPlayWithModel.setUser_nickname(mUser.getUser_nickname());
            mPlayWithModel.setUser_id(mUser.getUser_id());
            mPlayWithModel.setUser_number(mUser.getUser_number());
            mPlayWithModel.setRelease_order_id(mUser.getOrder_id());
        }
    }


    /**
     * 停止所有动画
     */
    private void stopAllAnimation() {
        stopXinDianTuAnimation();
        stopHeadLoveAnimation();
        mSvgLoveUp.stopAnimation();
        mSvgConnectionSuccess.stopAnimation();
    }

    /**
     * 停止所有倒计时
     */
    private void stopAllCountdown() {
        stopCallWaitingCountdown();
        stopCallEndServiceCountdown();
    }


    private void playXinDianTuAnimation(int loopCount) {
        mSvgXindiantu.setLoops(loopCount);
        loadPlaySVGAAnimation("call_voice_xindiantu.svga", mSvgXindiantu, true);
    }


    public void stopXinDianTuAnimation() {
        mSvgXindiantu.stopAnimation();
    }

    private void playHeadLoveAnimation() {
        loadPlaySVGAAnimation("call_voice_head_love.svga", mSvgLoveHead, true);
    }

    public void stopHeadLoveAnimation() {
        mSvgXindiantu.stopAnimation();
    }


    private HnAcceptVoiceCallBean.User mUser;

    @Override
    public void onConnectionSuccess(HnAcceptVoiceCallBean bean) {
        mCallVoiceController.setConnectionSuccess(true);
        HnAcceptVoiceCallBean.User user = null;
        if (bean == null) {
            HnLogUtils.e("onConnect`ionSuccess：陪玩视角");
            //陪玩视角
            //两边头像交换
            FrescoExtKt.setControllerDefUrlNoPlace(mFivBossHead, mPlayWithModel.getUser_avatar(), FrescoExtKt.Width_Size_Max);

            String user_avatar = HnUserControl.getInstance().getUserInfo().getUser_avatar();
            FrescoExtKt.setControllerDefUrlNoPlace(mFivNormalHead, user_avatar, FrescoExtKt.Width_Size_Max);
            //更新头像边框 区别男女
            if (HnConstants.BOY.equals(mPlayWithModel.getUser_gender())) {
                mClBossHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_boss_head_stroke));
            } else {
                mClBossHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_normal_head_stroke));
            }
            //更新头像边框 区别男女
            if (HnConstants.BOY.equals(HnUserControl.getInstance().getUserGender())) {
                mClNormalHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_boss_head_stroke));
            } else {
                mClNormalHeadContainer.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.icon_heartbeat_normal_head_stroke));
            }
        } else {
            HnLogUtils.e("onConnectionSuccess：老板视角");
            //老板视角
            user = bean.getData();
            FrescoExtKt.setControllerDefUrlNoPlace(mFivNormalHead, user.getUser_avatar(), FrescoExtKt.Width_Size_Max);
        }
        loadPlaySVGAAnimation("call_voice_head_love_up.svga", mSvgLoveUp, false);
        loadPlaySVGAAnimation("call_voice_connection_success.svga", mSvgConnectionSuccess, false);
        stopCallWaitingCountdown();
        mTvCallWaitingTime.setText("");
        mTvCallTitle.setText("");
        stopXinDianTuAnimation();
        playXinDianTuAnimation(1);
        mUser = user;
        mSvgXindiantu.setCallback(new SVGACallback() {
            @Override
            public void onPause() {

            }

            @Override
            public void onFinished() {
                playSuccessAnimation(mUser);
            }

            @Override
            public void onRepeat() {

            }

            @Override
            public void onStep(int frame, double percentage) {

            }
        });
    }

    /**
     * 头像缩放动画
     */
    private AnimatorSet step1Animator() {
        ObjectAnimator animator1 = ObjectAnimator.ofFloat(mFivNormalHead, "scaleX", 0, 1);
        ObjectAnimator animator2 = ObjectAnimator.ofFloat(mFivNormalHead, "scaleY", 0, 1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.setDuration(500);
        animatorSet.playTogether(animator1, animator2);
        return animatorSet;
    }

    /**
     * 两边头像碰撞动画
     */
    private AnimatorSet step2Animator() {
        int center = mClRoot.getWidth() / 2;
        int tranX_1 = center - mClBossHeadContainer.getRight();
        int tranX_2 = center - mClNormalHeadContainer.getLeft();
        int offset = (int) (mClRoot.getWidth() * 0.05f);
        ObjectAnimator animator1 = ObjectAnimator.ofFloat(mClBossHeadContainer, "translationX", tranX_1 + offset);
        ObjectAnimator animator2 = ObjectAnimator.ofFloat(mClNormalHeadContainer, "translationX", tranX_2 + -offset);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.playTogether(animator1, animator2);
        return animatorSet;
    }


    /**
     * 呼叫失败，没有人陪玩接单
     */
    private void callFail() {
        stopXinDianTuAnimation();
        showCallVoiceControlContainer(false);
        mTvCallTitle.setText("达人好像不在状态～");
        if (mContinueCallCount > 0 || mCallVoiceController.isCallingSuccess()) {
            //多次呼叫
            mTvCallWaitingTime.setText("选择别的达人试试吧");
            mTvCallWaitingTime.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white_t70));
            //结束服务按钮，继续等待按钮隐藏
            mGroupCallEnd.setVisibility(View.GONE);
            mGroupContinueWaiting.setVisibility(View.GONE);
            //现在离开按钮显示
            mGroupLeave.setVisibility(View.VISIBLE);
        } else {
            //第一次呼叫
            mTvCallWaitingTime.setText("");
            mTvCallEndTime.setText(String.format("（%ss后自动结束）", mReplaceAutoEndWaitingTime));
            //结束服务按钮，继续等待按钮显示
            mGroupCallEnd.setVisibility(View.VISIBLE);
            mGroupContinueWaiting.setVisibility(View.VISIBLE);
            startCallEndServiceCountdown();
        }
    }

    /**
     * 启动结束服务10s倒计时
     */
    private void startCallEndServiceCountdown() {
        stopCallEndServiceCountdown();
        mCallEndServiceCountdown = createCountdown()
                .subscribe(time -> {
                    int seconds = (int) (mReplaceAutoEndWaitingTime - time);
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
    private void initListener() {
        //结束服务
        RxView.clicks(mIvCallEnd)
                .subscribe((v) -> {
                    endService();
                });

        //继续等待
        RxView.clicks(mIvContinueWaiting)
                .subscribe((v) -> {
                    mCallBiz.continueMatch(mOrderId);
                });

        //现在离开
        RxView.clicks(mIvLeave)
                .subscribe((v) -> {
                    if (getActivity() != null) {
                        getActivity().finish();
                    }
                });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopAllCountdown();
        stopAllAnimation();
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
    protected int getCallContentViewId() {
        return R.layout.fragment_call_voice_call;
    }

    @Override
    protected int getCallStatusContentViewId() {
        return 0;
    }


    @Override
    protected void initData() {
        skin(mIvContinueWaiting, mIvLeave);
        mIvLeaveText.setImageResource(isSuperOrder ? R.drawable.icon_heartbeat_leave_text_super : R.drawable.icon_heartbeat_leave_text);
        mIvContinueWaitingText.setImageResource(isSuperOrder ? R.drawable.icon_heartbeat_continue_waiting_text_super : R.drawable.icon_heartbeat_continue_waiting_text);
        HnLogUtils.e("call...user：" + mPlayWithModel.getUser_id());
        if (TextUtils.isEmpty(mPlayWithModel.getUser_id())) {
            HnLogUtils.e("call...老板视角");
            isBoss = true;
            //老板视角
            call();
        } else {
            isBoss = false;
            HnLogUtils.e("call...陪玩视角");
            //陪玩视角
            mClRoot.post(new Runnable() {
                @Override
                public void run() {
                    onConnectionSuccess(null);
                }
            });
        }
    }

    @Override
    protected void hangUp() {
        String des = HnUiUtils.getString(isBoss ? R.string.boss_hang_up_voice_hint : R.string.normal_hang_up_voice_hint);
        String cancelText = HnUiUtils.getString(R.string.normal_determine_hint);
        String confirmText = HnUiUtils.getString(R.string.normal_cancel_hint);
        HnHeartbeatAlertDialog dialog = HnHeartbeatAlertDialog.getInstance(des, cancelText, confirmText);
        dialog.setOnConfirmListener(new HnHeartbeatAlertDialog.OnConfirmListener() {
            @Override
            public void onConfirm() {
            }

            @Override
            public void onCancel() {
                if(mCallVoiceController.isConnectionSuccess()){
                    //如果有成功连接过，证明双方有通话过，这里调用挂断通话。
                    mCallBiz.hangUpVoice(mOrderId);
                }else {
                    //取消订单
                    mCallBiz.cancelOrder(mOrderId);
                }
               /* if (mCallVoiceController.isConnectionSuccess()) {
                    //如果有成功连接过，证明双方有通话过，这里调用挂断通话。
                    if (isBoss) {
                        mCallBiz.cancelOrder(mOrderId);
                    } else {
                        mCallBiz.hangUpVoice(mOrderId);
                    }
                } else {
                    //没有成功连接过
                    if (isBoss) {
                        //取消
                        mCallBiz.cancelOrder(mOrderId);
                    } else {
                        //挂断
                        mCallBiz.hangUpVoice(mOrderId);
                    }
                }*/
            }
        });
        dialog.show(getChildFragmentManager());
    }

    @Override
    public void onCallDropped() {
        stopAllCountdown();
        stopAllAnimation();
        mPlayWithModel.setCallVoiceStatus(HnHeartbeatCallVoiceActivity.CALL_DROPPED_STATUS);
        updatePlayWithModel();
        if (mCallVoiceController != null) {
            mCallVoiceController.showCallingDroppedFragment(mUser != null);
        }
    }

    @Override
    protected void closeActivity() {
        stopAllCountdown();
        stopAllAnimation();
        super.closeActivity();
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        super.requestSuccess(type, response, obj);
        if (getActivity() == null || getActivity().isFinishing() || mCallBiz == null) {
            return;
        }
        if (mCallBiz.HEARTBEAT_CONTINUE_MATCH.equals(type)) {
            stopCallEndServiceCountdown();
            mGroupCallEnd.setVisibility(View.GONE);
            mGroupContinueWaiting.setVisibility(View.GONE);
            //继续匹配
            mContinueCallCount++;
            call();
        }
    }
}
