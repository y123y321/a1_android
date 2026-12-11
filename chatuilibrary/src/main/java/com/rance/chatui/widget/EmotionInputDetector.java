package com.rance.chatui.widget;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.viewpager.widget.ViewPager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;


import com.hn.library.config.HnConstants;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.control.HnUserControl;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.R;
import com.rance.chatui.ui.OnSendTextMsgListener;
import com.rance.chatui.ui.OnSendVoiceMsgListener;
import com.rance.chatui.util.AudioRecoderUtils;
import com.rance.chatui.util.PopupWindowFactory;
import com.rance.chatui.util.ChatUiUtils;
import com.yanzhenjie.permission.runtime.Permission;


/**
 * 作者：Rance on 2016/12/13 15:19
 * 邮箱：rance935@163.com
 * 输入框管理类
 */
public class EmotionInputDetector {

    public static final String SHARE_PREFERENCE_TAG = "soft_input_height";
    public static final int SHARE_PREFERENCE_HEIGHT = 680;

    private Activity mActivity;
    private InputMethodManager mInputManager;
    private View mEmotionLayout;
    private EditText mEditText;
    private ImageView mVoiceButton, mEmotionButton, mAddButton;
    private TextView mVoiceText;
    private View mContentView;
    private ViewPager mViewPager;
    private View mSendButton;
    private Boolean isShowEmotion = false;
    private Boolean isShowAdd = false;
    private Boolean isShowSend = false;
    private Boolean isIsDialog = false;

    private AudioRecoderUtils mAudioRecoderUtils;
    private PopupWindowFactory mVoicePop;
    private TextView mPopVoiceText;
    private ImageView mIvRevocation;
    private LinearLayout mLLVoice, mLlInput;
    private RecyclerView mChatList;
    private OnSendTextMsgListener mOnSendTextMsgListener;
    private OnSendVoiceMsgListener mOnSendVoiceMsgListener;

    private EmotionInputDetector() {
    }

    public EmotionInputDetector setOnSendTextMsgListener(OnSendTextMsgListener onSendTextMsgListener) {
        mOnSendTextMsgListener = onSendTextMsgListener;
        return this;
    }

    public EmotionInputDetector setOnSendVoiceMsgListener(OnSendVoiceMsgListener onSendVoiceMsgListener) {
        mOnSendVoiceMsgListener = onSendVoiceMsgListener;
        return this;
    }

    public static EmotionInputDetector with(Activity activity) {
        EmotionInputDetector emotionInputDetector = new EmotionInputDetector();
        emotionInputDetector.mActivity = activity;
        emotionInputDetector.mInputManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        return emotionInputDetector;
    }

    public EmotionInputDetector bindToContent(View contentView) {
        mContentView = contentView;
//        if (mContentView instanceof RecyclerView) {
//            mChatList = (RecyclerView) mContentView;
//        } else {
//            mChatList = mContentView.findViewById(R.id.rv_chat_list);
//        }
        return this;
    }

    public EmotionInputDetector bindToListView(RecyclerView contentView) {
        mChatList = contentView;
        return this;
    }
    public EmotionInputDetector bindIsIsDialog(boolean isIsDialog) {
       this. isIsDialog = isIsDialog;
        return this;
    }

    public EmotionInputDetector bindToInputView(LinearLayout llInput) {
        mLlInput = llInput;
        return this;
    }

    public EmotionInputDetector bindToEditText(EditText editText) {
        mEditText = editText;
        mEditText.requestFocus();
        mEditText.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_UP && mEmotionLayout.isShown()) {
                    lockContentHeight();
                    hideEmotionLayout(true);
                }
                mEditText.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        unlockContentHeightDelayed();
                        mChatList.scrollToPosition(mChatList.getAdapter().getItemCount() - 1);
                    }
                }, 200L);
                return false;
            }
        });

        mEditText.addTextChangedListener(new TextWatcher() {


            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
               /* if (!isShowSend) {
                    if (s.length() > 0) {
                        if (mSendButton != null)
                            mSendButton.setVisibility(View.VISIBLE);
                        if (mAddButton != null)
                            mAddButton.setVisibility(View.GONE);
                    } else {
                        if (mSendButton != null)
                            mSendButton.setVisibility(View.GONE);
                        if (mAddButton != null)
                            mAddButton.setVisibility(View.VISIBLE);
                    }
                }*/
            }
        });

        return this;
    }

    public EmotionInputDetector bindToEmotionButton(final ImageView emotionButton) {
        mEmotionButton = emotionButton;
        emotionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mVoiceText.setVisibility(View.GONE);
                mEditText.setVisibility(View.VISIBLE);
                mEditText.setFocusable(true);
                mEditText.setFocusableInTouchMode(true);
               /* if (!isShowSend)
                    mSendButton.setVisibility(mEditText.getText().length() < 1 ? View.GONE : View.VISIBLE);*/
                if (isIsDialog||Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)||!HnUserControl.getInstance().chatCanSendMedia()) {
                    mVoiceButton.setImageResource(R.drawable.chat_voice_default_lock);
                }else {
                    mVoiceButton.setImageResource(R.drawable.chat_voice_default);
                }
                if (mEmotionLayout.isShown()) {
                    if (isShowAdd) {
                        if (mViewPager != null) {
                            mViewPager.setCurrentItem(0);
                        }
                        isShowEmotion = true;
                        isShowAdd = false;
                        mEmotionButton.setImageResource(R.drawable.chat_emotion_jp);
                    } else {
                        lockContentHeight();
                        hideEmotionLayout(true);
                        isShowEmotion = false;
                        unlockContentHeightDelayed();
                        mEmotionButton.setImageResource(R.drawable.btn_emoticon1);
                    }
                } else {
                    if (isSoftInputShown()) {
                        lockContentHeight();
                        showEmotionLayout();
                        unlockContentHeightDelayed();
                    } else {
                        showEmotionLayout();
                    }
                    if (mViewPager != null) {
                        mViewPager.setCurrentItem(0);
                    }
                    mEmotionButton.setImageResource(R.drawable.chat_emotion_jp);
                    isShowEmotion = true;
                }
            }
        });
        return this;
    }

    public EmotionInputDetector bindToAddButton(View addButton) {
        mAddButton = (ImageView) addButton;
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!HnUserControl.getInstance().chatCanSendMedia()){
                    HnToastUtils.showCenterToast("等级不够不能发多媒体哦");
                    return;
                }

                mVoiceText.setVisibility(View.GONE);
                mEditText.setVisibility(View.VISIBLE);
                mEditText.setFocusable(true);
                mEditText.setFocusableInTouchMode(true);

                if (isIsDialog||Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)||!HnUserControl.getInstance().chatCanSendMedia()) {
                    mVoiceButton.setImageResource(R.drawable.chat_voice_default_lock);
                }else {
                    mVoiceButton.setImageResource(R.drawable.chat_voice_default);
                }


                if (mEmotionButton != null)
                    mEmotionButton.setImageResource(R.drawable.btn_emoticon1);
                if (mEmotionLayout.isShown()) {
                    if (isShowEmotion) {
                        mViewPager.setCurrentItem(1);
                        isShowAdd = true;
                        isShowEmotion = false;
                    } else {
                        lockContentHeight();
                        hideEmotionLayout(true);
                        isShowAdd = false;
                        unlockContentHeightDelayed();
                    }
                } else {
                    if (isSoftInputShown()) {
                        lockContentHeight();
                        showEmotionLayout();
                        unlockContentHeightDelayed();
                    } else {
                        showEmotionLayout();
                    }
                    mViewPager.setCurrentItem(1);
                    isShowAdd = true;
                }
            }
        });
        return this;
    }

    public EmotionInputDetector bindToSendButton(View sendButton, boolean show) {
        mSendButton = sendButton;
        isShowSend = show;
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(mEditText.getText().toString())) return;
                if (TextUtils.isEmpty(mEditText.getText().toString().trim())) return;
                if (mOnSendTextMsgListener != null) {
                    mOnSendTextMsgListener.onSendTextMsg(mEditText.getText().toString());
                }
                mEditText.setText("");
            }
        });
        return this;
    }

    public EmotionInputDetector bindToSendButton(View sendButton) {
        mSendButton = sendButton;
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(mEditText.getText().toString())) return;
                if (TextUtils.isEmpty(mEditText.getText().toString().trim())) return;
//                mSendButton.setVisibility(View.GONE);
                if (mOnSendTextMsgListener != null) {
                    mOnSendTextMsgListener.onSendTextMsg(mEditText.getText().toString());
                }
                mEditText.setText("");
            }
        });
        return this;
    }

    public EmotionInputDetector bindToVoiceButton(final View voiceButton) {
        mVoiceButton = (ImageView) voiceButton;
        voiceButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }
                if (isIsDialog||Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showCenterToast((R.string.exit_room_can_send_voice));
                    return;
                }
//                if(!HnUserControl.getInstance().chatCanSendMedia()){
//                    HnToastUtils.showCenterToast(R.string.chat_send_multimedia_message);
//                    return;
//                }
                if (isIsDialog||Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)||!HnUserControl.getInstance().chatCanSendMedia()) {
                    mVoiceButton.setImageResource(R.drawable.chat_voice_default_lock);
                }else {
                    mVoiceButton.setImageResource(R.drawable.chat_voice_default);
                }
                checkPermission();
            }
        });
        return this;
    }

    private void checkPermission() {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
//                hideEmotionLayout(false);
//                hideSoftInput();
//                mVoiceText.setVisibility(mVoiceText.getVisibility() == View.GONE ? View.VISIBLE : View.GONE);
//                mEditText.setVisibility(mVoiceText.getVisibility() == View.GONE ? View.VISIBLE : View.GONE);
//               /* if (mEditText.getText().length() > 0 && !isShowSend)
//                    mSendButton.setVisibility(mVoiceText.getVisibility() == View.GONE ? View.VISIBLE : View.GONE);*/
//                mVoiceButton.setImageResource(mVoiceText.getVisibility() == View.GONE ? R.drawable.chat_voice_default : R.drawable.chat_voice_jp);
//                if (View.VISIBLE == mEditText.getVisibility()) {
//                    showSoftInput();
//                }
//                mEditText.setFocusable(true);
//                mEditText.setFocusableInTouchMode(true);

                if (mEmotionButton != null)
                    mEmotionButton.setImageResource(R.drawable.btn_emoticon1);
                if (mEmotionLayout.isShown()) {
                    if (isShowEmotion) {
                        mViewPager.setCurrentItem(1);
                        isShowAdd = true;
                        isShowEmotion = false;
                    } else {
                        lockContentHeight();
                        hideEmotionLayout(true);
                        isShowAdd = false;
                        unlockContentHeightDelayed();
                    }
                } else {
                    if (isSoftInputShown()) {
                        lockContentHeight();
                        showEmotionLayout();
                        unlockContentHeightDelayed();
                    } else {
                        showEmotionLayout();
                    }
                    mViewPager.setCurrentItem(1);
                    isShowAdd = true;
                }
//                mVoiceButton.setImageResource(isShowAdd ?R.drawable.chat_voice_jp: R.drawable.chat_voice_default );
            }

            @Override
            public void onDenied(String message) {

            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(mActivity, Permission.Group.MICROPHONE, Permission.Group.STORAGE);


    }

    public EmotionInputDetector bindToVoiceText(TextView voiceText) {
        mVoiceText = voiceText;
        mVoiceText.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                // 获得x轴坐标
                int x = (int) event.getX();
                // 获得y轴坐标
                int y = (int) event.getY();

                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        mVoicePop.showAtLocation(v, Gravity.CENTER, 0, 0);
                        mVoiceText.setText("松开结束");
                        mPopVoiceText.setText("手指上滑，取消发送");
                        mPopVoiceText.setBackgroundResource(R.drawable.shape_tra_4);
                        mIvRevocation.setVisibility(View.GONE);
                        mLLVoice.setVisibility(View.VISIBLE);
                        mVoiceText.setTag("1");
                        mAudioRecoderUtils.startRecord(mActivity);
                        v.setBackgroundResource(R.drawable.shape_transgray_5dp_05dp_divider);
                        break;
                    case MotionEvent.ACTION_MOVE:
                        if (wantToCancle(x, y)) {
                            mVoiceText.setText("松开结束");
                            mPopVoiceText.setText("松开手指，取消发送");
                            mPopVoiceText.setBackgroundResource(R.drawable.shape_red_4);
                            mIvRevocation.setVisibility(View.VISIBLE);
                            mLLVoice.setVisibility(View.INVISIBLE);
                            mVoiceText.setTag("2");
                        } else {
                            mVoiceText.setText("松开结束");
                            mPopVoiceText.setText("手指上滑，取消发送");
                            mPopVoiceText.setBackgroundResource(R.drawable.shape_tra_4);
                            mIvRevocation.setVisibility(View.INVISIBLE);
                            mLLVoice.setVisibility(View.VISIBLE);
                            mVoiceText.setTag("1");
                        }
                        v.setBackgroundResource(R.drawable.shape_transgray_5dp_05dp_divider);
                        break;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        showStopRecord();
                        break;

                }
                return true;
            }
        });
        return this;
    }

    private void showStopRecord() {
        mVoicePop.dismiss();
        if (mVoiceText.getTag().equals("2")) {
            //取消录音（删除录音文件）
            mAudioRecoderUtils.cancelRecord();
        } else {
            //结束录音（保存录音文件）
            mAudioRecoderUtils.stopRecord();
        }
        mVoiceText.setText("按住说话");
        mVoiceText.setTag("3");
//        mVoiceText.setVisibility(View.GONE);
//        mEditText.setVisibility(View.VISIBLE);
        mVoiceText.setBackgroundResource(R.drawable.shape_edit_or_voice_bg);
    }

    private boolean wantToCancle(int x, int y) {
        // 超过按钮的宽度
        if (x < 0 || x > mVoiceText.getWidth()) {
            return true;
        }
        // 超过按钮的高度
        if (y < -50 || y > mVoiceText.getHeight() + 50) {
            return true;
        }
        return false;
    }

    public EmotionInputDetector setEmotionView(View emotionView) {
        mEmotionLayout = emotionView;
        return this;
    }

    public EmotionInputDetector setViewPager(ViewPager viewPager) {
        mViewPager = viewPager;
        return this;
    }

    public EmotionInputDetector build() {
        mActivity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN |
                WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        hideSoftInput();
        mAudioRecoderUtils = new AudioRecoderUtils();

        View view = View.inflate(mActivity, R.layout.layout_microphone, null);
        mVoicePop = new PopupWindowFactory(mActivity, view);

        //PopupWindow布局文件里面的控件
        final ImageView mImageView = (ImageView) view.findViewById(R.id.iv_recording_icon);
        final TextView mTextView = (TextView) view.findViewById(R.id.tv_recording_time);
        mPopVoiceText = (TextView) view.findViewById(R.id.tv_recording_text);
        mIvRevocation = view.findViewById(R.id.mIvRevocation);
        mLLVoice = view.findViewById(R.id.mLLVoice);
        //录音回调
        mAudioRecoderUtils.setOnAudioStatusUpdateListener(new AudioRecoderUtils.OnAudioStatusUpdateListener() {

            //录音中....db为声音分贝，time为录音时长
            @Override
            public void onUpdate(double db, long time) {
                mImageView.getDrawable().setLevel((int) (1000 + 6000 * db / 100));
                mTextView.setText(ChatUiUtils.long2String(time));
                if (time > 30 * 1000) {
                    showStopRecord();
                }
            }

            //录音结束，filePath为保存路径
            @Override
            public void onStop(long time, String filePath) {
                if (time >= 800) {
                    mTextView.setText(ChatUiUtils.long2String(0));
                    if (mOnSendVoiceMsgListener != null) {

                        mOnSendVoiceMsgListener.onSendVoiceMsg(time / 1000, filePath);
                    }
                } else {
                    HnToastUtils.showCenterToast( "说话时间太短");
                }

            }

            @Override
            public void onError() {
                mVoiceText.setVisibility(View.GONE);
                mEditText.setVisibility(View.VISIBLE);
            }
        });
        return this;
    }

    public boolean interceptBackPress() {
        if (mEmotionLayout.isShown()) {
            hideEmotionLayout(false);
            return true;
        }
        return false;
    }

    private void showEmotionLayout() {
        try {
            int softInputHeight = Hawk.get(EmotionInputDetector.SHARE_PREFERENCE_TAG, EmotionInputDetector.SHARE_PREFERENCE_HEIGHT);
            hideSoftInput();
            mEmotionLayout.getLayoutParams().height = softInputHeight;
            if (mLlInput != null&&mLlInput.getLayoutParams()!=null)
                mLlInput.getLayoutParams().height = softInputHeight + HnDimenUtil.dp2px(mActivity, 94);

            mEmotionLayout.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (mEmotionLayout == null) return;
                    mEmotionLayout.setVisibility(View.VISIBLE);
                    mChatList.scrollToPosition(mChatList.getAdapter().getItemCount() - 1);
                }
            }, 200);
        } catch (Exception e) {
        }
    }

    public void hideEmotionLayout(boolean showSoftInput) {
        try {
            if (mEmotionLayout.isShown()) {
                mEmotionLayout.setVisibility(View.GONE);
                if (mLlInput != null&&mLlInput.getLayoutParams()!=null)
                    mLlInput.getLayoutParams().height = HnDimenUtil.dp2px(mActivity, 94);
                if (mEmotionButton != null)
                    mEmotionButton.setImageResource(R.drawable.btn_emoticon1);
                if (showSoftInput) {
                    showSoftInput();
                }
            }
        } catch (Exception e) {
        }
    }

    public void lockContentHeight() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) mContentView.getLayoutParams();
        params.height = mContentView.getHeight();
        params.weight = 0.0F;
    }

    public void unlockContentHeightDelayed() {
        mEditText.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mContentView == null) return;

                ((LinearLayout.LayoutParams) mContentView.getLayoutParams()).weight = 1.0F;
            }
        }, 200L);
    }

    public void showSoftInput() {
        if (mEditText == null || mInputManager == null) return;
        mEditText.requestFocus();
        mEditText.post(new Runnable() {
            @Override
            public void run() {
                mInputManager.showSoftInput(mEditText, 0);
            }
        });
    }

    public void hideSoftInput() {
        mInputManager.hideSoftInputFromWindow(mEditText.getWindowToken(), 0);
    }

    private boolean isSoftInputShown() {
        return getSupportSoftInputHeight() != 0;
    }

    private int getSupportSoftInputHeight() {
        Rect r = new Rect();
        mActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(r);
        int screenHeight = mActivity.getWindow().getDecorView().getRootView().getHeight();
        int softInputHeight = screenHeight - r.bottom;
        if (Build.VERSION.SDK_INT >= 20) {
            // When SDK Level >= 20 (Android L), the softInputHeight will contain the height of softButtonsBar (if has)
            softInputHeight = softInputHeight - getSoftButtonsBarHeight();
        }
        if (softInputHeight < 0) {
        }

        return softInputHeight;
    }

    @TargetApi(Build.VERSION_CODES.JELLY_BEAN_MR1)
    private int getSoftButtonsBarHeight() {
        DisplayMetrics metrics = new DisplayMetrics();
        mActivity.getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int usableHeight = metrics.heightPixels;
        mActivity.getWindowManager().getDefaultDisplay().getRealMetrics(metrics);
        int realHeight = metrics.heightPixels;
        if (realHeight > usableHeight) {
            return realHeight - usableHeight;
        } else {
            return 0;
        }
    }

    public static void setSoftInputHeight(int height) {
        if (height == 0) {
            Hawk.put(SHARE_PREFERENCE_TAG, EmotionInputDetector.SHARE_PREFERENCE_HEIGHT);
        } else if (!Hawk.contains(SHARE_PREFERENCE_TAG)) {
            Hawk.put(SHARE_PREFERENCE_TAG, height);
        } else if (height != Hawk.get(SHARE_PREFERENCE_TAG, EmotionInputDetector.SHARE_PREFERENCE_HEIGHT)) {
            Hawk.put(SHARE_PREFERENCE_TAG, height);
        }
    }

}
