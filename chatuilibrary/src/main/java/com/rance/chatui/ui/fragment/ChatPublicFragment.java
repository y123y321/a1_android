package com.rance.chatui.ui.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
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
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.coorchice.library.SuperTextView;
import com.facebook.drawee.backends.pipeline.Fresco;

import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.ext.ExtKt;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.roundbutton.RoundButton;
import com.lzy.okgo.OkGo;
import com.rance.chatui.ChatController;
import com.rance.chatui.R;
import com.rance.chatui.adapter.ChatLogAdapter;
import com.rance.chatui.adapter.CommonFragmentPagerAdapter;
import com.rance.chatui.adapter.holder.ChatLogBaseHolder;
import com.rance.chatui.adapter.holder.OnAvatarClickListener;
import com.rance.chatui.adapter.holder.OnMsgClickListener;
import com.rance.chatui.adapter.holder.OnMsgFailedClickListener;
import com.rance.chatui.adapter.holder.OnMsgLongClickListener;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.ui.HnCouponDetailActivity;
import com.rance.chatui.ui.HnLookImageActivity;
import com.rance.chatui.ui.OnSendFunctionMsgListener;
import com.rance.chatui.ui.OnSendTextMsgListener;
import com.rance.chatui.ui.OnSendVoiceMsgListener;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.GlobalOnItemClickManagerUtils;
import com.rance.chatui.util.MediaManager;
import com.rance.chatui.widget.EmotionInputDetector;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnAccreditsModel;
import com.yanzhenjie.permission.runtime.Permission;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/2 16:14
 * 修改人：
 * 修改时间：2018/2/2 16:14
 * 修改备注：
 * Version:  1.0.0
 */

public class ChatPublicFragment extends Fragment
        implements OnSendTextMsgListener, OnSendVoiceMsgListener, OnSendFunctionMsgListener,
        OnAvatarClickListener, OnMsgClickListener, OnMsgLongClickListener, OnMsgFailedClickListener, View.OnClickListener {

    public static final String SEND_IMAGE_VIDEO_DESTORY = "send_image_video_destory";
    private SwipeRefreshLayout mSrlRefresh;
    private RecyclerView mRvChatList;
    private ImageView mIvVoice;
    private EditText mEtInput;
    private TextView mTvVoiceInput;
    private ImageView mIvEmoji;
    private ImageView mIvAdd;
    private ImageView mIvGift, mIvImage, mIvVideo;
    private TextView mTvTopSelect;
    private View mHeadlineCouponLayout;
    private View mHeadlineCouponContent;
    private TextView mHeadlineCouponDescription;
    private View mHeadlineCouponDetailAction;
    private final ArrayList<String> mHeadlineCouponDetailNames = new ArrayList<>();
    private final ArrayList<String> mHeadlineCouponDetailQuantities = new ArrayList<>();
    private final ArrayList<String> mHeadlineCouponDetailExpires = new ArrayList<>();
    private SuperTextView mTvSendCountDown;
    private SuperTextView mBtnSend;
    private RelativeLayout mRlBottomContainer;
    private LinearLayout mLlInput,llInput;
    private RelativeLayout mRlContent;
    private RoundButton mRbHintNewMsg;
    private ViewPager mVpFunctionPager;
    private ArrayList<Fragment> mFunctionFragments;
    private ChatEmotionChatFragment mChatEmotionFragment;
    private ChatFunctionChatFragment mChatFunctionFragment;
    private CommonFragmentPagerAdapter mBottomPagerAdapter;
    private EmotionInputDetector mDetector;
    private ArrayList<IMessage> mChatLogs = new ArrayList<>();
    private ChatLogAdapter mChatLogAdapter;
    private ChatController mChatController;
    private boolean mTopSelect = false,mIsDialog=false;
    private String mTopCoin = "500";

    private int mRecyclerMsgNewNum = 0;
    private CountDownTimer mCountDownTimer;

    public void setChatController(ChatController chatController) {
        mChatController = chatController;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        return inflater.inflate(R.layout.fragment_chat_public, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        mIsDialog = getArguments().getBoolean("dialog", false);
        findView(view);
        initWidget();
        refreshHeadlineCoupons();
        if (mChatController != null)
            mChatController.loadChatLog(false);
    }

    private void findView(View view) {
        mSrlRefresh = view.findViewById(R.id.srl_refresh);
        mLlInput = view.findViewById(R.id.mLlInput);
        llInput = view.findViewById(R.id.llInput);
        mSrlRefresh.setColorScheme(R.color.main_button_bg);
        mRvChatList = view.findViewById(R.id.rv_chat_list);
        mRbHintNewMsg = view.findViewById(R.id.mRbHintNewMsg);
        mIvVoice = view.findViewById(R.id.iv_voice);
        mEtInput = view.findViewById(R.id.et_input);
        mTvVoiceInput = view.findViewById(R.id.tv_voice_input);
        mIvEmoji = view.findViewById(R.id.iv_emoji);
        mIvAdd = view.findViewById(R.id.iv_add);
        mIvGift = view.findViewById(R.id.iv_gift);
        mIvImage = view.findViewById(R.id.iv_image);
        mIvVideo = view.findViewById(R.id.iv_video);
        mBtnSend = view.findViewById(R.id.btn_send);
        mRlBottomContainer = view.findViewById(R.id.rl_bottom_container);
        mRlContent = view.findViewById(R.id.mRlContent);
        mVpFunctionPager = view.findViewById(R.id.vp_function_pager);

        mTvSendCountDown = view.findViewById(R.id.mTvSendCountDown);

        mTvTopSelect = view.findViewById(R.id.mTvTopSelect);
        updateTopCoinText();
        mHeadlineCouponLayout = view.findViewById(R.id.layoutHeadlineCoupon);
        mHeadlineCouponContent = view.findViewById(R.id.rlHeadlineCouponContent);
        mHeadlineCouponDescription = view.findViewById(R.id.tvHeadlineCouponDescription);
        mHeadlineCouponDetailAction = view.findViewById(R.id.ivHeadlineCouponDetailAction);
        mTopSelect = false;
        mTvTopSelect.setSelected(false);
        mHeadlineCouponLayout.setSelected(false);
        mHeadlineCouponLayout.setVisibility(View.GONE);

        mTvSendCountDown.setVisibility(View.GONE);
    }

    public void backAttachToEditText(){
        if (globalOnItemClickListener != null && mEtInput != null){
            globalOnItemClickListener.attachToEditText(mEtInput);
        }
    }

    private GlobalOnItemClickManagerUtils globalOnItemClickListener;

    private void initWidget() {

        mFunctionFragments = new ArrayList<>();
        mChatEmotionFragment = new ChatEmotionChatFragment();
        mFunctionFragments.add(mChatEmotionFragment);
        mChatFunctionFragment = ChatFunctionChatFragment.newInstance();
        mChatFunctionFragment.setOnSendImgMsgListener(this);
        mFunctionFragments.add(mChatFunctionFragment);
        mBottomPagerAdapter = new CommonFragmentPagerAdapter(getChildFragmentManager(), mFunctionFragments);
        mVpFunctionPager.setAdapter(mBottomPagerAdapter);
        mVpFunctionPager.setCurrentItem(0);

        mDetector = EmotionInputDetector.with(getActivity())
                .setEmotionView(mRlBottomContainer)
                .setViewPager(mVpFunctionPager)
                .bindToContent(mRlContent)
                .bindToListView(mRvChatList)
                .bindToEditText(mEtInput)
                .bindToEmotionButton(mIvEmoji)
                .bindToAddButton(mIvAdd)
                .bindToSendButton(mBtnSend, true)
                .bindToVoiceButton(mIvVoice)
                .bindToVoiceText(mTvVoiceInput)
                .setOnSendTextMsgListener(this)
                .setOnSendVoiceMsgListener(this)
                .build();

        globalOnItemClickListener = GlobalOnItemClickManagerUtils.getInstance(getActivity());
        backAttachToEditText();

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

                if (!recyclerView.canScrollVertically(-1)) {
                    //到顶部
                } else if (!recyclerView.canScrollVertically(1)) {
                    //到底部
                    if (mRbHintNewMsg != null && View.GONE != mRbHintNewMsg.getVisibility())
                        mRbHintNewMsg.setVisibility(View.GONE);
                    mRecyclerMsgNewNum = 0;
                } else if (dy < 0) {
                    //上滑
                } else if (dy > 0) {
                    //下滑
                }
            }
        });
        if (mIsDialog) {
            mRlContent.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, HnDimenUtil.dp2px(getContext(), 220)));
        }

        mRvChatList.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                mDetector.hideEmotionLayout(false);
                mDetector.hideSoftInput();
                return false;
            }
        });
        mSrlRefresh.setEnabled(false);
        mSrlRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                mChatController.loadChatLog(true);
            }
        });



        mTvTopSelect.setOnClickListener(this);
        mHeadlineCouponContent.setOnClickListener(v -> {
            mHeadlineCouponLayout.setSelected(!mHeadlineCouponLayout.isSelected());
        });
        mHeadlineCouponDetailAction.setOnClickListener(v -> {
            if (!mHeadlineCouponDetailNames.isEmpty()) {
                HnCouponDetailActivity.launch(requireContext(), true,
                        mHeadlineCouponDetailNames,
                        mHeadlineCouponDetailQuantities,
                        mHeadlineCouponDetailExpires);
            }
        });
        mRbHintNewMsg.setOnClickListener(this);
        mTvSendCountDown.setOnClickListener(this);

        ExtKt.cancelTwinkle(mRvChatList);
        mRvChatList.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mChatLogAdapter = new ChatLogAdapter(mChatLogs);
        mChatLogAdapter.setOnAvatarClickListener(this);
        mChatLogAdapter.setOnMsgClickListener(this);
        mChatLogAdapter.setOnMsgLongClickListener(this);
        mChatLogAdapter.setOnMsgFailedClickListener(this);
        mRvChatList.setAdapter(mChatLogAdapter);
    }

    public void setNeedTopCoin(String coin) {
        if (!TextUtils.isEmpty(coin)) {
            mTopCoin = coin;
        }
        updateTopCoinText();
    }

    private void updateTopCoinText() {
        if (mTvTopSelect != null) {
            mTvTopSelect.setText(mTvTopSelect.getContext().getString(
                    R.string.chat_public_top_hint_1000, mTopCoin, HnAppConfigUtil.getCoinName()));
        }
    }

    public void refreshHeadlineCoupons() {
        OkGo.<HnAccreditsModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_ACCREDITS))
                .tag(this)
                .execute(new JsonCallback<HnAccreditsModel>() {
                    @Override
                    public void onRequestSuccess(HnAccreditsModel model, String response) {
                        if (!isAdded()) {
                            return;
                        }
                        updateHeadlineCoupons(model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isAdded()) {
                            hideHeadlineCoupons();
                        }
                    }
                });
    }

    public boolean isHeadlineCouponSelected() {
        return mHeadlineCouponLayout != null
                && mHeadlineCouponLayout.getVisibility() == View.VISIBLE
                && mHeadlineCouponLayout.isSelected();
    }

    private void updateHeadlineCoupons(HnAccreditsModel model) {
        List<HeadlineCoupon> coupons = collectHeadlineCoupons(model);
        if (coupons.isEmpty()) {
            hideHeadlineCoupons();
            return;
        }

        int totalCount = 0;
        for (HeadlineCoupon coupon : coupons) {
            totalCount += coupon.count;
        }

        mHeadlineCouponDescription.setText("使用头条券(可用" + totalCount + "张)");
        bindHeadlineCouponDetails(coupons);
        updateHeadlineCouponVisibility();
    }

    private List<HeadlineCoupon> collectHeadlineCoupons(HnAccreditsModel model) {
        List<HeadlineCoupon> coupons = new ArrayList<>();
        if (model == null || model.getD() == null || model.getD().getAccredits() == null) {
            return coupons;
        }

        long nowSeconds = System.currentTimeMillis() / 1000L;
        for (HnAccreditsModel.AccreditBean accredit : model.getD().getAccredits()) {
            if (accredit == null || !"headline".equals(accredit.getCategory())
                    || accredit.getItems() == null) {
                continue;
            }
            for (HnAccreditsModel.ItemBean item : accredit.getItems()) {
                if (item == null || (item.getExpire_time() > 0
                        && item.getExpire_time() <= nowSeconds)) {
                    continue;
                }
                int count = parseHeadlineCouponCount(item.getNumber());
                if (count <= 0) {
                    continue;
                }
                String name = TextUtils.isEmpty(item.getName()) ? accredit.getName() : item.getName();
                if (TextUtils.isEmpty(name)) {
                    name = "热聊头条券";
                }
                coupons.add(new HeadlineCoupon(name, count, resolveHeadlineCouponUnit(item),
                        item.getExpire_time()));
            }
        }
        return coupons;
    }

    private int parseHeadlineCouponCount(String number) {
        if (TextUtils.isEmpty(number)) {
            return 0;
        }
        try {
            return Integer.parseInt(number.trim());
        } catch (NumberFormatException ignored) {
            return 1;
        }
    }

    private String resolveHeadlineCouponUnit(HnAccreditsModel.ItemBean item) {
        if (!TextUtils.isEmpty(item.getUnit())) {
            return item.getUnit();
        }
        String number = item.getNumber();
        if (!TextUtils.isEmpty(number)) {
            try {
                Integer.parseInt(number.trim());
            } catch (NumberFormatException ignored) {
                return number.trim();
            }
        }
        return "张";
    }

    private void bindHeadlineCouponDetails(List<HeadlineCoupon> coupons) {
        mHeadlineCouponDetailNames.clear();
        mHeadlineCouponDetailQuantities.clear();
        mHeadlineCouponDetailExpires.clear();
        SimpleDateFormat format = new SimpleDateFormat("MM/dd HH:mm", Locale.CHINA);
        for (HeadlineCoupon coupon : coupons) {
            mHeadlineCouponDetailNames.add(coupon.name);
            mHeadlineCouponDetailQuantities.add(coupon.count + coupon.unit);
            if (coupon.expireTime > 0) {
                mHeadlineCouponDetailExpires.add(
                        format.format(new Date(coupon.expireTime * 1000L)) + "到期");
            } else {
                mHeadlineCouponDetailExpires.add("长期有效");
            }
        }
    }

    private void hideHeadlineCoupons() {
        if (mHeadlineCouponLayout == null) {
            return;
        }
        mHeadlineCouponDetailNames.clear();
        mHeadlineCouponDetailQuantities.clear();
        mHeadlineCouponDetailExpires.clear();
        updateHeadlineCouponVisibility();
    }

    private void updateHeadlineCouponVisibility() {
        if (mHeadlineCouponLayout == null) {
            return;
        }
        mHeadlineCouponLayout.setSelected(false);
        boolean hasAvailableCoupon = !mHeadlineCouponDetailNames.isEmpty();
        mHeadlineCouponLayout.setVisibility(
                mTopSelect && hasAvailableCoupon ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onClick(View v) {
        if ( v.getId() == R.id.mTvTopSelect) {
            if (getActivity() == null) return;
            if (!mTopSelect) {
                mTopSelect = true;
                mTvTopSelect.setSelected(mTopSelect);
                mTvTopSelect.setTextColor(ContextCompat.getColor(getActivity(),R.color.white));
                llInput.setBackgroundResource(R.drawable.shap_chatpublic_et_bg);
                mEtInput.setTextColor(ContextCompat.getColor(getActivity(),R.color.white));
            } else {
                mTopSelect = false;
                mTvTopSelect.setSelected(mTopSelect);
                mTvTopSelect.setTextColor(Color.parseColor("#80FFFFFF"));
                llInput.setBackgroundResource(R.drawable.shap_chatpublic_et_bg);
                mEtInput.setTextColor(ContextCompat.getColor(getActivity(),R.color.white));
            }
            updateHeadlineCouponVisibility();
        } else if (v.getId() == R.id.mRbHintNewMsg) {
            mRecyclerMsgNewNum = 0;
            if (mRbHintNewMsg != null) mRbHintNewMsg.setVisibility(View.GONE);
            scrollChatLogBottom();
        }else if(v.getId()==R.id.mTvSendCountDown){

        }
    }
    public void setSendEnabled(boolean enabled){
        if(mBtnSend!=null){
            mBtnSend.setEnabled(enabled);
        }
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

    public void setTextHint(String hint) {
        if (mEtInput != null) {
            mEtInput.setText(hint);
            mEtInput.setSelection(hint.length());
        }
    }

    public void showSoftAndSelectTopMsg(){
        if (mDetector == null || mTvTopSelect == null || getActivity() == null) return;

        mTopSelect = true;
        mTvTopSelect.setSelected(true);
        mTvTopSelect.setTextColor(ContextCompat.getColor(getActivity(),R.color.white));
        llInput.setBackgroundResource(R.drawable.shap_chatpublic_et_bg);
        mEtInput.setTextColor(ContextCompat.getColor(getActivity(),R.color.white));
        updateHeadlineCouponVisibility();

        mDetector.hideEmotionLayout(false);
        mDetector.showSoftInput();
    }

    @Override
    public void onSendTextMsg(String content) {
        if (!mTopSelect || isHeadlineCouponSelected()
                || HnUserControl.getInstance().userCoinEnough(mTopCoin)) {
            mChatController.onSendTextMsg(content, mTopSelect);
        } else {
            setUserCoinEnoughDialig();
        }


    }


    @Override
    public void onSendImgMsg(String imgPath) {
        IMessage message = mChatController.onSendImgMsg(imgPath, HnPrefUtils.getBoolean(SEND_IMAGE_VIDEO_DESTORY, false));
//        addItemMsgUI(message);
    }

    @Override
    public void onSendVideoMsg(String videoPath,String cover) {
        IMessage message = mChatController.onSendVideoMsg(videoPath,cover, HnPrefUtils.getBoolean(SEND_IMAGE_VIDEO_DESTORY, false));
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
                handleVoiceMsgClick(ivVoiceTint, TextUtils.isEmpty(iMessage.getFilepath()) ? iMessage.getFileUrl() : iMessage.getFilepath(), false);
            } else if (ChatLogAdapter.ChatLogType.TYPE_SEND_VOICE_MSG == iMessage.getMsgType()) {
                ImageView ivVoiceTint = holder.itemView.findViewById(R.id.iv_voice_tint);
                handleVoiceMsgClick(ivVoiceTint, TextUtils.isEmpty(iMessage.getFilepath()) ? iMessage.getFileUrl() : iMessage.getFilepath(), true);
            } else if (ChatLogAdapter.ChatLogType.TYPE_SEND_PICTURE_MSG == iMessage.getMsgType()) {
                if (MessageType.READ_DESTORY.equals(iMessage.getReadType())) {
                    HnToastUtils.showCenterToast( "此条消息已销毁");
                    return;
                }
                Intent intent = new Intent(getActivity(), HnLookImageActivity.class);
                intent.putExtra("dialog_id", iMessage.getImMessage().getMessageId());
                if (TextUtils.isEmpty(iMessage.getFilepath())) {
                    intent.putExtra("url", iMessage.getFileUrl());
                } else {
                    intent.putExtra("url", "file://" + iMessage.getFilepath());
                }
                intent.putExtra("read_type", iMessage.getReadType());
                startActivity(intent);
            } else if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PICTURE_MSG == iMessage.getMsgType()) {
                if (MessageType.READ_DESTORY.equals(iMessage.getReadType())) {
                    HnToastUtils.showCenterToast( "此条消息已销毁");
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
                    HnToastUtils.showCenterToast( "此条消息已销毁");
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("dialog_id", iMessage.getImMessage().getMessageId());
                bundle.putString("url", iMessage.getFileUrl());
                bundle.putString("avator", iMessage.getHeader());
                bundle.putString("read_type", iMessage.getReadType());

                ARouter.getInstance().build("/main/HnPlayBackQnActivity", "app").with(bundle).navigation();
            } else if (ChatLogAdapter.ChatLogType.TYPE_SEND_VIDEO_MSG == iMessage.getMsgType()) {
                if (MessageType.READ_DESTORY.equals(iMessage.getReadType())) {
                    HnToastUtils.showCenterToast( "此条消息已销毁");
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("dialog_id", iMessage.getImMessage().getMessageId());
                bundle.putString("url", TextUtils.isEmpty(iMessage.getFilepath()) ? iMessage.getFileUrl() : iMessage.getFilepath());
                bundle.putString("avator", "");
                bundle.putString("read_type", iMessage.getReadType());

                ARouter.getInstance().build("/main/HnPlayBackQnActivity", "app").with(bundle).navigation();
            } else if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_INVITE_ROOM == iMessage.getMsgType()) {
                if (TextUtils.isEmpty(iMessage.getRoomId())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_is_close));
                    return;
                }
                mChatController.enterRoom(iMessage.getRoomId());
            } else if (MessageType.FRAGMENT_COLLECT_BOOST.equals(iMessage.getImMessage().getMsgType())) {
                String roomId = iMessage.getImMessage().getRoom_id();
                if (isValidRoomId(roomId)) {
                    mChatController.enterRoom(roomId);
                }
            } else if (ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_REDPACKET == iMessage.getMsgType()) {
                if (TextUtils.isEmpty(iMessage.getRoomId())) {
                    return;
                }
                mChatController.enterRoom(iMessage.getRoomId());
            }else if (ChatLogAdapter.ChatLogType.TYPE_REVOKE_MSG == iMessage.getMsgType()) {
                if (MessageType.NOTICE_CLICK_GIFT.equals(iMessage.getClickType())) {
                    mChatController.onShowGiftDialog();
                } else if (MessageType.NOTICE_CLICK_FOLLOW.equals(iMessage.getClickType())) {
                    mChatController.onFollowUser();
                }
            }
        } catch (Exception e) {
        }
    }

    private boolean isValidRoomId(String roomId) {
        if (TextUtils.isEmpty(roomId)) {
            return false;
        }
        try {
            return Long.parseLong(roomId) > 0L;
        } catch (NumberFormatException ignored) {
            return false;
        }
    }

    private int mVoiceStopRes;
    private ImageView mIvVoiceTint;

    private void handleVoiceMsgClick(ImageView ivVoiceTint, String filePath, boolean isSelfMsg) {
        if (TextUtils.isEmpty(filePath)) {
            HnToastUtils.showCenterToast( "该消息已失效");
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
            animationRes = R.drawable.voice_left_black;
            mVoiceStopRes = R.drawable.chat_yu3_b;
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
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
    }

    @Override
    public void onStop() {
        super.onStop();
//        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
//        MediaManager.release();
    }

    /**
     * 消息长按监听
     *
     * @param holder
     * @param position
     */
    @Override
    public void onMsgLongClickListener(ChatLogBaseHolder holder, int position) {
        if(position>=mChatLogs.size()||position<0)return;
        if (mChatLogs.get(position).getMsgType() == ChatLogAdapter.ChatLogType.TYPE_RECEIVE_TEXT_MSG
                || mChatLogs.get(position).getMsgType() == ChatLogAdapter.ChatLogType.TYPE_SEND_TEXT_MSG
                || mChatLogs.get(position).getMsgType() == ChatLogAdapter.ChatLogType.TYPE_RECEIVE_PUBLIC_CHAT_WORD
                || mChatLogs.get(position).getMsgType() == ChatLogAdapter.ChatLogType.TYPE_SEND_PUBLIC_CHAT_WORD) {
//            showPopupMenu(holder, position);
            try {
                ClipboardManager clipboard = (ClipboardManager) getActivity().getSystemService(Context.CLIPBOARD_SERVICE);
                clipboard.setPrimaryClip(ClipData.newPlainText("copyText", mChatLogs.get(position).getContent()));
                HnToastUtils.showToastShort("已复制到剪贴板");
            }catch (Exception e){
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
        }catch (Exception e){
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


    public boolean canScrollVertically() {
        if (mRvChatList.canScrollVertically(1)) {
            return true;
        }
        return false;
    }

    public void showNewMsgNum() {
        if (mRbHintNewMsg != null) {
            mRbHintNewMsg.setVisibility(View.VISIBLE);
            mRecyclerMsgNewNum++;
            mRbHintNewMsg.setText(mRecyclerMsgNewNum + "条新消息");
        }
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



    @Subscribe(threadMode = ThreadMode.MAIN)
    public void chooseVideo(EventBusBean eventBusBean) {
        if (HnConstants.EventBus.ChooseVideoSendMessage.equals(eventBusBean.getType())) {
            if (TextUtils.isEmpty((String) eventBusBean.getObj())) return;
            IMessage message = mChatController.onSendVideoMsg((String) eventBusBean.getObj(),"", HnPrefUtils.getBoolean(SEND_IMAGE_VIDEO_DESTORY, false));
        }

    }




    @Override
    public void onDestroyView() {
        OkGo.getInstance().cancelTag(this);
        super.onDestroyView();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopCountDown();
        EventBus.getDefault().unregister(this);
    }

    private static class HeadlineCoupon {
        final String name;
        final int count;
        final String unit;
        final long expireTime;

        HeadlineCoupon(String name, int count, String unit, long expireTime) {
            this.name = name;
            this.count = count;
            this.unit = unit;
            this.expireTime = expireTime;
        }
    }

    private void setUserCoinEnoughDialig() {
        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app").navigation();
            }
        }).setCanceledOnOutside(false)
                .setContent(String.format(HnUiUtils.getString(R.string.user_coin_not_send_gift_to_recharge), HnAppConfigUtil.getmConfihBean().getCoin_name()))
                .setRightText(HnUiUtils.getString(R.string.go_to_recharge)).showDialog();
    }


    public void startCountDown(long time) {
        stopCountDown();

        mCountDownTimer = new CountDownTimer(time * 1000, 1000) {
            public void onTick(long millisUntilFinished) {
                if (mTvSendCountDown != null) {
                    if(mTvSendCountDown.getVisibility()!=View.VISIBLE){
                        mTvSendCountDown.setVisibility(View.VISIBLE);
                    }
                    mTvSendCountDown.setText(millisUntilFinished / 1000 +1+"");
                }
            }
            public void onFinish() {
                if (mTvSendCountDown != null) {
                        mTvSendCountDown.setVisibility(View.GONE);
                }
            }
        };
        mCountDownTimer.start();
    }

    private void stopCountDown() {
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
    }
}
