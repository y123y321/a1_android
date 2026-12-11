package com.videolibrary.jzvd;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.PowerManager;
import android.view.Surface;

import com.hn.library.utils.HnUiUtils;
import com.pili.pldroid.player.AVOptions;
import com.pili.pldroid.player.PLMediaPlayer;
import com.pili.pldroid.player.PLOnBufferingUpdateListener;
import com.pili.pldroid.player.PLOnCompletionListener;
import com.pili.pldroid.player.PLOnErrorListener;
import com.pili.pldroid.player.PLOnInfoListener;
import com.pili.pldroid.player.PLOnPreparedListener;
import com.pili.pldroid.player.PLOnSeekCompleteListener;
import com.pili.pldroid.player.PLOnVideoSizeChangedListener;

import java.io.IOException;


/**
 */

public class JZMediaIjkplayer extends JZMediaInterface implements PLOnPreparedListener, PLOnVideoSizeChangedListener, PLOnCompletionListener,
        PLOnErrorListener, PLOnInfoListener, PLOnBufferingUpdateListener, PLOnSeekCompleteListener/*, PLOnTimedTextListener*/ {
    PLMediaPlayer ijkMediaPlayer;
    Context context;

    public JZMediaIjkplayer(Context context) {
        this.context = context;
    }

    @Override
    public void start() {
        if (ijkMediaPlayer == null) {
            prepare();
        }
        ijkMediaPlayer.start();
    }

    @Override
    public void prepare() {
        ijkMediaPlayer = new PLMediaPlayer(context);

        AVOptions options = new AVOptions();
        options.setInteger(AVOptions.KEY_LIVE_STREAMING, 0);
        options.setInteger(AVOptions.KEY_PREPARE_TIMEOUT, 10 * 1000);
        options.setInteger(AVOptions.KEY_MEDIACODEC, AVOptions.MEDIA_CODEC_SW_DECODE);//采用软解码
        options.setInteger(AVOptions.KEY_MAX_CACHE_BUFFER_DURATION, 4000);
        options.setInteger(AVOptions.KEY_CACHE_BUFFER_DURATION, 1500);
        options.setInteger(AVOptions.KEY_FAST_OPEN, 1);
        ijkMediaPlayer = new PLMediaPlayer(context, options);
        ijkMediaPlayer.setLooping(false);
        ijkMediaPlayer.setOnPreparedListener(JZMediaIjkplayer.this);
        ijkMediaPlayer.setOnVideoSizeChangedListener(JZMediaIjkplayer.this);
        ijkMediaPlayer.setOnCompletionListener(JZMediaIjkplayer.this);
        ijkMediaPlayer.setOnErrorListener(JZMediaIjkplayer.this);
        ijkMediaPlayer.setOnInfoListener(JZMediaIjkplayer.this);
        ijkMediaPlayer.setOnBufferingUpdateListener(JZMediaIjkplayer.this);
        ijkMediaPlayer.setOnSeekCompleteListener(JZMediaIjkplayer.this);
//        ijkMediaPlayer.setOnTimedTextListener(JZMediaIjkplayer.this);


        try {
            ijkMediaPlayer.setWakeMode(HnUiUtils.getContext(), PowerManager.PARTIAL_WAKE_LOCK);
            ijkMediaPlayer.setDataSource(jzDataSource.getCurrentUrl().toString());
//            ijkMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            ijkMediaPlayer.setScreenOnWhilePlaying(true);
            ijkMediaPlayer.prepareAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void pause() {
        if (ijkMediaPlayer != null)
            ijkMediaPlayer.pause();
    }

    @Override
    public boolean isPlaying() {
        if (ijkMediaPlayer != null)
            return ijkMediaPlayer.isPlaying();
        return false;
    }

    @Override
    public void seekTo(long time) {
        if (ijkMediaPlayer != null)
            ijkMediaPlayer.seekTo(time);
    }

    @Override
    public void release() {
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.stop();
            ijkMediaPlayer.release();
            ijkMediaPlayer = null;
        }
    }

    @Override
    public long getCurrentPosition() {
        if (ijkMediaPlayer != null)
            return ijkMediaPlayer.getCurrentPosition();
        return 0;
    }

    @Override
    public long getDuration() {
        try {
            if (ijkMediaPlayer != null)
                return ijkMediaPlayer.getDuration();
            return 0;
        } catch (Exception e) {
            return 0;
        }

    }

    @Override
    public void setSurface(Surface surface) {
        if (ijkMediaPlayer != null)
            ijkMediaPlayer.setSurface(surface);
    }

    @Override
    public void setVolume(float leftVolume, float rightVolume) {
        if (ijkMediaPlayer != null)
            ijkMediaPlayer.setVolume(leftVolume, rightVolume);
    }

    @Override
    public void setSpeed(float speed) {
        if (ijkMediaPlayer != null)
            ijkMediaPlayer.setPlaySpeed(speed);
    }

    @Override
    public void onPrepared(int i) {
        start();
        ijkMediaPlayer.seekTo(1);
        if (jzDataSource.getCurrentUrl().toString().toLowerCase().contains("mp3")) {
            JZMediaManager.instance().mainThreadHandler.post(() -> {
                if (JzvdMgr.getCurrentJzvd() != null) {
                    JzvdMgr.getCurrentJzvd().onPrepared();
                }
            });
        }
    }

    @Override
    public void onVideoSizeChanged(int i, int i1) {
        if (ijkMediaPlayer == null) return;
        JZMediaManager.instance().currentVideoWidth = ijkMediaPlayer.getVideoWidth();
        JZMediaManager.instance().currentVideoHeight = ijkMediaPlayer.getVideoHeight();
        JZMediaManager.instance().mainThreadHandler.post(() -> {
            if (JzvdMgr.getCurrentJzvd() != null) {
                JzvdMgr.getCurrentJzvd().onVideoSizeChanged();
            }
        });
    }

    @Override
    public void onCompletion() {
        JZMediaManager.instance().mainThreadHandler.post(() -> {
            if (JzvdMgr.getCurrentJzvd() != null) {
                JzvdMgr.getCurrentJzvd().onAutoCompletion();
            }
        });
    }

    @Override
    public boolean onError(int i) {
        JZMediaManager.instance().mainThreadHandler.post(() -> {
            if (JzvdMgr.getCurrentJzvd() != null) {
                JzvdMgr.getCurrentJzvd().onError(i, i);
            }
        });
        return true;
    }

    @Override
    public void onInfo(int i, int i1) {
        JZMediaManager.instance().mainThreadHandler.post(() -> {
            if (JzvdMgr.getCurrentJzvd() != null) {
                if (i == MediaPlayer.MEDIA_INFO_VIDEO_RENDERING_START) {
                    JzvdMgr.getCurrentJzvd().onPrepared();
                } else {
                    JzvdMgr.getCurrentJzvd().onInfo(i, i1);
                }
            }
        });
    }

    @Override
    public void onBufferingUpdate(int i) {
        JZMediaManager.instance().mainThreadHandler.post(() -> {
            if (JzvdMgr.getCurrentJzvd() != null) {
                JzvdMgr.getCurrentJzvd().setBufferProgress(i);
            }
        });
    }

    @Override
    public void onSeekComplete() {
        JZMediaManager.instance().mainThreadHandler.post(() -> {
            if (JzvdMgr.getCurrentJzvd() != null) {
                JzvdMgr.getCurrentJzvd().onSeekComplete();
            }
        });
    }


}
