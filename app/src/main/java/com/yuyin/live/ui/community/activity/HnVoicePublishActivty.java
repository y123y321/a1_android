package com.yuyin.live.ui.community.activity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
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
import com.hn.library.view.group.HnRelativeLayout;
import com.hn.library.view.PortraitAnimator;
import com.hn.library.view.flowlayout.FlowTagLayout;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.HnUpLoadControl;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.util.AudioRecoderUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnVoiceRecodContentModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.adapter.HnVoiceTipAdapter;
import com.yuyin.live.biz.HnVoiceBiz;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnVoicePublishActivty extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.mFlowTag)
    FlowTagLayout mFlowTag;
    @BindView(R.id.mTvReset)
    TextView mTvReset;
    @BindView(R.id.mTvPublish)
    TextView mTvPublish;
    @BindView(R.id.mIvLayer2)
    ImageView mIvLayer2;
    @BindView(R.id.mIvLayer1)
    ImageView mIvLayer1;
    @BindView(R.id.mIvRecord)
    ImageView mIvRecord;
    @BindView(R.id.mIvPlay)
    ImageView mIvPlay;
    @BindView(R.id.mTvCenter)
    TextView mTvCenter;
    @BindView(R.id.mTvTimeLone)
    TextView mTvTimeLone;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mRlContent)
    HnRelativeLayout mRlContent;

    private HnVoiceBiz mVoiceBiz;

    private PortraitAnimator mPortraitAnimator;
    private AudioRecoderUtils mAudioRecoderUtils;
    private List<HnVoiceRecodContentModel.DBean.VoiceWordBean> mWordData = new ArrayList<>();
    private List<HnVoiceRecodContentModel.DBean.TopicBean> mTipData = new ArrayList<>();
    private HnVoiceTipAdapter mTipAdapter;
    private HnVoiceRecodContentModel.DBean mBean;

    private Random mRandom = new Random();
    private String mVoicePath, mTipId, mWordItemId;
    private long mVoiceTime;

    private boolean mRecording = false, mPlayVoice = false;

    @Override
    public int getContentViewId() {
        return R.layout.activity_voice_publish;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.mood);
        setShowBack(true);
        mVoiceBiz = new HnVoiceBiz(this);
        mVoiceBiz.setListener(this);
        mLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_open));
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);


        mPortraitAnimator = new PortraitAnimator(this, mIvLayer1, mIvLayer2);
        mAudioRecoderUtils = new AudioRecoderUtils();
        initAdapter();
        initListener();
        setRecordState(true);
        mTvCenter.setText("点击录制");
    }

    private void initAdapter() {
        mTipAdapter = new HnVoiceTipAdapter(this, mTipData);
        mFlowTag.setAdapter(mTipAdapter);
        mFlowTag.setOnTagClickListener((parent, view, position) -> {
            if (position >= mTipData.size()) return;
            mTipId = mTipData.get(position).getTopic_id();
            mTipAdapter.setCheckPosition(position);
        });

    }

    private void initListener() {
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
                if (time > 60 * 1000) {
                    mAudioRecoderUtils.stopRecord();
                    if (mPortraitAnimator != null) mPortraitAnimator.forceStop();

                }
            }

            //录音结束，filePath为保存路径
            @Override
            public void onStop(long time, String filePath) {
                if (isFinishing() || !mActivityOnResume) return;
                if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                mRecording = false;
                if (time >= 6 * 1000) {
                    mVoicePath = filePath;
                    mVoiceTime = time;
                    setRecordState(false);
                    mTvCenter.setText("试听");
                } else {
                    mVoicePath = null;
                    mVoiceTime = 0;
                    setRecordState(true);
                    mTvTimeLone.setText("");
                    mTvCenter.setText("点击录制");
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.record_user_voice_hint_time));
                }
            }

            @Override
            public void onError() {
            }
        });
        HnUpLoadControl.setUpStutaListener(new HnUpLoadControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, MessageInfo messageInfo, int type) {
                if (mVoiceBiz != null) {
                    mVoiceBiz.publishUserRecodVoice(mWordItemId, mTipId, key, (mVoiceTime / 1000));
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
    public void getInitData() {
        mVoiceBiz.getUserRecodVoiceInfo();
    }

    private void setRecordState(boolean isStart) {
        if (isStart) {
            mIvRecord.setVisibility(View.VISIBLE);
            mIvPlay.setVisibility(View.GONE);
            mTvPublish.setVisibility(View.INVISIBLE);
            mTvReset.setVisibility(View.INVISIBLE);
        } else {
            if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
            mIvPlay.setVisibility(View.VISIBLE);
            mIvRecord.setVisibility(View.GONE);
            mTvPublish.setVisibility(View.VISIBLE);
            mTvTimeLone.setVisibility(View.INVISIBLE);
            mTvTimeLone.setText("");
            mTvReset.setVisibility(View.VISIBLE);
            mIvPlay.setImageResource(R.drawable.icon_voice_play);
        }
    }

    @OnClick({R.id.mTvRefresh, R.id.mTvReset, R.id.mTvPublish, R.id.mIvRecord, R.id.mIvPlay})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvRefresh:
                refreshContent();
                break;
            case R.id.mTvReset:
                setRecordState(true);
                mVoicePath = null;
                mVoiceTime = 0;
                setRecordState(true);
                mTvCenter.setText("点击录制");
                break;
            case R.id.mTvPublish:
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (isFinishing()) return;
                        if (TextUtils.isEmpty(mVoicePath)) {
                            setTipDialog(HnUiUtils.getString(R.string.record_user_voice_hint_time),
                                    HnTipDialog.Builder.ICON_TYPE_FAIL, new OnTipDismissListener() {
                                        @Override
                                        public void onTipDisMiss() {
                                            if (isFinishing()) return;
                                            mAudioRecoderUtils.stopRecord();
                                            mPortraitAnimator.forceStop();
                                            mVoicePath = null;
                                            mVoiceTime = 0;
                                            mTvTimeLone.setText("");
                                            setRecordState(true);

                                            mTvCenter.setText("点击录制");
                                        }
                                    });
                            return;

                        }

                        showDoing("", null);
                        HnUpLoadControl.getTenSign(mVoicePath, HnUpLoadControl.UploadVoice, null);

                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnVoicePublishActivty.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(this, Permission.Group.STORAGE);

                break;
            case R.id.mIvRecord:

                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.exit_room_can_record_voice));
                    return;
                }
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (isFinishing()) return;
                        if (mRecording) {
                            mRecording = false;
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
                        } else {
                            mRecording = true;
                            mAudioRecoderUtils.startRecord(HnVoicePublishActivty.this);
                            mPortraitAnimator.startAnimation();
                            setRecordState(true);
                            mTvTimeLone.setVisibility(View.VISIBLE);
                            mTvCenter.setText("点击结束录制");
                        }

                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnVoicePublishActivty.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(this, Permission.Group.MICROPHONE, Permission.Group.STORAGE);
                break;
            case R.id.mIvPlay:
                if (TextUtils.isEmpty(mVoicePath)) {
                    if (isFinishing()) return;
                    mAudioRecoderUtils.stopRecord();
                    mPortraitAnimator.forceStop();
                    mVoicePath = null;
                    mVoiceTime = 0;
                    mTvTimeLone.setText("");
                    setRecordState(true);
                    mTvCenter.setText("点击录制");
                    HnToastUtils.showToastShort("您还没有录制声音");
                    return;
                }
                if (mPlayVoice) {
                    mPlayVoice = !mPlayVoice;
                    mIvPlay.setImageResource(R.drawable.icon_voice_play);
                    MediaManager.pause();
                    HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                    MediaManager.release();
                } else {
                    mPlayVoice = !mPlayVoice;
                    mIvPlay.setImageResource(R.drawable.icon_voice_stop);
                    MediaManager.playSound(mVoicePath, new MediaPlayer.OnCompletionListener() {
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            mPlayVoice = !mPlayVoice;
                            mIvPlay.setImageResource(R.drawable.icon_voice_play);
                        }
                    });
                }

                break;
        }
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mVoiceBiz == null) return;
        done();
        if (mLoadingLayout != null)
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mVoiceBiz.VoiceRecodContent.equals(type)) {

            HnVoiceRecodContentModel model = (HnVoiceRecodContentModel) obj;
            if (model.getD() != null && model.getD().getTopic() != null) {
                mTipData.clear();
                mTipData.addAll(model.getD().getTopic());
                mTipAdapter.notifyDataSetChanged();
            }
            if (model.getD() != null && model.getD().getVoice_word() != null) {
                mBean = model.getD();
                mWordData.clear();
                mWordData.addAll(model.getD().getVoice_word());
                if (mWordData.size() == 0) {
                    if (mRlContent != null) mRlContent.setVisibility(View.GONE);
                } else {
                    if (mRlContent != null) mRlContent.setVisibility(View.VISIBLE);
                    refreshContent();
                }
            }
        } else if (mVoiceBiz.VoiceRecodPublish.equals(type)) {
            finish();
            openActivity(HnVoicePublishSuccessActivity.class);
        }


    }

    @Override
    public void requestFail(String type, int code, String msg) {

        if (isFinishing() || mVoiceBiz == null) return;
        if (mLoadingLayout != null)
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        done();
        if (mVoiceBiz.VoiceRecodContent.equals(type)) {
            HnToastUtils.showToastShort(msg);
        } else if (mVoiceBiz.VoiceRecodPublish.equals(type)) {
            HnToastUtils.showToastShort(msg);
        }
    }

    private void refreshContent() {

        if (mWordData.size() == 0) {
            if (mBean == null || mBean.getVoice_word() == null || mBean.getVoice_word().size() == 0) {
                if (mRlContent != null) mRlContent.setVisibility(View.GONE);
                return;
            } else {
                mWordData.clear();
                mWordData.addAll(mBean.getVoice_word());
            }
        }
        if (mRlContent != null) mRlContent.setVisibility(View.VISIBLE);
        int mWordItemPos = mRandom.nextInt(mWordData.size());
        mWordItemId = mWordData.get(mWordItemPos).getVoice_word_id();
        mTvTitle.setText(mWordData.get(mWordItemPos).getVoice_word_title());
        mTvContent.setText(mWordData.get(mWordItemPos).getVoice_word_value());
        mWordData.remove(mWordItemPos);
    }

    @Override
    protected void onPause() {
        super.onPause();
        MediaManager.pause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_DISCOVERY_FRIEND_SEND(),random);
    }

    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_FRIEND_SEND(),random);
    }

    @Override
    protected void onStop() {
        super.onStop();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (mAudioRecoderUtils != null) mAudioRecoderUtils.stopRecord();
    }
}
