package com.yuyin.live.ui.userhome.dialog;

import android.app.Dialog;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.PortraitAnimator;
import com.hn.library.view.edit.HnSkinTextView;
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
import com.hn.library.ext.ExtKt;

import java.util.ArrayList;
import java.util.List;


public class HnRecordSoundDialog extends DialogFragment implements BaseRequestStateListener {

    private HnLoadingLayout mLoadingLayout;
    private TextView mTvHint;
    private TextView mTvTimeLone;
    private TextView tvRecordHint;
    private ImageView ivClose;
    private ImageView ivChange;
    private ImageView mIvLayer2;
    private ImageView mIvLayer1;
    private ImageView mIvRecord;
    private TextView mTvAgain;
    private HnSkinTextView mTvPlay;
    private TextView mTvSumbit;
    private LinearLayout llRecordSuccess;
    private RelativeLayout rlPlayRecord;
    private RelativeLayout rlText;

    private BaseActivity mActivity;
    private HnEditBiz mEditBiz;
    private AudioRecoderUtils mAudioRecoderUtils;
    private PortraitAnimator mPortraitAnimator;

    /**
     * 是否在录制中
     */
    private boolean mRecording = false;
    private boolean mPlaying = false;
    private int position = -1;
    private List<HnVoiceWordModel.DBean.ListBean> mData = new ArrayList<>();
    private String mVoicePath;
    private long mVoiceTime;
    private boolean mIsSkill = false;

    public static HnRecordSoundDialog newInstance() {
        return new HnRecordSoundDialog();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mEditBiz = new HnEditBiz(mActivity);
        mEditBiz.setListener(this);
        View rootView = View.inflate(mActivity, R.layout.dialog_record_sound, null);
        initView(rootView);
        mLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_open));
        mTvHint.setMovementMethod(ScrollingMovementMethod.getInstance());
        initSound();
        initListener();
        mEditBiz.getVoiceWord();
        return initDialog(rootView);
    }

    private void initView(View rootView) {
        mTvHint = rootView.findViewById(R.id.mTvHint);
        ivClose = rootView.findViewById(R.id.ivClose);
        ivChange = rootView.findViewById(R.id.ivChange);
        mLoadingLayout = rootView.findViewById(R.id.mLoadingLayout);
        mTvTimeLone = rootView.findViewById(R.id.mTvTimeLone);
        mIvLayer2 = rootView.findViewById(R.id.mIvLayer2);
        mIvLayer1 = rootView.findViewById(R.id.mIvLayer1);
        mIvRecord = rootView.findViewById(R.id.mIvRecord);
        tvRecordHint = rootView.findViewById(R.id.tvRecordHint);
        llRecordSuccess = rootView.findViewById(R.id.llRecordSuccess);
        rlPlayRecord = rootView.findViewById(R.id.rlPlayRecord);
        rlText = rootView.findViewById(R.id.rlText);
        mTvAgain = rootView.findViewById(R.id.mTvAgain);
        mTvPlay = rootView.findViewById(R.id.mTvPlay);
        mTvSumbit = rootView.findViewById(R.id.mTvSumbit);
    }

    private void setRecordState(boolean stop) {
        if (rlPlayRecord == null) return;
        if (stop) {
            rlPlayRecord.setVisibility(View.GONE);
            mTvTimeLone.setVisibility(View.INVISIBLE);
            tvRecordHint.setVisibility(View.GONE);
            llRecordSuccess.setVisibility(View.VISIBLE);

            mPortraitAnimator.forceStop();
        } else {
            rlPlayRecord.setVisibility(View.VISIBLE);
            mTvTimeLone.setVisibility(View.VISIBLE);
            tvRecordHint.setVisibility(View.VISIBLE);
            llRecordSuccess.setVisibility(View.GONE);
        }

    }

    private void initSound() {
        if (mActivity == null || mIvLayer1 == null) return;
        mPortraitAnimator = new PortraitAnimator(mActivity, mIvLayer1, mIvLayer2);
        mAudioRecoderUtils = new AudioRecoderUtils();
        //录音回调
        mAudioRecoderUtils.setOnAudioStatusUpdateListener(new AudioRecoderUtils.OnAudioStatusUpdateListener() {
            //录音中....db为声音分贝，time为录音时长
            @Override
            public void onUpdate(double db, long time) {
                if (mActivity == null || mActivity.isFinishing()) return;
                if (View.VISIBLE != mTvTimeLone.getVisibility()) {
                    mTvTimeLone.setVisibility(View.VISIBLE);
                }
                mTvTimeLone.setText((time / 1000) + "″");
                if (mPortraitAnimator != null) mPortraitAnimator.startAnimation();
                if (time > 30 * 1000) {
                    mAudioRecoderUtils.stopRecord();
                    setRecordState(true);
                    tvRecordHint.setText("点击开始录制声音签名");
                    mTvTimeLone.setVisibility(View.INVISIBLE);
                    if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                }
            }

            //录音结束，filePath为保存路径
            @Override
            public void onStop(long time, String filePath) {
                if (mActivity == null || mActivity.isFinishing()) return;
                if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                if (time > 6 * 1000) {
                    mVoicePath = filePath;
                    mVoiceTime = time;
                    setRecordState(true);
                    mRecording = false;
                    mTvTimeLone.setVisibility(View.INVISIBLE);
                    tvRecordHint.setText("点击开始录制声音签名");
                } else {
                    mRecording = false;
                    setRecordState(false);
                    mTvTimeLone.setVisibility(View.INVISIBLE);
                    tvRecordHint.setText("点击开始录制声音签名");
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
                    if (mActivity != null){
                        mActivity.done();
                    }
                }
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg, MessageInfo messageInfo) {
                if (mActivity == null || mActivity.isFinishing()) return;
                mActivity.done();
                HnToastUtils.showCenterToast( msg);
            }
        });
    }

    private void initListener() {
        if (ivClose != null){
            ExtKt.onClick(ivClose,1000, imageView -> {
                if (mActivity == null || mActivity.isDestroyed()){
                    return null;
                }
                dismissAllowingStateLoss();
                return null;
            });
        }
        if (ivChange != null){
            ExtKt.onClick(ivChange,600, imageView -> {
                if (-1 == position) {
                    return null;
                } else {
                    position++;
                    if (position >= mData.size()) position = 0;
                    mTvHint.setText(mData.get(position).getVoice_word_value());
                }
                return null;
            });
        }
        if (mIvRecord != null){
            ExtKt.onClick(mIvRecord,1000, imageView ->{
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.exit_room_can_change_sound_sign));
                    return null;
                }
                if (mActivity == null) return null;
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (mActivity == null) return;
                        if (mRecording) {
                            mRecording = false;
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
                            tvRecordHint.setText("点击开始录制声音签名");
                        } else {
                            mRecording = true;
                            mAudioRecoderUtils.startRecord(mActivity);
                            mPortraitAnimator.startAnimation();
                            tvRecordHint.setText("点击结束录制声音签名");
                            if (View.VISIBLE != mTvTimeLone.getVisibility()) {
                                mTvTimeLone.setText("0″");
                                mTvTimeLone.setVisibility(View.VISIBLE);
                            }
                        }

                    }

                    @Override
                    public void onDenied(String message) {
                        if (mActivity == null) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(mActivity, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(mActivity, Permission.Group.MICROPHONE, Permission.Group.STORAGE);
                return null;
            });
        }
        if (mTvAgain != null){
            ExtKt.onClick(mTvAgain,1000, imageView -> {
                setRecordState(false);
                mRecording = false;
                mPortraitAnimator.forceStop();
                mPlaying = false;
                mTvTimeLone.setText("0");
                mTvPlay.setTopDrawable(R.drawable.icon_recordsound_success_play);
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                return null;
            });
        }
        if (mTvPlay != null){
            ExtKt.onClick(mTvPlay, 1000, hnSkinTextView -> {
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
                return null;
            });
        }
        if (mTvSumbit != null){
            ExtKt.onClick(mTvSumbit, 1000, hnSkinTextView -> {
                if (mActivity == null || mActivity.isFinishing()) return null;
                if (TextUtils.isEmpty(mVoicePath)) {
                    mActivity.setTipDialog(HnUiUtils.getString(R.string.record_user_hint_time), HnTipDialog.Builder.ICON_TYPE_FAIL, new BaseActivity.OnTipDismissListener() {
                        @Override
                        public void onTipDisMiss() {
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
                            setRecordState(true);
                            tvRecordHint.setText("点击开始录制声音签名");
                        }
                    });
                    return null;
                }
                if (mIsSkill) {
//                    setResult(REQUEST_CODE, new Intent().putExtra("path", mVoicePath)
//                            .putExtra("time", (mVoiceTime / 1000) + ""));
//                    finish();
                    return null;
                }
                mActivity.showDoing("", null);
                HnUpLoadControl.getTenSign(mVoicePath, HnUpLoadControl.UploadVoice, null);
                return null;
            });
        }


    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mEditBiz == null) return;
        mActivity.done();
        if (mEditBiz.VoiceWord.equals(type)) {
            HnVoiceWordModel model = (HnVoiceWordModel) obj;
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            if (rlText == null){
                return;
            }
            if (model.getD() != null && model.getD().getList() != null) {
                rlText.setVisibility(View.VISIBLE);
                mData.clear();
                mData.addAll(model.getD().getList());
                if (mData.size() > 0) {
                    position = 0;
                    mTvHint.setText(mData.get(0).getVoice_word_value());
                }
            } else {
                rlText.setVisibility(View.GONE);
            }
        } else if (mEditBiz.EditVoice.equals(type)) {
            HnUserInfoEditModel model = (HnUserInfoEditModel) obj;
            mActivity.setTipDialog(HnUiUtils.getString(R.string.save_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new BaseActivity.OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    if (mActivity == null || mActivity.isDestroyed()){
                        return;
                    }
                    dismissAllowingStateLoss();
                    if (onDismissListener != null){
                        onDismissListener.onDismiss(response,mVoiceTime+"");
                    }
                }
            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mEditBiz == null) return;
        mActivity.done();
        if (mEditBiz.VoiceWord.equals(type)) {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        } else if (mEditBiz.EditVoice.equals(type)) {
            mActivity.setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
        }
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "signDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    private Dialog initDialog(View rootView){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(rootView);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = ExtKt.screenWidth(mActivity);
//        params.height = ExtKt.screenHeight(mActivity) / 2 - HnUtils.dip2px(mActivity,20);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void onPause() {
        super.onPause();
        MediaManager.pause();
    }

    @Override
    public void onStop() {
        super.onStop();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (mAudioRecoderUtils != null) {
            mAudioRecoderUtils.stopRecord();
        }
    }

    private OnDismissListener onDismissListener;
    public HnRecordSoundDialog setOnDismissListener(OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
        return this;
    }
    public interface OnDismissListener{
        void onDismiss(String url,String time);
    }
}
