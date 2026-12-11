package com.yuyin.live.ui.heartbeat.fragment;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.RuntimeRationale;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnUserBubbleBean;
import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.biz.HnHeartBeatCallBiz;
import com.yuyin.live.base.dialog.BaseDialogFragment;
import com.yuyin.live.ui.heartbeat.dialog.HnHeartbeatAlertDialog;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoice;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceActivity;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceController;

import java.util.List;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/**
 * 创建日期：2022/3/31 7:34 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public abstract class HnCallVoiceFragment extends BaseFragment implements HnHeartbeatCallVoice, BaseRequestStateListener {
    //配置项
    protected HnHeartbeatConfigModel.Config mConfig;
    //呼叫等待的时长 80秒
    protected int mCallWaitingTime = 80;
    //继续呼叫等待的时长 60秒
    protected int mContinueCallWaitingTime = 60;
    //换一个通话结束自动结束服务时长 15秒
    protected int mReplaceAutoEndWaitingTime = 10;
    //通话结束自动结束服务时长 10秒
    protected int mAutoEndWaitingTime = 10;
    //单次通话倒计时时长 480秒
    protected int mCallingTime = 480;
    //即将结束通话提醒倒计时
    protected int mRenewalTime = 120;


    @BindView(R.id.iv_title)
    ImageView mIvTitle;
    //顶部右侧按钮
    @BindView(R.id.tv_right_button)
    TextView mTvRightButton;

    //操作面板
    @BindView(R.id.cl_control_container)
    ConstraintLayout mClControlContainer;
    //禁音按钮
    @BindView(R.id.iv_mute)
    ImageView mIvMute;
    //挂断按钮
    @BindView(R.id.iv_dropped)
    ImageView mIvDropped;
    //免提按钮
    @BindView(R.id.iv_handset)
    ImageView mIvHandset;

    //拨打容器
    @BindView(R.id.cl_call_container)
    ConstraintLayout mClCallContainer;

    //用户信息容器
    @BindView(R.id.cl_user_info_container)
    ConstraintLayout mClUserInfoContainer;
    //提示语句
    @BindView(R.id.tv_tips)
    TextView mTvTips;
    //用户头像边框
    @BindView(R.id.iv_user_head_stroke)
    ImageView mIvUserHeadStroke;
    //用户头像
    @BindView(R.id.fiv_user_head)
    FrescoImageView mFivUserHead;
    //用户名称
    @BindView(R.id.tv_user_name)
    TextView mTvUserName;

    //拨打中状态的容器
    @BindView(R.id.cl_call_status_container)
    ConstraintLayout mClCallStatusContainer;

    //订单Id
    protected String mOrderId;
    //订单的类型
    protected boolean isSuperOrder;
    //订单的金额
    protected String mOrderPrice;

    protected HnHeartBeatCallBiz mCallBiz;

    protected HnSkillOrderCenterModel.DBean.ListBean mPlayWithModel;

    protected boolean isMute = true;

    protected boolean isHandset = false;

    protected HnHeartbeatCallVoiceController mCallVoiceController;

    @Override
    public void setCallVoiceController(HnHeartbeatCallVoiceController callVoiceController) {
        mCallVoiceController = callVoiceController;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = super.onCreateView(inflater, container, savedInstanceState);
        mCallBiz = new HnHeartBeatCallBiz(getActivity());
        mCallBiz.setListener(this);
        if (mCallVoiceController != null) {
            updateConfig(mCallVoiceController.getConfig());
            mPlayWithModel = mCallVoiceController.getPlayWithModel();
            if (mPlayWithModel != null) {
                isSuperOrder = HnConstants.HeartBeat.SUPER_ORDER.equals(mPlayWithModel.getOrder_type());
                mOrderId = mPlayWithModel.getRelease_order_id();
                mOrderPrice = mPlayWithModel.getOrder_coin();
                mIvTitle.setImageResource(isSuperOrder ? R.drawable.icon_heartbeat_super_call_voice_text : R.drawable.icon_heartbeat_normal_call_voice_text);
                if (mPlayWithModel.getCallVoiceStatus() == HnHeartbeatCallVoiceActivity.CALLING_STATUS) {
                    //拨打中的状态才去更新头像
                    updateUserUi();
                }
            }
        }
        updateHandset(isHandset);
        updateMuteState(isMute);
        return view;
    }

    @Override
    public void updateConfig(HnHeartbeatConfigModel.Config config) {
        mConfig = config;
        if (mConfig != null) {
            mCallWaitingTime = mConfig.getMatch_countdown1();
            mContinueCallWaitingTime = mConfig.getMatch_countdown2();
            mAutoEndWaitingTime = mConfig.getAuto_end_countdown1();
            mReplaceAutoEndWaitingTime = mConfig.getAuto_end_countdown2();
            mCallingTime = mConfig.getCall_countdown();
            mRenewalTime = mConfig.getEnd_remind_countdown();
        }
    }

    /**
     * 进入私信
     */
    protected void goToChatPage() {
        HnChatActivity.luncher(mActivity, new HnChatFriendMsgBean(mPlayWithModel.getUser_id(),
                mPlayWithModel.getUser_avatar(),
                mPlayWithModel.getUser_nickname(),
                "",
                new HnUserBubbleBean()
        ), false);
        if (mActivity != null) {
            mActivity.finish();
        }
    }


    private void updateUserUi() {
        if (mPlayWithModel == null) {
            return;
        }
        //更新头像
        FrescoExtKt.setControllerDefUrlNoPlace(mFivUserHead, mPlayWithModel.getUser_avatar(), FrescoExtKt.Width_Size_Max);

        //更新头像边框 区别男女
        if (HnConstants.BOY.equals(mPlayWithModel.getUser_gender())) {

            mIvUserHeadStroke.setImageResource(R.drawable.icon_heartbeat_boss_head_stroke);
            mTvUserName.setTextColor(ContextCompat.getColor(mActivity, R.color.heartbeat_boss_text_color));
        } else {
            mIvUserHeadStroke.setImageResource(R.drawable.icon_heartbeat_normal_head_stroke);
            mTvUserName.setTextColor(ContextCompat.getColor(mActivity, R.color.heartbeat_normal_text_color));
        }
        if (this instanceof HnCallVoiceBossFragment) {
            mTvTips.setText(HnUiUtils.getString(R.string.call_tips_boss));
        } else {
            mTvTips.setText(HnUiUtils.getString(R.string.call_tips_normal));
        }
        mTvUserName.setText( HnColorfulNicknameUtil.buildNickname(mPlayWithModel.getUser_nickname(), mPlayWithModel.getUser_colorful_nickname()));
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_call_voice;
    }

    @OnClick({R.id.iv_mute, R.id.iv_dropped, R.id.iv_handset})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            //静音
            case R.id.iv_mute:
//                new RxPermissions(this).request(Permission.RECORD_AUDIO)
//                        .subscribe(new Consumer<Boolean>() {
//                            @Override
//                            public void accept(@NonNull Boolean granted) throws Exception {
//                                if (mActivity == null || mActivity.isFinishing()) return;
//                                if (granted) {
//                                    isMute = !isMute;
//                                    updateMuteState(isMute);
//                                } else {
//                                    HnCheckPermissionUtil.getInstance().showToSettingDialog(mActivity,
//                                            String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
//                                                    TextUtils.join("\n", Permission.transformText(mActivity, Permission.RECORD_AUDIO))));
//                                }
//                            }
//                        });
                AndPermission.with(this)
                        .runtime()
                        .permission(Permission.RECORD_AUDIO)
                        .rationale(new RuntimeRationale())
                        .onGranted(new Action<List<String>>() {
                            @Override
                            public void onAction(List<String> data) {
                                if (mActivity == null || mActivity.isFinishing()) return;
                                isMute = !isMute;
                                updateMuteState(isMute);
                            }
                        })
                        .onDenied(new Action<List<String>>() {
                            @Override
                            public void onAction(List<String> permissions) {
                                // 这些权限被用户总是拒绝。
                                if (mActivity == null || mActivity.isFinishing()) return;
                                HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                        TextUtils.join("\n", Permission.transformText(getActivity(), permissions))));
                            }
                        }).start();
                break;
            //挂断
            case R.id.iv_dropped:
                hangUp();
                break;
            //免提
            case R.id.iv_handset:
                isHandset = !isHandset;
                updateHandset(isHandset);
                break;
        }
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        //填充拨打视图
        int callContentViewId = getCallContentViewId();
        if (callContentViewId != 0) {
            View callContentView = inflater.inflate(callContentViewId, container, false);
            mClUserInfoContainer.setVisibility(View.GONE);
            mClCallStatusContainer.setVisibility(View.GONE);
            mTvTips.setVisibility(View.GONE);
            updateCallLayout(callContentView);
            initCallViews(callContentView);
        }

        //填充拨打状态视图
        int callStatusContentViewId = getCallStatusContentViewId();
        if (callStatusContentViewId != 0) {
            View callStatusContentView = inflater.inflate(callStatusContentViewId, container, false);
            updateCallStatusLayout(callStatusContentView);
            initCallViews(callStatusContentView);
        }
    }

    protected int getCallContentViewId() {
        return 0;
    }

    protected abstract int getCallStatusContentViewId();

    protected abstract void initCallViews(View callContentView);

    protected void callEnd() {

    }

    /**
     * 更新拨打视图
     *
     * @param view 布局
     */
    private void updateCallLayout(View view) {
        mClCallContainer.removeAllViews();
        mClCallContainer.addView(view);
    }

    /**
     * 更新拨打中状态视图
     *
     * @param view 布局
     */
    private void updateCallStatusLayout(View view) {
        mClCallStatusContainer.removeAllViews();
        mClCallStatusContainer.addView(view);
    }

    protected HnHeartbeatAlertDialog mHangupDialog = null;

    /**
     * 手动挂断操作，子类也可重写此方法
     */
    protected void hangUp() {
        boolean isBoss = false;
        if (this instanceof HnCallVoiceBossFragment) {
            isBoss = true;
        }
        String des = HnUiUtils.getString(isBoss ? R.string.boss_hang_up_voice_hint : R.string.normal_hang_up_voice_hint);
        String cancelText = HnUiUtils.getString(R.string.normal_determine_hint);
        String confirmText = HnUiUtils.getString(R.string.normal_cancel_hint);
        mHangupDialog = HnHeartbeatAlertDialog.getInstance(des, cancelText, confirmText);
        mHangupDialog.setOnConfirmListener(new HnHeartbeatAlertDialog.OnConfirmListener() {
            @Override
            public void onConfirm() {
            }

            @Override
            public void onCancel() {
                mCallBiz.hangUpVoice(mOrderId);
            }
        });
        mHangupDialog.show(getChildFragmentManager());
    }


    /**
     * 关闭弹窗
     *
     * @param dialogFragment
     */
    protected void closeDialogFragment(BaseDialogFragment dialogFragment) {
        if (dialogFragment != null && dialogFragment.getDialog() != null && dialogFragment.getDialog().isShowing()) {
            dialogFragment.dismissAllowingStateLoss();
        }
    }

    /**
     * 关闭挂断弹窗
     */
    protected void closeHangupDialog() {
        closeDialogFragment(mHangupDialog);
    }

    /**
     * 关闭通话中的弹窗
     */
    protected void closeCallingDialog() {
        closeHangupDialog();
    }


    /**
     * 当手动挂断成功后续的操作，子类也可重写此方法
     */
    protected void onHangUpSuccess() {
        closeActivity();
    }

    protected void closeActivity() {
        if (getActivity() != null) {
            getActivity().finish();
        }
    }


    /**
     * 显示通话语音控制面板
     *
     * @param isShow true 显示 false不显示
     */
    public void showCallVoiceControlContainer(boolean isShow) {
        mClControlContainer.setVisibility(isShow ? View.VISIBLE : View.GONE);
        if (!isShow && mCallVoiceController != null) {
            updateMuteState(false);
            updateHandset(false);
        }
    }


    /**
     * 更新静音按钮状态
     *
     * @param isOpen true 打开 false关闭
     */
    public void updateMuteState(boolean isOpen) {
        mIvMute.setImageResource(isOpen ? R.drawable.icon_heartbeat_mute_close : R.drawable.icon_heartbeat_mute_open);
        if (mCallVoiceController != null) {
            mCallVoiceController.openMuteState(isOpen);
        }
    }

    /**
     * 退出房间，并销毁直播SDK
     */
    public void logoutRoomAndDestroyZGEngine() {
        if (mCallVoiceController != null) {
            mCallVoiceController.logoutRoomAndDestroyZGEngine();
        }
    }

    /**
     * 更新免提按钮状态
     *
     * @param isOpen true 打开 false关闭
     */
    public void updateHandset(boolean isOpen) {
        mIvHandset.setImageResource(isOpen ? R.drawable.icon_heartbeat_handset_open : R.drawable.icon_heartbeat_handset_close);
        if (mCallVoiceController != null) {
            mCallVoiceController.openHandset(isOpen);
        }
    }


    protected int calculateMinute(long l) {
        try {
            return (int) (l / 60);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public void requesting() {
        if (mCallVoiceController != null) {
            mCallVoiceController.showDoing("", null);
        }
    }


    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || getActivity().isFinishing() || mCallBiz == null) {
            HnWriteLogSDCard.writeLog("heartbeat：" + this.getClass().getName(), type, null);
            return;
        }
        HnWriteLogSDCard.writeLog("heartbeat：" + this.getClass().getName(), type, null);
        if (mCallVoiceController != null) {
            mCallVoiceController.done();
        }
        if (mCallBiz.HEARTBEAT_HANGUP.equals(type)) {
            //挂断电话
            onHangUpSuccess();
        } else if (mCallBiz.HEARTBEAT_CANCEL_ORDER.equals(type)) {
            //取消订单
            closeActivity();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || getActivity().isFinishing() || mCallBiz == null) {
            return;
        }
        if (mCallVoiceController != null) {
            mCallVoiceController.done();
        }
        HnToastUtils.showToastShort(msg);
    }


    //在房间心跳
    private Disposable mHeartBeatObservable;

    //开启心跳
    protected void startHeartBeat() {
        if (mPlayWithModel == null) {
            return;
        }
        if (TextUtils.isEmpty(mPlayWithModel.getRelease_order_id())) return;
        stopHeartBeatObservable();
        mHeartBeatObservable = Observable.interval(0, 5, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe((l) -> {
                    mCallBiz.voiceCallHeartbeat(mPlayWithModel.getRelease_order_id());
                });
    }

    //关闭心跳
    protected void stopHeartBeatObservable() {
        if (mHeartBeatObservable != null) {
            mHeartBeatObservable.dispose();
            mHeartBeatObservable = null;
        }
    }

    //换肤
    protected void skin(View... view) {
        if (view != null && view.length > 0) {
            for (View v : view) {
                if (v instanceof FrescoImageView) {
                    FrescoImageView frescoImageView = (FrescoImageView) v;
                    frescoImageView.setActualImageResource(isSuperOrder ? R.drawable.icon_heartbeat_long_button_blue : R.drawable.icon_heartbeat_long_button_pink);
                } else {
                    v.setBackground(ContextCompat.getDrawable(mActivity, isSuperOrder ? R.drawable.icon_heartbeat_small_button_blue : R.drawable.icon_heartbeat_small_button_pink));
                }
            }
        }
    }
}
