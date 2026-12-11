package com.rance.chatui.util;

import android.app.Service;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.text.TextUtils;

import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;

/**
 * 作者：Rance on 2016/12/15 15:11
 * 邮箱：rance935@163.com
 */
public class MediaManager {

    private static MediaPlayer mMediaPlayer;
    private static boolean isPause;
    private static int mDuration = -1;

    /**
     * 播放音乐
     *
     * @param filePath 文件路径
     * @param loop 是否循环
     */
    public static void playSound(final String filePath,boolean loop) {
        try {
            if (mMediaPlayer == null) {
                mMediaPlayer = new MediaPlayer();

                //设置一个error监听器
                mMediaPlayer.setOnErrorListener(new OnErrorListener() {

                    public boolean onError(MediaPlayer arg0, int arg1, int arg2) {
                        mMediaPlayer.reset();
                        return false;
                    }
                });
                mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        mp.start();
                    }
                });
            } else {
                mMediaPlayer.reset();
            }
            mMediaPlayer.setLooping(loop);
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setDataSource(filePath);
            mMediaPlayer.prepareAsync();

        } catch (Exception e) {
            HnLogUtils.e("");
        }
    }

    public static void playSound(final String filePath, boolean loop, final HnOnPreparedListener listener) {
        try {
            if (mMediaPlayer == null) {
                mMediaPlayer = new MediaPlayer();

                //设置一个error监听器
                mMediaPlayer.setOnErrorListener(new OnErrorListener() {

                    public boolean onError(MediaPlayer arg0, int arg1, int arg2) {
                        mMediaPlayer.reset();
                        return false;
                    }
                });
                mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        if (listener != null) {
                            listener.onPreparedListener();
                        }
                        mp.start();
                    }
                });
            } else {
                mMediaPlayer.reset();
            }
            mMediaPlayer.setLooping(loop);
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setDataSource(filePath);
            mMediaPlayer.prepareAsync();

        } catch (Exception e) {
            HnLogUtils.e("");
        }
    }


    /**
     * 播放音乐
     *
     * @param filePath
     */
    public static void playSound(final String filePath) {
        try {
            if (mMediaPlayer == null) {
                mMediaPlayer = new MediaPlayer();

                //设置一个error监听器
                mMediaPlayer.setOnErrorListener(new OnErrorListener() {

                    public boolean onError(MediaPlayer arg0, int arg1, int arg2) {
                        mMediaPlayer.reset();
                        return false;
                    }
                });
                mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        mp.start();
                    }
                });
            } else {
                mMediaPlayer.reset();
            }
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setDataSource(filePath);
            mMediaPlayer.prepareAsync();

        } catch (Exception e) {
            HnLogUtils.e("");
        }
    }

    public static void playSound(final String filePath, final OnCompletionListener onCompletionListener) {
        try {
            mDuration = -1;
            if (mMediaPlayer == null) {
                mMediaPlayer = new MediaPlayer();

                //设置一个error监听器
                mMediaPlayer.setOnErrorListener(new OnErrorListener() {

                    public boolean onError(MediaPlayer arg0, int arg1, int arg2) {
                        mMediaPlayer.reset();
                        return false;
                    }
                });
                mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        mediaPlayer.start();
                        mDuration = mediaPlayer.getDuration();
                    }
                });
            } else {
                mMediaPlayer.reset();
            }
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setOnCompletionListener(onCompletionListener);
            mMediaPlayer.setDataSource(filePath);
            if (!TextUtils.isEmpty(filePath) && filePath.toLowerCase().startsWith("http")) {
                mMediaPlayer.prepareAsync();
            } else {
                mMediaPlayer.prepare();
                mMediaPlayer.start();
            }

        } catch (Exception e) {
            HnLogUtils.e("");
        }
    }

    public static void playSound(final String filePath, final OnCompletionListener onCompletionListener, final MediaPlayer.OnPreparedListener preparedListener) {
        try {
            mDuration = -1;
            if (mMediaPlayer == null) {
                mMediaPlayer = new MediaPlayer();

                //设置一个error监听器
                mMediaPlayer.setOnErrorListener(new OnErrorListener() {

                    public boolean onError(MediaPlayer arg0, int arg1, int arg2) {
                        mMediaPlayer.reset();
                        return false;
                    }
                });
                mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        mediaPlayer.start();
                        mDuration = mediaPlayer.getDuration();
                        if (preparedListener != null) {
                            preparedListener.onPrepared(mediaPlayer);
                        }
                    }
                });
            } else {
                mMediaPlayer.reset();
            }
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setOnCompletionListener(onCompletionListener);
            mMediaPlayer.setDataSource(filePath);
            if (!TextUtils.isEmpty(filePath) && filePath.toLowerCase().startsWith("http")) {
                mMediaPlayer.prepareAsync();
            } else {
                mMediaPlayer.prepare();
                mMediaPlayer.start();
            }

        } catch (Exception e) {
            HnLogUtils.e("");
        }
    }

    /**
     * 播放音乐
     *
     * @param filePath
     * @param onCompletionListener
     */
    public static void playSound(final String filePath, final OnCompletionListener onCompletionListener, final HnOnPreparedListener onPreparedListener) {
        try {
            mDuration = -1;
            if (mMediaPlayer == null) {
                mMediaPlayer = new MediaPlayer();

                //设置一个error监听器
                mMediaPlayer.setOnErrorListener(new OnErrorListener() {

                    public boolean onError(MediaPlayer arg0, int arg1, int arg2) {
                        mMediaPlayer.reset();
                        return false;
                    }
                });
                mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mediaPlayer) {
                        mediaPlayer.start();
                        if (onPreparedListener != null) onPreparedListener.onPreparedListener();
                        mDuration = mediaPlayer.getDuration();
                    }
                });
            } else {
                mMediaPlayer.reset();
            }

            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setOnCompletionListener(onCompletionListener);
            mMediaPlayer.setDataSource(filePath);
            mMediaPlayer.prepareAsync();

        } catch (Exception e) {
            HnLogUtils.e("");
        }
    }

    public static int getMaxDuration() {
        if (mMediaPlayer == null) {
            return -1;
        } else if (mMediaPlayer.getDuration() != -1) {
            return mMediaPlayer.getDuration();
        } else {
            return mDuration;
        }
    }
    public static boolean isPlaying(){
        if(mMediaPlayer!=null&&mMediaPlayer.isPlaying()){
            return true;
        }
        return false;
    }
    public static int getCurrentPosition() {
        if (mMediaPlayer == null) return -1;
        else return mMediaPlayer.getCurrentPosition();
    }

    /**
     * 暂停播放
     */
    public static void pause() {
        if (mMediaPlayer != null && mMediaPlayer.isPlaying()) { //正在播放的时候
            mMediaPlayer.pause();
            isPause = true;
        }
    }

    /**
     * 当前是isPause状态
     */
    public static void resume() {
        if (mMediaPlayer != null && isPause) {
            mMediaPlayer.start();
            isPause = false;
        }
    }

    /**
     * 释放资源
     */
    public static void release() {
        if (mMediaPlayer != null) {
            mMediaPlayer.release();
            mMediaPlayer = null;
        }
    }
}
