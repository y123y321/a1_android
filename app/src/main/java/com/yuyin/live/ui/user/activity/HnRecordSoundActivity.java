package com.yuyin.live.ui.user.activity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.PortraitAnimator;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.HnUpLoadControl;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.util.AudioRecoderUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnUserInfoEditModel;
import com.reslibrarytwo.model.HnVoiceWordModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEditBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 声音录制
 */

public class HnRecordSoundActivity extends BaseActivity implements BaseRequestStateListener {
    public static final int REQUEST_CODE = 0x111;

    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mTvTimeLone)
    TextView mTvTimeLone;
    @BindView(R.id.mTvPlay)
    HnSkinTextView mTvPlay;
    @BindView(R.id.mIvLayer2)
    ImageView mIvLayer2;
    @BindView(R.id.mIvLayer1)
    ImageView mIvLayer1;
    @BindView(R.id.mRlRecord)
    RelativeLayout mRlRecord;
    @BindView(R.id.mRlRecordSuccess)
    RelativeLayout mRlRecordSuccess;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mLlHint)
    LinearLayout mLlHint;
    @BindView(R.id.mTvBottom)
    TextView mTvBottom;
    private PortraitAnimator mPortraitAnimator;
    private AudioRecoderUtils mAudioRecoderUtils;

    /**
     * 是否在录制中
     */
    private boolean mRecording = false;
    private boolean mPlaying = false;
    private int position = -1;
    private List<HnVoiceWordModel.DBean.ListBean> mData = new ArrayList<>();
    private HnEditBiz mEditBiz;
    private String mVoicePath;
    private long mVoiceTime;
    private boolean mIsSkill = false;

    @Override
    public int getContentViewId() {
        return R.layout.activity_record_sound;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.record_sound);
        mIsSkill = getIntent().getBooleanExtra("isSkill", false);

        mEditBiz = new HnEditBiz(this);
        mEditBiz.setListener(this);
        mLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_open));

        mPortraitAnimator = new PortraitAnimator(this, mIvLayer1, mIvLayer2);
        mAudioRecoderUtils = new AudioRecoderUtils();
        //录音回调
        mAudioRecoderUtils.setOnAudioStatusUpdateListener(new AudioRecoderUtils.OnAudioStatusUpdateListener() {
            //录音中....db为声音分贝，time为录音时长
            @Override
            public void onUpdate(double db, long time) {
                if (isFinishing()) return;
                if (View.VISIBLE != mTvTimeLone.getVisibility()) {
                    mTvTimeLone.setVisibility(View.VISIBLE);
                }
                mTvTimeLone.setText((time / 1000) + "″");
                if (mPortraitAnimator != null) mPortraitAnimator.startAnimation();
                if (time > 30 * 1000) {
                    mAudioRecoderUtils.stopRecord();
                    setRecordState(true);
                    mTvBottom.setText("点击开始录制声音签名");
                    mTvTimeLone.setVisibility(View.GONE);
                    if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                }
            }

            //录音结束，filePath为保存路径
            @Override
            public void onStop(long time, String filePath) {
                if (isFinishing()) return;
                if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                if (time > 6 * 1000) {
                    mVoicePath = filePath;
                    mVoiceTime = time;
                    setRecordState(true);
                    mRecording = false;
                    mTvTimeLone.setVisibility(View.GONE);
                    mTvBottom.setText("点击开始录制声音签名");
                } else {
                    mRecording = false;
                    setRecordState(false);
                    mTvTimeLone.setVisibility(View.GONE);
                    mTvBottom.setText("点击开始录制声音签名");
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.record_user_hint_time));
                }
            }

            @Override
            public void onError() {
            }
        });
        HnUpLoadControl.setUpStutaListener(new HnUpLoadControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, MessageInfo messageInfo, int type) {

                if (mEditBiz != null) {
                    mEditBiz.editUserVoice(key, (mVoiceTime / 1000) + "");
                } else {
                    done();
                }
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg, MessageInfo messageInfo) {
                if (isFinishing()) return;
                done();
                HnToastUtils.showCenterToast(  msg);
            }
        });


    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

    }

    private void setRecordState(boolean stop) {
        if (stop) {
            mRlRecord.setVisibility(View.GONE);
            mRlRecordSuccess.setVisibility(View.VISIBLE);
            mPortraitAnimator.forceStop();
        } else {
            mRlRecord.setVisibility(View.VISIBLE);
            mRlRecordSuccess.setVisibility(View.GONE);
        }

    }

    @Override
    public void getInitData() {
        mEditBiz.getVoiceWord();
    }


    @OnClick({R.id.mTvChange, R.id.mIvRecord, R.id.mTvAgain, R.id.mTvPlay, R.id.mTvSumbit})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvChange:
                if (-1 == position) {
                    return;
                } else {
                    position++;
                    if (position >= mData.size()) position = 0;
                    mTvHint.setText(mData.get(position).getVoice_word_value());
                }
                break;
            case R.id.mIvRecord:
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.exit_room_can_change_sound_sign));
                    return;
                }
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (mRecording) {
                            mRecording = false;
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
                            mTvBottom.setText("点击开始录制声音签名");
                        } else {
                            mRecording = true;
                            mAudioRecoderUtils.startRecord(HnRecordSoundActivity.this);
                            mPortraitAnimator.startAnimation();
                            mTvBottom.setText("点击结束录制声音签名");
                        }

                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnRecordSoundActivity.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(this, Permission.Group.MICROPHONE, Permission.Group.STORAGE);


                break;
            case R.id.mTvAgain:
                setRecordState(false);
                mRecording = false;
                mPortraitAnimator.forceStop();
                mPlaying = false;
                mTvPlay.setTopDrawable(R.drawable.icon_recordsound_success_play);
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();

                break;
            case R.id.mTvPlay:
                if (mPlaying) {
                    mPlaying = !mPlaying;
                    mTvPlay.setTopDrawable(R.drawable.icon_recordsound_success_play);
                    MediaManager.pause();
                    HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                    MediaManager.release();
                } else {
                    mPlaying = !mPlaying;
                    mTvPlay.setTopDrawable(R.drawable.icon_recordsound_success_stop);
                    MediaManager.playSound(mVoicePath, new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            mPlaying = !mPlaying;
                            mTvPlay.setTopDrawable(R.drawable.icon_recordsound_success_play);
                        }
                    });
                }

                break;
            case R.id.mTvSumbit:
                if (TextUtils.isEmpty(mVoicePath)) {
                    setTipDialog(HnUiUtils.getString(R.string.record_user_hint_time), HnTipDialog.Builder.ICON_TYPE_FAIL, new OnTipDismissListener() {
                        @Override
                        public void onTipDisMiss() {
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
                            setRecordState(true);
                            mTvBottom.setText("点击开始录制声音签名");
                        }
                    });
                    return;

                }
                if (mIsSkill) {
                    setResult(REQUEST_CODE, new Intent().putExtra("path", mVoicePath)
                            .putExtra("time", (mVoiceTime / 1000) + ""));
                    finish();
                    return;
                }
                showDoing("", null);
                HnUpLoadControl.getTenSign(mVoicePath, HnUpLoadControl.UploadVoice, null);


                break;
        }
    }



    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (mEditBiz.VoiceWord.equals(type)) {
            HnVoiceWordModel model = (HnVoiceWordModel) obj;
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            if (model.getD() != null && model.getD().getList() != null) {
                mLlHint.setVisibility(View.VISIBLE);
                mData.clear();
                mData.addAll(model.getD().getList());
                if (mData.size() > 0) {
                    position = 0;
                    mTvHint.setText(mData.get(0).getVoice_word_value());
                }
            } else {
                mLlHint.setVisibility(View.GONE);
            }
        } else if (mEditBiz.EditVoice.equals(type)) {
            HnUserInfoEditModel model = (HnUserInfoEditModel) obj;
            setTipDialog(HnUiUtils.getString(R.string.save_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    setResult(REQUEST_CODE, new Intent().putExtra("path", model.getD().getUser_voice_intro())
                            .putExtra("time", model.getD().getUser_voice_intro_duration()));
                    finish();
                }
            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (mEditBiz.VoiceWord.equals(type)) {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        } else if (mEditBiz.EditVoice.equals(type)) {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        MediaManager.pause();
    }

    @Override
    protected void onStop() {
        super.onStop();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (mAudioRecoderUtils != null) mAudioRecoderUtils.stopRecord();
    }
}
