package com.videolibrary.imservice;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import android.text.TextUtils;

import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.hn.library.HnBaseApplication;
import com.hn.library.PushBean;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUploadListImageControl;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnUtils;
import com.hn.library.websocket.WebSocketCallBack;
import com.hn.library.websocket.WebSocketCodeAndType;
import com.hn.library.websocket.WebSocketHandler;
import com.hn.library.websocket.model.WebSocketArriveModel;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.utils.HttpUtils;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.enity.MessageInfo;
import com.hn.library.im.TCChatRoomMgr;
import com.hn.library.im.TCLoginMgr;
import com.reslibrarytwo.bean.HnCallImMatchBean;
import com.reslibrarytwo.bean.HnEmojiDownBean;
import com.reslibrarytwo.bean.HnGiftDownBean;
import com.reslibrarytwo.bean.HnImKnighthoodUpgradBean;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.bean.HnOverAllImMsgBean;
import com.reslibrarytwo.bean.HnTiantongNoticeBean;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.reslibrarytwo.event.HnChatMatchSuccessEvent;
import com.reslibrarytwo.event.HnFirstRechargeEvent;
import com.reslibrarytwo.event.HnRoomGameEventBusModel;
import com.reslibrarytwo.model.BaseResponseModel;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.reslibrarytwo.model.HnPublicChatTopModel;
import com.reslibrarytwo.model.HnRoomMicEmjioModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.videolibrary.R;
import com.videolibrary.manager.HnEmojiDownManager;
import com.yanzhenjie.permission.runtime.Permission;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

import static com.hn.library.utils.HnUtils.checkConnectionOk;


/**
 */

public class HnImListenerService extends Service {
    private MediaPlayer mMediaPlayer;
    private int mImLoginFailNum = 0;
    private boolean isLoginIm = false;
    /**
     * 腾讯IM
     */
    private TCChatRoomMgr mTCChatRoomMgr;
    private Gson gson;

    private LocalBinder mBinder = new LocalBinder();

    public class LocalBinder extends Binder implements HnImListenerInterface {
        @Override
        public void initTenIm() {
            if (mTCChatRoomMgr == null ||  HnUserControl.getInstance().isImNotLogin()) {
                initTcIm();
            }
        }
    }

    public static void startService(Context context) {
        if (android.os.Build.VERSION.SDK_INT > 25) {
            try {
                context.startForegroundService(new Intent(context, HnImListenerService.class));
                return;
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        context.startService(new Intent(context, HnImListenerService.class).setPackage(HnUiUtils.getContext().getPackageName()));
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return mBinder;
    }

    @TargetApi(Build.VERSION_CODES.JELLY_BEAN)
    @Override
    public void onCreate() {
        super.onCreate();
        if (!EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().register(this);
        isLoginIm = false;
//        startWebsocket();
        downGift();
        initTcIm();
        setForegroundService();
    }


    private void startWebsocket() {
        WebSocketHandler.getInstance().getWebSocketUrl(new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (!TextUtils.isEmpty(response)) {
                    connectWebSocket(response);
                }
            }

            @Override
            public void requestFail(String type, int code, String msg) {
            }
        });
    }

    private void connectWebSocket(String url) {
        WebSocketHandler.getInstance().setSocketIOCallBack(new WebSocketCallBack() {
            @Override
            public void onConnectError(Throwable t) {

            }

            @Override
            public void onClose() {
            }

            @Override
            public void onOpen() {
            }

            @Override
            public void onMessage(int code, WebSocketArriveModel bean, String content) {
                HttpUtils.runOnUiThread(() -> {
                    if (WebSocketCodeAndType.getInstance().CODE_Room_Heart == code) {
                        EventBus.getDefault().post(bean.getData());
                    } else if (WebSocketCodeAndType.getInstance().CODE_Room_NotIn == code
                            || WebSocketCodeAndType.getInstance().CODE_Room_Squeeze == code) {
                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.User_Not_InThisRoom, ""));
                    }
                });
            }
        });
        WebSocketHandler.getInstance().connect(url);
    }

    /**
     * 通过通知启动服务
     */
    public void setForegroundService() {
        //构建通知渠道
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "imservice");
        builder.setSmallIcon(R.drawable.logo) //设置通知图标
                .setContentTitle(HnUiUtils.getString(R.string.app_name))//设置通知标题
                .setContentText(HnUiUtils.getString(R.string.app_name) + "聊天服务")//设置通知内容
//                .setAutoCancel(true) //用户触摸时，自动关闭
                .setOngoing(true);//设置处于运行状态

        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            builder.setChannelId("imservice");
            NotificationChannel channel = new NotificationChannel("imservice",
                    HnUiUtils.getString(R.string.app_name), NotificationManager.IMPORTANCE_MIN);
            channel.enableLights(true);//是否在桌面icon右上角展示小红点
            channel.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
            channel.setLightColor(Color.RED);//小红点颜色
//            channel.enableVibration(true);
//            channel.setShowBadge(true); //是否在久按桌面图标时显示此渠道的通知
            channel.canShowBadge();

            notificationManager.createNotificationChannel(channel);
        }
        Notification notification = builder.build();
        try {
            notificationManager.notify(111, notification);
            startForeground(111, notification);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @SuppressLint("CheckResult")
    private void downGift() {
        Observable.timer(6 * 1000, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    getGiftIndex();
                });

    }

    /**
     * 获取礼物
     */
    public void getGiftIndex() {

        OkGo.<HnRoomMicEmjioModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SEATEMOTICON))
                .execute(new JsonCallback<HnRoomMicEmjioModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomMicEmjioModel model, String response) {
                        try {
                            if (model.getD().getList() != null) {
                                List<HnEmojiDownBean> mEmojiBeans = new ArrayList<>();
                                for (HnRoomMicEmjioModel.DBean.ListBean bean : model.getD().getList()) {
                                    if (!TextUtils.isEmpty(bean.getSeat_emoticon_gif())) {
                                        mEmojiBeans.add(new HnEmojiDownBean(bean.getSeat_emoticon_id(), bean.getSeat_emoticon_gif()));
                                    }
                                }
                                HnEmojiDownManager.getInstance().checkNeedDown(mEmojiBeans);
                            }
                        } catch (Exception e) {
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }

    @TargetApi(Build.VERSION_CODES.JELLY_BEAN)
    @Override
    public void onStart(Intent intent, int startId) {
        super.onStart(intent, startId);
    }

    @SuppressLint("WrongConstant")
    public int onStartCommand(Intent intent, int flags, int startId) {
        setForegroundService();
        return super.onStartCommand(intent, Service.START_STICKY, startId);
    }


    /**
     * 腾讯云
     */
    private synchronized void initTcIm() {
        try {
            if (!isLoginIm && HnUserControl.getInstance().isImNotLogin()) {
                mImLoginFailNum = 0;
                isLoginIm = true;
                TCLoginMgr.getInstance().imLogin(HnPrefUtils.getString(NetConstant.User.USER_IMSIG, ""));
                TCLoginMgr.getInstance().setTCLoginCallback(new TCLoginMgr.TCLoginCallback() {
                    @Override
                    public void onSuccess() {
                        isLoginIm = true;
                        HnWriteLogSDCard.writeLog("聊天服务登录成功", "uid=" + HnUserControl.getInstance().getUserId(), null);
                        mImLoginFailNum = 0;
                        TCLoginMgr.getInstance().removeTCLoginCallback();
                        if (HnUserControl.getInstance().getUserInfo() != null && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getB_chat_room())) {
                            TCLoginMgr.getInstance().joinGroup(HnUserControl.getInstance().getUserInfo().getB_chat_room(),null);
                        }
                    }

                    @Override
                    public void onFailure(int code, String msg) {
                        HnWriteLogSDCard.writeLog("聊天服务登录失败", "code=" + code + ",msg=" + msg, null);
                        if (7501 == code) return;
                        mImLoginFailNum++;
                        isLoginIm = false;
                        if (mImLoginFailNum > 3) {
                            if (!TextUtils.isEmpty(HnWriteLogSDCard.nowUsedFile)) {
                                HnUpLoadPhotoControl.getTenSign(HnWriteLogSDCard.nowUsedFile, HnUpLoadPhotoControl.UploadFile);
                            }

                            TCLoginMgr.getInstance().removeTCLoginCallback();
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("isMulLogin", true);
                            bundle.putString("msg", HnUiUtils.getString(R.string.im_login_error_again));
                            ARouter.getInstance().build("/main/HnLoginActivity", "app").with(bundle).navigation();
                        } else {
                            TCLoginMgr.getInstance().imLogin(HnPrefUtils.getString(NetConstant.User.USER_IMSIG, ""));
                        }

                    }
                });
            } else  {
                HnUserControl.getInstance().checkImLoginIn();
            }
        } catch (Exception e) {
        }

        //初始化消息回调
        if (mTCChatRoomMgr == null) {
            mTCChatRoomMgr = TCChatRoomMgr.getInstance();
        }
        mTCChatRoomMgr.removeMsgListener();
        mTCChatRoomMgr.setMessageListener(new TCChatRoomMgr.TCChatRoomListener() {
            @Override
            public void onJoinGroupCallback(int code, String msg) {
            }


            @Override
            public void onReceiveMsg(int type, String content, V2TIMMessage timMessage) {
                try {
                    if (TextUtils.isEmpty(content)) return;
                    if (HnUserControl.getInstance().isLogDebug() || NetConstant.SERVER_IS_TEST) {
                        EventBus.getDefault().post(new PushBean(content));
                    }
                    JSONObject jsonObject = new JSONObject(content);
                    String msgType = jsonObject.getString("type");
                    matchImOrSocketMsg(msgType, content, timMessage);
                } catch (Exception e) {
                }
            }


            @Override
            public void onGroupDelete(String roomId) {
            }
        });
    }


    /**
     * 分配消息
     *
     * @param type
     * @param data
     */

    private void matchImOrSocketMsg(String type, String data, V2TIMMessage timMessage) throws Exception {
//        HnLogUtils.e("消息分配", "TYPE=" + type + ",data=" + data);
        HnWriteLogSDCard.writeLog("消息分配", "TYPE=" + type + ",data=" + data, null);
//        EventBus.getDefault().post(new EventBusBean(0,"aaaaaaaaaaaaa",data));
        if (gson == null) gson = new Gson();
        if (HnConstants.OverAllImMsg.Quick_Match_Success.equals(type)) {//速配成功
            EventBus.getDefault().post(gson.fromJson(data, HnChatMatchSuccessEvent.class));
        } else if (HnConstants.EventBus.Get_User_Title.equals(type)) {
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            if (messageBean.getData() != null && HnUserControl.getInstance().isMe(messageBean.getData().getUser_id())) {
                HnARouterUtil.getInstance().startGetUserHeadActivity(messageBean.getData().getOrnament_source());
            }

        } else if (HnConstants.RoomImMsg.User_Order_Demand.equals(type)) {
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            if (messageBean.getData() != null) {
                EventBus.getDefault().post(new EventBusBean(0, type, messageBean));
                if (!"over".equals(messageBean.getData().getState())
                        && !"cancel".equals(messageBean.getData().getState())) {
                    playMusic(R.raw.order_hint);
                }
            }
        } else if (HnConstants.RoomImMsg.Rand_Reward_Start.equals(type) || HnConstants.RoomImMsg.Rand_Reward_Show.equals(type)) {
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            if (messageBean.getData() != null) {
                EventBus.getDefault().post(new EventBusBean(0, type, messageBean));
            }

        } else if (HnConstants.RoomImMsg.Rand_Reward_End.equals(type)) {
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            if (messageBean.getData() != null) {
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Rand_Reward_End, messageBean));
            }

        } else if (HnConstants.RoomImMsg.Doughnut_Index_Top.equals(type)) {

            JSONObject jsonObject = new JSONObject(data);
            JSONObject json = jsonObject.getJSONObject("data");
            HnHomeCateRoomModel.DBean.ListBean msg = gson.fromJson(json.toString(), HnHomeCateRoomModel.DBean.ListBean.class);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Doughnut_Index_Top, msg));

        } else if (HnConstants.EventBus.My_Nobility_Hide.equals(type)) {
            HnImKnighthoodUpgradBean msg = gson.fromJson(data, HnImKnighthoodUpgradBean.class);
            if (msg.getData() != null) {
                msg.getData().setFailure(true);
                HnARouterUtil.getInstance().startMineKnighthoodUpgradeActivity(msg);
            }
        } else if (HnConstants.EventBus.My_Nobility_Level_Up.equals(type)) {
            HnImKnighthoodUpgradBean msg = gson.fromJson(data, HnImKnighthoodUpgradBean.class);
            if (msg.getData() != null) {
                msg.getData().setFailure(false);
                HnARouterUtil.getInstance().startMineKnighthoodUpgradeActivity(msg);
            }

        } else if (HnConstants.EventBus.Send_Pri_Msg.equals(type)) {//私聊消息
            MessageInfo msg = gson.fromJson(data, MessageInfo.class);
            msg.getImMessage().setMessageId(timMessage.getSeq() + "");
            msg.setTimMessage(timMessage);
            msg.setType(HnConstants.EventBus.Send_Pri_Msg);
            EventBus.getDefault().post(msg);

        } else if (HnConstants.EventBus.Public_Top_Msg_Change.equals(type)) {//头条消息更新
            JSONObject jsonObject = new JSONObject(data);
            HnPublicChatTopModel.DBean.TopMsgBean msg = gson.fromJson(jsonObject.getJSONObject("data").toString(), HnPublicChatTopModel.DBean.TopMsgBean.class);
            EventBus.getDefault().post(msg);

        } else if (HnConstants.EventBus.Treasure_Switch.equals(type)) {//头条消息更新
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            if (messageBean.getData() != null) {
                if ("Y".equals(messageBean.getData().getSwitch_mall())) {
                    LiveDataBus.INSTANCE.with(BusConstant.Setting.Treasure_Switch_Mall).postStickData("Y");
                }
                if ("Y".equals(messageBean.getData().getSwitch_gift())) {
                    Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA);
                    Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA_ROOM);
                    Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA_COMMUNITY);
                    Hawk.delete(HnGiftDownBean.GIFT_LIST_DATA_OTHER);
                    Hawk.delete(HnGiftDownBean.GIFT_LIST_LAST_SCENE);
                    LiveDataBus.INSTANCE.with(BusConstant.Setting.Treasure_Switch_Gift).postStickData("Y");
                }
            }
        } else if (HnConstants.EventBus.Message_Forbid.equals(type)) {
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            if (messageBean.getData() != null
                    && !TextUtils.isEmpty(messageBean.getData().getFrom_user_id())
                    && !TextUtils.isEmpty(messageBean.getData().getTo_user_id())) {
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Message_Forbid, ""));
            }

        } else if (HnConstants.EventBus.Msg_System.equals(type)) {//系统消息
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            if (HnConstants.EventBus.BuyRechargeSuccess.equals(messageBean.getData().getType())) {
                //充值成功
                if (messageBean.getData().getExtra() != null) {
                    HnUserControl.getInstance().setUserCoin(messageBean.getData().getExtra().getUser_coin());
                    HnUserControl.getInstance().setUserDiamond(messageBean.getData().getExtra().getUser_technician_coin());
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.BuyRechargeSuccess, messageBean.getData().getExtra().getTechnician_order_id()));
                }
                playMusic(R.raw.music_pay_success);
            }

            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_System, messageBean));
        } else if (HnConstants.EventBus.Msg_Sys_Notification_Msg.equals(type)) {//系统公告消息
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_Sys_Notification_Msg, messageBean));

        } else if (HnConstants.EventBus.APP_SYSTEM_NOTIFY.equals(type)) {//玩柚公告
            HnTiantongNoticeBean messageBean = gson.fromJson(data, HnTiantongNoticeBean.class);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.APP_SYSTEM_NOTIFY, messageBean));

        } else if (HnConstants.EventBus.Msg_Notification_Msg.equals(type)) {//公告消息
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_Notification_Msg, messageBean));

        } else if (HnConstants.EventBus.Msg_Community_Msg.equals(type)) {
            HnImMessageBean messageBean = gson.fromJson(data, HnImMessageBean.class);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_Community_Msg, messageBean));

        } else if (HnConstants.OverAllImMsg.User_Kill_Online.equals(type)) {
            HnOverAllImMsgBean msg = gson.fromJson(data, HnOverAllImMsgBean.class);
            if (msg != null && msg.getData() != null) {
                String mAndroidId = HnUtils.getUniqueid();
                if (mAndroidId.equals(msg.getData().getDevice_id())) {
//                    stopService();
                    //采用Arouter框架进行界面跳转
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.LoginFailure, msg.getMsg()));

                }
            }
        } else if (HnConstants.RoomImMsg.Kick_Room.equals(type)
                || HnConstants.RoomImMsg.Leave_Room.equals(type)
                || HnConstants.RoomImMsg.Join_Room.equals(type)
                || HnConstants.RoomImMsg.Update_Room.equals(type)
                || HnConstants.RoomImMsg.Leave_Room_Seat.equals(type)
                || HnConstants.RoomImMsg.Add_Room_Seat.equals(type)
                || HnConstants.RoomImMsg.Room_Seat_Voice_Flg.equals(type)
                || HnConstants.RoomImMsg.Room_Public_Msg.equals(type)
                || HnConstants.RoomImMsg.Send_Room_Chat_Expression.equals(type)
                || HnConstants.RoomImMsg.Red_Envelope_Coming.equals(type)
                || HnConstants.RoomImMsg.Red_Envelope_Change.equals(type)
                || HnConstants.RoomImMsg.Batch_Leave_Room_Seat.equals(type)
                || HnConstants.RoomImMsg.Break_Egg_Gift.equals(type)
                || HnConstants.RoomImMsg.Break_Special_Egg_Gift.equals(type)
                || HnConstants.RoomImMsg.Send_Super_Gift.equals(type)
                || HnConstants.RoomImMsg.Room_PK_Step.equals(type)
                || HnConstants.RoomImMsg.Room_PK_Invite.equals(type)
                || HnConstants.RoomImMsg.Room_PK_Change_Voice.equals(type)
        ) {
            /**
             * 踢出房间 离开房间  房间信息修改
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_Start.equals(type)) {
            /**
             * 开始直播
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_End.equals(type)) {
            /**
             * 结束直播
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_Update_Bg.equals(type)) {
            /**
             * 修改直播间背景
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_Host_Leave.equals(type)) {
            /**
             * 直播房主播离开
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_Host_Reconnect.equals(type)) {
            /**
             * 直播房主播重新进入
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_Follow_Host.equals(type)) {
            /**
             * 直播房关注主播
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_Notify_Fans.equals(type)) {
            /**
             * 直播间主播触发通知粉丝接口
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Party_Room_Camption.equals(type)) {
            /**
             * 冠名通知
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.OverAllImMsg.User_Call_Matching_Cancel.equals(type)//视频、语音取消
                || HnConstants.OverAllImMsg.User_Call_Matching_Decline.equals(type)//视频、语音拒绝
        ) {
            HnPrefUtils.setBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false);
            HnCallImMatchBean msg = gson.fromJson(data, HnCallImMatchBean.class);
            EventBus.getDefault().post(msg);
        } else if (HnConstants.OverAllImMsg.User_Call_Voice_Matching.equals(type)) {
            if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                return;
            }
            HnCallImMatchBean msg = gson.fromJson(data, HnCallImMatchBean.class);
            HnARouterUtil.getInstance().startCallVoiceActivity(msg);

        } else if (HnConstants.GiftImMsg.GIFT_TOP_MSG_CHANGE.equals(type)) {
            /**
             * 礼物头条变更通知
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Live_Room_Invite_On_Seat.equals(type)) {
            /**
             * 给房主发送邀请上麦通知
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Room_Game_Method_Update.equals(type)) {
            /**
             * 主持更新玩法列表
             */
            EventBus.getDefault().post(new HnRoomGameEventBusModel(HnRoomGameEventBusModel.TYPE_GAME_LIST_UPDATE, data));
        } else if (HnConstants.EventBus.Get_First_Recharge_Reward.equals(type)) {
            HnFirstRechargeEvent msg = gson.fromJson(data, HnFirstRechargeEvent.class);
            HnARouterUtil.getInstance().startFirstRechargeAwardActivity(msg.getData());
        } else if (HnConstants.RoomImMsg.User_Release_Order.equals(type)) {
            /**
             * 用户派单推送
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.Match_Technician_Voice_Calls.equals(type)) {
            /**
             * 心动信号订单派单推送
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.User_ACCEPT_Release_Order.equals(type)) {
            /**
             * 用户抢单推送
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.ALL_PLATFORM_BROADCAST.equals(type)) {
            /**
             * 全服广播推送
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.OverAllImMsg.Local_Log_Upload.equals(type)) {
            HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                @Override
                public void onGranted() {
                    try {
                        JSONObject jsonObject = new JSONObject(data);
                        JSONObject data1 = jsonObject.getJSONObject("data");
                        int num = data1.getInt("local_log_num");
                        String log_id = data1.getString("log_id");
                        getDaysBeforeFiles(num, log_id);
                    } catch (JSONException e) {
                        getDaysBeforeFiles(1, "-1");
                    }
                }

                @Override
                public void onDenied(String message) {

                }

                @Override
                public void rationale(boolean goPeimission) {

                }
            }).checkPermission(this, Permission.Group.STORAGE);

        } else if (HnConstants.RoomImMsg.TURN_BACK_REWARD.equals(type)) {
            /**
             * 全服广播推送
             */
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.APP_NOTIFYCATION.equals(type)) {
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        } else if (HnConstants.RoomImMsg.LAST_MONTH_SUPER_USER_ONLINE.equals(type)) {
            EventBus.getDefault().post(new EventBusBean(0, type, data));
        }
    }


    private synchronized void playMusic(int music) {
        try {
            if (mMediaPlayer == null) {
                mMediaPlayer = MediaPlayer.create(this, music);//重新设置要播放的音频
                mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mediaPlayer) {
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
                });
            }
            if (!mMediaPlayer.isPlaying())
                mMediaPlayer.start();
        } catch (Exception e) {
        } catch (Error e) {
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        isLoginIm = false;
//        if (android.os.Build.VERSION.SDK_INT >= 26) {
//            stopForeground(true);
//        }
        EventBus.getDefault().unregister(this);
        removeImListener();
    }

    @Subscribe
    public synchronized void onEvntbusCallback(EventBusBean event) {
        if (event != null) {
            if (HnConstants.EventBus.Stop_Service.equals(event.getType())) {//停止webscoket服务
                stopService();
            } else if (HnConstants.EventBus.ScreenON_And_UserPresent.equals(event.getType())) {
                initTcIm();
            }
        }

    }

    private void stopService() {
        isLoginIm = false;
        removeImListener();
        stopSelf();
    }

    private void removeImListener() {
        if (mTCChatRoomMgr != null)
            mTCChatRoomMgr.removeMsgListener();
    }

    private void getDaysBeforeFiles(int num, String log_id) {
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
            return;
        }
        long today = System.currentTimeMillis();
        String logPath = HnUiUtils.getContext().getExternalFilesDir(null) + "/" + HnWriteLogSDCard.FOLDER_NAME;
        long day = (long) 24 * 60 * 60 * 1000;
        File tmpeFile;
        String nowUsedFile;
        List<String> mFiles = new ArrayList<>();
        for (long i = today; i > today - num * day; i = i - day) {
            String date = HnWriteLogSDCard.getDateStr(i);
            nowUsedFile = logPath + "/" + HnWriteLogSDCard.getLogFileName(date);
            try {
                tmpeFile = new File(nowUsedFile);
                if (tmpeFile.exists()) {
                    mFiles.add(nowUsedFile);
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
        HnUploadListImageControl.putImgs(mFiles, HnUpLoadPhotoControl.UploadFile,
                HnUpLoadPhotoControl.TYPE_FeedBack, new HnUploadListImageControl.UploadCallback() {
                    @Override
                    public void onSuccess(List<String> picUrls) {
                        if (picUrls == null || picUrls.size() < 1) {
                            return;
                        }
                        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_JOURNALREPORT))
                                .params("log_id", log_id)
                                .params("log_file_url", TextUtils.join(",", picUrls))
                                .isMultipart(true)
                                .execute(new JsonCallback<BaseResponseModel>() {
                                    @Override
                                    public void onRequestSuccess(BaseResponseModel model, String response) {
                                    }

                                    @Override
                                    public void onRequestFailure(int errCode, String msg) {
                                    }
                                });
                    }

                    @Override
                    public void onError(String msg) {
                    }
                });
    }
}
