package com.yuyin.live.ui.inputdialog;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;

import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.hn.library.control.HnUserControl;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.R;
import com.rance.chatui.ui.OnSendTextMsgListener;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;


/**
 * 作者：Rance on 2016/12/13 15:19
 * 邮箱：rance935@163.com
 * 输入框管理类
 */
public class HnInputTextDetector {

    public static final String SHARE_PREFERENCE_TAG = "soft_input_height";
    public static final int SHARE_PREFERENCE_HEIGHT = 680;

    private Activity mActivity;
    private InputMethodManager mInputManager;
    private View mEmotionLayout;
    private EditText mEditText;
    private ImageView mEmotionButton;
    private View mContentView;
    private View mSendButton;
    public boolean isShowEmotion = false;
    private boolean isShowAdd = false;

    private LinearLayout  mLlInput;
    private RecyclerView mChatList;
    private OnSendTextMsgListener mOnSendTextMsgListener;

    private HnInputTextDetector() {
    }

    public HnInputTextDetector setOnSendTextMsgListener(OnSendTextMsgListener onSendTextMsgListener) {
        mOnSendTextMsgListener = onSendTextMsgListener;
        return this;
    }

    public static HnInputTextDetector with(Activity activity) {
        HnInputTextDetector emotionInputDetector = new HnInputTextDetector();
        emotionInputDetector.mActivity = activity;
        emotionInputDetector.mInputManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        return emotionInputDetector;
    }

    public HnInputTextDetector bindToContent(View contentView) {
        mContentView = contentView;
        return this;
    }

    public HnInputTextDetector bindToListView(RecyclerView contentView) {
        mChatList = contentView;
        return this;
    }

    public HnInputTextDetector bindToInputView(LinearLayout llInput) {
        mLlInput = llInput;
        return this;
    }

    public HnInputTextDetector bindToEditText(EditText editText) {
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
//                        mChatList.scrollToPosition(mChatList.getAdapter().getItemCount() - 1);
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
                if (s.length() <= 0) mSendButton.setSelected(false);
                else mSendButton.setSelected(true);
            }
        });

        return this;
    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

    public HnInputTextDetector bindToEmotionButton(final ImageView emotionButton) {
        mEmotionButton = emotionButton;
        emotionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!showCanClickTouch()) return;
                if (mEmotionLayout.isShown()) {
                    if (isShowAdd) {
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
                    isShowEmotion = true;
                    if (isSoftInputShown()) {
                        lockContentHeight();
                        showEmotionLayout();
                        unlockContentHeightDelayed();
                    } else {
                        showEmotionLayout();
                    }

                    mEmotionButton.setImageResource(R.drawable.chat_emotion_jp);

                }
            }
        });
        return this;
    }



    public HnInputTextDetector bindToSendButton(View sendButton) {
        mSendButton = sendButton;
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mActivity != null && !HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(mActivity, "请先绑定手机号哦~");
                    return;
                }
                if (mOnSendTextMsgListener != null) {
                    mOnSendTextMsgListener.onSendTextMsg(mEditText.getText().toString());
                }
                if (mEditText != null) {
                    mEditText.setText("");
                }
            }
        });
        return this;
    }






    public HnInputTextDetector setEmotionView(View emotionView) {
        mEmotionLayout = emotionView;
        return this;
    }


    public HnInputTextDetector build() {
        mActivity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN |
                WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        hideSoftInput();
        //PopupWindow布局文件里面的控件
        //录音回调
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
            int softInputHeight = Hawk.get(HnInputTextDetector.SHARE_PREFERENCE_TAG, HnInputTextDetector.SHARE_PREFERENCE_HEIGHT);
            hideSoftInput();
            mEmotionLayout.getLayoutParams().height = softInputHeight;
//            if (mLlInput != null && mLlInput.getLayoutParams() != null)
//                mLlInput.getLayoutParams().height = softInputHeight + HnDimenUtil.dp2px(mActivity, 50f);

            mEmotionLayout.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (mEmotionLayout == null) return;
                    mEmotionLayout.setVisibility(View.VISIBLE);
//                    mChatList.scrollToPosition(mChatList.getAdapter().getItemCount() - 1);
                }
            }, 200);
        } catch (Exception e) {
        }
    }

    public void hideEmotionLayout(boolean showSoftInput) {
        try {
            if (mEmotionLayout.isShown()) {
                mEmotionLayout.setVisibility(View.GONE);
//                if (mLlInput != null && mLlInput.getLayoutParams() != null)
//                    mLlInput.getLayoutParams().height = HnDimenUtil.dp2px(mActivity, 50f);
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
            Hawk.put(SHARE_PREFERENCE_TAG, HnInputTextDetector.SHARE_PREFERENCE_HEIGHT);
        } else if (!Hawk.contains(SHARE_PREFERENCE_TAG)) {
            Hawk.put(SHARE_PREFERENCE_TAG, height);
        } else if (height != Hawk.get(SHARE_PREFERENCE_TAG, HnInputTextDetector.SHARE_PREFERENCE_HEIGHT)) {
            Hawk.put(SHARE_PREFERENCE_TAG, height);
        }
    }

}
