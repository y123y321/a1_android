package com.yuyin.live.room.utils;

import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.yuyin.live.R;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.utils.FileUtils;

import java.text.SimpleDateFormat;
import java.util.Locale;

import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.callback.IZegoDataRecordEventHandler;
import im.zego.zegoexpress.constants.ZegoDataRecordState;
import im.zego.zegoexpress.constants.ZegoDataRecordType;
import im.zego.zegoexpress.constants.ZegoPublishChannel;
import im.zego.zegoexpress.entity.ZegoDataRecordConfig;
import im.zego.zegoexpress.entity.ZegoDataRecordProgress;

public class TtZegoRecoderUtils {

    private static TtZegoRecoderUtils INSTANCE;
    private long mDuration = 0;
    private String mVoicePath;

    public static TtZegoRecoderUtils getInstance() {
        if (INSTANCE == null) {
            synchronized (TtZegoRecoderUtils.class) {
                if (INSTANCE == null) {
                    INSTANCE = new TtZegoRecoderUtils();
                }
            }
        }
        return INSTANCE;
    }

    public TtZegoRecoderUtils() {


    }

    public void setListener(OnAudioStatusListener listener) {
        mListener = listener;
        ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
        if (listener != null) {
            if (engine == null) {
                mListener.onError();
                return;
            }
            TtZegoInit.getInstance().setLoginRoom("record_voice");
            engine = TtZegoInit.getInstance().getZegoAudioRoom();
            if (engine == null) {
                mListener.onError();
                return;
            }
            engine.setDataRecordEventHandler(new IZegoDataRecordEventHandler() {
                @Override
                public void onCapturedDataRecordStateUpdate(ZegoDataRecordState state, int errorCode, ZegoDataRecordConfig config, ZegoPublishChannel channel) {
                    super.onCapturedDataRecordStateUpdate(state, errorCode, config, channel);
                    if (ZegoDataRecordState.SUCCESS.equals(state)) {
                        if (mListener != null) {
                            mListener.onStop(mDuration, mVoicePath);
                        }
                        mDuration = 0;
                    }
                }

                @Override
                public void onCapturedDataRecordProgressUpdate(ZegoDataRecordProgress progress, ZegoDataRecordConfig config, ZegoPublishChannel channel) {
                    super.onCapturedDataRecordProgressUpdate(progress, config, channel);
                    mDuration = progress.duration;
                    if (mListener != null) {
                        mListener.onUpdate(progress.duration);
                    }
                }
            });
        } else {
            if (engine != null) {
                engine.logoutRoom("record_voice");
                engine.setDataRecordEventHandler(null);
            }
        }
    }

    public OnAudioStatusListener mListener;

    public interface OnAudioStatusListener {
        /**
         * 录音中...
         *
         * @param time 录音时长
         */
         void onUpdate(long time);

        /**
         * 停止录音
         *
         * @param time     录音时长
         * @param filePath 保存路径
         */
         void onStop(long time, String filePath);

        /**
         * 录音失败
         */
         void onError();
    }


    public void stopRecord() {
        ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
        if (engine != null) {
            engine.stopRecordingCapturedData(ZegoPublishChannel.MAIN);
        }
        TtZegoInit.getInstance().stopPublishingStream();
    }

    public boolean startRecord() {
        if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.exit_room_can_change_sound_sign));
            return false;
        }
        if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
            return false;
        }
        ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
        if (engine == null) {
            return false;
        }
        engine.muteMicrophone(false);
        engine.muteSpeaker(true);//开启音频输出
        TtZegoInit.getInstance().startPublishingStream("record_" + HnUserControl.getInstance().getUserId(), "");
        mVoicePath = getTempFilePath();
        ZegoDataRecordConfig config = new ZegoDataRecordConfig();
        config.filePath = mVoicePath;
        config.recordType = ZegoDataRecordType.ONLY_AUDIO;
        engine.startRecordingCapturedData(config, ZegoPublishChannel.MAIN);
        return true;
    }

    private String getTempFilePath() {
        String fileDir = String.format(Locale.getDefault(), "%s/Record/", HnUiUtils.getContext().getExternalFilesDir(null).getAbsolutePath());
        if (!FileUtils.createOrExistsDir(fileDir)) {
        }
        String fileName = String.format(Locale.getDefault(), "record_tmp_%s", FileUtils.getNowString(new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.SIMPLIFIED_CHINESE)));
        return String.format(Locale.getDefault(), "%s%s.aac", fileDir, fileName);
    }

}
