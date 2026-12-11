package com.yuyin.live.ui.other;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.hn.library.base.BaseActivity;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.progressbar.progress.MagicProgressCircle;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okserver.OkDownload;
import com.lzy.okserver.download.DownloadListener;
import com.hn.library.fresco.FrescoImageView;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.lzy.okgo.OkGo;
import com.pili.pldroid.player.AVOptions;
import com.pili.pldroid.player.PLOnCompletionListener;
import com.pili.pldroid.player.PLOnErrorListener;
import com.pili.pldroid.player.PLOnInfoListener;
import com.pili.pldroid.player.PLOnVideoSizeChangedListener;
import com.pili.pldroid.player.widget.PLVideoTextureView;
import com.pili.pldroid.player.widget.PLVideoView;
import com.rance.chatui.enity.MessageType;

import java.io.File;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：播放回放视频
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */
@Route(path = "/main/HnPlayBackQnActivity", group = "app")
public class HnPlayBackQnActivity extends BaseActivity {
    @BindView(R.id.mVideoViewQn)
    PLVideoTextureView mVideoView;
    @BindView(R.id.mIvPlay)
    ImageView mIvPlay;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.loadingPb)
    ProgressBar loadingPb;
    @BindView(R.id.mProgressCircle)
    MagicProgressCircle mProgressCircle;
    //点播相关
    private boolean mVideoPause = false;
    private boolean mPlaying = false;

    private String mPlayUrl, mServerUrl;

    private String mDialogId;
    private String isOnDestory = MessageType.READ_NORAML;
    private boolean isShow = false;

    /**
     * 跳转
     *
     * @param activity
     * @param liveIdUrl 直播记录id 或者链接
     */
    public static void luncher(Activity activity, String liveIdUrl, String avater) {
        activity.startActivity(new Intent(activity, HnPlayBackQnActivity.class).putExtra("url", liveIdUrl)
                .putExtra("avator", avater));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_play_back_qn;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);

        mPlayUrl = getIntent().getStringExtra("url");
        mServerUrl = getIntent().getStringExtra("serverUrl");
        mDialogId = getIntent().getStringExtra("dialog_id");
        isOnDestory = getIntent().getStringExtra("read_type");
        initPalyer();
        startPlay();
        if (TextUtils.isEmpty(getIntent().getStringExtra("avator"))) {
            mIvImg.setVisibility(View.GONE);
        } else {
            mIvImg.setVisibility(View.VISIBLE);
            if (!MessageType.READ_ONCE.equals(isOnDestory)) {
                FrescoExtKt.setControllerDefUrl(mIvImg, getIntent().getStringExtra("avator"));
            } else {
                FrescoExtKt.setControllerBlur(mIvImg, getIntent().getStringExtra("avator"),FrescoExtKt.Blur_Iterations,FrescoExtKt.Blur_Radius);
            }

        }


    }

    /**
     * 初始化播放器
     */
    private void initPalyer() {
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        //设置显示模式
        mVideoView.setDisplayAspectRatio(PLVideoView.ASPECT_RATIO_PAVED_PARENT);
        AVOptions options = new AVOptions();
        options.setInteger(AVOptions.KEY_LIVE_STREAMING, 0);
        options.setInteger(AVOptions.KEY_PREPARE_TIMEOUT, 10 * 1000);
        options.setInteger(AVOptions.KEY_MEDIACODEC, AVOptions.MEDIA_CODEC_SW_DECODE);//采用软解码
        options.setInteger(AVOptions.KEY_MAX_CACHE_BUFFER_DURATION, 4000);
        // 快开模式，启用后会加快该播放器实例再次打开相同协议的视频流的速度
        options.setInteger(AVOptions.KEY_FAST_OPEN, 1);

        mVideoView.setAVOptions(options);
        mVideoView.setLooping(false);
    }

    @Override
    public void getInitData() {
    }

    private void startPlay() {
        if (!TextUtils.isEmpty(mPlayUrl) && mVideoView != null) {
            mVideoView.setVideoPath(mPlayUrl);
            mVideoView.setOnInfoListener(mOnInfoListener);
            mVideoView.setOnErrorListener(mOnErrorListener);
            mVideoView.setOnVideoSizeChangedListener(mOnVideoSizeChangedListener);
            mVideoView.setOnCompletionListener(mOnCompletionListener);
            mVideoView.start();
            mPlaying = true;
            mVideoPause = false;
        }
    }

    protected void stopPlay() {
        try {
            if (mVideoView != null) {
                mVideoView.pause();
                mVideoView.setOnErrorListener(null);
                mVideoView.setOnInfoListener(null);
                mVideoView.setOnVideoSizeChangedListener(null);
                mVideoView.setOnCompletionListener(null);
                mVideoView.stopPlayback();
                mPlaying = false;
                mVideoPause = true;
            }
        } catch (Exception e) {
        } catch (Error er) {
        }
    }

    @OnClick({R.id.mIvPlay, R.id.mIvClose, R.id.mIvDown})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mIvDown:
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        downImage(TextUtils.isEmpty(mServerUrl) ? mPlayUrl : mServerUrl);
                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnPlayBackQnActivity.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(HnPlayBackQnActivity.this, Permission.Group.STORAGE);
                break;
            case R.id.mIvPlay:
                if (mPlaying) {
                    if (mVideoPause) {
                        mVideoView.start();
                        if (mIvPlay != null) {
                            mIvPlay.setBackgroundResource(R.mipmap.playback_begin_nor);
                        }
                    } else {
                        mVideoView.pause();
                        if (mIvPlay != null) {
                            mIvPlay.setBackgroundResource(R.mipmap.playback_stop_nor);
                        }
                    }
                    mVideoPause = !mVideoPause;
                } else {
                    if (mIvPlay != null) {
                        mIvPlay.setBackgroundResource(R.mipmap.playback_begin_nor);
                    }
                    startPlay();
                }
                break;
            case R.id.mIvClose:
                finish();
                break;
        }

    }

    private int STATUS_ERROR = -1;
    private int STATUS_PLAYING = 2;


    private synchronized void statusChange(int newStatus) {
        if (isFinishing()) return;
        if (newStatus == STATUS_ERROR) {
            if (mIvImg != null) mIvImg.setVisibility(View.VISIBLE);
            if (loadingPb != null) loadingPb.setVisibility(View.VISIBLE);
        } else if (newStatus == STATUS_PLAYING) {
            if (mIvImg != null) mIvImg.setVisibility(View.GONE);
            if (loadingPb != null) loadingPb.setVisibility(View.GONE);
            isShow = true;
        }

    }

    private PLOnVideoSizeChangedListener mOnVideoSizeChangedListener = new PLOnVideoSizeChangedListener() {
        @Override
        public void onVideoSizeChanged(int width, int height) {
            if (width > height) {
                if (mVideoView != null && PLVideoView.ASPECT_RATIO_FIT_PARENT != mVideoView.getDisplayAspectRatio())
                    mVideoView.setDisplayAspectRatio(PLVideoView.ASPECT_RATIO_FIT_PARENT);
            } else {
                if (mVideoView != null && PLVideoView.ASPECT_RATIO_PAVED_PARENT != mVideoView.getDisplayAspectRatio())
                    mVideoView.setDisplayAspectRatio(PLVideoView.ASPECT_RATIO_PAVED_PARENT);
            }
        }
    };
    private PLOnInfoListener mOnInfoListener = new PLOnInfoListener() {
        @Override
        public void onInfo(int what, int extra) {
            switch (what) {
                case PLOnInfoListener.MEDIA_INFO_VIDEO_RENDERING_START:
                case PLOnInfoListener.MEDIA_INFO_AUDIO_RENDERING_START:
                case PLOnInfoListener.MEDIA_INFO_LOOP_DONE:
                    statusChange(STATUS_PLAYING);
                    break;
            }
        }
    };

    private PLOnErrorListener mOnErrorListener = new PLOnErrorListener() {
        @Override
        public boolean onError(int errorCode) {
            switch (errorCode) {
                case PLOnErrorListener.ERROR_CODE_IO_ERROR:
                case PLOnErrorListener.MEDIA_ERROR_UNKNOWN:
                case PLOnErrorListener.ERROR_CODE_OPEN_FAILED:
                case PLOnErrorListener.ERROR_CODE_HW_DECODE_FAILURE:
                case PLOnErrorListener.ERROR_CODE_PLAYER_VERSION_NOT_MATCH:
                    stopPlay();
                    break;
                case PLOnErrorListener.ERROR_CODE_PLAYER_DESTROYED:
                    startPlay();
                    break;
            }
            statusChange(STATUS_ERROR);
            return true;
        }
    };

    private PLOnCompletionListener mOnCompletionListener = new PLOnCompletionListener() {
        @Override
        public void onCompletion() {
            if (isFinishing()) return;
            finish();
        }
    };

    @Override
    protected void onResume() {
        super.onResume();
        if (!mVideoPause && mPlaying) {
            mVideoView.start();
            mVideoPause = false;
        } else {
            startPlay();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mVideoView != null) {
            mVideoView.pause();
            mVideoPause = true;
        }

    }

    @Override
    protected void onStop() {
        super.onStop();
        stopPlay();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopPlay();
        if (mVideoView != null) {
            mVideoView = null;
        }

        destoryMsg();
    }

    private void destoryMsg() {
        if (TextUtils.isEmpty(mDialogId) || !MessageType.READ_ONCE.equals(isOnDestory) || !isShow)
            return;

    }

    private void downImage(String url) {
        if (TextUtils.isEmpty(url)) return;
        if (!url.toLowerCase().startsWith("http")) {
            HnToastUtils.showToastShort("非网络视频无法下载");
            return;
        }
        String path = HnUiUtils.getContext().getExternalFilesDir(null) + "/" + HnUtils.getPackageName() + "/images/";
        File dirFile = new File(path);
        if (!dirFile.exists()) {
            dirFile.mkdirs();
        }

        GetRequest<File> request = OkGo.<File>get(url);
        long l = System.currentTimeMillis();
        //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
        OkDownload.request(l + "", request)//
                .priority(1)//
                .folder(path)
                .fileName("tt" + l + "." + url.substring(url.lastIndexOf(".") + 1))
                .save()//
                .register(new DownloadListener(l + "") {
                    @Override
                    public void onStart(Progress progress) {

                    }

                    @Override
                    public void onProgress(Progress progress) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (mProgressCircle != null) {
                                    mProgressCircle.setPercent(progress.fraction);
                                }
                            }
                        });
                    }

                    @Override
                    public void onError(Progress progress) {
                        HnLogUtils.e("");
                    }

                    @Override
                    public void onFinish(File file, Progress progress) {
                        //更新数据
                        try {
                            if (mProgressCircle != null) {
                                mProgressCircle.setPercent(0);
                            }
                            if (file.exists()) {
                                Intent scanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
                                scanIntent.setData(Uri.fromFile(file));
                                sendBroadcast(scanIntent);
                                HnToastUtils.showToastShort("保存成功");
                            }
                        } catch (Exception e) {
                        }
                    }

                    @Override
                    public void onRemove(Progress progress) {

                    }
                })
                .start();
    }
}
