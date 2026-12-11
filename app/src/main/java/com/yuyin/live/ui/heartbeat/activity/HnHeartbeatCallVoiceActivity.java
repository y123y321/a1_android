package com.yuyin.live.ui.heartbeat.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.RuntimeRationale;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;
import com.hn.library.im.TCChatRoomMgr;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnHeartBeatCallBiz;
import com.yuyin.live.ui.heartbeat.fragment.HnCallVoiceBossFragment;
import com.yuyin.live.ui.heartbeat.fragment.HnCallVoiceCallFragment;
import com.yuyin.live.ui.heartbeat.fragment.HnCallVoiceNormalFragment;
import com.yuyin.live.room.TtZegoInit;

import org.json.JSONObject;

import java.util.List;

import butterknife.BindView;
import im.zego.zegoexpress.callback.IZegoEventHandler;
import im.zego.zegoexpress.constants.ZegoRoomState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 创建日期：2022/3/24 5:48 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：拨打心动语音
 */
@Route(path = "/main/HnHeartbeatCallVoiceActivity", group = "app")
public class HnHeartbeatCallVoiceActivity extends BaseActivity implements HnHeartbeatCallVoiceController, BaseRequestStateListener {
    //等待链接状态
    public static final int WAITING_CONNECTION_STATUS = 0;
    //拨打中状态
    public static final int CALLING_STATUS = 1;
    //通话中断
    public static final int CALL_DROPPED_STATUS = 2;
    //通话正常结束状态
    public static final int CALL_END_STATUS = 3;

    //陪玩bean
    public static final String PLAY_WITH_MODEL = "PLAY_WITH_MODEL";
    //心动连麦配置
    public static final String CONFIG_BEAN = "config";


    //背景SVG
    @BindView(R.id.svg_bg)
    SVGAImageView mSvgBg;

    //Fragment填充容器
    @BindView(R.id.fl_container)
    FrameLayout mFlContainer;

    //处理呼叫-通话连接视角
    private HnCallVoiceCallFragment mCallFragment;
    //处理通话中->结束老板视角
    private HnCallVoiceBossFragment mBossFragment;
    //处理通话中->结束陪玩视角
    private HnCallVoiceNormalFragment mNormalFragment;

    private TCChatRoomMgr mChatListener;
    //通话状态分发器
    private HnCallVoiceDispatcher mCallVoiceDispatcher;
    private HnHeartbeatCallVoice mCallVoice;
    //陪玩数据
    private HnSkillOrderCenterModel.DBean.ListBean playWithModel;
    //配置项
    private HnHeartbeatConfigModel.Config mConfig;
    //订单id
    private String mOrderId;
    //房间id
    private String mRoomId;
    //推流的ID
    private String mStreamId;
    //是否连接匹配成功过
    private boolean isConnectionSuccess;
    //是否通话成功过
    private boolean isCallingSuccess;
    //是否替换过达人,一次订单里，只能替换一次
    private boolean isReplaceTechnician;

    private HnHeartBeatCallBiz mCallBiz;

    /**
     * 跳转
     *
     * @param config 配置参数
     * @param model  陪玩数据
     */
    public static final void launch(Context activity, HnHeartbeatConfigModel.Config config, HnSkillOrderCenterModel.DBean.ListBean model) {
        Intent intent = new Intent();
        intent.putExtra(PLAY_WITH_MODEL, model);
        intent.putExtra(CONFIG_BEAN, config);
        intent.setClass(activity, HnHeartbeatCallVoiceActivity.class);
        activity.startActivity(intent);
    }


    /**
     * 获取陪玩数据
     */
    @Override
    public HnSkillOrderCenterModel.DBean.ListBean getPlayWithModel() {
        return playWithModel;
    }


    @Override
    public int getContentViewId() {
        return R.layout.activity_heart_beat_call_voice;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setImmersionStatue();
        setSwipeBackEnable(false);
        playWithModel = getIntent().getParcelableExtra(PLAY_WITH_MODEL);
        mOrderId = playWithModel.getRelease_order_id();
        mConfig = getIntent().getParcelableExtra(CONFIG_BEAN);
        HnPrefUtils.setBoolean(HnConstants.Setting.IS_IN_HEART_BEAT_CALL_VOICE, true);

        if (mConfig == null || playWithModel == null || TextUtils.isEmpty(mOrderId)) {
            HnToastUtils.showBottomToast("系统开小差了，请稍后重试~");
            finish();
            return;
        }
        mCallBiz = new HnHeartBeatCallBiz(this);
        mCallBiz.setListener(this);

        //拼接房间号
        mRoomId = mConfig.getGroup_prefix() + "_" + mOrderId;
        mStreamId = mRoomId + "_" + HnUserControl.getInstance().getUserId();

        //监听IM消息
        mChatListener = TCChatRoomMgr.getInstance();
        mCallVoiceDispatcher = new HnCallVoiceDispatcher(this);
        mChatListener.setMessageListener(mCallVoiceDispatcher);

        //初始化页面
        if (playWithModel.getCallVoiceStatus() == WAITING_CONNECTION_STATUS) {
            //通话连接视角
            showCallFragment();
        } else {
            //陪玩视角
            showCallingFragment(false);
        }

        //初始化直播引擎
        createEngine();

        playBgAnimation();
    }

    private void playBgAnimation() {
        SVGAUtilKt.loadSVGAFromAssets(mSvgBg, "heartbeat/call_voice_bg.svga", new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                mSvgBg.setVideoItem(videoItem);
                mSvgBg.startAnimation();
                return null;
            }
        }, () -> {
            return null;
        });
    }

    private void stopBgAnimation() {
        mSvgBg.stopAnimation();
    }


    /**
     * 初始化即构
     */
    @SuppressLint({"WrongConstant", "CheckResult"})
    private void createEngine() {
        TtZegoInit.getInstance().createVoiceAPI();
        TtZegoInit.getInstance().addIZegoEventHandler(zegoEventHandler);
        TtZegoInit.getInstance().setLoginRoom(mRoomId);
//        new RxPermissions(this).request(Permission.RECORD_AUDIO)
//                .subscribe(new Consumer<Boolean>() {
//                    @Override
//                    public void accept(@NonNull Boolean granted) throws Exception {
//                        if (isFinishing()) return;
//                        if (granted) {
//                            initMic();
//                        } else {
//                            HnCheckPermissionUtil.getInstance().showToSettingDialog(HnHeartbeatCallVoiceActivity.this,
//                                    String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
//                                            TextUtils.join("\n", Permission.transformText(HnHeartbeatCallVoiceActivity.this, Permission.RECORD_AUDIO))));
//                        }
//                    }
//                });
        AndPermission.with(this)
                .runtime()
                .permission(Permission.RECORD_AUDIO)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (isFinishing()) return;
                        initMic();
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        // 这些权限被用户总是拒绝。
                        if (isFinishing()) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(getApplicationContext(), String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                TextUtils.join("\n", Permission.transformText(getApplicationContext(), permissions))));
                    }
                }).start();
    }


    /**
     * 更新静音状态
     *
     * @param isOpen true 打开 false关闭
     */
    @Override
    public void openMuteState(boolean isOpen) {
        TtZegoInit.getInstance().openMic(isOpen);
        if (isOpen) {
            TtZegoInit.getInstance().startPublishingStream(mStreamId, mRoomId);
        } else {
            TtZegoInit.getInstance().stopPublishingStream();
        }
    }

    /**
     * 更新免提按钮状态
     *
     * @param isOpen true 打开 false关闭
     */
    @Override
    public void openHandset(boolean isOpen) {
        TtZegoInit.getInstance().setBuiltInSpeakerOn(isOpen);
    }

    private void initMic() {
        TtZegoInit.getInstance().openSpeaker(true);
        openMuteState(true);//默认关闭麦克风
        openHandset(false);//默认关闭音频输出
    }


    /**
     * 退出房间，并销毁直播SDK
     */
    @Override
    public void logoutRoomAndDestroyZGEngine() {
        TtZegoInit.getInstance().stopPublishingStream();
        logoutLiveRoom();
        TtZegoInit.getInstance().destroyZGEngine();
    }


    /**
     * 退出直播房间
     */
    private void logoutLiveRoom() {
        TtZegoInit.getInstance().setUserLeaveChannel(mRoomId);
        TtZegoInit.getInstance().removeIZegoEventHandler(zegoEventHandler);
        zegoEventHandler = null;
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

    @Override
    public void getInitData() {
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putParcelable(CONFIG_BEAN, mConfig);
        outState.putParcelable(PLAY_WITH_MODEL, playWithModel);
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            sHandler.removeCallbacksAndMessages(null);
            stopBgAnimation();
            logoutRoomAndDestroyZGEngine();
            if (mChatListener != null) {
                mChatListener.removeMsgListener();
                mChatListener = null;
            }
            if (mCallVoiceDispatcher != null) {
                mCallVoiceDispatcher.destroy();
                mCallVoiceDispatcher = null;
            }
            HnPrefUtils.setBoolean(HnConstants.Setting.IS_IN_HEART_BEAT_CALL_VOICE, false);
        }
    }

    /**
     * 替换达人标志位
     */
    @Override
    public void setReplaceTechnician(boolean isReplaceTechnician) {
        this.isReplaceTechnician = isReplaceTechnician;
    }

    @Override
    public boolean isReplaceTechnician() {
        return isReplaceTechnician;
    }


    /**
     * 获取配置项
     */
    @Override
    public HnHeartbeatConfigModel.Config getConfig() {
        return mConfig;
    }


    /**
     * 显示拨打页面
     */
    @Override
    public void showCallFragment() {

//        TtZegoInit.getInstance().openSpeaker(false);
        setConnectionSuccess(false);
        playWithModel.setCallVoiceStatus(WAITING_CONNECTION_STATUS);
        mCallFragment = HnCallVoiceCallFragment.newInstance();
        mCallFragment.setCallVoiceController(this);
        mCallVoice = mCallFragment;
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fl_container, mCallFragment)
                .commitAllowingStateLoss();
        mCallVoiceDispatcher.setHeartbeatCallVoice(mCallFragment);
        HnWriteLogSDCard.writeLog("heartbeat：" + this.getClass().getName(), "callVoiceStatus：" + playWithModel.getCallVoiceStatus(), null);
    }

    /**
     * 切换到通话中页面
     */
    @Override
    public void showCallingFragment(boolean isBoss) {
        showCallingFragment(isBoss, CALLING_STATUS);
    }

    private void showCallingFragment(boolean isBoss, int callVoiceStatus) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
//        TtZegoInit.getInstance().openSpeaker(true);
        setCallingSuccess(true);
        if (isBoss) {
            mBossFragment = new HnCallVoiceBossFragment();
            mBossFragment.setCallVoiceController(this);
            mCallVoiceDispatcher.setHeartbeatCallVoice(mBossFragment);
            mCallVoice = mBossFragment;
        } else {
            mNormalFragment = new HnCallVoiceNormalFragment();
            mNormalFragment.setCallVoiceController(this);
            mCallVoiceDispatcher.setHeartbeatCallVoice(mNormalFragment);
            mCallVoice = mNormalFragment;
        }
        HnLogUtils.e(isBoss ? "老板视角" : "陪玩视角" + "通话中......");
        playWithModel.setCallVoiceStatus(callVoiceStatus);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fl_container, isBoss ? mBossFragment : mNormalFragment)
                .commitAllowingStateLoss();
        HnWriteLogSDCard.writeLog("heartbeat：" + this.getClass().getName(), "callVoiceStatus：" + playWithModel.getCallVoiceStatus(), null);
    }

    /**
     * 切换到通话中-挂断页面
     */
    @Override
    public void showCallingDroppedFragment(boolean isBoss) {
        showCallingFragment(isBoss, CALL_DROPPED_STATUS);
    }

    @Override
    public void destroyEngineAndCreate(String newOrderId) {
        logoutRoomAndDestroyZGEngine();
        mOrderId = newOrderId;
        playWithModel.setRelease_order_id(newOrderId);
        //拼接房间号
        mRoomId = mConfig.getGroup_prefix() + "_" + mOrderId;
        mStreamId = mRoomId + "_" + HnUserControl.getInstance().getUserId();
        //延迟2秒初始化
        sHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (isFinishing()) {
                    return;
                }
                createEngine();
            }
        }, 2000);
    }


    private static final Handler sHandler = new Handler();


    @Override
    public boolean isConnectionSuccess() {
        return isConnectionSuccess;
    }

    @Override
    public void setConnectionSuccess(boolean isConnectionSuccess) {
        this.isConnectionSuccess = isConnectionSuccess;
    }

    @Override
    public boolean isCallingSuccess() {
        return isCallingSuccess;
    }

    @Override
    public void setCallingSuccess(boolean isCallingSuccess) {
        this.isCallingSuccess = isCallingSuccess;
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_BACK)) {
            return false;
        } else {
            return super.onKeyDown(keyCode, event);
        }
    }


    @Override
    protected void onResume() {
        super.onResume();
        mCallBiz.getHeartbeatConfig();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || isDestroyed() || mCallBiz == null) return;
        if (mCallBiz.HEARTBEAT_CONFIG.equals(type)) {
            //获取心动配置
            HnHeartbeatConfigModel model = (HnHeartbeatConfigModel) obj;
            mConfig = model.getD();
            mCallVoice.updateConfig(mConfig);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }
}
