package com.yuyin.live.room;

import android.app.Application;
import android.text.TextUtils;

import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.orhanobut.hawk.Hawk;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.callback.IZegoDestroyCompletionCallback;
import im.zego.zegoexpress.callback.IZegoEventHandler;
import im.zego.zegoexpress.constants.ZegoAudioChannel;
import im.zego.zegoexpress.constants.ZegoAudioCodecID;
import im.zego.zegoexpress.constants.ZegoAudioSourceType;
import im.zego.zegoexpress.constants.ZegoPlayerState;
import im.zego.zegoexpress.constants.ZegoPublishChannel;
import im.zego.zegoexpress.constants.ZegoPublisherState;
import im.zego.zegoexpress.constants.ZegoRoomMode;
import im.zego.zegoexpress.constants.ZegoRoomState;
import im.zego.zegoexpress.constants.ZegoScenario;
import im.zego.zegoexpress.constants.ZegoStreamResourceMode;
import im.zego.zegoexpress.constants.ZegoUpdateType;
import im.zego.zegoexpress.entity.ZegoAudioConfig;
import im.zego.zegoexpress.entity.ZegoEngineConfig;
import im.zego.zegoexpress.entity.ZegoEngineProfile;
import im.zego.zegoexpress.entity.ZegoPlayerConfig;
import im.zego.zegoexpress.entity.ZegoPublisherConfig;
import im.zego.zegoexpress.entity.ZegoRoomConfig;
import im.zego.zegoexpress.entity.ZegoStream;
import im.zego.zegoexpress.entity.ZegoUser;


/**
 * 即构SDK
 */

public class TtZegoInit {
    public static final String SUD_GAME_STREAM_PREFIX = "sud_game_";
    public static final String SUD_MAIN_STREAM_PREFIX = "sud_main_";
    private static String sSudStreamKey;
    private final String Zego_Login_RoomId = "Zego_Login_RoomId";//登录房间的ID
    private final String Zego_Login_MultiRoomId = "Zego_Login_MultiRoomId";//登录多房间的ID
    private List<String> mOtherRoomStreamData = new ArrayList<>();
    private final List<String> mCurrentRoomStreamData = new ArrayList<>();
    private final List<String> mSudGameStreamData = new ArrayList<>();
    private boolean mNormalRoomStreamPausedForSud;
    private String mNowInRoomId;
    private static TtZegoInit INSTANCE;

    public static TtZegoInit getInstance() {
        if (INSTANCE == null) {
            synchronized (TtZegoInit.class) {
                if (INSTANCE == null) {
                    INSTANCE = new TtZegoInit();
                }
            }
        }
        return INSTANCE;
    }

    public static boolean isSudGameStream(String streamId) {
        return !TextUtils.isEmpty(streamId)
                && streamId.startsWith(SUD_GAME_STREAM_PREFIX);
    }

    public static boolean isSudMainStream(String streamId) {
        return !TextUtils.isEmpty(streamId)
                && streamId.startsWith(SUD_MAIN_STREAM_PREFIX);
    }

    public static boolean isSudAudioStream(String streamId) {
        return isSudGameStream(streamId) || isSudMainStream(streamId);
    }

    public static void setSudStreamKey(String roomId, String gameCode) {
        if (TextUtils.isEmpty(roomId) || TextUtils.isEmpty(gameCode)) {
            sSudStreamKey = null;
            return;
        }
        sSudStreamKey = roomId + "_" + gameCode;
    }

    public static void clearSudStreamKey() {
        sSudStreamKey = null;
    }

    public static String buildSudGameStreamId(String roomId, String gameCode, String userId) {
        String streamKey = buildSudStreamKey(roomId, gameCode);
        if (TextUtils.isEmpty(streamKey) || TextUtils.isEmpty(userId)) {
            return "";
        }
        return SUD_GAME_STREAM_PREFIX + streamKey + "_" + userId;
    }

    public static String buildSudMainStreamId(String roomId, String gameCode, String userId) {
        String streamKey = buildSudStreamKey(roomId, gameCode);
        if (TextUtils.isEmpty(streamKey) || TextUtils.isEmpty(userId)) {
            return "";
        }
        return SUD_MAIN_STREAM_PREFIX + streamKey + "_" + userId;
    }

    private static String buildSudStreamKey(String roomId, String gameCode) {
        if (TextUtils.isEmpty(roomId) || TextUtils.isEmpty(gameCode)) {
            return "";
        }
        return roomId + "_" + gameCode;
    }

    public static boolean isCurrentSudGameStream(String streamId) {
        return isSudGameStream(streamId)
                && !TextUtils.isEmpty(sSudStreamKey)
                && streamId.startsWith(SUD_GAME_STREAM_PREFIX + sSudStreamKey + "_");
    }

    public List<String> getSudGameStreamData() {
        return new ArrayList<>(mSudGameStreamData);
    }


    public void createVoiceAPI() {
        createVoiceAPI("0");
    }
    public void createVoiceAPI(String que) {
        if (!isCanInit()) return;
        if (ZegoExpressEngine.getEngine() == null) {
          /*  if(!TextUtils.isEmpty(TxUserControl.getInstance().getZegoAppDomain())){
                ZegoEngineConfig config=new ZegoEngineConfig();
                config.advancedConfig.put("init_domain_name",TxUserControl.getInstance().getZegoAppDomain());
                ZegoExpressEngine.setEngineConfig(config);
            }*/

            ZegoEngineConfig engineConfig = new ZegoEngineConfig();
//            engineConfig.advancedConfig.put("audio_device_mode", "4");
            engineConfig.advancedConfig.put("prep_high_pass_filter", "false");//高通滤波器
//            if (NetConstant.SERVER_IS_TEST) {
//                engineConfig.advancedConfig.put("set_test_env", "true");//设置测试环境
//            }
            ZegoExpressEngine.setEngineConfig(engineConfig);
            ZegoEngineProfile profile = new ZegoEngineProfile();
            profile.appID = HnUserControl.getInstance().getUserZegoAppID();
            profile.appSign = HnUserControl.getInstance().getUserZegoSign();
            profile.application = (Application) HnUiUtils.getContext();
            if("1".equals(que)){
                profile.scenario = ZegoScenario.GENERAL;
            }else {
                profile.scenario = ZegoScenario.GENERAL;
            }


            if(NetConstant.SERVER_IS_TEST){
                ZegoExpressEngine.setRoomMode(ZegoRoomMode.SINGLE_ROOM);
            }else {
                ZegoExpressEngine.setRoomMode(ZegoRoomMode.MULTI_ROOM);
            }

            ZegoExpressEngine.createEngine(profile, new IZegoEventHandler() {
                @Override
                public void onRoomStreamUpdate(String roomID, ZegoUpdateType updateType, ArrayList<ZegoStream> streamList, JSONObject extendedData) {
                    super.onRoomStreamUpdate(roomID, updateType, streamList, extendedData);
                    if (updateType == ZegoUpdateType.ADD) {
                        for (ZegoStream zegoStream : streamList) {
                            String streamID = zegoStream == null ? "" : zegoStream.streamID;
                            if (isSudAudioStream(streamID)) {
                                if (isSudGameStream(streamID)) {
                                    addSudGameStream(streamID);
                                }
                                continue;
                            }
                            if (isCurrentRoom(roomID)) {
                                if (isNormalRoomStream(roomID, streamID)) {
                                    addCurrentRoomStream(streamID);
                                    if (mNormalRoomStreamPausedForSud) {
                                        HnWriteLogSDCard.writeLog("Zego--", "SUD游戏中缓存普通流：" + roomID + "-------" + streamID, null);
                                        continue;
                                    }
                                }
                            } else if (!TextUtils.isEmpty(mNowInRoomId)) {
                                mOtherRoomStreamData.add(streamID);
                            }
                            TtZegoInit.getInstance().startPlayingStream(streamID, roomID);
                            HnWriteLogSDCard.writeLog("Zego--", "开始拉流：" + roomID + "-------" + zegoStream.streamID, null);
                        }
                    } else if (updateType == ZegoUpdateType.DELETE) {// callback in UIThread
                        for (ZegoStream zegoStream : streamList) {
                            String streamID = zegoStream == null ? "" : zegoStream.streamID;
                            if (isSudAudioStream(streamID)) {
                                if (isSudGameStream(streamID)) {
                                    mSudGameStreamData.remove(streamID);
                                }
                                continue;
                            }
                            if (isCurrentRoom(roomID)) {
                                if (isNormalRoomStream(roomID, streamID)) {
                                    mCurrentRoomStreamData.remove(streamID);
                                }
                            } else if (!TextUtils.isEmpty(mNowInRoomId)) {
                                mOtherRoomStreamData.remove(streamID);
                            }
                            TtZegoInit.getInstance().stopPlayingStream(streamID);
                            HnWriteLogSDCard.writeLog("Zego--", "停止拉流：" + roomID + "-------" + zegoStream.streamID, null);
                        }
                    }
                    if (mHandler != null) {
                        mHandler.onRoomStreamUpdate(roomID, updateType, streamList, extendedData);
                    }

                }


                @Override
                public void onPublisherStateUpdate(String streamID, ZegoPublisherState state, int errorCode, JSONObject extendedData) {
                    super.onPublisherStateUpdate(streamID, state, errorCode, extendedData);
                    if (mHandler != null)
                        mHandler.onPublisherStateUpdate(streamID, state, errorCode, extendedData);

//                    HnLogUtils.e("aaaaaaaaaaaaa--onPublisherStateUpdate:");
                }

                @Override
                public void onPublisherCapturedAudioFirstFrame() {
                    super.onPublisherCapturedAudioFirstFrame();
                    if (mHandler != null) mHandler.onPublisherCapturedAudioFirstFrame();
                }

                @Override
                public void onPlayerStateUpdate(String streamID, ZegoPlayerState state, int errorCode, JSONObject extendedData) {
                    super.onPlayerStateUpdate(streamID, state, errorCode, extendedData);
                    if (mHandler != null) mHandler.onPlayerStateUpdate(streamID, state, errorCode, extendedData);
                }

                @Override
                public void onPlayerRecvAudioFirstFrame(String streamID) {
                    super.onPlayerRecvAudioFirstFrame(streamID);
                    if (mHandler != null) mHandler.onPlayerRecvAudioFirstFrame(streamID);
                }

                @Override
                public void onCapturedSoundLevelUpdate(float soundLevel) {
                    super.onCapturedSoundLevelUpdate(soundLevel);
                    if (mHandler != null) mHandler.onCapturedSoundLevelUpdate(soundLevel);
                }

                @Override
                public void onRemoteSoundLevelUpdate(HashMap<String, Float> soundLevels) {
                    super.onRemoteSoundLevelUpdate(soundLevels);
                    if (mHandler != null) mHandler.onRemoteSoundLevelUpdate(soundLevels);
//                    HnLogUtils.e("aaaaaaaaaaaaa--onRemoteSoundLevelUpdate:" + soundLevels.size());
                }

                @Override
                public void onRoomStateUpdate(String roomID, ZegoRoomState state, int errorCode, JSONObject extendedData) {
                    super.onRoomStateUpdate(roomID, state, errorCode, extendedData);
                    HnWriteLogSDCard.writeLog("Zego--", "onRoomStateUpdate：" + roomID + "，state：" + state + "，errorCode：" + errorCode, null);
                }
            });

            ZegoExpressEngine engine = ZegoExpressEngine.getEngine();
            if (engine != null) {
                engine.enableAEC(true);//开/关回声消除
                engine.enableHeadphoneAEC(false);//是否在使用耳机时开启回声消除
                engine.enableAGC(false);//音频采集自动增益
                engine.enableANS(true);//音频采集噪声抑制
                engine.enableCamera(false);//是否启动摄像头的采集
            }

        }

    }

    private IZegoEventHandler mHandler;

    public void stopOtherRoomStream() {
        if(mOtherRoomStreamData==null||mOtherRoomStreamData.isEmpty())return;
        for (String zegoStream : mOtherRoomStreamData) {
            TtZegoInit.getInstance().stopPlayingStream(zegoStream);
        }
        mOtherRoomStreamData.clear();
    }

    private void addSudGameStream(String streamId) {
        if (TextUtils.isEmpty(streamId) || mSudGameStreamData.contains(streamId)) {
            return;
        }
        mSudGameStreamData.add(streamId);
    }

    private boolean isCurrentRoom(String roomId) {
        return !TextUtils.isEmpty(mNowInRoomId) && TextUtils.equals(mNowInRoomId, roomId);
    }

    private boolean isNormalRoomStream(String roomId, String streamId) {
        return !TextUtils.isEmpty(roomId)
                && !TextUtils.isEmpty(streamId)
                && streamId.startsWith(roomId + "_");
    }

    private void addCurrentRoomStream(String streamId) {
        if (TextUtils.isEmpty(streamId) || mCurrentRoomStreamData.contains(streamId)) {
            return;
        }
        mCurrentRoomStreamData.add(streamId);
    }

    public void setNormalRoomStreamPausedForSud(boolean paused) {
        if (mNormalRoomStreamPausedForSud == paused) {
            return;
        }
        mNormalRoomStreamPausedForSud = paused;
        muteMainPublishStreamAudio(paused);
        if (TextUtils.isEmpty(mNowInRoomId)) {
            return;
        }
        for (String streamId : new ArrayList<>(mCurrentRoomStreamData)) {
            if (TextUtils.isEmpty(streamId)) {
                continue;
            }
            if (paused) {
                stopPlayingStream(streamId);
            } else {
                startPlayingStream(streamId, mNowInRoomId);
            }
        }
        HnWriteLogSDCard.writeLog("Zego--", "SUD游戏普通流暂停状态：" + paused, null);
    }

    private void clearCurrentRoomStreamState() {
        mCurrentRoomStreamData.clear();
        mNormalRoomStreamPausedForSud = false;
    }

    public void addIZegoEventHandler(IZegoEventHandler handler) {
        if (mHandler != null) mHandler = null;
        this.mHandler = handler;
    }

    public void removeIZegoEventHandler() {
        this.mHandler = null;
    }

    /**
     * Remove a callback only when it is still the callback registered by the
     * caller. A late destroy from an old page must not clear a newer page's
     * callback.
     */
    public void removeIZegoEventHandler(IZegoEventHandler handler) {
        if (this.mHandler == handler) {
            this.mHandler = null;
        }
    }


    public ZegoExpressEngine getZegoAudioRoom() {
        if (!isCanInit()) {
            return null;
        }
        createVoiceAPI();
        return ZegoExpressEngine.getEngine();
    }

    public void startPublishingStream(String streamId, String roomId) {
        if (!isCanInit()) return;
        try {
            HnWriteLogSDCard.writeLog("Zego--", "startPublishingStream--" + streamId, null);
            openMic(true);
            ZegoPublisherConfig config = new ZegoPublisherConfig();
            config.roomID = roomId;
            getZegoAudioRoom().startPublishingStream(streamId, config, ZegoPublishChannel.MAIN);
            if (mNormalRoomStreamPausedForSud && isNormalRoomStream(roomId, streamId)) {
                getZegoAudioRoom().mutePublishStreamAudio(true, ZegoPublishChannel.MAIN);
            }
        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    public void startPublishingStream(String streamId, boolean open, String roomId) {
        if (!isCanInit()) return;
        try {
            openMic(open);
            ZegoPublisherConfig config = new ZegoPublisherConfig();
            config.roomID = roomId;

            getZegoAudioRoom().startPublishingStream(streamId, config, ZegoPublishChannel.MAIN);
            if (mNormalRoomStreamPausedForSud && isNormalRoomStream(roomId, streamId)) {
                getZegoAudioRoom().mutePublishStreamAudio(true, ZegoPublishChannel.MAIN);
            }
            HnWriteLogSDCard.writeLog("Zego--", "startPublishingStream--" + streamId, null);

        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    public void stopPublishingStream() {
        if (!isCanInit()) return;
        try {
            openMic(false);
            getZegoAudioRoom().stopPublishingStream();
        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    public boolean startPublishingSudGameStream(String streamId, String roomId) {
        if (!isCanInit()) return false;
        try {
            openMic(true);
            int audioSourceResult = getZegoAudioRoom().setAudioSource(ZegoAudioSourceType.MAIN_PUBLISH_CHANNEL, ZegoPublishChannel.AUX);
            if (audioSourceResult != 0) {
                HnLogUtils.e("Zego--", "set sud game audio source failed:" + audioSourceResult);
                return false;
            }
            getZegoAudioRoom().mutePublishStreamAudio(false, ZegoPublishChannel.AUX);
            ZegoPublisherConfig config = new ZegoPublisherConfig();
            config.roomID = roomId;
            getZegoAudioRoom().startPublishingStream(streamId, config, ZegoPublishChannel.AUX);
            HnWriteLogSDCard.writeLog("Zego--", "startPublishingSudGameStream--" + streamId, null);
            return true;
        } catch (Exception e) {
            HnLogUtils.e("Zego--", "startPublishingSudGameStream failed:" + e.getMessage());
            createVoiceAPI();
            return false;
        }
    }

    public boolean startPublishingSudMainStream(String streamId, String roomId) {
        if (!isCanInit()) return false;
        try {
            openMic(true);
            getZegoAudioRoom().enableAudioCaptureDevice(true);
            int audioSourceResult = getZegoAudioRoom().setAudioSource(ZegoAudioSourceType.MICROPHONE, ZegoPublishChannel.MAIN);
            if (audioSourceResult != 0) {
                HnLogUtils.e("Zego--", "set sud main audio source failed:" + audioSourceResult);
                return false;
            }
            getZegoAudioRoom().mutePublishStreamAudio(true, ZegoPublishChannel.MAIN);
            ZegoPublisherConfig config = new ZegoPublisherConfig();
            config.roomID = roomId;
            getZegoAudioRoom().startPublishingStream(streamId, config, ZegoPublishChannel.MAIN);
            HnWriteLogSDCard.writeLog("Zego--", "startPublishingSudMainStream--" + streamId, null);
            return true;
        } catch (Exception e) {
            HnLogUtils.e("Zego--", "startPublishingSudMainStream failed:" + e.getMessage());
            createVoiceAPI();
            return false;
        }
    }

    public void stopPublishingSudMainStream() {
        if (!isCanInit()) return;
        try {
            getZegoAudioRoom().stopPublishingStream(ZegoPublishChannel.MAIN);
            getZegoAudioRoom().mutePublishStreamAudio(false, ZegoPublishChannel.MAIN);
            HnWriteLogSDCard.writeLog("Zego--", "stopPublishingSudMainStream", null);
        } catch (Exception e) {
            HnLogUtils.e("Zego--", "stopPublishingSudMainStream failed:" + e.getMessage());
            createVoiceAPI();
        }
    }

    public void muteMainPublishStreamAudio(boolean mute) {
        if (!isCanInit()) return;
        try {
            getZegoAudioRoom().mutePublishStreamAudio(mute, ZegoPublishChannel.MAIN);
            HnWriteLogSDCard.writeLog("Zego--", "muteMainPublishStreamAudio--" + mute, null);
        } catch (Exception e) {
            HnLogUtils.e("Zego--", "muteMainPublishStreamAudio failed:" + e.getMessage());
            createVoiceAPI();
        }
    }

    public void stopPublishingSudGameStream() {
        if (!isCanInit()) return;
        try {
            getZegoAudioRoom().mutePublishStreamAudio(true, ZegoPublishChannel.AUX);
            getZegoAudioRoom().stopPublishingStream(ZegoPublishChannel.AUX);
            HnWriteLogSDCard.writeLog("Zego--", "stopPublishingSudGameStream", null);
        } catch (Exception e) {
            HnLogUtils.e("Zego--", "stopPublishingSudGameStream failed:" + e.getMessage());
            createVoiceAPI();
        }
    }

    /**
     * 开始拉流
     *
     * @param streamId
     */
    public void startPlayingStream(String streamId, String roomId) {
        if (!isCanInit()) return;
        try {
            if (!TextUtils.isEmpty(roomId)) {
                ZegoPlayerConfig config = new ZegoPlayerConfig();
//                config.resourceMode = ZegoStreamResourceMode.ONLY_RTC;
                config.roomID = roomId;
                getZegoAudioRoom().startPlayingStream(streamId, config);
            } else {
                getZegoAudioRoom().startPlayingStream(streamId);
            }
        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    /**
     * 停止拉流
     *
     * @param streamId
     */
    public void stopPlayingStream(String streamId) {
        if (!isCanInit()) return;
        try {
            getZegoAudioRoom().stopPlayingStream(streamId);
        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    /**
     * 销毁机构
     */
    public synchronized void destroyZGEngine() {
        mNowInRoomId = null;
        Hawk.delete(Zego_Login_MultiRoomId);
        Hawk.delete(Zego_Login_RoomId);
        try {

            setLogoutRoom();
//            stopPublishingStream();
            ZegoMusicPlayer.getInstance().destroy();
//            getZegoAudioRoom().stopPreview();

        } catch (Exception e) {
        }
        ZegoExpressEngine.destroyEngine(new IZegoDestroyCompletionCallback() {
            @Override
            public void onDestroyCompletion() {

            }
        });
    }

    /**
     * 登录房间
     *
     * @param mZGRoomId
     */
    public void setLoginRoom(String mZGRoomId) {
        setLoginRoom(mZGRoomId, "0");
    }

    public void setLoginRoom(String mZGRoomId, String isAudioQuality) {
        if (!isCanInit() || getZegoAudioRoom() == null) return;
        try {
            if (!TextUtils.equals(mNowInRoomId, mZGRoomId)) {
                mNormalRoomStreamPausedForSud = false;
            }
            mCurrentRoomStreamData.clear();
            if ("1".equals(isAudioQuality)) {
                ZegoAudioConfig config = new ZegoAudioConfig();
                config.bitrate = 192;
                config.channel = ZegoAudioChannel.STEREO;
                config.codecID = ZegoAudioCodecID.NORMAL2;
                getZegoAudioRoom().setAudioConfig(config);
            } else {
                ZegoAudioConfig config = new ZegoAudioConfig();
                config.bitrate = 128;
                config.channel = ZegoAudioChannel.STEREO;
                config.codecID = ZegoAudioCodecID.NORMAL2;
                getZegoAudioRoom().setAudioConfig(config);
            }
            HnWriteLogSDCard.writeLog("Zego--", "LoginRoom--" + mZGRoomId, null);
            mNowInRoomId = mZGRoomId;
            String lastRoomId = null;
            if (Hawk.contains(Zego_Login_RoomId)) {
                lastRoomId = Hawk.get(Zego_Login_RoomId, "");
            }
            getZegoAudioRoom().logoutRoom();
//            if (!TextUtils.isEmpty(lastRoomId) && !lastRoomId.equals(mZGRoomId)) {
//                getZegoAudioRoom().logoutRoom(lastRoomId);
//            }
            HnWriteLogSDCard.writeLog("Zego--", "登陆房间：" + mZGRoomId , null);
            ZegoRoomConfig config = new ZegoRoomConfig();
            config.isUserStatusNotify = true;
            Hawk.put(Zego_Login_RoomId, mZGRoomId);

            getZegoAudioRoom().loginRoom(mZGRoomId, new ZegoUser(HnUserControl.getInstance().getUserId(),
                    HnUserControl.getInstance().getUserName()), config);
        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    public synchronized void setLogoutRoom() {
        try {
            mNowInRoomId = null;
            clearCurrentRoomStreamState();
            mSudGameStreamData.clear();
            clearSudStreamKey();
            if (Hawk.contains(Zego_Login_MultiRoomId) && !TextUtils.isEmpty(Hawk.get(Zego_Login_MultiRoomId, ""))) {
                setLogoutMultiRoom(Hawk.get(Zego_Login_MultiRoomId, ""));
            }

            if (Hawk.contains(Zego_Login_RoomId)) {
                getZegoAudioRoom().logoutRoom(Hawk.get(Zego_Login_RoomId, ""));
            }
            Hawk.delete(Zego_Login_RoomId);
            removeIZegoEventHandler();
            ZegoMusicPlayer.getInstance().stop();
            stopPublishingStream();
            getZegoAudioRoom().stopPreview();
        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    /**
     * 用户离开主房间
     *
     * @param roomId
     */
    public synchronized void setUserLeaveChannel(String roomId) {
        if (!isCanInit()) return;
        try {
            mNowInRoomId = null;
            clearCurrentRoomStreamState();
            mSudGameStreamData.clear();
            clearSudStreamKey();
            if (Hawk.contains(Zego_Login_MultiRoomId) && !TextUtils.isEmpty(Hawk.get(Zego_Login_MultiRoomId, ""))) {
                setLogoutMultiRoom(Hawk.get(Zego_Login_MultiRoomId, ""));
            }
            if (!TextUtils.isEmpty(roomId)) {
                getZegoAudioRoom().logoutRoom();
                Hawk.delete(Zego_Login_RoomId);
            }
            HnWriteLogSDCard.writeLog("Zego--", "离开房间setUserLeaveChannel：" + roomId , null);

        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    /**
     * 登录多房间
     *
     * @param mZGRoomId
     */
    public void setLoginMultiRoom(String mZGRoomId) {
        if (!isCanInit()) return;
        try {
            String lastRoomId = null;
            if (Hawk.contains(Zego_Login_MultiRoomId)) {
                lastRoomId = Hawk.get(Zego_Login_MultiRoomId, "");
            }
            if (!TextUtils.isEmpty(lastRoomId) && !lastRoomId.equals(mZGRoomId)) {
                setLogoutMultiRoom(lastRoomId);
            }
            Hawk.put(Zego_Login_MultiRoomId, mZGRoomId);
            getZegoAudioRoom().loginRoom(mZGRoomId, new ZegoUser(HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserName()));
            HnWriteLogSDCard.writeLog("Zego--", "登陆多房间：" + mZGRoomId , null);

        } catch (Exception e) {
            createVoiceAPI();
        }
    }

    /**
     * 退出多房间
     *
     * @param mZGRoomId
     */
    public void setLogoutMultiRoom(String mZGRoomId) {
        try {
            stopOtherRoomStream();
            Hawk.delete(Zego_Login_MultiRoomId);
            ZegoExpressEngine engine = ZegoExpressEngine.getEngine();
            if (engine != null) {
                engine.logoutRoom(mZGRoomId);
            }
            HnWriteLogSDCard.writeLog("Zego--", "退出多房间：" + mZGRoomId , null);

        } catch (Exception e) {
            createVoiceAPI();
        }

    }

    /**
     * 打开麦克风
     *
     * @param open
     */
    public void openMic(boolean open) {
        if (!isCanInit()) return;
        try {
            getZegoAudioRoom().muteMicrophone(!open);
        } catch (Exception e) {
        }

    }

    /**
     * 打开音频输出
     *
     * @param open
     */
    public void openSpeaker(boolean open) {
        if (!isCanInit()) return;
        try {
            getZegoAudioRoom().muteSpeaker(!open);
        } catch (Exception e) {
        }
    }

    /**
     * 扬声器
     *
     * @param open
     */
    public void setBuiltInSpeakerOn(boolean open) {
        if (!isCanInit()) return;
        try {
            getZegoAudioRoom().setAudioRouteToSpeaker(open);
        } catch (Exception e) {
        }
    }

    public boolean isCanInit() {
        if (TextUtils.isEmpty(HnUserControl.getInstance().getUserZegoSign())) {
            return false;
        }
        return true;
    }
}
