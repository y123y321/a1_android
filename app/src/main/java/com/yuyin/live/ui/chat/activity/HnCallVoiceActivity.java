package com.yuyin.live.ui.chat.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Vibrator;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.MessageBuilder;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.reslibrarytwo.bean.HnCallVoiceBean;
import com.reslibrarytwo.bean.HnCallImMatchBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnCallUserModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.hn.library.im.HnImInit;
import com.hn.library.im.TCChatRoomMgr;
import com.hn.library.im.TCLoginMgr;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.HnApplication;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnCallBiz;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.floatingview.OnFloatingViewCallback;
import com.yuyin.live.ui.chat.fragment.HnCallVoiceChatFragment;
import com.yuyin.live.ui.chat.fragment.HnCallVoiceController;
import com.yuyin.live.ui.chat.fragment.HnCallVoiceDialFragment;
import com.yuyin.live.ui.chat.fragment.HnCallVoiceReceiveFragment;
import com.yuyin.live.ui.gift.anim.GiftAnimationControl;
import com.yuyin.live.ui.gift.anim.GiftFrameLayout;
import com.yuyin.live.ui.gift.anim.GiftModel;
import com.yuyin.live.ui.gift.biganim.BigGiftActionManager;
import com.yuyin.live.ui.gift.biganim.BigGiftChannel;
import com.yuyin.live.ui.gift.biganim.HnBigGiftBean;
import com.yuyin.live.ui.chat.model.HnCallVoiceSendGiftEventBusBean;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;


import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

import static com.yuyin.live.biz.HnCallBiz.*;

import butterknife.BindView;
import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.callback.IZegoEventHandler;
import im.zego.zegoexpress.constants.ZegoRoomState;
import io.reactivex.functions.Consumer;

@Route(path = "/main/HnCallVoiceActivity", group = "app")
public class HnCallVoiceActivity extends BaseActivity implements TCChatRoomMgr.TCChatRoomListener,
        HnCallVoiceController, BaseRequestStateListener {
    private final int CALL_Check_Is_Start = 10016;

    @BindView(R.id.mIvBg)
    FrescoImageView mIvBg;
    @BindView(R.id.mViewBg)
    View mViewBg;
    @BindView(R.id.mIvUserHead)
    FrescoImageView mIvUserHead;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;
    @BindView(R.id.mTvContentAndTime)
    TextView mTvContentAndTime;
    @BindView(R.id.mTvNoticeHint)
    TextView mTvNoticeHint;

    @BindView(R.id.ivBack)
    ImageView ivBack;

    private HnCallVoiceDialFragment mFragmentDial;//接听中
    private HnCallVoiceReceiveFragment mFragmentReceive;//收到
    private HnCallVoiceChatFragment mFragmentChat;//主动打

    private TCChatRoomMgr mChatListener;
    private int mRestartPublishStreamNum = 0;//重新推流次数
    private String mRoomId;
    public MediaPlayer mMediaPlayer;
    private HnCallVoiceBean mRoomBean;
    private String mConnectUserSuccessType = CONNECT_Not;

    private boolean mOpenMic = true;//麦克风是否开启
    private boolean mOpenSpeak = false;//是否免提

    private HnCallBiz mCallBiz;
    private Gson mGson;

    private Vibrator mVibrator;
    private String mCallTime = "";//通话时长
    private OnTimeCountListener onTimeCountListener;
    private boolean mIsCompleteExitRoom = false;

    //礼物
    @BindView(R.id.mGiftFrame1)
    GiftFrameLayout mGiftFrame1;
    @BindView(R.id.mGiftFrame2)
    GiftFrameLayout mGiftFrame2;
    @BindView(R.id.mBigGift)
    BigGiftChannel mBigGift;
    private GiftAnimationControl mGiftAnimationControl;
    private BigGiftActionManager mBigGiftActionManager;



    public static void luncher(Context activity, HnCallVoiceBean bean, boolean havePermission) {
        activity.startActivity(new Intent(activity, HnCallVoiceActivity.class)
                .putExtra("bean", bean)
                .putExtra("havePermission", havePermission));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_call_voice;
    }
    private String mRecivedUserId;
    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setImmersionStatue();
        setSwipeBackEnable(false);
        mIsCompleteExitRoom = false;

        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }

        mRoomBean = getIntent().getParcelableExtra("bean");
        if (mRoomBean == null){
            HnToastUtils.showBottomToast("系统开小差了，请稍后重试~");
            finish();
            return;
        }
        mRoomId = "voice_" + mRoomBean.getCall_id();
        mCallBiz = new HnCallBiz(this);
        mCallBiz.setListener(this);
        mChatListener = TCChatRoomMgr.getInstance();
        mChatListener.setMessageListener(this);


        mFragmentDial = HnCallVoiceDialFragment.getInstance(mRoomBean);
        mFragmentReceive = HnCallVoiceReceiveFragment.getInstance(mRoomBean);
        mFragmentChat = HnCallVoiceChatFragment.getInstance(mRoomBean);

        mFragmentDial.setCallUserController(this);
        mFragmentReceive.setCallUserController(this);
        mFragmentChat.setCallUserController(this);

        if (mRoomBean == null) {
            HnCallVoiceBean bean = savedInstanceState.getParcelable("bean");
            if (bean != null && !TextUtils.isEmpty(bean.getCall_id())) {
                mRoomBean = bean;
            }
        }

        mRoomBean.setStatus(HnCallVoiceBean.CALL_WAIT);

        if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
            mRecivedUserId=  mRoomBean.getRecipient_match_user().getUser_id();
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.mFrame, mFragmentDial)
                    .commitAllowingStateLoss();
            FrescoExtKt.setControllerDefUrl(mIvBg, mRoomBean.getRecipient_match_user().getUser_avatar());
            FrescoExtKt.setControllerDefUrlNoPlace( mIvUserHead, mRoomBean.getRecipient_match_user().getUser_avatar());
            mTvUserName.setText(mRoomBean.getRecipient_match_user().getUser_name());
            mTvContentAndTime.setText("邀请你进行语音通话...");

            ivBack.setVisibility(View.VISIBLE);

        } else {
            mRecivedUserId = mRoomBean.getSender_match_user().getUser_id();
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.mFrame, mFragmentReceive)
                    .commitAllowingStateLoss();

            FrescoExtKt.setControllerDefUrl(mIvBg, mRoomBean.getSender_match_user().getUser_avatar());
            FrescoExtKt.setControllerDefUrlNoPlace(mIvUserHead, mRoomBean.getSender_match_user().getUser_avatar());
            mTvUserName.setText(mRoomBean.getSender_match_user().getUser_name());
            mTvContentAndTime.setText("邀请你进行语音通话...");

            ivBack.setVisibility(View.GONE);

        }
        mTvNoticeHint.setSelected(true);
        mTvNoticeHint.setText(mRoomBean.getRemind());

        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                killMySelf();
            }
        });

        if (mGiftAnimationControl == null) {
            mGiftAnimationControl = new GiftAnimationControl(mGiftFrame1, mGiftFrame2);
        }

        if (mRoomBean != null) {
            createEngine();
        }
    }

    /**
     * 初始化即构
     */
    @SuppressLint("WrongConstant")
    private void createEngine() {

        TtZegoInit.getInstance().createVoiceAPI();
        TtZegoInit.getInstance().addIZegoEventHandler(zegoEventHandler);
        TtZegoInit.getInstance().setLoginRoom(mRoomId);

        new RxPermissions(this).request(Permission.RECORD_AUDIO)
                .subscribe(new Consumer<Boolean>() {
                    @Override
                    public void accept(@NonNull Boolean granted) throws Exception {
                        if (isFinishing()) return;
                        if (granted){
                            openMic();
                        }else {
                            HnCheckPermissionUtil.getInstance().showToSettingDialog(HnCallVoiceActivity.this,
                                    String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                            TextUtils.join("\n", Permission.transformText(HnCallVoiceActivity.this, Permission.RECORD_AUDIO))));
                        }
                    }});


    }

    public void openMic(){
        TtZegoInit.getInstance().openMic(true);//打开麦克风
        TtZegoInit.getInstance().openSpeaker(true);//开启音频输出
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putParcelable("bean", mRoomBean);
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        HnCallVoiceBean bean = savedInstanceState.getParcelable("bean");
        if (bean != null && !TextUtils.isEmpty(bean.getCall_id())) {
            mRoomBean = bean;
        }
    }

    @Override
    public void getInitData() {
        if (mRoomBean == null || TextUtils.isEmpty(mRoomBean.getCall_id())) {
            finish();
            return;
        }
        mCallBiz.callIsEnd(mRoomBean.getCall_id());
        startMusic();
    }


    @Override
    public void onJoinGroupCallback(int code, String msg) {

    }


    @Override
    public void onReceiveMsg(int type, String content, V2TIMMessage timMessage) {
        try {
            if (TextUtils.isEmpty(content) || isFinishing()) return;
            JSONObject jsonObject = new JSONObject(content);
            String msgType = jsonObject.getString("type");
            if (mGson == null) mGson = new Gson();
            HnCallImMatchBean msg = mGson.fromJson(content, HnCallImMatchBean.class);
            matchImOrSocketMsg(msgType, content, msg.getData());
        } catch (Exception e) {
        }
    }


    @Override
    public void onGroupDelete(String roomId) {

    }

    //################################################################################################
    @Override
    public void onCallDialUserCancel() {
        hangupActivity(false);
    }

    @Override
    public void onCallReceiveUserRefuse() {
        hangupActivity(false);
    }

    @Override
    public void onCallReceiveUserAnswer(String userId, boolean answer) {
        stopMusic();

        if (answer) {
            startVibrator();
            mConnectUserSuccessType = CONNECT_Answer;
            mHandler.sendEmptyMessageDelayed(CALL_Check_Is_Start, 15 * 1000);
        } else {
            mConnectUserSuccessType = CONNECT_Success;
        }
        mTvContentAndTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_white));
        mTvContentAndTime.setText("正在连接中…");
        mViewBg.setBackgroundColor(0xe5292B31);
        stopMusic();
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.mFrame, mFragmentChat)
                .commitAllowingStateLoss();

        TtZegoInit.getInstance().openSpeaker(true);//开启音频输出
        TtZegoInit.getInstance().openMic(mOpenMic);//打开麦克风
        TtZegoInit.getInstance().setBuiltInSpeakerOn(mOpenSpeak);//开启音频输出
        TtZegoInit.getInstance().startPublishingStream(mRoomId + "_" + HnUserControl.getInstance().getUserId(),mRoomId);

    }

    @Override
    public void onCallOpenMic(boolean open) {
        mOpenMic = open;
        if (mFragmentChat != null) mFragmentChat.setMicOpenState(open);
        ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
        if (engine != null) {
            engine.muteMicrophone(!open);
        }
    }

    @Override
    public void onCallOpenSpeak(boolean open) {
        mOpenSpeak = open;
        if (mFragmentChat != null) mFragmentChat.setSpeakerOpenState(open);
        if (TtZegoInit.getInstance().getZegoAudioRoom() != null) {
            TtZegoInit.getInstance().setBuiltInSpeakerOn(open);
        }
    }

    @Override
    public void onCallChatHangup() {
        hangupActivity(false);
    }

    @Override
    public void onUpdateChatTime(String time) {
        if (mTvContentAndTime != null) {
            mTvContentAndTime.setText(time);
            mCallTime = time;
        }
        if (onTimeCountListener != null) {
            onTimeCountListener.onTick();
        }
    }

    @Override
    public void onCallMinActivity() {

    }

    /**
     * 匹配进入打开匹配界面
     */
    private void hangupActivity(boolean success) {
        mIsCompleteExitRoom = true;
        stopMusic();
        finish();
    }

    @SuppressLint("HandlerLeak")
    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case CALL_Check_Is_Start:
                    if (mRoomBean == null || isFinishing() || mCallBiz == null)
                        return;
                    if (CONNECT_Success.equals(mConnectUserSuccessType)) return;
                    mCallBiz.callCheckStart(mRoomBean.getCall_id());
                    break;
            }
        }
    };
    //##########################################################################################


    private void showFloatView() {
        FloatingView.get().setCallData(mRoomBean);
        FloatingView.get().add(R.layout.float_call_samll, new OnFloatingViewCallback() {
            @Override
            public void onCallBack(View parentView) {
                if (parentView == null) return;
                FrescoImageView mIvHead = parentView.findViewById(R.id.mIvHead);
                TextView tvTimeCount = parentView.findViewById(R.id.tvTimeCount);

                setOnTimeCountListener(() -> tvTimeCount.setText(mCallTime));

                if (mIvHead != null) {
                    if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
                        FrescoExtKt.setControllerDefUrlNoPlace( mIvHead, mRoomBean.getRecipient_match_user().getUser_avatar());
                    } else {
                        FrescoExtKt.setControllerDefUrlNoPlace( mIvHead, mRoomBean.getSender_match_user().getUser_avatar());
                    }
                }
                if (mRoomBean != null && tvTimeCount != null) {
                    switch (mRoomBean.getStatus()) {
                        case HnCallVoiceBean.CALL_WAIT:
                            tvTimeCount.setText("等待接听");
                            break;
                        case HnCallVoiceBean.CALL_ING:

                            break;
                    }
                }
            }

            @Override
            public void onViewClick() {
                if (Hawk.contains(HnConstants.Setting.CALL_FLOAT_SERVICE_BEAN)) {
                    HnCallVoiceBean mRoomBean = Hawk.get(HnConstants.Setting.CALL_FLOAT_SERVICE_BEAN);
                    if (mRoomBean == null) return;
                    closeFloatView();
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Finish_Call, ""));
                }
            }
        });
    }

    private void closeFloatView() {
        FloatingView.clearFloatData();
        FloatingView.get().remove();
    }

    private void killMySelf() {
        moveTaskToBack(true);
        showFloatView();
    }

    @Override
    protected void onResume() {
        super.onResume();
        HnPrefUtils.setBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, true);
        closeFloatView();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (mIsCompleteExitRoom) return;
        killMySelf();

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopMusic();
        closeFloatView();
        HnPrefUtils.setBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false);
        mConnectUserSuccessType = CONNECT_Not;
        if (mChatListener != null) {
            mChatListener.removeMsgListener();
        }
        if (mFragmentDial != null) mFragmentDial.removeCallUserController();
        if (mFragmentChat != null) mFragmentChat.removeCallUserController();
        if (mFragmentReceive != null) mFragmentReceive.removeCallUserController();
        logoutLiveRoom();
        EventBus.getDefault().unregister(this);
        if (mBigGiftActionManager != null) {
            mBigGiftActionManager.clearAll(true);
            mBigGiftActionManager = null;
        }
        if (mGiftAnimationControl != null) {
            mGiftAnimationControl.clearData();
            mGiftAnimationControl = null;
        }
        openActivity(HnCallTranslateFinishActivity.class);
    }

    private void logoutLiveRoom() {
        TtZegoInit.getInstance().setUserLeaveChannel(mRoomId);
        TtZegoInit.getInstance().removeIZegoEventHandler(zegoEventHandler);
        zegoEventHandler=null;
    }

    /**
     * 播放音乐
     */
    private synchronized void startMusic() {
        try {
            if (mMediaPlayer == null)
                initMediaPlayer();//重新设置要播放的音频
            mMediaPlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 停止音乐
     */
    public synchronized void stopMusic() {
        try {
            if (mMediaPlayer != null) {
                mMediaPlayer.stop();
                mMediaPlayer.reset();
                mMediaPlayer.release();
                mMediaPlayer.setOnCompletionListener(null);
                mMediaPlayer = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initMediaPlayer() {
        mMediaPlayer = MediaPlayer.create(this, R.raw.music_call_video_or_voice);//重新设置要播放的音频
        mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {
                startMusic();
            }
        });
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || isDestroyed() || mCallBiz == null) return;
        if (mCallBiz.CallVoiceStart.equals(type)) {
            onCallReceiveUserAnswer("", false);
        } else if (mCallBiz.CallCheckStart.equals(type)) {
            if (CONNECT_Success.equals(mConnectUserSuccessType)) return;
            HnCallUserModel model = (HnCallUserModel) obj;
            if (model.getD() != null && "Y".equals(model.getD().getCall())) {
                mConnectUserSuccessType = CONNECT_Success;
                if (mFragmentChat != null && !HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
                    mFragmentChat.startHeartBeat(model.getD().getDuration());
                }
            } else {
                mCallBiz.callVideoHangup(mRoomBean.getCall_id());
            }
        } else if (mCallBiz.CallVideoHangup.equals(type)) {
            onCallChatHangup();
        } else if (mCallBiz.CallIsEnd.equals(type)) {
            if ("N".equals(response)) {
                mIsCompleteExitRoom = true;
                finish();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mCallBiz == null) return;
        HnToastUtils.showCenterToast(msg);

    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void videoCallMsg(HnCallImMatchBean event) {
        if (event == null || event.getData() == null) return;
        if (mRoomBean != null && !mRoomBean.getCall_id().equals(event.getData().getCall_id()))
            return;
        if (HnConstants.OverAllImMsg.User_Call_Matching_Cancel.equals(event.getType())) {
            HnToastUtils.showCenterToast(R.string.other_have_cancel_video_call);
            hangupActivity(false);
        } else if (HnConstants.OverAllImMsg.User_Call_Matching_Decline.equals(event.getType())) {
            HnToastUtils.showCenterToast(R.string.other_have_refuse_video_call);
            hangupActivity(false);
        }
    }

    private void matchImOrSocketMsg(String type, String data, HnCallVoiceBean mEntity) throws Exception {
        if (mEntity == null || TextUtils.isEmpty(mEntity.getCall_id()) || !mRoomBean.getCall_id().equals(mEntity.getCall_id()))
            return;
        if (HnConstants.OverAllImMsg.User_Call_Call_Answer.equals(type)) {//视频接听
            startVibrator();
            mCallBiz.callVoiceStart(mRoomBean.getCall_id());
        } else if (HnConstants.OverAllImMsg.User_Call_Abnormal_Kill.equals(type)) {//异常挂断
            HnToastUtils.showCenterToast(R.string.have_hangup);
            hangupActivity(true);
        } else if (HnConstants.OverAllImMsg.User_Call_Kill.equals(type)) {//挂断
            HnToastUtils.showCenterToast(R.string.other_have_hangup);
            hangupActivity(true);
        } else if (HnConstants.OverAllImMsg.User_Call_Start_Timing.equals(type)) {//开始计时
            mConnectUserSuccessType = CONNECT_Success;
            mHandler.removeMessages(CALL_Check_Is_Start);
            if (mFragmentChat != null && !HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
                mFragmentChat.startHeartBeat(0);
            }
            if (mRoomBean != null) {
                mRoomBean.setStatus(HnCallVoiceBean.CALL_ING);
            }
            if (ivBack != null) {
                ivBack.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_BACK)) {
            return false;
        } else {
            return super.onKeyDown(keyCode, event);
        }
    }


    private void startVibrator() {
        try {
            mVibrator = (Vibrator) this.getSystemService(this.VIBRATOR_SERVICE);
            mVibrator.vibrate(300);
        } catch (Exception e) {

        }
    }

    private void cancelVibrator() {
        if (mVibrator != null) mVibrator.cancel();
    }


    public void setOnTimeCountListener(OnTimeCountListener onTimeCountListener) {
        this.onTimeCountListener = onTimeCountListener;
    }

    public interface OnTimeCountListener {
        void onTick();
    }

    //私聊通话时接收到礼物
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void receiveGiftMsg(MessageInfo event) {
        if (isFinishing()) return;
        if (event != null) {
            if (HnConstants.EventBus.Send_Pri_Msg.equals(event.getType())) {
                if (MessageType.GIFT.equals(event.getImMessage().getMsgType())) {
                    receiveGiftAnim(event.getImMessage());
                    if (event.getImMessage().getGift() != null) {
                        if (!TextUtils.isEmpty(event.getImMessage().getGift().getGift_source())) {
                            //大礼物
                            HnBigGiftBean bean = new HnBigGiftBean();
                            bean.setBigGiftUrl(event.getImMessage().getGift().getGift_source());
                            addRoomBigAnim(bean);
                        }
                    }

                }
            }
        }
    }

    //私聊通话时发送礼物
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void onCallVoiceSendGift(HnCallVoiceSendGiftEventBusBean event) {
        if (event == null) return;
        if (event.getHnGiftSendSucceccBean() == null) return;
        sendGiftAnim(event.getHnGiftSendSucceccBean());
        if (!TextUtils.isEmpty(event.getHnGiftSendSucceccBean().getGift_source())) {
            pushGiftMsg(event.getHnGiftSendSucceccBean());
            if (!TextUtils.isEmpty(event.getHnGiftSendSucceccBean().getGift_source())) {
                //大礼物
                HnBigGiftBean bean = new HnBigGiftBean();
                bean.setBigGiftUrl(event.getHnGiftSendSucceccBean().getGift_source());
                addRoomBigAnim(bean);
            }
        }
    }

    private void pushGiftMsg(HnGiftSendSucceccBean bean) {
        if (mRoomBean == null || mRoomBean.getRecipient_match_user() == null || mRoomBean.getSender_match_user() == null) {
            return;
        }
        IMMessageImpl giftMessage;
        if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
            giftMessage = MessageBuilder.createGiftMessage(mRoomBean.getRecipient_match_user().getUser_id(), MessageType.P2P, bean);
        } else {
            giftMessage = MessageBuilder.createGiftMessage(mRoomBean.getSender_match_user().getUser_id(), MessageType.P2P, bean);
        }
        if (giftMessage.getGift() != null && !TextUtils.isEmpty(bean.getGift_source())) {
            giftMessage.getGift().setGift_source(bean.getGift_source());
        }
        setMessageUserAndDestory(giftMessage, false);
        MessageInfo messageInfo = new MessageInfo(giftMessage);
        sendMessage(messageInfo, false);
    }

    private void setMessageUserAndDestory(IMMessageImpl message, boolean destory) {
        if (mRoomBean == null || mRoomBean.getRecipient_match_user() == null || mRoomBean.getSender_match_user() == null) {
            return;
        }
        message.setReadType(destory ? MessageType.READ_ONCE : MessageType.READ_NORAML);
        if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
            message.setToUser(new IMMessageImpl.UserBean(mRoomBean.getRecipient_match_user().getUser_avatar(), mRoomBean.getRecipient_match_user().getUser_id(), mRoomBean.getRecipient_match_user().getUser_name()));
        } else {
            message.setToUser(new IMMessageImpl.UserBean(mRoomBean.getSender_match_user().getUser_avatar(), mRoomBean.getSender_match_user().getUser_id(), mRoomBean.getSender_match_user().getUser_name()));
        }
        message.setFromUser(new IMMessageImpl.UserBean(HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserName()));
    }

    private void sendGiftAnim(HnGiftSendSucceccBean hnGiftSendSucceccBean) {
        HnRoomImGiftMsgEntity.DataBean bean = new HnRoomImGiftMsgEntity.DataBean();
        bean.setGift_id(hnGiftSendSucceccBean.getmGiftId());
        bean.setGift_coin(hnGiftSendSucceccBean.getRich_exp());
        bean.setGift_logo(hnGiftSendSucceccBean.getmGiftUrl());
        bean.setGift_name(hnGiftSendSucceccBean.getmGiftName());

        if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
            mGiftAnimationControl.loadGift(GiftModel.create(hnGiftSendSucceccBean.getmGiftId(), hnGiftSendSucceccBean.getmGiftName(),
                    Integer.parseInt(hnGiftSendSucceccBean.getSendNum()),
                    hnGiftSendSucceccBean.getmGiftUrl(),
                    HnUserControl.getInstance().getUserId(),
                    HnUserControl.getInstance().getUserName(),
                    HnUserControl.getInstance().getUserAvatar(),
                    mRoomBean.getRecipient_match_user().getUser_name(),
                    mRoomBean.getRecipient_match_user().getUser_id(), bean, true, !TextUtils.isEmpty(bean.getTreasure_name())));
        } else {
            mGiftAnimationControl.loadGift(GiftModel.create(hnGiftSendSucceccBean.getmGiftId(), hnGiftSendSucceccBean.getmGiftName(),
                    Integer.parseInt(hnGiftSendSucceccBean.getSendNum()),
                    hnGiftSendSucceccBean.getmGiftUrl(),
                    HnUserControl.getInstance().getUserId(),
                    HnUserControl.getInstance().getUserName(),
                    HnUserControl.getInstance().getUserAvatar(),
                    mRoomBean.getSender_match_user().getUser_name(),
                    mRoomBean.getSender_match_user().getUser_id(), bean, true, !TextUtils.isEmpty(bean.getTreasure_name())));
        }


    }

    private void receiveGiftAnim(IMMessageImpl imMessage) {
        IMMessageImpl.GiftBean giftBean = imMessage.getGift();
        if (giftBean == null) return;
        IMMessageImpl.UserBean fromUserBean = imMessage.getFromUser();
        if (fromUserBean == null) return;
        IMMessageImpl.UserBean toUserBean = imMessage.getToUser();
        if (toUserBean == null) return;

        HnRoomImGiftMsgEntity.DataBean bean = new HnRoomImGiftMsgEntity.DataBean();
        bean.setGift_id(giftBean.getGiftId());
        bean.setGift_coin(giftBean.getRichAddNum());
        bean.setGift_logo(giftBean.getGiftLogo());
        bean.setGift_name(giftBean.getGiftName());

        mGiftAnimationControl.loadGift(GiftModel.create(giftBean.getGiftId(), giftBean.getGiftName(),
                Integer.parseInt(giftBean.getGiftNum()),
                giftBean.getGiftLogo(),
                fromUserBean.getUser_id(),
                fromUserBean.getUser_nickname(),
                fromUserBean.getUser_avatar(),
                toUserBean.getUser_nickname(),
                toUserBean.getUser_id(), bean, true, !TextUtils.isEmpty(bean.getTreasure_name())));
    }

    //大礼物
    public void addRoomBigAnim(HnBigGiftBean bean) {
        if (mBigGiftActionManager == null) {
            mBigGiftActionManager = new BigGiftActionManager();
            mBigGift.setDanAction(mBigGiftActionManager);
            mBigGift.setCurrentRoomId(mRoomId);
            mBigGiftActionManager.addChannel(mBigGift);
        }
        mBigGiftActionManager.addDanmu(bean);
    }


    private void sendMessage(MessageInfo messageInfo, boolean isResend) {
        if (isFinishing()) return;
        if (mGson == null) mGson = new Gson();

        ChatSendMessageUtil.getInstence().sendP2PMessage(mRecivedUserId, messageInfo, true, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {

            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {

            }
        });
    }


    IZegoEventHandler zegoEventHandler = new IZegoEventHandler() {
        @Override
        public void onRoomStateUpdate(String roomID, ZegoRoomState state, int errorCode, JSONObject extendedData) {
            /** 房间状态回调，在登录房间后，当房间状态发生变化（例如房间断开，认证失败等），SDK会通过该接口通知 */
            if (state == ZegoRoomState.CONNECTED) {
                //已连接
            } else if (state == ZegoRoomState.DISCONNECTED) {
                //未连接
            }
            if (1000002 == errorCode) {//未登录
                TtZegoInit.getInstance().setLoginRoom(mRoomId);
            } else if (1002001 == errorCode) {//登录了多个房间

            }
        }


    };
}
