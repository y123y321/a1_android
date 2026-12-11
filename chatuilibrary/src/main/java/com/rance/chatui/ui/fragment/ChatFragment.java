package com.rance.chatui.ui.fragment;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Camera;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.core.content.FileProvider;
import androidx.viewpager.widget.ViewPager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.control.TxPictureSelectControl;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.ext.ExtKt;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnSystemUtils;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.luck.picture.lib.service.ForegroundService;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.luck.picture.lib.utils.MediaStoreUtils;
import com.lzy.okgo.OkGo;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.ChatController;
import com.rance.chatui.R;
import com.rance.chatui.adapter.ChatLogAdapter;
import com.rance.chatui.adapter.CommonFragmentPagerAdapter;
import com.rance.chatui.adapter.holder.ChatLogBaseHolder;
import com.rance.chatui.adapter.holder.OnAvatarClickListener;
import com.rance.chatui.adapter.holder.OnMsgClickListener;
import com.rance.chatui.adapter.holder.OnMsgFailedClickListener;
import com.rance.chatui.adapter.holder.OnMsgLongClickListener;
import com.rance.chatui.adapter.holder.OnOrderClickListener;
import com.rance.chatui.adapter.holder.OnRelationShipListener;
import com.rance.chatui.adapter.holder.OnRelationShipSplitListener;
import com.rance.chatui.enity.EmojiCateEnity;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.ui.ChatSelectPhotoOrVideoDialog;
import com.rance.chatui.ui.HnLookImageActivity;
import com.rance.chatui.ui.OnSendFunctionMsgListener;
import com.rance.chatui.ui.OnSendTextMsgListener;
import com.rance.chatui.ui.OnSendVoiceMsgListener;
import com.rance.chatui.util.ChatCameraExecutor;
import com.rance.chatui.util.ChatFileHelper;
import com.rance.chatui.util.GlobalOnItemClickManagerUtils;
import com.rance.chatui.util.MediaManager;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.widget.EmotionInputDetector;
import com.yanzhenjie.permission.runtime.Permission;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/**
 * 创建时间：2018/2/2 16:14
 * 修改人：
 * 修改时间：2018/2/2 16:14
 * 修改备注：
 * Version:  1.0.0
 */

public class ChatFragment extends Fragment
        implements OnSendTextMsgListener, OnSendVoiceMsgListener, OnSendFunctionMsgListener,
        OnAvatarClickListener, OnMsgClickListener, OnMsgLongClickListener, OnMsgFailedClickListener,
        OnOrderClickListener, View.OnClickListener, OnRelationShipListener, OnRelationShipSplitListener {

    private SwipeRefreshLayout mSrlRefresh;
    private RecyclerView mRvChatList, mRecyclerSayHi;
    private ImageView mIvVoice, mIvGift, mIvAdd, mIvEmoji, mIvVoiceCall, mIvCamera, mIvAlbum, mIvVideo;
    private EditText mEtInput;
    private TextView mTvVoiceInput, mBtnSend;
    private RelativeLayout mRlBottomContainer, mRlContent;
    private Space mSpaceGift;
    private ViewPager mVpFunctionPager;
    private LinearLayout mLlRoom, mLlInput;
    private FrescoImageView mIvRoomImg;
    private ArrayList<Fragment> mFunctionFragments;
    private ChatVoiceChatFragment mChatVoiceFragment;
    private ChatEmotionFragment mChatEmotionFragment;
    //    private ChatFunctionChatFragment mChatFunctionFragment;
    private CommonFragmentPagerAdapter mBottomPagerAdapter;
    private EmotionInputDetector mDetector;
    private ArrayList<IMessage> mChatLogs = new ArrayList<>();
    private ChatLogAdapter mChatLogAdapter;
    private ChatController mChatController;
    private CommRecyclerAdapter mSayHiAdapter;
    private List<EmojiCateEnity.DBean.ListBean> mSayHiData = new ArrayList<>();

    private boolean mSwitchVoice = false, mIsDialog = false;
    private String mUserId, mRoomId;
    private long mChatHeight = 0;

    public void setChatController(ChatController chatController) {
        mChatController = chatController;
    }

    public void setUserId(String userId) {
        this.mUserId = userId;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_chat, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        mIsDialog = getArguments().getBoolean("dialog", false);
        mUserId = getArguments().getString("uid");
        findView(view);
        initSayHiAdapter();
        initWidget();
        if (mChatController != null)
            mChatController.loadChatLog(false);
    }

    private void findView(View view) {
        mSrlRefresh = view.findViewById(R.id.srl_refresh);
        mLlInput = view.findViewById(R.id.mLlInput);
        mSrlRefresh.setColorScheme(R.color.main_button_bg);
        mRvChatList = view.findViewById(R.id.rv_chat_list);
        mIvVoice = view.findViewById(R.id.iv_voice);
        mEtInput = view.findViewById(R.id.et_input);
        mTvVoiceInput = view.findViewById(R.id.tv_voice_input);
        mIvEmoji = view.findViewById(R.id.iv_emoji);
        mIvAdd = view.findViewById(R.id.iv_add);

        mIvGift = view.findViewById(R.id.iv_gift);
        mSpaceGift = view.findViewById(R.id.mSpaceGift);
        mBtnSend = view.findViewById(R.id.btn_send);
        mLlRoom = view.findViewById(R.id.mLlRoom);
        mIvRoomImg = view.findViewById(R.id.mIvRoomImg);
        mRecyclerSayHi = view.findViewById(R.id.mRecyclerSayHi);
        mRlBottomContainer = view.findViewById(R.id.rl_bottom_container);
        mRlContent = view.findViewById(R.id.mRlContent);
        mVpFunctionPager = view.findViewById(R.id.vp_function_pager);

        mIvVoiceCall = view.findViewById(R.id.mIvVoiceCall);
        mIvCamera = view.findViewById(R.id.mIvCamera);
        mIvAlbum = view.findViewById(R.id.mIvAlbum);
        mIvVideo = view.findViewById(R.id.mIvVideo);
//        mRlContent.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                if (isResumed()){
//                    HnUserVisitBiz.userVisit(mUserId,HnUserVisitBiz.TYPE_PRIVATE_CHAT);
//                }
//            }
//        },1000 * 5);
    }


    public void showInRoom(boolean show, String roomId, String roomCover) {
        if (mLlRoom == null) return;
        this.mRoomId = roomId;
        if (show) {
            mLlRoom.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvRoomImg, roomCover);
        } else {
            mLlRoom.setVisibility(View.GONE);
        }
    }

    public void hideGiftButton() {
        if (mIvGift != null) mIvGift.setVisibility(View.GONE);
        if (mSpaceGift != null) mSpaceGift.setVisibility(View.GONE);
//        mIvVoice.setImageResource(R.drawable.chat_voice_default_lock);
        mIvVoiceCall.setImageResource(R.drawable.chat_voice_call_lock);

    }

    private void initWidget() {
        mFunctionFragments = new ArrayList<>();


        mChatEmotionFragment = new ChatEmotionFragment();
        mChatEmotionFragment.setOnSendEmotionListener(new ChatEmotionFragment.OnSendEmotionListener() {
            @Override
            public void onSendEmotionMsg(String emotionUrl, String emotionId) {
                mChatController.onSendEmotionMsg(emotionUrl, emotionId);
            }
        });
        mFunctionFragments.add(mChatEmotionFragment);

   /*     mChatFunctionFragment = ChatFunctionChatFragment.newInstance();
        mChatFunctionFragment.setOnSendImgMsgListener(this);
        mFunctionFragments.add(mChatFunctionFragment);*/

        mChatVoiceFragment = new ChatVoiceChatFragment();
        mChatVoiceFragment.setOnSendVoiceMsgListener(new OnSendVoiceMsgListener() {
            @Override
            public void onSendVoiceMsg(long time, String filePath) {
                mChatController.onSendVoiceMsg(time, filePath);
            }
        });
        mFunctionFragments.add(mChatVoiceFragment);

        mBottomPagerAdapter = new CommonFragmentPagerAdapter(getChildFragmentManager(), mFunctionFragments);
        mVpFunctionPager.setAdapter(mBottomPagerAdapter);
        mVpFunctionPager.setCurrentItem(0);


        mDetector = EmotionInputDetector.with(getActivity())
                .setEmotionView(mRlBottomContainer)
                .setViewPager(mVpFunctionPager)
                .bindToContent(mRlContent)
                .bindToListView(mRvChatList)
                .bindToEditText(mEtInput)
                .bindToInputView(mLlInput)
                .bindToEmotionButton(mIvEmoji)
                .bindToAddButton(mIvAdd)
                .bindToSendButton(mBtnSend)
                .bindToVoiceButton(mIvVoice)
                .bindToVoiceText(mTvVoiceInput)
                .setOnSendTextMsgListener(this)
                .setOnSendVoiceMsgListener(this)
                .bindIsIsDialog(mIsDialog)
                .build();


        if (mIsDialog) {
            mRlContent.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, HnDimenUtil.dp2px(getContext(), 220)));
            hideGiftButton();
        }
        if (!HnUserControl.getInstance().chatCanSendMedia()) {
//            mIvVoice.setImageResource(R.drawable.chat_voice_default_lock);
            mIvAlbum.setImageResource(R.drawable.chat_album_lock);
            mIvVideo.setImageResource(R.drawable.chat_video_lock);
            mIvCamera.setImageResource(R.drawable.chat_take_icture_lock);
        }
        if (mIsDialog || Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
//            mIvVoice.setImageResource(R.drawable.chat_voice_default_lock);
            mIvVoiceCall.setImageResource(R.drawable.chat_voice_call_lock);
        }


        GlobalOnItemClickManagerUtils.getInstance(getActivity()).attachToEditText(mEtInput);

        mRvChatList.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                switch (newState) {
                    case RecyclerView.SCROLL_STATE_IDLE:
                        Fresco.getImagePipeline().resume();
                        break;
                    case RecyclerView.SCROLL_STATE_DRAGGING:
                        Fresco.getImagePipeline().pause();
                        mDetector.hideEmotionLayout(false);
                        mDetector.hideSoftInput();
                        break;
                    default:
                        Fresco.getImagePipeline().pause();
                        break;
                }

            }

            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
            }
        });
        mRvChatList.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                mDetector.hideEmotionLayout(false);
                mDetector.hideSoftInput();
                return false;
            }
        });

        mSrlRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                mChatController.loadChatLog(true);
            }
        });


        mLlRoom.setOnClickListener(this);
        mIvGift.setOnClickListener(this);
        mIvVoiceCall.setOnClickListener(this);
        mIvCamera.setOnClickListener(this);
        mIvAlbum.setOnClickListener(this);
        mIvVideo.setOnClickListener(this);

        ExtKt.cancelTwinkle(mRvChatList);
        mRvChatList.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mChatLogAdapter = new ChatLogAdapter(mChatLogs);
        mChatLogAdapter.setOnAvatarClickListener(this);
        mChatLogAdapter.setOnMsgClickListener(this);
        mChatLogAdapter.setOnMsgLongClickListener(this);
        mChatLogAdapter.setOnMsgFailedClickListener(this);
        mChatLogAdapter.setOnOrderClickListener(this);
        mChatLogAdapter.setOnRelationShipListener(this);
        mChatLogAdapter.setOnRelationShipSplitListener(this);
        mRvChatList.setAdapter(mChatLogAdapter);
        if (mSwitchVoice) {
            mIvVoice.performClick();
        }
        mChatHeight = HnSystemUtils.getScreenHeight(getActivity()) - HnDimenUtil.dp2px(getActivity(), 150);
        mRvChatList.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                mRvChatList.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                mChatHeight = mRvChatList.getHeight();
            }
        });
        mRvChatList.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                HnLogUtils.e(mChatHeight + "----" + top + "---" + bottom + "---" + oldTop + "----" + oldBottom);
                if (mChatHeight > (bottom + 300)) {
                    setGoneSayHi(true);
                } else {
                    mRvChatList.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            setGoneSayHi(false);
                        }
                    }, 400);
                }
            }
        });

    }


    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.mIvVoiceCall) {
            hintSoftAndMoreFun();
            if (mIsDialog || Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                CommDialog
                        .newInstance(getActivity())
                        .setRightText("知道了")
                        .setContent(R.string.in_room_can_not_call)
                        .setClickListen(new CommDialog.OneSelDialog() {
                            @Override
                            public void sureClick() {
                            }
                        })
                        .show();
                return;
            }
            HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                @Override
                public void onGranted() {
                    if (getActivity() == null) return;
                    mChatController.onCallVoice();
                }

                @Override
                public void onDenied(String message) {
                    if (getActivity() == null) return;
                    HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), message);
                }

                @Override
                public void rationale(boolean goPeimission) {

                }
            }).checkPermission(getActivity(), Permission.Group.MICROPHONE);
        } else if (v.getId() == R.id.mIvCamera) {
            hintSoftAndMoreFun();
            HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                @Override
                public void onGranted() {
                    if (getActivity() == null) return;
                    if (!HnUserControl.getInstance().chatCanSendMedia()) {
                        CommDialog
                                .newInstance(getActivity())
                                .setRightText("知道了")
                                .setContent("贡献等级或魅力等级达到" + HnUserControl.getInstance().getChatCanSendMediaLevel() + "级解锁相册功能哦")
                                .setClickListen(new CommDialog.OneSelDialog() {
                                    @Override
                                    public void sureClick() {
                                    }
                                })
                                .show();
                        return;
                    }
                    startCameraImageCapture();
//                    startCamera(getActivity(), ChatFragment.this, ChatFileHelper.DEFAULT_SUB_DIR);
                }

                @Override
                public void onDenied(String message) {
                    if (getActivity() == null) return;
                    HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), message);
                }

                @Override
                public void rationale(boolean goPeimission) {

                }
            }).checkPermission(getActivity(), Permission.Group.CAMERA);

        } else if (v.getId() == R.id.mIvAlbum) {
            hintSoftAndMoreFun();
            ChatSelectPhotoOrVideoDialog.newInstance().setOnItemClickListener(new ChatSelectPhotoOrVideoDialog.OnItemClickListener() {
                @Override
                public void sureClick(boolean ablum) {
                    checkPermission(ablum);
                }
            }).show(getFragmentManager(), "");
        } else if (v.getId() == R.id.mIvVideo) {

        } else if (v.getId() == R.id.iv_gift) {
            hintSoftAndMoreFun();
            if (mChatController != null) mChatController.onShowGiftDialog();
        } else if (v.getId() == R.id.mLlRoom) {
            if (TextUtils.isEmpty(mRoomId) || mChatController == null) return;
            hintSoftAndMoreFun();
            mChatController.enterRoom(mRoomId);
        }
    }


    private void checkPermission(final boolean album) {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (getActivity() == null) return;
                if (!HnUserControl.getInstance().chatCanSendMedia()) {
                    CommDialog
                            .newInstance(getActivity())
                            .setRightText("知道了")
                            .setContent("贡献等级或魅力等级达到" + HnUserControl.getInstance().getChatCanSendMediaLevel() + "级解锁相册功能哦")
                            .setClickListen(new CommDialog.OneSelDialog() {
                                @Override
                                public void sureClick() {
                                }
                            })
                            .show();
                    return;
                }
                if (album) {
                    choosePhoto();
                } else {
                    chooseVideo();
                }

            }

            @Override
            public void onDenied(String message) {
                if (getActivity() == null) return;
                HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(getActivity(), Permission.Group.STORAGE);
    }

    public void switchVoice() {
        mSwitchVoice = true;
        if (mIvVoice != null) mIvVoice.performClick();
    }

    public void hintSoftAndMoreFun() {
        if (mDetector == null) return;
        mDetector.hideEmotionLayout(false);
        mDetector.hideSoftInput();
    }

    public void showSoft() {
        if (mDetector == null) return;
        mDetector.hideEmotionLayout(false);
        mDetector.showSoftInput();
    }

    @Override
    public void onSendTextMsg(String content) {
        mChatController.onSendTextMsg(content, false);
//        addItemMsgUI(message);
    }

    @Override
    public void onSendImgMsg(String imgPath) {
        mChatController.onSendImgMsg(imgPath, false);


//        addItemMsgUI(message);
    }


    @Override
    public void onSendVideoMsg(String videoPath, String cover) {
        IMessage message = mChatController.onSendVideoMsg(videoPath, cover, false);
//        addItemMsgUI(message);
    }


    @Override
    public void onShowGiftDialog() {
        mChatController.onShowGiftDialog();
    }

    @Override
    public void onSendVoiceMsg(long time, String filePath) {
        IMessage message = mChatController.onSendVoiceMsg(time, filePath);
//        addItemMsgUI(message);
    }

    @Override
    public void onAvatarClickListener(int position) {
        mChatController.onAvatarClick(position);
    }

    @Override
    public synchronized void onMsgClickListener(ChatLogBaseHolder holder, int position) {
        if (position < 0) return;
        if (mChatLogs.size() < 1 || position >= mChatLogs.size() || getActivity() == null) return;
        try {
            IMessage iMessage = mChatLogs.get(position);
            if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_VOICE_MSG == iMessage.getMsgType()) {
                ImageView ivVoiceTint = holder.itemView.findViewById(R.id.iv_voice_tint);
                if (mChatLogs.get(position).getImMessage().getFromUser().getUser_bubble_info().getUser_bubble_9patch() != null) {

                }

                handleVoiceMsgClick(
                        ivVoiceTint,
                        TextUtils.isEmpty(iMessage.getFilepath()) ? iMessage.getFileUrl() : iMessage.getFilepath(),
                        false,
                        mChatLogs.get(position) != null
                                && mChatLogs.get(position).getImMessage() != null
                                && mChatLogs.get(position).getImMessage().getFromUser() != null
                                && mChatLogs.get(position).getImMessage().getFromUser().getUser_bubble_info() != null
                                && !TextUtils.isEmpty(mChatLogs.get(position).getImMessage().getFromUser().getUser_bubble_info().getUser_bubble_9patch())
                );
            } else if (ChatLogAdapter.ChatLogType.TYPE_SEND_VOICE_MSG == iMessage.getMsgType()) {
                ImageView ivVoiceTint = holder.itemView.findViewById(R.id.iv_voice_tint);
                handleVoiceMsgClick(
                        ivVoiceTint,
                        TextUtils.isEmpty(iMessage.getFilepath()) ? iMessage.getFileUrl() : iMessage.getFilepath(),
                        true,
                        false);
            } else if (ChatLogAdapter.ChatLogType.TYPE_SEND_PICTURE_MSG == iMessage.getMsgType()) {
                if (MessageType.READ_DESTORY.equals(iMessage.getReadType())) {
                    HnToastUtils.showCenterToast("此条消息已销毁");
                    return;
                }
                Intent intent = new Intent(getActivity(), HnLookImageActivity.class);
                intent.putExtra("dialog_id", iMessage.getImMessage().getMessageId());
                intent.putExtra("url", iMessage.getFileUrl());
                intent.putExtra("read_type", iMessage.getReadType());
                startActivity(intent);
            } else if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PICTURE_MSG == iMessage.getMsgType()) {
                if (MessageType.READ_DESTORY.equals(iMessage.getReadType())) {
                    HnToastUtils.showCenterToast("此条消息已销毁");
                    return;
                }
                if (TextUtils.isEmpty(iMessage.getFileUrl())) return;
                Intent intent = new Intent(getActivity(), HnLookImageActivity.class);
                intent.putExtra("dialog_id", iMessage.getImMessage().getMessageId());
                intent.putExtra("url", iMessage.getFileUrl());
                intent.putExtra("read_type", iMessage.getReadType());
                startActivity(intent);
            } else if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_VIDEO_MSG == iMessage.getMsgType()) {
                if (MessageType.READ_DESTORY.equals(iMessage.getReadType())) {
                    HnToastUtils.showCenterToast("此条消息已销毁");
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("dialog_id", iMessage.getImMessage().getMessageId());
                bundle.putString("url", iMessage.getFileUrl());
                bundle.putString("serverUrl", iMessage.getFileUrl());
                bundle.putString("avator", iMessage.getHeader());
                bundle.putString("read_type", iMessage.getReadType());

                ARouter.getInstance().build("/main/HnPlayBackQnActivity", "app").with(bundle).navigation();
            } else if (ChatLogAdapter.ChatLogType.TYPE_SEND_VIDEO_MSG == iMessage.getMsgType()) {
                if (MessageType.READ_DESTORY.equals(iMessage.getReadType())) {
                    HnToastUtils.showCenterToast("此条消息已销毁");
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("dialog_id", iMessage.getImMessage().getMessageId());
                bundle.putString("url", TextUtils.isEmpty(iMessage.getFilepath()) ? iMessage.getFileUrl() : iMessage.getFilepath());
                bundle.putString("avator", "");
                bundle.putString("serverUrl", iMessage.getFileUrl());
                bundle.putString("read_type", iMessage.getReadType());

                ARouter.getInstance().build("/main/HnPlayBackQnActivity", "app").with(bundle).navigation();
            } else if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_INVITE_ROOM == iMessage.getMsgType()) {
                //邀请进入房间
                if (TextUtils.isEmpty(iMessage.getRoomId())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_is_close));
                    return;
                }
                mChatController.enterRoom(iMessage.getRoomId());
            } else if (ChatLogAdapter.ChatLogType.TYPE_REVOKE_MSG == iMessage.getMsgType()) {
                if (MessageType.NOTICE_CLICK_GIFT.equals(iMessage.getClickType())) {
                    mChatController.onShowGiftDialog();
                } else if (MessageType.NOTICE_CLICK_FOLLOW.equals(iMessage.getClickType())) {
                    mChatController.onFollowUser();
                }
            } else if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_INVITE_TEAM == iMessage.getMsgType()) {
                mChatController.onMusicTeam(iMessage.getImMessage().getTeam_room_id());
            }
        } catch (Exception e) {
        }
    }

    private int mVoiceStopRes;
    private ImageView mIvVoiceTint;

    private void handleVoiceMsgClick(ImageView ivVoiceTint, String filePath, boolean isSelfMsg, boolean haveDob) {
        if (TextUtils.isEmpty(filePath)) {
            HnToastUtils.showCenterToast("该消息已失效");
            return;
        }
        if (mIvVoiceTint != null) {
            mIvVoiceTint.setImageResource(mVoiceStopRes);
            mIvVoiceTint = null;
        }
        mIvVoiceTint = ivVoiceTint;
        int animationRes;
        if (isSelfMsg) {
            animationRes = R.drawable.voice_right;
            mVoiceStopRes = R.drawable.chat_yy3;
        } else {
            if (haveDob) {
                //有气泡
                animationRes = R.drawable.voice_left;
                mVoiceStopRes = R.drawable.chat_yu3;
            } else {
                //无气泡
                animationRes = R.drawable.voice_left_black;
                mVoiceStopRes = R.drawable.chat_yu3_b;
            }
        }
        mIvVoiceTint.setImageResource(animationRes);
        AnimationDrawable animationDrawable = (AnimationDrawable) mIvVoiceTint.getDrawable();
        animationDrawable.start();
        MediaManager.playSound(filePath, new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                if (mIvVoiceTint != null) mIvVoiceTint.setImageResource(mVoiceStopRes);
            }
        });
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
    }

    /**
     * 消息长按监听
     *
     * @param holder
     * @param position
     */
    @Override
    public void onMsgLongClickListener(ChatLogBaseHolder holder, int position) {
        if (position >= mChatLogs.size() || position < 0) return;
        if (mChatLogs.get(position).getMsgType() == ChatLogAdapter.ChatLogType.TYPE_RECEIVE_TEXT_MSG
                || mChatLogs.get(position).getMsgType() == ChatLogAdapter.ChatLogType.TYPE_SEND_TEXT_MSG) {
//            showPopupMenu(holder, position);
            try {
                ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
                clipboard.setPrimaryClip(ClipData.newPlainText("copyText", mChatLogs.get(position).getContent()));
                HnToastUtils.showCenterToast("已复制到剪贴板");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private PopupWindow mPopupMenu;
    private int mPopupHandlePosition;

    private void showPopupMenu(ChatLogBaseHolder holder, int position) {
        mPopupHandlePosition = position;
        if (mPopupMenu == null) {
            mPopupMenu = new PopupWindow(getActivity());
            View view = View.inflate(getActivity(), R.layout.popup_chat_msg_menu, null);
            mPopupMenu.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            mPopupMenu.setOutsideTouchable(true);
            mPopupMenu.setWidth(WindowManager.LayoutParams.WRAP_CONTENT);
            mPopupMenu.setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
            mPopupMenu.setContentView(view);
            view.findViewById(R.id.tv_menu1).setOnClickListener(mPopupClickListener);
            view.findViewById(R.id.tv_menu2).setOnClickListener(mPopupClickListener);
            view.findViewById(R.id.tv_menu3).setOnClickListener(mPopupClickListener);
        }
        IMessage iMessage = mChatLogs.get(position);
        TextView tvMenu1 = mPopupMenu.getContentView().findViewById(R.id.tv_menu1);
        tvMenu1.setVisibility(iMessage.getMsgType() == ChatLogAdapter.ChatLogType.TYPE_RECEIVE_TEXT_MSG ||
                iMessage.getMsgType() == ChatLogAdapter.ChatLogType.TYPE_SEND_TEXT_MSG ? View.VISIBLE : View.GONE);
        TextView tvMenu3 = mPopupMenu.getContentView().findViewById(R.id.tv_menu3);
        tvMenu3.setVisibility(iMessage.getMsgType() >= ChatLogAdapter.ChatLogType.TYPE_SEND_TEXT_MSG &&
                iMessage.getMsgType() <= ChatLogAdapter.ChatLogType.TYPE_SEND_VOICE_MSG ? View.VISIBLE : View.GONE);
        int msgContentViewId;
        switch (iMessage.getMsgType()) {
            case ChatLogAdapter.ChatLogType.TYPE_RECEIVE_TEXT_MSG:
            case ChatLogAdapter.ChatLogType.TYPE_SEND_TEXT_MSG:
                msgContentViewId = R.id.tv_msg_content;
                break;
            case ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PICTURE_MSG:
            case ChatLogAdapter.ChatLogType.TYPE_SEND_PICTURE_MSG:
                msgContentViewId = R.id.iv_msg_content;
                break;
            case ChatLogAdapter.ChatLogType.TYPE_RECEIVE_VOICE_MSG:
            case ChatLogAdapter.ChatLogType.TYPE_SEND_VOICE_MSG:
                msgContentViewId = R.id.rl_msg_content;
                break;
            default:
                msgContentViewId = R.id.tv_nick;
                break;
        }
        View v = holder.itemView.findViewById(msgContentViewId);
        int[] location = new int[2];
        v.getLocationInWindow(location); //获取在当前窗口内的绝对坐标
        if (iMessage.getMsgType() >= ChatLogAdapter.ChatLogType.TYPE_SEND_TEXT_MSG &&
                iMessage.getMsgType() <= ChatLogAdapter.ChatLogType.TYPE_SEND_VOICE_MSG) {
            int visibleMenuCount = 3;
            if (tvMenu1.getVisibility() == View.GONE) {
                visibleMenuCount--;
            }
            if (tvMenu3.getVisibility() == View.GONE) {
                visibleMenuCount--;
            }
            int width = v.getWidth();
            mPopupMenu.getContentView().setBackgroundResource(R.drawable.chat_menu);
            mPopupMenu.showAtLocation(v, Gravity.NO_GRAVITY, location[0] - (ChatUiUtils.dp2px(getActivity(), 60f) * visibleMenuCount - width), location[1] - ChatUiUtils.dp2px(getActivity(), 50f));
        } else {
            mPopupMenu.getContentView().setBackgroundResource(R.drawable.chat_menu_left);
            mPopupMenu.showAtLocation(v, Gravity.NO_GRAVITY, location[0], location[1] - ChatUiUtils.dp2px(getActivity(), 50f));
        }
    }

    @NonNull
    private View.OnClickListener mPopupClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            mPopupMenu.dismiss();
            int i = v.getId();
            if (i == R.id.tv_menu1) {//复制
                copyText();

            } else if (i == R.id.tv_menu2) {//删除
                deleteMessageHistory();

            } else if (i == R.id.tv_menu3) {//撤回
                revokeMessage();

            }
        }
    };

    private void copyText() {
        try {
            IMessage iMessage = mChatLogs.get(mPopupHandlePosition);
            ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("text", iMessage.getContent()));
            HnToastUtils.showToastShort("已复制到剪贴板");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteMessageHistory() {
        mChatController.onDeleteMsg(mPopupHandlePosition);
        mChatLogs.remove(mPopupHandlePosition);
        mChatLogAdapter.notifyItemRemoved(mPopupHandlePosition);
    }

    private void revokeMessage() {
        mChatController.onRevokeMsg(mPopupHandlePosition);
    }

    @Override
    public void onOrderClickListener(int position, int click, String orderId, boolean toDetail) {
        mChatController.onSkillOrder(position, click, orderId, toDetail);
    }

    @Override
    public void onMsgFailedClick(int position) {
        mChatController.resendMsg(position);
    }

    public void addItemMsgUI(IMessage message) {
        mChatLogs.add(message);
        mChatLogAdapter.notifyItemInserted(mChatLogs.size() - 1);
        scrollChatLogBottom();
    }

    /**
     * 获取消息记录
     *
     * @return
     */
    public ArrayList<IMessage> chatLog() {
        return mChatLogs;
    }

    /**
     * 获取消息记录适配器
     *
     * @return
     */
    public ChatLogAdapter chatLogAdapter() {
        return mChatLogAdapter;
    }

    /**
     * 滚动至最底部
     */
    public void scrollChatLogBottom() {
        scrollToPosition(mChatLogs.size() - 1);
    }

    public void scrollToPosition(int position) {
        mRvChatList.scrollToPosition(position);
    }

    public void setRefreshComplete() {
        if (mSrlRefresh != null)
            mSrlRefresh.setRefreshing(false);
    }

    public boolean interceptBackPress() {
        return mDetector.interceptBackPress();
    }


    @Override
    public void onDestroy() {
        super.onDestroy();


    }


    private void initSayHiAdapter() {
        mSayHiAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mSayHiData.size()) return;
                FrescoExtKt.setControllerDefUrl((FrescoImageView) holder.getView(R.id.mIvImg), mSayHiData.get(position).getExpression_image());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_say_hi;
            }

            @Override
            public int getItemCount() {
                return mSayHiData.size();
            }
        };
        mRecyclerSayHi.setHasFixedSize(true);
        mRecyclerSayHi.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        mRecyclerSayHi.setAdapter(mSayHiAdapter);
        mSayHiAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mSayHiData.size() || getActivity() == null || position == RecyclerView.NO_POSITION)
                    return;
                if (!TextUtils.isEmpty(mUserId)) {
                    if (mChatController != null && !TextUtils.isEmpty(mSayHiData.get(position).getExpression_category_id())) {
                        mChatController.onSendEmotionMsg(mSayHiData.get(position).getExpression_gif_image(), "");
                    }
                }
            }
        });
    }

    private boolean mSendMsgSuccess = false;

    public void sendMsgSuccess() {
        mSendMsgSuccess = true;
        setGoneSayHi(true);
    }

    public void setGoneSayHi(boolean gone) {
        if (mSendMsgSuccess) {
            gone = true;
        }
        if (mSayHiData.size() <= 0) {
            gone = true;
        }

        if (mRecyclerSayHi != null) {
            mRecyclerSayHi.setVisibility(gone ? View.GONE : View.VISIBLE);
        }
    }

    public void getSayHiData() {
        OkGo.<EmojiCateEnity>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETEXPRESSION))
                .params("category_id", "-1")
                .isMultipart(true)
                .execute(new JsonCallback<EmojiCateEnity>() {
                    @Override
                    public void onRequestSuccess(EmojiCateEnity model, String response) {
                        if (getActivity() == null) return;
                        if (model.getD().getList() == null || model.getD().getList().size() == 0) {
                            if (mRecyclerSayHi != null) mRecyclerSayHi.setVisibility(View.GONE);
                        } else {
                            if (mRecyclerSayHi != null)
                                mRecyclerSayHi.setVisibility(View.VISIBLE);
                            mSayHiData.clear();
                            mSayHiData.addAll(model.getD().getList());
                            if (mSayHiAdapter != null) mSayHiAdapter.notifyDataSetChanged();
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        if (mRecyclerSayHi != null) mRecyclerSayHi.setVisibility(View.GONE);
                    }
                });
    }

    //###################################################################

    private String mSourceFilePath;
    private File mOutputFile;
    private final int CROP_PHOTO = 10012;

    public void startCamera(final Activity activity, final Fragment fragment, final String subFolderPath) {
        if (!takePhotoSecure(activity, fragment, subFolderPath)) {
            FutureTask<Boolean> task = ChatCameraExecutor.getInstance().runWorker(new Callable<Boolean>() {
                @Override
                public Boolean call() throws Exception {
                    try {
                        Camera camera = Camera.open();
                        camera.release();
                    } catch (Exception e) {
                        return false;
                    }
                    return true;
                }
            });
            try {
                if (task != null && task.get()) {
                    startCameraIntent(activity, fragment, subFolderPath, MediaStore.ACTION_IMAGE_CAPTURE, CROP_PHOTO);
                } else {
                }
            } catch (Exception ignore) {
            }

        }
    }

    private boolean takePhotoSecure(Activity activity, Fragment fragment, String subDir) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            try {
                startCameraIntent(activity, fragment, subDir, MediaStore.ACTION_IMAGE_CAPTURE, CROP_PHOTO);
                return true;
            } catch (ActivityNotFoundException ignore) {
                return false;
            }
        }
        return false;
    }

    private void startCameraIntent(final Activity activity, final Fragment fragment, String subFolder,
                                   final String action, final int requestCode) {
        final String cameraOutDir = ChatFileHelper.getExternalDCIM(subFolder);
        try {
            if (ChatFileHelper.createFile(cameraOutDir)) {
                mOutputFile = new File(cameraOutDir, System.currentTimeMillis() + ".jpg");
                mSourceFilePath = mOutputFile.getPath();
                Intent intent = new Intent(action);
                Uri uri = getFileUri(activity.getApplicationContext(), mOutputFile);
                intent.putExtra(MediaStore.EXTRA_OUTPUT, uri);
                try {
                    startActivityForResult(intent, requestCode);
                } catch (Exception ignore) {
                }

            }
        } catch (Exception e) {
        }

    }

    private Uri getFileUri(@NonNull Context context, @NonNull File file) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            return FileProvider.getUriForFile(context,
                    context.getResources().getString(R.string.file_authorities), mOutputFile);
        } else {
            return Uri.fromFile(file);
        }
    }

    /**
     * 从相册选取图片
     */
    private void choosePhoto() {
        TxPictureSelectControl.getInstance().selectPictureImage(getActivity(), false, true, true, true,
                new OnResultCallbackSingleListener() {

                    @Override
                    public void onResult(LocalMedia result) {
                        if (!TextUtils.isEmpty(result.getCompressPath())) {
                            onSendImgMsg(result.getCompressPath());
                        }
                    }

                    @Override
                    public void onCancel() {

                    }
                });
    }

    private void chooseVideo() {
        TxPictureSelectControl.getInstance().selectPictureVideo(getActivity(), false,
                new OnResultCallbackSingleListener() {

                    @Override
                    public void onResult(LocalMedia result) {
                        if (result.getDuration() > 30 * 1000 || result.getDuration() < 5 * 1000) {
                            HnToastUtils.showCenterToast(R.string.please_5_30s_video);
                            return;
                        }
                        if (!TextUtils.isEmpty(result.getPath()) && mChatController != null) {
                            onSendVideoMsg(result.getSandboxPath(), result.getVideoThumbnailPath());
                        }


                    }

                    @Override
                    public void onCancel() {

                    }
                });

    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (CROP_PHOTO == requestCode) {
            if (resultCode == Activity.RESULT_OK) {
                try {
                    if (mOutputFile != null && mOutputFile.exists())
                        onSendImgMsg(mOutputFile.getAbsolutePath());
                } catch (Exception e) {
                }
            }
        } else if (requestCode == PictureConfig.REQUEST_CAMERA) {
            dispatchHandleCamera(data);
        }
    }

    @Override
    public void onRefuse(IMMessageImpl intimacy_log_id, int adapterPosition) {
        if (intimacy_log_id == null || getActivity() == null || mChatController == null) return;
        if (intimacy_log_id.getIntimacy_relation() != null) {
            mChatController.onRelationRefuse(intimacy_log_id.getIntimacy_relation().getIntimacy_log_id(), adapterPosition);
        }
    }

    @Override
    public void onAccept(IMMessageImpl intimacy_log_id, int adapterPosition) {
        if (intimacy_log_id == null || getActivity() == null || mChatController == null) return;
        if (intimacy_log_id.getIntimacy_relation() != null) {
            mChatController.onRelationAccept(intimacy_log_id.getIntimacy_relation().getIntimacy_log_id(), adapterPosition);
        }
    }

    public void updateRelationItem(boolean refuse, int position) {
        if (position < 0 || position > mChatLogs.size() || position > mChatLogAdapter.getItemCount()) {
            return;
        }
        IMessage iMessage = mChatLogs.get(position);
        iMessage.setRelationStatus(refuse ? "2" : "1");
        mChatLogs.set(position, iMessage);
        mChatLogAdapter.notifyItemChanged(position);
    }


    @Override
    public void onSplitRefuse(IMMessageImpl intimacy_log_id, int adapterPosition) {
        if (intimacy_log_id == null || getActivity() == null || mChatController == null) return;
        if (intimacy_log_id.getIntimacy_relation() != null) {
            mChatController.onRelationSplitRefuse(intimacy_log_id.getIntimacy_relation().getIntimacy_log_id(), adapterPosition);
        }
    }

    @Override
    public void onSplitAccept(IMMessageImpl intimacy_log_id, int adapterPosition) {
        if (intimacy_log_id == null || getActivity() == null || mChatController == null) return;
        if (intimacy_log_id.getIntimacy_relation() != null) {
            mChatController.onRelationSplitAccept(intimacy_log_id.getIntimacy_relation().getIntimacy_log_id(), adapterPosition);
        }
    }


    protected void startCameraImageCapture() {
        if (!ActivityCompatHelper.isDestroy(getActivity())) {

            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//            if (cameraIntent.resolveActivity(getActivity().getPackageManager()) != null) {
            ForegroundService.startForegroundService(getActivity());
            PictureSelectionConfig config = new PictureSelectionConfig();
            config.isOnlyCamera = true;
            config.outPutCameraImageFileName = TxPictureSelectControl.getSandboxCameraOutputPath(false, getContext());

            Uri imageUri = MediaStoreUtils.createCameraOutImageUri(getActivity(), config);
            if (imageUri != null) {
//                    if (config.isCameraAroundState) {
//                        cameraIntent.putExtra(PictureConfig.CAMERA_FACING, PictureConfig.CAMERA_BEFORE);
//                    }
                cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
                startActivityForResult(cameraIntent, PictureConfig.REQUEST_CAMERA);
            }
//            }
        }
    }

    private void dispatchHandleCamera(Intent intent) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<String>() {

            @Override
            public String doInBackground() {
                String outputPath = getOutputPath(intent);
                if (!TextUtils.isEmpty(outputPath)) {
                    return outputPath;
                }
                return null;

            }

            @Override
            public void onSuccess(String result) {
                PictureThreadUtils.cancel(this);
                if (!TextUtils.isEmpty(result)) {
                    onSendImgMsg(result);
                }
            }
        });
    }

    protected String getOutputPath(Intent data) {
        if (data == null) {
            return null;
        }
        Uri outPutUri = data.getParcelableExtra(MediaStore.EXTRA_OUTPUT);

        if (outPutUri == null) {
            return null;
        }
        return PictureMimeType.isContent(outPutUri.toString()) ? outPutUri.toString() : outPutUri.getPath();
    }

}
