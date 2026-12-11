package com.yuyin.live.ui.inputdialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnKeyboardUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.checkEmulator.HnEmulatorCheckUtil;
import com.lzy.okgo.OkGo;
import com.rance.chatui.adapter.LotsGridViewAdapter;
import com.rance.chatui.ui.OnSendTextMsgListener;
import com.rance.chatui.ui.fragment.ChatEmotionFragment;
import com.rance.chatui.util.GlobalOnItemClickManagerUtils;
import com.rance.chatui.widget.EmotionInputDetector;
import com.rance.chatui.widget.NoScrollViewPager;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.room.dialog.allroom.HnSendAllRoomDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;


/**
 * Email: kingstageshow@gmail.com
 * GitHub: https://github.com/showzeng
 */

public class HnInputTextDialog extends AppCompatDialogFragment {

    private static HnInputTextDialog dialog;

    @BindView(R.id.mRecyclerMsg)
    RecyclerView mRecyclerMsg;
    @BindView(R.id.mRecyclerFast)
    RecyclerView mRecyclerFast;
    @BindView(R.id.mLlContent)
    RelativeLayout mLlContent;
    @BindView(R.id.mEtContent)
    EditText mEtContent;
    @BindView(R.id.mIvEmoji)
    ImageView mIvEmoji;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mLLInput)
    LinearLayout mLLInput;
    @BindView(R.id.mVpFunction)
    NoScrollViewPager mVpFunction;
    @BindView(R.id.mRlBottomContainer)
    RelativeLayout mRlBottomContainer;

    @BindView(R.id.llAllRoom)
    LinearLayout llAllRoom;
    @BindView(R.id.ivAllRoom)
    ImageView ivAllRoom;
    private String mRoomId = "";


    private List<TtEnterRoomMessageModel.DBean.FastChatBean> mData = new ArrayList<>();
//    private List<HnRoomPublicChatBean> mMsgData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
//    private HnRoomPublicChatAdapter mMsgAdapter;
    //是否显示表情
    private boolean isAtUser = false;
    private boolean isShowKey = false;
    private String mHintText = "";

    private HnOnInputTextSendListener mOnTextSendListener;
    private HnKeyboardUtil mKeyboardUtil;
    private Unbinder mUnbinder;
    private HnInputTextDetector mDetector;

    private ChatEmotionFragment mEmotionFragment;

    public static HnInputTextDialog newInstance() {
        dialog = new HnInputTextDialog();
        return dialog;
    }

    public void setRoomId(String roomId) {
        mRoomId = roomId;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.BottomDialog);
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_input_text, container);
        mUnbinder = ButterKnife.bind(this, view);
        mEmotionFragment = ChatEmotionFragment.newInstance(true);

        mVpFunction.setAdapter(new FragmentPagerAdapter(getChildFragmentManager()) {
            @Override
            public Fragment getItem(int i) {
                return mEmotionFragment;
            }

            @Override
            public int getCount() {
                return 1;
            }
        });
        mVpFunction.setCurrentItem(0);
        mDetector = HnInputTextDetector.with(getActivity())
                .setEmotionView(mRlBottomContainer)
                .bindToContent(mLlContent)
                .bindToListView(mRecyclerMsg)
                .bindToEditText(mEtContent)
                .bindToInputView(mLLInput)
                .bindToEmotionButton(mIvEmoji)
                .bindToSendButton(mTvSend)
                .setOnSendTextMsgListener(new OnSendTextMsgListener() {
                    @Override
                    public void onSendTextMsg(String content) {
//                        if (getActivity() != null && !HnUserControl.getInstance().isHavePhone()) {
//                            HnBindPhoneHintActivity.luncher(getActivity(), "请先绑定手机号哦~");
//                            return;
//                        }
                        sendTextMsg(content);
                    }
                })
                .build();
        GlobalOnItemClickManagerUtils globalOnItemClickListener = GlobalOnItemClickManagerUtils.getInstance(getActivity());
        globalOnItemClickListener.attachToEditText(mEtContent);
        globalOnItemClickListener.attachDialog(onClickLotsListener);
        mEmotionFragment.setOnSendEmotionListener(new ChatEmotionFragment.OnSendEmotionListener() {
            @Override
            public void onSendEmotionMsg(String emotionUrl, String emotionId) {
                if (TextUtils.isEmpty(emotionUrl)) return;
                if (mOnTextSendListener != null)
                    mOnTextSendListener.onTextSend(emotionUrl, true, isAtUser);
                mEtContent.setText("");
                if (mRecyclerMsg != null) mRecyclerMsg.setVisibility(View.GONE);
                dismissAllowingStateLoss();
            }
        });
        if (isAtUser) {
            mEtContent.setHint(mHintText);
        }

        setListener();
        initAdapter();
        setSoftKeyboard();
        scrollToPosition();
        if (!TextUtils.isEmpty(mRoomId)){
            showAllRoomView();
        }
        getDialog().requestWindowFeature(Window.FEATURE_NO_TITLE);
        return view;
    }

    /**
     * 玩柚房打开输入框显示全服广播
     */
    private void showAllRoomView(){
        if (ivAllRoom != null && llAllRoom != null && mRecyclerFast != null){
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mRecyclerFast.getLayoutParams();
            layoutParams.addRule(RelativeLayout.ABOVE,R.id.llAllRoom);
            layoutParams.removeRule(RelativeLayout.ALIGN_PARENT_BOTTOM);
            mRecyclerFast.setLayoutParams(layoutParams);
            llAllRoom.setVisibility(View.VISIBLE);
            ExtKt.onClick(ivAllRoom,1000,imageView -> {
                if (getActivity() != null && !HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(getActivity(), "请先绑定手机号哦~");
                    return null;
                }
//                if (isOnMic){
                    dismissAllowingStateLoss();
                    HnSendAllRoomDialog.newInstance(mRoomId).show(getFragmentManager(),"");
//                }else {
//                    HnToastUtils.showBottomToast("需在麦上才能发布广播哦~");
//                }
                return null;
            });
        }
    }

    private void sendTextMsg(String msg) {
        try {
            if (!TextUtils.isEmpty(msg) && !TextUtils.isEmpty(msg.trim())) {
                if (isAtUser) msg = mEtContent.getHint().toString() + " " + msg;
                if (mOnTextSendListener != null)
                    mOnTextSendListener.onTextSend(msg, false, isAtUser);
                mEtContent.setText("");
                if (mRecyclerMsg != null) mRecyclerMsg.setVisibility(View.GONE);
                dismissAllowingStateLoss();
            } else {
                HnToastUtils.showToastShort("请输入发送内容");
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getActivity() == null || getActivity().isFinishing()) return;
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.gravity = Gravity.BOTTOM;
        params.width = WindowManager.LayoutParams.MATCH_PARENT;
        params.height = WindowManager.LayoutParams.MATCH_PARENT;
        window.setAttributes(params);
    }

    private void scrollToPosition() {
//        if (mLlContent != null)
//            mLlContent.postDelayed(new Runnable() {
//                @Override
//                public void run() {
//                    if (getActivity() == null || isDetached()) return;
//                    if (mMsgData.size() > 0 && mRecyclerMsg != null)
//                        mRecyclerMsg.scrollToPosition(mMsgData.size() - 1);
//                }
//            }, 200);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }


    private void initAdapter() {
        mRecyclerFast.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvText, mData.get(position).getFast_chat_content());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_input_text;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecyclerFast.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(position -> {
            if (position >= mData.size()) return;
            sendTextMsg(mData.get(position).getFast_chat_content());
        });

//        mMsgAdapter = new HnRoomPublicChatAdapter(mMsgData);
//        mRecyclerMsg.addItemDecoration(new HnSpacesLinearDecoration(HnDimenUtil.dp2px(getActivity(), 5)));
//        mRecyclerMsg.setLayoutManager(new WrapContentLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false) {
//            @Override
//            public boolean canScrollVertically() {
//                return super.canScrollVertically();
//            }
//        });
//        mRecyclerMsg.setAdapter(mMsgAdapter);


    }


    @SuppressLint({"CheckResult", "ClickableViewAccessibility"})
    private void setListener() {
        mLlContent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mRecyclerMsg != null) mRecyclerMsg.setVisibility(View.GONE);
                dismissAllowingStateLoss();
            }
        });

        if (mKeyboardUtil != null) {
            mKeyboardUtil.setOnKeyboardChangeListener(null);
            mKeyboardUtil = null;
        }
        mKeyboardUtil = new HnKeyboardUtil(getActivity());
        mKeyboardUtil.setOnKeyboardChangeListener(new HnKeyboardUtil.KeyboardChangeListener() {
            @Override
            public void onKeyboardShow(int keyboardHight) {
                if (keyboardHight < 550) {
                    keyboardHight = 600;
                } else {
                    isShowKey = true;
                }
                EmotionInputDetector.setSoftInputHeight(keyboardHight);
            }

            @Override
            public void onKeyboardHide() {
                if (isRemoving() || isDetached()) return;
                if (isShowKey)
                    if (!mDetector.isShowEmotion) {
                        if (mRlBottomContainer != null) mRlBottomContainer.setVisibility(View.GONE);
                        if (!HnPrefUtils.getBoolean(HnEmulatorCheckUtil.DEVICE_NOT_REAL, false)) {
                            if (getDialog() != null && getDialog().isShowing())
                                dismissAllowingStateLoss();
                        }
                    }
            }
        });

        mEtContent.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEND) {
                    HnSystemUtils.hideSoftInput(mEtContent);
                    sendTextMsg(mEtContent.getText().toString());
                    return true;
                }
                return false;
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
        if (mEtContent != null) {
            mEtContent.setHint(hintText);
        }
    }

    public void setFastChatData(List<TtEnterRoomMessageModel.DBean.FastChatBean> data) {
        mData.clear();
        if (data != null)
            mData.addAll(data);
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
    }

    public void setMsgChatData(List<HnRoomPublicChatBean> data) {
//        mMsgData.clear();
//        if (data != null)
//            mMsgData.addAll(data);
//        if (mMsgAdapter != null && mRecyclerMsg != null) {
//            mMsgAdapter.notifyDataSetChanged();
//            mRecyclerMsg.scrollToPosition(mMsgAdapter.getData().size() - 1);
//        }
    }

    public void addMsgChatData(List<HnRoomPublicChatBean> data) {
//        if (data == null || data.size() == 0 || mMsgAdapter == null) return;
//        mMsgAdapter.addData(data);
//        if (mRecyclerMsg != null)
//            mRecyclerMsg.scrollToPosition(mMsgAdapter.getData().size() - 1);
    }

    public void addMsgChatData(HnRoomPublicChatBean bean) {
//        if (bean == null || mMsgAdapter == null) return;
//        mMsgAdapter.addData(bean);
//        if (mRecyclerMsg != null)
//            mRecyclerMsg.scrollToPosition(mMsgAdapter.getData().size() - 1);
    }

    public HnInputTextDialog setOnInputTextSendListener(HnOnInputTextSendListener onTextSendListener) {
        this.mOnTextSendListener = onTextSendListener;
        return this;
    }

    private void setSoftKeyboard() {
        if (mEtContent != null) {
            mEtContent.setFocusable(true);
            mEtContent.setFocusableInTouchMode(true);
            mEtContent.requestFocus();
            //为 commentEditText 设置监听器，在 DialogFragment 绘制完后立即呼出软键盘，呼出成功后即注销
            mEtContent.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    HnSystemUtils.showKeyBoard(mEtContent);
                    mEtContent.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        }

    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "roomInput");
            setSoftKeyboard();
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }


    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        GlobalOnItemClickManagerUtils.getInstance(getActivity()).attachDialog(null);
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (mKeyboardUtil != null) {
            mKeyboardUtil.setOnKeyboardChangeListener(null);
            mKeyboardUtil = null;
        }
        disMissDialogCancle();
    }

    private void disMissDialogCancle() {
        if (mRecyclerMsg != null) mRecyclerMsg.setVisibility(View.GONE);
        if (mRlBottomContainer != null) mRlBottomContainer.setVisibility(View.GONE);
        if (mIvEmoji != null) mIvEmoji.setImageResource(R.drawable.btn_emoticon1);
        if (mOnTextSendListener != null) {
            mOnTextSendListener.onTextMsg("");
        }
        HnSystemUtils.hideSoftInput(mEtContent);
        isShowKey = false;
        isAtUser = false;
    }


    private GlobalOnItemClickManagerUtils.OnClickLotsListener onClickLotsListener = new GlobalOnItemClickManagerUtils.OnClickLotsListener() {
        private long lastClickTime;

        @Override
        public void onClick(int position) {
            long now = System.currentTimeMillis();
            if (now - lastClickTime < 1000) {
                return;
            }
            lastClickTime = now;
            LotsGridViewAdapter.LotsItem item = LotsGridViewAdapter.items[position];
            HnHashMap mParam = new HnHashMap();
            mParam.put("game_type", item.getType());
            mParam.put("number", item.getSubType());
            mParam.put("room_id", mRoomId);
            OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/games/expression/start"))
                    .params(mParam)
                    .execute(new JsonCallback<BaseResponseModel>() {
                        @Override
                        public void onRequestSuccess(BaseResponseModel model, String response) {
                            if (!isDetached()) dismissAllowingStateLoss();
                        }

                        @Override
                        public void onRequestFailure(int code, String msg) {
                            HnToastUtils.showToastShort("发送失败，请稍后再试");
                        }
                    });
        }
    };
}