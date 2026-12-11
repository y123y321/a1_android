package com.yuyin.live.room.music.util;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.hn.library.utils.HnLogUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.TtZegoInit;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.ZegoMediaPlayer;
import im.zego.zegoexpress.callback.IZegoMediaPlayerEventHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerLoadResourceCallback;
import im.zego.zegoexpress.callback.IZegoMediaPlayerSeekToCallback;
import im.zego.zegoexpress.constants.ZegoMediaPlayerNetworkEvent;
import im.zego.zegoexpress.constants.ZegoMediaPlayerState;

/**
 */

public class ZegoMusicPlayer {
    private static final String TAG = ZegoMusicPlayer.class.getSimpleName();
    private Handler mUiHandler = new Handler(Looper.getMainLooper());
    private ZegoMediaPlayer mMusicPlayer;
    private Random mRandom;
    private CopyOnWriteArrayList<HnMediaFileInfo> mPlaylist = new CopyOnWriteArrayList<>();
    private int mCurrentState;
    private int mPlayMode;
    private int mMusicVolume;
    private int mCurrentIndex;
    private ArrayList<ZegoMusicPlayCallback> mMusicPlayCallbacks;

    private static ZegoMusicPlayer INSTANCE;
    private ZegoMediaPlayer mSoundEffectPlayer;
    private int mMusicPlayerIndex = 0;

    public synchronized static ZegoMusicPlayer getInstance() {
        if( TtZegoInit.getInstance().getZegoAudioRoom()==null){
            TtZegoInit.getInstance().createVoiceAPI();
        }
        if (INSTANCE == null) {
            synchronized (ZegoMusicPlayer.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ZegoMusicPlayer();
                }
            }
        }
        return INSTANCE;
    }

    public void destroy(){
        if(mMusicPlayCallbacks!=null) {
            mMusicPlayCallbacks.clear();
        }
        ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
        if(mMusicPlayer!=null){
            if (engine != null) {
                engine.destroyMediaPlayer(mMusicPlayer);
            }
        }
        mMusicPlayer = null;
        if(mSoundEffectPlayer!=null){
            if (engine != null) {
                engine.destroyMediaPlayer(mSoundEffectPlayer);
            }
        }
        mSoundEffectPlayer = null;
    }

    public ZegoMusicPlayer() {
        this.mMusicVolume = 50;
        this.mPlayMode = 0;
        this.mMusicPlayCallbacks = new ArrayList();

        this.mRandom = new Random();
        this.mCurrentIndex = -1;

        initData();
    }

    private void initBgMusic(){
        ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
        if(engine!=null) {
            this.mMusicPlayer = engine.createMediaPlayer();
            mMusicPlayerIndex = this.mMusicPlayer.getIndex();
            this.mMusicPlayer.muteLocal(false);//可以控制本地静音播放。
            this.mMusicPlayer.enableAux(true);//可以将文件的声音混入正在推的流中。
            this.mMusicPlayer.setEventHandler(new MyIZegoMediaPlayerEventHandler());
        }
    }

    private void initSoundEffectPlayer() {
        ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
        if(engine!=null){
            this.mSoundEffectPlayer = engine.createMediaPlayer();
            this.mSoundEffectPlayer.muteLocal(false);//可以控制本地静音播放。
            this.mSoundEffectPlayer.enableAux(true);//可以将文件的声音混入正在推的流中。
            this.mSoundEffectPlayer.setEventHandler(new MyIZegoMediaPlayerEventHandler());
            this.mSoundEffectPlayer.setVolume(99);
        }

    }


    public synchronized void playSoundEffect(String url) {
        if (TextUtils.isEmpty(url)) return;
        if (mSoundEffectPlayer == null) {
            initSoundEffectPlayer();
        }
        if (mSoundEffectPlayer == null) {
          return;
        }
        mSoundEffectPlayer.stop();
        mSoundEffectPlayer.loadResource(url, new IZegoMediaPlayerLoadResourceCallback() {
            @Override
            public void onLoadResourceCallback(int i) {
                if (i == 0) {
                    if (mSoundEffectPlayer == null) {
                        return;
                    }
                    mSoundEffectPlayer.start();
                    return;
                } else {
                    if (mOnPlayEndListener != null) mOnPlayEndListener.onPlayEnd();
                    return;
                }
            }
        });

    }

    public void initData() {
        if (mPlaylist.size() < 1) {
            if (Hawk.get(TtRoomConstans.MUSIC_DATA) != null) {
                mPlaylist.addAll(Hawk.get(TtRoomConstans.MUSIC_DATA));
            }
        }
    }

    public void resetData(List<HnMediaFileInfo> list) {
        mPlaylist.clear();
        mPlaylist.addAll(list);
    }

    public void addMusicPlayCallback(ZegoMusicPlayCallback callback) {
        if (mMusicPlayCallbacks != null)
        this.mMusicPlayCallbacks.add(callback);
    }

    public void removeMusicPlayCallback(ZegoMusicPlayCallback callback) {
        if (mMusicPlayCallbacks != null && !mMusicPlayCallbacks.isEmpty()) {
            this.mMusicPlayCallbacks.remove(callback);
        }
    }

    public void setPlayList(@NonNull List<HnMediaFileInfo> playList) {
        int newCurrentIndex = playList.indexOf(this.getCurrentResource());
        if (this.mCurrentIndex != -1 && newCurrentIndex == -1) {
            this.stop();
        }

        this.mCurrentIndex = newCurrentIndex;
        this.mPlaylist.clear();
        this.mPlaylist.addAll(playList);
    }

    public void addMusicsToCurrentPlaylist(HnMediaFileInfo resource) {
        this.mPlaylist.add(resource);
    }

    public HnMediaFileInfo removeMusicFromPlaylistByIndex(int index) {
        if (index >= this.mPlaylist.size()) {
            return null;
        } else {
            HnMediaFileInfo musicResource = (HnMediaFileInfo) this.mPlaylist.get(index);
            this.mPlaylist.remove(index);
            if (this.mCurrentIndex == -1) {
                return musicResource;
            } else {
                boolean isPause = this.isPaused();
                if (this.mPlaylist.isEmpty()) {
                    this.stop();
                    return musicResource;
                } else if (this.mCurrentIndex != index) {
                    if (this.mCurrentIndex > index) {
                        --this.mCurrentIndex;
                    }

                    return musicResource;
                } else if (this.mPlayMode == 1) {
                    this.playNextMusic();
                    if (isPause) {
                        this.pause();
                    }

                    return musicResource;
                } else {
                    int nextPlayIndex = this.mCurrentIndex;
                    if (nextPlayIndex >= this.mPlaylist.size()) {
                        nextPlayIndex = 0;
                    }

                    this.playMusicFromIndex(nextPlayIndex);
                    if (isPause) {
                        this.pause();
                    }

                    return musicResource;
                }
            }
        }
    }

    public void removeAllMusic() {
        if (this.mCurrentIndex != -1) {
            if (mMusicPlayer == null) {
                initBgMusic();
            }
            this.stop();
        }

        this.mCurrentIndex = -1;
        if (mPlaylist != null)
            this.mPlaylist.clear();
    }

    public void play() {
        if (!this.isPlaying()) {
            if (this.isPaused()) {
                if (mMusicPlayer == null) {
                    initBgMusic();
                }
                this.mMusicPlayer.resume();
            } else {
                int nextPlayIndex = this.getNextPlayIndex();
                this.playMusicFromIndex(nextPlayIndex);
            }
        }
    }

    public void pause() {
        HnLogUtils.i(TAG, "pause() isPlaying: %1$b", new Object[]{Boolean.valueOf(this.isPlaying())});
        if (this.isPlaying()) {
            if (mMusicPlayer == null) {
                initBgMusic();
            }
            this.mMusicPlayer.pause();
        }

    }

    public void stop() {
        this.stopInner();
        this.mCurrentIndex = -1;
    }

    public void seekToTime(long time) {
        if (mMusicPlayer == null) {
            initBgMusic();
        }
        if (!this.isStopped()) {
            long totalTime = this.mMusicPlayer.getTotalDuration();
            if (time >= totalTime) {
                time = totalTime;
            }

            if (time < 0L) {
                time = 0L;
            }
            this.mMusicPlayer.seekTo(time, new IZegoMediaPlayerSeekToCallback() {
                @Override
                public void onSeekToTimeCallback(int i) {
                    mUiHandler.post(new Runnable() {
                        public void run() {
                            if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty()) return;
                            Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                            while (var1.hasNext()) {
                                ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                                callback.onMusicSeekTo(i);
                            }

                        }
                    });
                }
            });
        }
    }

    public void playNextMusic() {
        HnLogUtils.i(TAG, "playNextMusic");
        int nextPlayIndex = this.getNextPlayIndex();
        this.playMusicFromIndex(nextPlayIndex);
    }

    public void playPreviousMusic() {
        HnLogUtils.i(TAG, "playPreviousMusic");
        int previousPlayIndex = this.getPreviousPlayIndex();
        this.playMusicFromIndex(previousPlayIndex);
    }

    public void playMusicFromIndex(int index) {
        if (index == -1) {
            HnLogUtils.w(TAG, "playMusicFromIndex index == INDEX_NOT_FOUND");
        } else {
            HnMediaFileInfo resource = this.mPlaylist.get(index);
            this.stopInner();
            boolean repeat = this.mPlayMode == ZegoMusicPlayContans.REPEAT;
            this.mCurrentIndex = index;
            if (mMusicPlayer == null) {
                initBgMusic();
            }
            if (mMusicPlayer == null) {
                return;
            }
            mMusicPlayer.enableRepeat(repeat);
            this.mMusicPlayer.loadResource(resource.getFilePath(), new IZegoMediaPlayerLoadResourceCallback() {
                @Override
                public void onLoadResourceCallback(int i) {
                    if (i == 0) {
                        mMusicPlayer.start();
                    } else {
                        onPlayError(i, mMusicPlayerIndex);
                    }
                    HnWriteLogSDCard.writeLog(TAG,"音乐播放回调 onLoadResourceCallback:" + i);
                }
            });

        }
    }


    public boolean isPlaying() {
        return this.mCurrentState == ZegoMusicPlayContans.PLAYING;
    }

    public boolean isPaused() {
        return this.mCurrentState == ZegoMusicPlayContans.PAUSED;
    }

    public boolean isStopped() {
        return this.mCurrentState == ZegoMusicPlayContans.STOPPED;
    }

    @NonNull
    public List<HnMediaFileInfo> getPlayList() {
        return this.mPlaylist;
    }

    ///storage/emulated/0/netease/cloudmusic/Music/ウォルピスカーター - 声.mp3
    //获取当前正在播放的position
    public int getCurrentPosition() {
        return this.mCurrentIndex;
    }

    public HnMediaFileInfo getCurrentResource() {
        return this.mCurrentIndex != -1 && this.mCurrentIndex < this.mPlaylist.size() ? (HnMediaFileInfo) this.mPlaylist.get(this.mCurrentIndex) : null;
    }

    public long getTotalDuration() {
        if (mMusicPlayer == null) {
            initBgMusic();
            return 0;
        }
        return this.mMusicPlayer.getTotalDuration();
    }

    public long getCurrentTime() {
        if (mMusicPlayer == null) {
            initBgMusic();
            return 0;
        }
        return this.mMusicPlayer.getCurrentProgress();
    }

    public int getPlayMode() {
        return this.mPlayMode;
    }

    public void setPlayMode(int playMode) {
        if (this.mPlayMode != playMode) {
            this.mPlayMode = playMode;
            boolean isRepeat = playMode == ZegoMusicPlayContans.REPEAT;
            if (mMusicPlayer == null) {
                initBgMusic();
            }
            if (mMusicPlayer != null) {
                this.mMusicPlayer.enableRepeat(isRepeat);
            }
        }
    }

    public void setMusicVolume(int musicVolume) {
        if (musicVolume > 100) {
            musicVolume = 100;
        }

        if (musicVolume < 0) {
            musicVolume = 0;
        }

        if (this.mMusicVolume != musicVolume) {
            this.mMusicVolume = musicVolume;
            if (mMusicPlayer == null) {
                initBgMusic();
            }
            if (mMusicPlayer != null) {
                this.mMusicPlayer.setVolume(musicVolume);
            }
        }
    }


    private void stopInner() {
        HnLogUtils.d(TAG, "stopInner");
        if (mMusicPlayer == null) {
            initBgMusic();
        }
        if(mMusicPlayer != null){
            this.mMusicPlayer.stop();
        }
        this.onPlayStop();
    }

    private int getNextPlayIndex() {
        if (this.mPlaylist.isEmpty()) {
            return -1;
        } else {
            switch (this.mPlayMode) {
                case ZegoMusicPlayContans.LOOP:
                case ZegoMusicPlayContans.REPEAT:
                    if (this.mCurrentIndex == -1) {
                        return 0;
                    } else {
                        if (this.mCurrentIndex >= this.mPlaylist.size() - 1) {
                            return 0;
                        }

                        return this.mCurrentIndex + 1;
                    }
                case ZegoMusicPlayContans.RANDOM:
                    return getRandonPlayIndex();
                case ZegoMusicPlayContans.LIST_LOOP:
                    return this.mCurrentIndex + 1;
                default:
                    return -1;
            }
        }
    }

    private int getRandonPlayIndex() {
        int index = mRandom.nextInt(this.mPlaylist.size());
        if (mPlaylist.size() > 1 && index == mCurrentIndex) {
            index++;
            if (index >= mPlaylist.size()) {
                index = 0;
            }
        }
        return index;
    }

    private int getPreviousPlayIndex() {
        if (this.mPlaylist.isEmpty()) {
            return -1;
        } else {
            switch (this.mPlayMode) {
                case ZegoMusicPlayContans.LOOP:
                case ZegoMusicPlayContans.REPEAT:
                    if (this.mCurrentIndex == -1) {
                        return this.mPlaylist.size() - 1;
                    } else {
                        if (this.mCurrentIndex == 0) {
                            return this.mPlaylist.size() - 1;
                        }

                        return this.mCurrentIndex - 1;
                    }
                case ZegoMusicPlayContans.RANDOM:
                    return getRandonPlayIndex();
                default:
                    return -1;
            }
        }
    }


    private void onPlayStop() {
        this.mCurrentState = ZegoMusicPlayContans.STOPPED;
        HnMediaFileInfo resource = this.getCurrentResource();
        this.mUiHandler.post(new Runnable() {
            public void run() {
                if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty()) return;
                Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                while (var1.hasNext()) {
                    ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                    callback.onMusicPlayStateChange(resource, 0, ZegoResultCode.RESULT_CODE_SUCCESS);
                }
            }
        });
    }



    public void onPlayError(int errorCode, final int index) {
        if(index!=mMusicPlayerIndex)return;
        this.mCurrentState =  ZegoMusicPlayContans.STOPPED;
        ZegoResultCode resultCode = ZegoMusicPlayErrorHelper.createResultCodeByMediaPlayerReason(errorCode);
        this.mUiHandler.post(new Runnable() {
            public void run() {
                if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty()) return;
                Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                try {
                    while (var1.hasNext()) {
                        if (mCurrentIndex  < mPlaylist.size()) {
                            ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                            callback.onMusicPlayStateChange((HnMediaFileInfo) ZegoMusicPlayer.this.mPlaylist.get(mCurrentIndex ), mCurrentState, resultCode);
                            HnWriteLogSDCard.writeLog(TAG,"onPlayError：" + resultCode);
                        }
                    }
                }catch (Exception e){
                    HnWriteLogSDCard.writeLog(TAG,"onPlayError：Exception " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
        if (this.mCurrentIndex == -1) {
            this.stop();
        } else {
            this.playNextMusic();
        }

    }


    public interface OnPlayEndListener {
        void onPlayEnd();
    }

    private OnPlayEndListener mOnPlayEndListener;

    public void setOnPlayEndListener(OnPlayEndListener listener) {
        this.mOnPlayEndListener = listener;
    }


    public class MyIZegoMediaPlayerEventHandler extends IZegoMediaPlayerEventHandler {

        private static final String TAG = "MyIZegoExpressMediaplay";

        @Override
        public void onMediaPlayerStateUpdate(ZegoMediaPlayer mediaPlayer, ZegoMediaPlayerState state, int errorCode) {
            // 本回调在UI线程被回调, 开发者可以在此进行UI的变化, 例如播放按钮的变化
            if (0 == errorCode) {
                if (state == ZegoMediaPlayerState.PLAYING) {//播放中
                    if (onPlayFinishListener != null) {
                        mCurrentState = ZegoMusicPlayContans.PLAYING;
                        onPlayFinishListener.onPlayStart(mCurrentPos, mCurrentResId);
                        return;
                    }
                    if (mMusicPlayerIndex != mediaPlayer.getIndex()) {
                        return;
                    }
                    mCurrentState =  ZegoMusicPlayContans.PLAYING;
                    final HnMediaFileInfo resource = getCurrentResource();
                    mUiHandler.post(new Runnable() {
                        public void run() {
                            if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty()) return;
                            Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                            while (var1.hasNext()) {
                                ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                                callback.onMusicPlayStateChange(resource, mCurrentState, ZegoResultCode.RESULT_CODE_SUCCESS);
                            }
                        }
                    });
                } else if (state == ZegoMediaPlayerState.PAUSING) {//暂停播放
                    if (onPlayFinishListener != null) {
                        mCurrentState = ZegoMusicPlayContans.PAUSED;
                        onPlayFinishListener.onPlayPause(mCurrentPos, mCurrentResId);
                        return;
                    }
                    if (mMusicPlayerIndex != mediaPlayer.getIndex()) {
                        if (mOnPlayEndListener != null) mOnPlayEndListener.onPlayEnd();
                        return;
                    }
                    mCurrentState =  ZegoMusicPlayContans.PAUSED;
                    final HnMediaFileInfo resource = getCurrentResource();
                    mUiHandler.post(new Runnable() {
                        public void run() {
                            if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty()) return;
                            Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                            while (var1.hasNext()) {
                                ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                                callback.onMusicPlayStateChange(resource, mCurrentState, ZegoResultCode.RESULT_CODE_SUCCESS);
                            }

                        }
                    });
                } else if (state == ZegoMediaPlayerState.PLAY_ENDED) {//播放结束
                    if (onPlayFinishListener != null) {
                        mCurrentState = ZegoMusicPlayContans.STOPPED;
                        onPlayFinishListener.onPlayFinish(mCurrentPos, mCurrentResId);
                        return;
                    }
                    if (mMusicPlayerIndex != mediaPlayer.getIndex()) {
                        if (mOnPlayEndListener != null) mOnPlayEndListener.onPlayEnd();
                        return;
                    }
                    mCurrentState = ZegoMusicPlayContans.STOPPED;

                    HnMediaFileInfo resource = getCurrentResource();
                    mUiHandler.post(new Runnable() {
                        public void run() {
                            if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty()) return;
                            Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                            while (var1.hasNext()) {
                                ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                                callback.onMusicPlayStateChange(resource, mCurrentState, ZegoResultCode.RESULT_CODE_SUCCESS);
                            }

                        }
                    });
                    if (mCurrentIndex == -1) {
                        stop();
                    } else {
                        playNextMusic();
                    }

                } else {//不在播放
                    if (mMusicPlayerIndex != mediaPlayer.getIndex()) {
                        if (mOnPlayEndListener != null) mOnPlayEndListener.onPlayEnd();
                        return;
                    }
                    HnMediaFileInfo resource = getCurrentResource();
                    mUiHandler.post(new Runnable() {
                        public void run() {
                            if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty()) return;
                            Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                            while (var1.hasNext()) {
                                ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                                callback.onMusicPlayStateChange(resource, ZegoMusicPlayContans.STOPPED, ZegoResultCode.RESULT_CODE_SUCCESS);
                            }

                        }
                    });
                }
                return;
            } else {
                onPlayError(errorCode, mMusicPlayerIndex);
            }
            HnWriteLogSDCard.writeLog(TAG,"音乐播放回调 onMediaPlayerStateUpdate:" + state + ";" + errorCode);
        }

        @Override
        public void onMediaPlayerNetworkEvent(ZegoMediaPlayer mediaPlayer, ZegoMediaPlayerNetworkEvent networkEvent) {
            // 本回调在UI线程被回调, 开发者可以在此进行UI的变化, 例如网络不好的情况做友好的提示
        }

        @Override
        public void onMediaPlayerPlayingProgress(ZegoMediaPlayer mediaPlayer, long millisecond) {
            // 本回调在UI线程被回调, 开发者可以在此进行UI的变化, 例如进度条的变化
            if (mMusicPlayerIndex != mediaPlayer.getIndex()) {
                return;
            }
            if (mMusicPlayer == null) {
                initBgMusic();
            }
            mUiHandler.post(new Runnable() {
                public void run() {
                    if (mMusicPlayCallbacks == null || mMusicPlayCallbacks.isEmpty() || mMusicPlayer == null) return;
                    Iterator var1 = ZegoMusicPlayer.this.mMusicPlayCallbacks.iterator();
                    while (var1.hasNext()) {
                        ZegoMusicPlayCallback callback = (ZegoMusicPlayCallback) var1.next();
                        callback.onMusicPlayProgress(mCurrentIndex, millisecond, mMusicPlayer.getTotalDuration());
                    }
                }
            });
        }
    }

    public interface OnPlayFinishListener {
        void onPlayFinish(int pos, String resId);

        void onPlayStart(int pos, String resId);

        void onPlayPause(int pos, String resId);
    }

    public void setOnPlayFinishListener(OnPlayFinishListener onPlayFinishListener) {
        this.onPlayFinishListener = onPlayFinishListener;
    }

    private String mCurrentResId;
    private int mCurrentPos = -2;
    private OnPlayFinishListener onPlayFinishListener;

    public void playMusicFromPath(int currentPos, String path, String currentResId) {
        if (TextUtils.isEmpty(path)) {
            return;
        }
        stopInner();
        if (mMusicPlayer == null) {
            initBgMusic();
        }
        if (mMusicPlayer == null) {
            return;
        }
//        mMusicPlayer.enableRepeat(true);
        mMusicPlayer.loadResource(path, new IZegoMediaPlayerLoadResourceCallback() {
            @Override
            public void onLoadResourceCallback(int i) {
                if (i == 0) {
                    mMusicPlayer.start();
                    mCurrentPos = currentPos;
                    mCurrentResId = currentResId;
                } else {
                    onPlayError(i, -2);
                }
                HnWriteLogSDCard.writeLog(TAG, "音乐播放回调 onLoadResourceCallback:" + mCurrentResId);
            }
        });
    }

    public String getCurrentResId() {
        return mCurrentResId;
    }

    public void setCurrentResId(String mCurrentResId) {
        this.mCurrentResId = mCurrentResId;
    }

    public int getCurrentPos() {
        return mCurrentPos;
    }

    public void setCurrentPos(int mCurrentPos) {
        this.mCurrentPos = mCurrentPos;
    }

    public void resume() {
        if (mMusicPlayer == null) {
            initBgMusic();
        }
        if (mMusicPlayer != null) {
            mMusicPlayer.resume();
        }
    }

    public void setCurrentState(int mCurrentState) {
        this.mCurrentState = mCurrentState;
    }

    public void stopRelease(){
        mCurrentState = ZegoMusicPlayContans.STOPPED;

    }
}
