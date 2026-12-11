package com.yuyin.live.ui.community.dialog;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.emoji.Emoji;
import com.hn.library.emoji.EmojiClickEvent;
import com.hn.library.emoji.EmojiDeleteEvent;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.utils.HnKeyboardUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.widget.EmotionInputDetector;
import com.yuyin.live.R;
import com.yuyin.live.utils.OnTextSendListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;


public class HnCommentInputDialog extends DialogFragment {

    private static HnCommentInputDialog dialog;

    private TextView confirmBtn;
    private EditText messageTextView;
    private ImageView mIvEmoji;
    private LinearLayout mContainer;

    //是否显示表情
    private boolean isShowEmoj = false;
    private boolean isAtUser = false;
    private boolean isShowKey = false;
    private String mHintText;
    private String mCommentText;

    private OnTextSendListener mOnTextSendListener;
    private HnKeyboardUtil mKeyboardUtil;
    public static HnCommentInputDialog newInstance() {
        dialog = new HnCommentInputDialog();
        return dialog;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().register(this);
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        isShowEmoj = false;

        Dialog mDialog = new Dialog(getActivity(), R.style.BottomDialog);
        mDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        mDialog.setContentView(R.layout.dialog_input_text_live);
        mDialog.setCanceledOnTouchOutside(true);
        Window window = mDialog.getWindow();
        WindowManager.LayoutParams layoutParams;
        layoutParams = window.getAttributes();
        layoutParams.gravity = Gravity.BOTTOM;
        layoutParams.width = WindowManager.LayoutParams.MATCH_PARENT;
        window.setAttributes(layoutParams);

        messageTextView = mDialog.findViewById(R.id.mEtComm);
        confirmBtn = mDialog.findViewById(R.id.mTvSend);
        mIvEmoji = mDialog.findViewById(R.id.iv_emoji);
        mContainer = mDialog.findViewById(R.id.mllEjom);

        mContainer.getLayoutParams().height =  Hawk.get(EmotionInputDetector.SHARE_PREFERENCE_TAG, EmotionInputDetector.SHARE_PREFERENCE_HEIGHT);
        if (isAtUser) {
            messageTextView.setHint(mHintText);
        } else {
            messageTextView.setHint(R.string.live_input_comment_content);
        }
        if (!TextUtils.isEmpty(mCommentText)) {
            messageTextView.setText(mCommentText);
            confirmBtn.setSelected(true);
        }

        if (mContainer != null)
            mContainer.setVisibility(View.GONE);
        if (mIvEmoji != null)
            mIvEmoji.setImageResource(R.drawable.btn_emoticon1);

        setListener();

        setSoftKeyboard();
        return mDialog;
    }

    private void sendTextMsg(String msg) {
        if (!TextUtils.isEmpty(msg)) {
            if (messageTextView != null) messageTextView.setText("");
            if (mOnTextSendListener != null) mOnTextSendListener.onTextSend(msg, isAtUser);
            dismiss();
            if (messageTextView != null) HnSystemUtils.hideSoftInput(messageTextView);
        } else {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.live_input_comment_content));
        }
    }

    private void setListener() {
        mIvEmoji.setOnClickListener(v -> {
            if (isShowEmoj) {
                isShowEmoj = false;
                mIvEmoji.setImageResource(R.drawable.btn_emoticon1);
                mContainer.setVisibility(View.GONE);
                HnSystemUtils.showKeyBoard(messageTextView);
            } else {
                isShowEmoj = true;
                mIvEmoji.setImageResource(R.drawable.chat_jp);
                HnSystemUtils.hideSoftInput(messageTextView);
                mContainer.getLayoutParams().height =    Hawk.get(EmotionInputDetector.SHARE_PREFERENCE_TAG,EmotionInputDetector.SHARE_PREFERENCE_HEIGHT);
                mContainer.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (mContainer != null)
                            mContainer.setVisibility(View.VISIBLE);
                    }
                }, 100);

            }
        });

        messageTextView.setOnTouchListener((v, event) -> {
            isShowEmoj = false;
            if (mContainer != null) {
                mContainer.setVisibility(View.GONE);
            }
            if (mIvEmoji != null)
                mIvEmoji.setImageResource(R.drawable.btn_emoticon1);
            return false;
        });

        confirmBtn.setOnClickListener(view -> sendTextMsg(messageTextView.getText().toString().trim()));
        if(mKeyboardUtil!=null){
            mKeyboardUtil.setOnKeyboardChangeListener(null);
            mKeyboardUtil=null;
        }
        mKeyboardUtil= new HnKeyboardUtil(getActivity());
        mKeyboardUtil.setOnKeyboardChangeListener(new HnKeyboardUtil.KeyboardChangeListener() {
            @Override
            public void onKeyboardShow(int keyboardHight) {
                if (keyboardHight < 550) {
                    keyboardHight = 600;
                }
                isShowKey = true;
                EmotionInputDetector.setSoftInputHeight( keyboardHight);
            }

            @Override
            public void onKeyboardHide() {
                if (isShowKey)
                    if (!isShowEmoj) {
                        if (mContainer != null)
                            mContainer.setVisibility(View.GONE);
//                    dismissAllowingStateLoss();
                    }

            }
        });

        messageTextView.setOnEditorActionListener((v, actionId, event) -> {
                    if (getActivity() == null || messageTextView == null) return false;
                    if (actionId == EditorInfo.IME_ACTION_SEND && messageTextView != null && getActivity() != null) {
                        sendTextMsg(messageTextView.getText().toString().trim());
                        return true;
                    }
                    return false;
                }
        );
        messageTextView.addTextChangedListener(new TextWatcher() {
            private CharSequence temp;
            private int editStart;
            private int editEnd;

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                temp = charSequence;
            }


            @Override
            public void afterTextChanged(Editable s) {
                if (TextUtils.isEmpty(messageTextView.getText().toString()))
                    confirmBtn.setSelected(false);
                else confirmBtn.setSelected(true);

                editStart = messageTextView.getSelectionStart();
                editEnd = messageTextView.getSelectionEnd();
                if (temp.length() > 150) {
                    try {
                        s.delete(editStart - 1, editEnd);
                        int tempSelection = editStart;
                        messageTextView.setText(s);
                        messageTextView.setSelection(tempSelection);
                    } catch (Exception e) {
                    }
                }
            }
        });
    }

    /**
     * @param hintText
     * @param isReplyUser
     */
    public void setHintText(String hintText, boolean isReplyUser) {
        this.isAtUser = isReplyUser;
        this.mHintText = hintText;
        if (messageTextView != null) {
            messageTextView.setHint(hintText);
        }
    }

    /**
     *
     */
    public void setCommentText(String commentText) {
        this.mCommentText = commentText;
    }

    public HnCommentInputDialog setmOnTextSendListener(OnTextSendListener onTextSendListener) {
        this.mOnTextSendListener = onTextSendListener;
        return this;
    }

    private void setSoftKeyboard() {
        if (messageTextView != null) {
            messageTextView.setFocusable(true);
            messageTextView.setFocusableInTouchMode(true);
            messageTextView.requestFocus();
            //为 commentEditText 设置监听器，在 DialogFragment 绘制完后立即呼出软键盘，呼出成功后即注销
            messageTextView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    HnSystemUtils.showKeyBoard(messageTextView);
                    messageTextView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        }
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "commentInputDialog");
            setSoftKeyboard();
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if(mKeyboardUtil!=null){
            mKeyboardUtil.setOnKeyboardChangeListener(null);
            mKeyboardUtil=null;
        }
        disMissDialogCancle();
    }

    @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);
        disMissDialogCancle();
    }

    private void disMissDialogCancle() {
        EventBus.getDefault().unregister(this);
        HnSystemUtils.hideSoftInput(messageTextView);
        if (mOnTextSendListener != null) {
            if (messageTextView != null
                    && !TextUtils.isEmpty(messageTextView.getText().toString())) {
                mOnTextSendListener.onTextMsg(messageTextView.getText().toString());
            } else {
                mOnTextSendListener.onTextMsg("");
            }
        }
        if (mContainer != null)
            mContainer.setVisibility(View.GONE);
        if (mIvEmoji != null)
            mIvEmoji.setImageResource(R.drawable.btn_emoticon1);
        isShowEmoj = false;
        isAtUser = false;
        isShowKey = false;
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void emojiDelete(EmojiDeleteEvent deleteEvent) {
        String text = messageTextView.getText().toString();
        if (text.isEmpty()) {
            return;
        }
        if ("]".equals(text.substring(text.length() - 1, text.length()))) {
            int index = text.lastIndexOf("[");
            if (index == -1) {
                int action = KeyEvent.ACTION_DOWN;
                int code = KeyEvent.KEYCODE_DEL;
                KeyEvent event = new KeyEvent(action, code);
                messageTextView.onKeyDown(KeyEvent.KEYCODE_DEL, event);
                displayTextView();
                return;
            }
            messageTextView.getText().delete(index, text.length());
            displayTextView();
            return;
        }
        int action = KeyEvent.ACTION_DOWN;
        int code = KeyEvent.KEYCODE_DEL;
        KeyEvent event = new KeyEvent(action, code);
        messageTextView.onKeyDown(KeyEvent.KEYCODE_DEL, event);
        displayTextView();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void emojiClick(EmojiClickEvent event) {
        Emoji emoji = event.getEmoji();
        if (emoji != null) {
            int index = messageTextView.getSelectionEnd();
            Editable editable = messageTextView.getEditableText();
            editable.append(emoji.getContent());
        }
        displayTextView();
    }

    private void displayTextView() {
        try {
            HnEmojiUtil.handlerEmojiText(messageTextView, messageTextView.getText().toString(), getActivity());
        } catch (Exception e) {

        }
    }
}