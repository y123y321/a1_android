package com.rance.chatui.ui.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.R;
import com.rance.chatui.base.BaseChatFragment;
import com.rance.chatui.ui.OnSendVoiceMsgListener;
import com.rance.chatui.util.AudioRecoderUtils;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.PopupWindowFactory;
import androidx.annotation.Nullable;

/**
 * 作者：Rance on 2016/12/13 16:01
 * 邮箱：rance935@163.com
 */
public class ChatVoiceChatFragment extends BaseChatFragment {
    private View rootView;
    private OnSendVoiceMsgListener mOnSendVoiceMsgListener;
    private HnSkinTextView mTvRecord;

    private PopupWindowFactory mVoicePop;
    private TextView mPopVoiceText,mTvRecordingTime;
    private ImageView mIvRevocation,mIvRecordingIcon;
    private LinearLayout mLLVoice;

    private AudioRecoderUtils mAudioRecoderUtils;

    public static ChatVoiceChatFragment newInstance() {
        ChatVoiceChatFragment fragment = new ChatVoiceChatFragment();
        return fragment;
    }

    public void setOnSendVoiceMsgListener(OnSendVoiceMsgListener onSendVoiceMsgListener) {
        mOnSendVoiceMsgListener = onSendVoiceMsgListener;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        if (rootView == null) {
            rootView = inflater.inflate(R.layout.fragment_chat_voice, container, false);
            mTvRecord = rootView.findViewById(R.id.mTvRecord);
        }
        return rootView;
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        View popView = View.inflate(mActivity, R.layout.layout_microphone, null);
        mVoicePop = new PopupWindowFactory(mActivity, popView);
        //PopupWindow布局文件里面的控件
        mIvRecordingIcon = popView.findViewById(R.id.iv_recording_icon);
        mTvRecordingTime = popView.findViewById(R.id.tv_recording_time);
        mPopVoiceText = popView.findViewById(R.id.tv_recording_text);
        mIvRevocation = popView.findViewById(R.id.mIvRevocation);
        mLLVoice = popView.findViewById(R.id.mLLVoice);
        initRecord();
        mTvRecord.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                // 获得x轴坐标
                int x = (int) event.getX();
                // 获得y轴坐标
                int y = (int) event.getY();

                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        mVoicePop.showAtLocation(v, Gravity.CENTER, 0, 0);
                        mTvRecord.setText("松开结束");
                        mPopVoiceText.setText("手指上滑，取消发送");
                        mPopVoiceText.setBackgroundResource(R.drawable.shape_tra_4);
                        mIvRevocation.setVisibility(View.GONE);
                        mLLVoice.setVisibility(View.VISIBLE);
                        mTvRecord.setTag("1");
                        mTvRecord.setTopDrawable(R.drawable.chat_icon_record_black);
                        mAudioRecoderUtils.startRecord(mActivity);
//                        v.setBackgroundResource(R.drawable.shape_transgray_5dp_05dp_divider);
                        break;
                    case MotionEvent.ACTION_MOVE:
                        if (wantToCancle(x, y)) {
                            mTvRecord.setText("松开结束");
                            mPopVoiceText.setText("松开手指，取消发送");
                            mPopVoiceText.setBackgroundResource(R.drawable.shape_red_4);
                            mIvRevocation.setVisibility(View.VISIBLE);
                            mLLVoice.setVisibility(View.INVISIBLE);
                            mTvRecord.setTag("2");
                        } else {
                            mTvRecord.setText("松开结束");
                            mPopVoiceText.setText("手指上滑，取消发送");
                            mPopVoiceText.setBackgroundResource(R.drawable.shape_tra_4);
                            mIvRevocation.setVisibility(View.INVISIBLE);
                            mLLVoice.setVisibility(View.VISIBLE);
                            mTvRecord.setTag("1");
                        }
//                        v.setBackgroundResource(R.drawable.shape_transgray_5dp_05dp_divider);
                        break;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        showStopRecord();
                        break;

                }
                return true;
            }
        });

    }


    private void initRecord(){
        if(mAudioRecoderUtils!=null)return;
        mAudioRecoderUtils = new AudioRecoderUtils();
        mAudioRecoderUtils.setOnAudioStatusUpdateListener(new AudioRecoderUtils.OnAudioStatusUpdateListener() {

            //录音中....db为声音分贝，time为录音时长
            @Override
            public void onUpdate(double db, long time) {
                mIvRecordingIcon.getDrawable().setLevel((int) (1000 + 6000 * db / 100));
                mTvRecordingTime.setText(ChatUiUtils.long2String(time));
                if (time > 30 * 1000) {
                    showStopRecord();
                }
            }

            //录音结束，filePath为保存路径
            @Override
            public void onStop(long time, String filePath) {
                mTvRecord.setTopDrawable(R.drawable.chat_icon_record);
                if (time >= 800) {
                    mTvRecordingTime.setText(ChatUiUtils.long2String(0));
                    if (mOnSendVoiceMsgListener != null) {
                        mOnSendVoiceMsgListener.onSendVoiceMsg(time / 1000, filePath);
                    }
                } else {
                    HnToastUtils.showCenterToast( "说话时间太短");
                }

            }

            @Override
            public void onError() {
              /*  mVoiceText.setVisibility(View.GONE);
                mEditText.setVisibility(View.VISIBLE);*/

            }
        });
    }

    private boolean wantToCancle(int x, int y) {
        // 超过按钮的宽度
        if (x < 0 || x > mTvRecord.getWidth()) {
            return true;
        }
        // 超过按钮的高度
        if (y < -50 || y > mTvRecord.getHeight() + 50) {
            return true;
        }
        return false;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if(mAudioRecoderUtils!=null)  mAudioRecoderUtils.cancelRecord();
    }

    private void showStopRecord() {
        if(mVoicePop==null||mTvRecord==null||mAudioRecoderUtils==null)return;
        mVoicePop.dismiss();
        if (mTvRecord.getTag() != null && mTvRecord.getTag().equals("2")) {
            //取消录音（删除录音文件）
            mAudioRecoderUtils.cancelRecord();
        } else {
            //结束录音（保存录音文件）
            mAudioRecoderUtils.stopRecord();
        }
        mTvRecord.setTopDrawable(R.drawable.chat_icon_record);
        mTvRecord.setText("按住说话");
        mTvRecord.setTag("3");
//        mVoiceText.setVisibility(View.GONE);
//        mEditText.setVisibility(View.VISIBLE);
//        mTvRecord.setBackgroundResource(R.drawable.shape_edit_or_voice_bg);
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if(!isVisibleToUser){
            showStopRecord();
        }
    }
}
