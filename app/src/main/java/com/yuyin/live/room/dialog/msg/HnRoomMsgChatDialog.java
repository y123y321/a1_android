package com.yuyin.live.room.dialog.msg;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import com.google.gson.Gson;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseParseModel;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnSkillConstans;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;

import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.picker.photo_picker.HnPhotoUtils;

import com.hn.library.utils.EncryptUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnNotifyUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.rance.chatui.ChatController;
import com.rance.chatui.HnUpLoadControl;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageBuilder;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.rance.chatui.ui.fragment.ChatFragment;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.PathUtil;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnChatHistoryModel;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.hn.library.im.HnImInit;
import com.hn.library.im.TCLoginMgr;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yuyin.live.HnApplication;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderDownDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderReceivingDetailActivity;
import com.yuyin.live.biz.HnMessageBiz;
import com.yuyin.live.biz.HnRelationShipBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderCommentDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderHintDialog;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：用户上麦队列  当前排名
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.
 */

public class HnRoomMsgChatDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;

    private BaseActivity mActivity;


    private ChatFragment mChatFragment;
    /**
     * 聊天对象ID  头像  聊天室ID
     */
    private HnChatFriendMsgBean mFriendBean = new HnChatFriendMsgBean();
    public String mRoomId;
    private HnNotifyUtil mNotifyUtil;
    private Gson mGson;
    /**
     * 最后一条消息  用于获取历史
     */
    private String mLastMsgId = "0";
    private boolean mUserShowNew = false;
    private boolean canLookUserHome = true;
    private HnSkillBiz mSkillBiz;
    private HnRelationShipBiz mRelationBiz;

    private Unbinder mUnbinder;
    private String mIsStranger;
    private HnMessageBiz mMessageBiz;

    public static HnRoomMsgChatDialog newInstance(HnChatFriendMsgBean bean, boolean mUserShowNew, String roomId, boolean canLookUserHome) {
        HnRoomMsgChatDialog dialog = new HnRoomMsgChatDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", bean);
        bundle.putBoolean("mUserShowNew", mUserShowNew);
        bundle.putBoolean("canLookUserHome", canLookUserHome);
        bundle.putString("roomId", roomId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.PXBottomDialog);
        PathUtil.getInstance().initDirs("image", "image", mActivity);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }

    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        getDialog().setCanceledOnTouchOutside(true);
        View view = View.inflate(mActivity, R.layout.dialog_room_msg_chat, null);
        mUnbinder = ButterKnife.bind(this, view);
        mSkillBiz = new HnSkillBiz(getActivity());
        mSkillBiz.setListener(this);
        mRelationBiz = new HnRelationShipBiz();
        mMessageBiz = new HnMessageBiz(mActivity);
        initIntentData();
        initChatFragment();
        initListener();
        HnUserControl.getInstance().checkImLoginIn();
        return view;

    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            if (getDialog().getWindow() != null) {
                Window window = getDialog().getWindow();
                WindowManager.LayoutParams params = window.getAttributes();
                params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
                params.gravity = Gravity.BOTTOM;
                window.setAttributes(params);
            }
        }
    }

    /**
     * 设置发送消息的用户、接收的用户 是否阅后即焚
     *
     * @param message
     * @param destory
     */
    private void setMessageUserAndDestory(IMMessageImpl message, boolean destory) {
        message.setReadType(destory ? MessageType.READ_ONCE : MessageType.READ_NORAML);
        message.setToUser(new IMMessageImpl.UserBean(mFriendBean.getFriendHead(), mFriendBean.getFriendUid(), mFriendBean.getFriendName()));
        message.setFromUser(new IMMessageImpl.UserBean(HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserName()));
    }

    private void initChatFragment() {
        mChatFragment = new ChatFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("dialog", true);
        bundle.putString("uid", mFriendBean.getFriendUid());
        mChatFragment.setArguments(bundle);
        getChildFragmentManager().beginTransaction().replace(R.id.mFrame, mChatFragment).commitAllowingStateLoss();
        mChatFragment.setUserId(mFriendBean.getFriendUid());
        mChatFragment.setChatController(new ChatController() {
            @Override
            public void loadChatLog(boolean isLoadMore) {//加载更多
                if (!isLoadMore) {
                    getData(isLoadMore);
                } else if (mChatFragment.chatLog().size() >= 20) {
                    getData(isLoadMore);
                } else {
                    if (mChatFragment != null) mChatFragment.setRefreshComplete();
                }
            }

            @Override
            public IMessage onSendTextMsg(String content, boolean topSelect) {//发送文本
                if (getActivity() != null && !HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(getActivity(), "请先绑定手机号哦~");
                    return null;
                }
                // 创建一个文本消息
                IMMessageImpl textMessage = MessageBuilder.createTextMessage(mFriendBean.getFriendUid(), MessageType.P2P, content);
                setMessageUserAndDestory(textMessage, false);

                MessageInfo messageInfo = new MessageInfo(textMessage);
                mChatFragment.addItemMsgUI(messageInfo);
                sendMessage(messageInfo, false);

                return messageInfo;
            }

            @Override
            public IMessage onSendSayHiMsg(String content) {
                IMMessageImpl textMessage = MessageBuilder.createTextSayHiMessage(mFriendBean.getFriendUid(), MessageType.P2P, content);
                setMessageUserAndDestory(textMessage, false);
                MessageInfo messageInfo = new MessageInfo(textMessage);
                mChatFragment.addItemMsgUI(messageInfo);
                sendMessage(messageInfo, false);

                return messageInfo;
            }

            @Override
            public IMessage onSendEmotionMsg(String imgPath, String emotionId) {
                IMMessageImpl imageMessage = MessageBuilder.createImageEmotionMessage(mFriendBean.getFriendUid(), MessageType.P2P, imgPath);
                setMessageUserAndDestory(imageMessage, false);
                imageMessage.setEmotionId(emotionId);
                MessageInfo messageInfo = new MessageInfo(imageMessage);
                mChatFragment.addItemMsgUI(messageInfo);
                messageInfo.getImMessage().getFile().setFileUrl(imgPath);
                sendMessage(messageInfo, false);
                return messageInfo;
            }

            @Override
            public IMessage onSendImgMsg(String imgPath, boolean onDestory) {//发送图片
                IMMessageImpl imageMessage = MessageBuilder.createImageMessage(mFriendBean.getFriendUid(), MessageType.P2P, imgPath);
                setMessageUserAndDestory(imageMessage, onDestory);
                MessageInfo messageInfo = new MessageInfo(imageMessage);
                mChatFragment.addItemMsgUI(messageInfo);
                HnUpLoadControl.getTenSign(imgPath, HnUpLoadControl.UploadImage, messageInfo);


                return messageInfo;
            }

            @Override
            public IMessage onSendVideoMsg(String videoPath, String cover, boolean onDestory) {//发送视频
                IMMessageImpl videoMessage = MessageBuilder.createVideoMessage(mFriendBean.getFriendUid(), MessageType.P2P, videoPath);
                setMessageUserAndDestory(videoMessage, onDestory);

                MessageInfo messageInfo = new MessageInfo(videoMessage);
                if (TextUtils.isEmpty(cover)) {
                    String fileName = HnDateUtils.getCurrentDate("yyyyMMdd").toUpperCase() + EncryptUtils.encryptMD5ToString(HnUtils.createRandom(false, 5)) + ".png";
                    cover = HnPhotoUtils.bitmapToFile(HnPhotoUtils.getVideoBg(videoPath), fileName).getAbsolutePath();

                }
                mChatFragment.addItemMsgUI(messageInfo);
                HnUpLoadControl.getTenSign(cover, HnUpLoadControl.UploadImage, messageInfo);

                return messageInfo;
            }

            @Override
            public IMessage onSendVoiceMsg(long time, String filePath) {//发送语音
                IMMessageImpl audioMessage = MessageBuilder.createAudioMessage(mFriendBean.getFriendUid(), MessageType.P2P, filePath, time);
                setMessageUserAndDestory(audioMessage, false);

                MessageInfo messageInfo = new MessageInfo(audioMessage);
                mChatFragment.addItemMsgUI(messageInfo);
                HnUpLoadControl.getTenSign(filePath, HnUpLoadControl.UploadVoice, messageInfo);

                return messageInfo;
            }

            @Override
            public void onDeleteMsg(int position) {//消息删除
                if (mChatFragment == null) return;
                final MessageInfo messageInfo = (MessageInfo) mChatFragment.chatLog().get(position);
                mChatFragment.chatLog().remove(messageInfo);
                mChatFragment.chatLogAdapter().notifyDataSetChanged();
            }

            @Override
            public void onRevokeMsg(final int position) {//消息撤回
                if (mChatFragment == null) return;
                final MessageInfo messageInfo = (MessageInfo) mChatFragment.chatLog().get(position);
                mChatFragment.chatLog().remove(messageInfo);
                mChatFragment.chatLogAdapter().notifyDataSetChanged();
            }

            @Override
            public void resendMsg(int position) {//消息重发
                if (position >= 0) return;
                if (!HnUtils.checkConnectionOk(HnUiUtils.getContext())) {
                    HnToastUtils.showToastShort("连接失败，请检查网络是否正常");
                    return;
                }
                if (position > mChatFragment.chatLog().size() - 1) return;
                MessageInfo messageInfo = (MessageInfo) mChatFragment.chatLog().get(position);
                if (messageInfo == null || messageInfo.getImMessage() == null || MessageType.SENDING.equals(messageInfo.getImMessage().getMsgType()))
                    return;
                messageInfo.getImMessage().setStatus(MessageType.SENDING);
                if (mChatFragment != null)
                    mChatFragment.chatLogAdapter().notifyItemChanged(mChatFragment.chatLog().indexOf(messageInfo));

                if (MessageType.VIDEO.equals(messageInfo.getImMessage().getMsgType())) {
                    if (!TextUtils.isEmpty(messageInfo.getFileUrl()) && !TextUtils.isEmpty(messageInfo.getImMessage().getFile().getVideoCoverUrl())) {
                        sendMessage(messageInfo, true);
                    } else {
                        HnUpLoadControl.getTenSign(messageInfo.getFilepath(), HnUpLoadControl.UploadVideo, messageInfo);
                    }
                } else if (MessageType.IMAGE.equals(messageInfo.getImMessage().getMsgType())) {
                    if (!TextUtils.isEmpty(messageInfo.getFileUrl())) {
                        sendMessage(messageInfo, true);
                    } else {
                        HnUpLoadControl.getTenSign(messageInfo.getFilepath(), HnUpLoadControl.UploadImage, messageInfo);
                    }
                } else if (MessageType.AUDIO.equals(messageInfo.getImMessage().getMsgType())) {
                    if (!TextUtils.isEmpty(messageInfo.getFileUrl())) {
                        sendMessage(messageInfo, true);
                    } else {
                        HnUpLoadControl.getTenSign(messageInfo.getFilepath(), HnUpLoadControl.UploadVoice, messageInfo);
                    }
                } else if (MessageType.TEXT.equals(messageInfo.getImMessage().getMsgType())) {
                    sendMessage(messageInfo, true);
                }
            }

            @Override
            public void onAvatarClick(int position) {//头像点击
                if (position < 0) return;
                if (position >= mChatFragment.chatLog().size() || !canLookUserHome) return;
                try {
                    HnUserHomeActivity.luncher(getActivity(), mChatFragment.chatLog().get(position).getFromUserId());
                } catch (Exception e) {
                }

            }

            @Override
            public void onMusicTeam(String teamId) {

            }

            @Override
            public void onShowGiftDialog() {//显示礼物弹窗
                mChatFragment.hintSoftAndMoreFun();
            }

            @Override
            public void onFollowUser() {
                if (mUserBean != null && "Y".equals(mUserBean.getUser_follow_flg())) {
                    HnToastUtils.showBottomToast(HnUiUtils.getString(R.string.followed_old));
                    return;
                }
                followUser("N");

            }

            @Override
            public void enterRoom(String roomId) {
                if (!TextUtils.isEmpty(mRoomId) && !mRoomId.equals(roomId)) {
//                    HnRoomEnterActivity.luncher(getActivity(), roomId, false, "", mFriendBean != null ? mFriendBean.getFriendUid() : null);
                    HnRoomEnterActivity.actionStart(getActivity(), HnTrackingConstant.Companion.getENTER_ROOM_INVITE_MSG(), roomId, false, "", mFriendBean != null ? mFriendBean.getFriendUid() : null);
                }
            }

            @Override
            public void onSkillOrder(int position, int click, String orderId, boolean toDetail) {
                if (position < 0 || position >= mChatFragment.chatLog().size() || getActivity() == null || mActivity == null)
                    return;
                if (TextUtils.isEmpty(orderId)) return;
                IMessage iMessage = mChatFragment.chatLog().get(position);
                if (HnUserControl.getInstance().isMe(iMessage.getFromUserId())) {
                    if (toDetail) {
                        HnSkillOrderDownDetailActivity.luncher(getActivity(), orderId, mFriendBean.getFriendUid());
                        return;
                    }
                    switch (iMessage.getImMessage().getOrder().getOrder_status()) {
                        case HnSkillConstans.ORDER_WaitUserSure://确认完成
                            if (HnSkillConstans.CHAT_OrderUserSureFinish != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderHasOperation != iMessage.getImMessage().getOrder().getAction_status()) {
                                HnSkillSureOrderHintDialog.newInstance(orderId, R.string.skill_sure_order_finish_hint).setOnSureClickListener(new HnSkillSureOrderHintDialog.OnSureClickListener() {
                                    @Override
                                    public void sureClick(String orderId) {
                                        mSkillBiz.getOrderUserConfirmFinish(orderId, position);
                                    }
                                }).show(mActivity.getSupportFragmentManager(), "");
                            }
                            break;

                        case HnSkillConstans.ORDER_WaitComment://待评价
                            if (HnSkillConstans.CHAT_OrderUserCommented != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderHasOperation != iMessage.getImMessage().getOrder().getAction_status()) {
                                HnSkillOrderCommentDialog.newInstance(orderId,
                                        iMessage.getImMessage().getFromUser().getUser_avatar(),
                                        iMessage.getImMessage().getFromUser().getUser_nickname(),
                                        iMessage.getImMessage().getOrder().getSkill_name(),
                                        iMessage.getImMessage().getOrder().getSkill_id(), false).show(mActivity.getSupportFragmentManager(), "");
                            }
                            break;
                        case HnSkillConstans.ORDER_Finish:
                            HnSkillOrderCommentDialog.newInstance(orderId,
                                    iMessage.getImMessage().getFromUser().getUser_avatar(),
                                    iMessage.getImMessage().getFromUser().getUser_nickname(),
                                    iMessage.getImMessage().getOrder().getSkill_name(),
                                    iMessage.getImMessage().getOrder().getSkill_id(), true).show(mActivity.getSupportFragmentManager(), "");
                            break;

                    }
                } else {
                    if (toDetail) {
                        HnSkillOrderReceivingDetailActivity.luncher(getActivity(), orderId, mFriendBean.getFriendUid());
                        return;
                    }
                    switch (iMessage.getImMessage().getOrder().getOrder_status()) {

                        case HnSkillConstans.ORDER_WaitTake://待接单
                            if (HnSkillConstans.CHAT_OrderRefuseOrder != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderAcceptOrder != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderUserCancel != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderHasOperation != iMessage.getImMessage().getOrder().getAction_status()) {
                                mSkillBiz.getOrderAccept(orderId, position);
                            }
                            break;
                        case HnSkillConstans.ORDER_WaitServe://待服务
                            if (HnSkillConstans.CHAT_OrderClickNowServer != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderAutoStart != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderHasOperation != iMessage.getImMessage().getOrder().getAction_status()
                            ) {
                                HnSkillSureOrderHintDialog.newInstance(orderId, R.string.skill_sure_order_start_server_hint).setOnSureClickListener(new HnSkillSureOrderHintDialog.OnSureClickListener() {
                                    @Override
                                    public void sureClick(String orderId) {
                                        mSkillBiz.getOrderSendStart(orderId, position);
                                    }
                                }).show(mActivity.getSupportFragmentManager(), "");
                            }
                            break;
                        case HnSkillConstans.ORDER_Running://进行中
                        case HnSkillConstans.ORDER_CheckReject:
                            if (HnSkillConstans.CHAT_OrderSubmitResult != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderHasOperation != iMessage.getImMessage().getOrder().getAction_status()) {
                                mSkillBiz.orderApplyFinish(orderId, position);
                            }
                            break;
                        case HnSkillConstans.ORDER_Finish:
                            HnSkillOrderCommentDialog.newInstance(orderId, iMessage.getImMessage().getFromUser().getUser_avatar(),
                                    iMessage.getImMessage().getFromUser().getUser_nickname(),
                                    iMessage.getImMessage().getOrder().getSkill_name(),
                                    iMessage.getImMessage().getOrder().getSkill_id(), true).show(mActivity.getSupportFragmentManager(), "");
                            break;
                    }

                }
            }

            @Override
            public void onCallVoice() {

            }

            @Override
            public void onRelationAccept(String intimacy_log_id, int position) {
                if (mRelationBiz != null) {
                    mRelationBiz.acceptRelationShip(intimacy_log_id, new BaseRequestStateListener() {
                        @Override
                        public void requesting() {
                        }

                        @Override
                        public void requestSuccess(String type, String response, Object obj) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(false, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (!TextUtils.isEmpty(msg)) {
                                HnToastUtils.showBottomToast(msg);
                            }
                        }
                    });
                }
            }

            @Override
            public void onRelationRefuse(String intimacy_log_id, int position) {
                if (mRelationBiz != null) {
                    mRelationBiz.refuseRelationShip(intimacy_log_id, new BaseRequestStateListener() {
                        @Override
                        public void requesting() {
                        }

                        @Override
                        public void requestSuccess(String type, String response, Object obj) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(true, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (!TextUtils.isEmpty(msg)) {
                                HnToastUtils.showBottomToast(msg);
                            }
                        }
                    });
                }
            }

            @Override
            public void onRelationSplitAccept(String intimacy_log_id, int position) {
                if (mRelationBiz != null) {
                    mRelationBiz.acceptRelationShipSplit(intimacy_log_id, new BaseRequestStateListener() {
                        @Override
                        public void requesting() {
                        }

                        @Override
                        public void requestSuccess(String type, String response, Object obj) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(false, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (!TextUtils.isEmpty(msg)) {
                                HnToastUtils.showBottomToast(msg);
                            }
                        }
                    });
                }
            }

            @Override
            public void onRelationSplitRefuse(String intimacy_log_id, int position) {
                if (mRelationBiz != null) {
                    mRelationBiz.refuseRelationShipSplit(intimacy_log_id, new BaseRequestStateListener() {
                        @Override
                        public void requesting() {
                        }

                        @Override
                        public void requestSuccess(String type, String response, Object obj) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(true, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            if (!TextUtils.isEmpty(msg)) {
                                HnToastUtils.showBottomToast(msg);
                            }
                        }
                    });
                }
            }
        });
    }


    private void initListener() {
        HnUpLoadControl.setUpStutaListener(new HnUpLoadControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, MessageInfo messageInfo, int type) {
                if (getActivity() == null) return;
                if (messageInfo == null || messageInfo.getImMessage() == null) return;
                if (MessageType.IMAGE.equals(messageInfo.getImMessage().getMsgType())) {
                    messageInfo.getImMessage().getFile().setFileUrl(key);
                    sendMessage(messageInfo, false);
                } else if (MessageType.AUDIO.equals(messageInfo.getImMessage().getMsgType())) {
                    messageInfo.getImMessage().getFile().setFileUrl(key);
                    sendMessage(messageInfo, false);
                } else if (MessageType.VIDEO.equals(messageInfo.getImMessage().getMsgType())) {
                    if (HnUpLoadControl.UploadImage == type) {
                        messageInfo.getImMessage().getFile().setVideoCoverUrl(key);
                        HnUpLoadControl.getTenSign(messageInfo.getFilepath(), HnUpLoadControl.UploadVideo, messageInfo);
                    } else {
                        messageInfo.getImMessage().getFile().setFileUrl(key);
                        sendMessage(messageInfo, false);
                    }
                }
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg, MessageInfo messageInfo) {
                if (getActivity() == null) return;
                HnToastUtils.showToastShort(msg);
                if (messageInfo == null) return;
                sendMessageStatue(messageInfo, false);
            }
        });


    }


    private void initIntentData() {
        //初始化数据
        mRoomId = getArguments().getString("roomId");
        mFriendBean = (HnChatFriendMsgBean) getArguments().getSerializable("bean");
        mUserShowNew = getArguments().getBoolean("mUserShowNew", false);
        canLookUserHome = getArguments().getBoolean("canLookUserHome", true);

        if (mFriendBean == null || TextUtils.isEmpty(mFriendBean.getFriendUid())) {
            mFriendBean = new HnChatFriendMsgBean(HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserName());
        }
        //获取会话扩展实例

        mTvName.setText(mFriendBean.getFriendName());
        if (mUserShowNew) {
            mTvName.setLeftDrawable(R.drawable.icon_new_user_type);
        } else {
            mTvName.setLeftDrawable(0);
        }

        if (!TextUtils.isEmpty(mFriendBean.getFriendUid())) {
            mNotifyUtil = new HnNotifyUtil(mActivity, HnConstants.Setting.MSG_NOTIFY_ID/*Integer.parseInt(mFriendBean.getFriendUid())*/);
            mNotifyUtil.clear(HnConstants.Setting.MSG_NOTIFY_ID/*Integer.parseInt(mFriendBean.getFriendUid())*/);
        }
        ChatUiUtils.saveKeyboardHeight(mActivity);

        HnPrefUtils.setString(HnConstants.NOW_PRIVITE_CHAT_ID, mFriendBean.getFriendUid());
        mMessageBiz.clearStrangerUnreadNum(mFriendBean.getFriendUid());
        EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_Clear_UnRead, mFriendBean.getFriendUid()));

        getUserMessageDetail(mFriendBean.getFriendUid());
    }

    private void getData(boolean isLoadMore) {
        if (!isLoadMore) mLastMsgId = "0";
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", mFriendBean.getFriendUid());
        map.put("last_chat_id", mLastMsgId);
        OkGo.<HnChatHistoryModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_CHATLIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnChatHistoryModel>() {
                    @Override
                    public void onRequestSuccess(HnChatHistoryModel model, String response) {
                        if (getActivity() == null) return;
                        if (mChatFragment != null) mChatFragment.setRefreshComplete();

                        if (model != null && model.getD() != null) {
                            mIsStranger = model.getD().getIs_stranger();
                        }

                        if (mChatFragment == null || mChatFragment.chatLogAdapter() == null) return;

                        if (!isLoadMore) mChatFragment.chatLog().clear();
                        if (model.getD().getList() != null && model.getD().getList().size() > 0) {
                            mLastMsgId = model.getD().getList().get(model.getD().getList().size() - 1).getUser_chat_id();
                            for (HnChatHistoryModel.DBean.ListBean msg : model.getD().getList()) {
                                setServerData(msg);
                            }
                            mChatFragment.chatLogAdapter().notifyDataSetChanged();
                            setScrollToPosition(isLoadMore, model.getD().getList().size());
                            if (mChatFragment.chatLog().size() > 2) {
                                if (HnUserControl.getInstance().isMe(mChatFragment.chatLog().get(mChatFragment.chatLog().size() - 1).getFromUserId())
                                        && HnUserControl.getInstance().isMe(mChatFragment.chatLog().get(mChatFragment.chatLog().size() - 2).getFromUserId())
                                        && HnUserControl.getInstance().isMe(mChatFragment.chatLog().get(mChatFragment.chatLog().size() - 3).getFromUserId())) {
                                    getMessageNotify();
                                }

                            }
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        if (mChatFragment != null) mChatFragment.setRefreshComplete();
                    }
                });
    }


    private void setServerData(HnChatHistoryModel.DBean.ListBean msg) {
        if (mGson == null) mGson = new Gson();
        if (msg != null) {
            String json = msg.getUser_chat_extra();
            try {
                MessageInfo info = mGson.fromJson(json, MessageInfo.class);
                IMMessageImpl imMessage = info.getImMessage();
                if (imMessage == null || imMessage.getFromUser() == null) return;
                imMessage.setSessionId(mFriendBean.getFriendUid());
                imMessage.setSessionType(MessageType.P2P);
                imMessage.setMessageId(msg.getUser_chat_id() + "");
                if (imMessage.getFromUser() == null)
                    imMessage.setFromUser(new IMMessageImpl.UserBean());

                if (HnUserControl.getInstance().isMe(imMessage.getFromUser().getUser_id())) {
                    imMessage.getFromUser().setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
                    imMessage.getFromUser().setUser_bubble_info(HnUserControl.getInstance().getUserInfo().getUser_bubble_info());
                    imMessage.getFromUser().setUser_avatar(HnUserControl.getInstance().getUserAvatar());
                    imMessage.getFromUser().setUser_nickname(HnUserControl.getInstance().getUserName());
                    imMessage.getFromUser().setUser_id(HnUserControl.getInstance().getUserId());
                } else {
                    imMessage.getFromUser().setUser_frame_source(mFriendBean.getUser_frame_source());
                    imMessage.getFromUser().setUser_bubble_info(mFriendBean.getUser_bubble_info());
                    imMessage.getFromUser().setUser_avatar(mFriendBean.getFriendHead());
                    imMessage.getFromUser().setUser_nickname(mFriendBean.getFriendName());
                    imMessage.getFromUser().setUser_id(mFriendBean.getFriendUid());
                }

                if (MessageType.QUICK_MATCH.equals(imMessage.getMsgType())) {
                    imMessage.getFromUser().setUser_frame_source(mFriendBean.getUser_frame_source());
                    imMessage.getFromUser().setUser_bubble_info(mFriendBean.getUser_bubble_info());
                    imMessage.getFromUser().setUser_avatar(mFriendBean.getFriendHead());
                    imMessage.getFromUser().setUser_nickname(mFriendBean.getFriendName());
                    imMessage.getFromUser().setUser_id(mFriendBean.getFriendUid());
                }


                if ("Y".equals(msg.getUser_chat_forbid_flg())) {
                    imMessage.setStatus(MessageType.SEND_FORBIDDEN);
                } else {
                    imMessage.setStatus(MessageType.SENDSUCCESS);
                }
                imMessage.setTime(Long.parseLong(msg.getUser_chat_create_time()));
                imMessage.setReadType(MessageType.READ_NORAML);

                if (!HnUserControl.getInstance().isMe(msg.getUser_chat_user_id())) {
                    imMessage.setDirect(MessageType.IN);
                } else {
                    imMessage.setDirect(MessageType.OUT);
                }
                info.setImMessage(imMessage);
                mChatFragment.chatLog().add(0, info);
            } catch (Exception e) {
            }
        }
    }

    private void setScrollToPosition(boolean isLoadMore, int newNum) {
        if (getActivity() == null || mChatFragment.chatLog() == null || mChatFragment == null)
            return;
        if (!isLoadMore) {
            if (!mChatFragment.chatLog().isEmpty()) {
                mChatFragment.scrollChatLogBottom();
            }
        } else {
            if (mChatFragment.chatLog().size() > 1 && mChatFragment.chatLog().size() - 1 > newNum) {
                mChatFragment.scrollToPosition(newNum);
            }
        }
    }


    /**
     * 发送消息
     *
     * @param isResend 是否重发
     * @return
     */
    private void sendMessage(MessageInfo messageInfo, boolean isResend) {
        if (getActivity() == null) return;
        if (mGson == null) mGson = new Gson();

        if (messageInfo != null && messageInfo.getImMessage() != null) {
            messageInfo.getImMessage().setIs_stranger(mIsStranger);
        }

        ChatSendMessageUtil.getInstence().sendP2PMessage(mFriendBean.getFriendUid(), messageInfo, true, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {
                if (getActivity() == null) return;
                messageInfo.setTimMessage(msg);
                sendMsgSuccess(messageInfo, msg);
            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {
                if (getActivity() == null) return;
                if (code == HnServiceErrorUtil.PRIVATE_MESSAGE_ERROR_SHOW_SUCCESS) {
                    sendMsgSuccess(messageInfo, msg);
                } else if (code == HnServiceErrorUtil.PRIVATE_MESSAGE_ERROR_SHOW_FORBIDDEN) {
                    sendMessageStatueForbidden(messageInfo);
                } else {
                    sendMessageStatue(messageInfo, false);
                }
            }
        });
    }

    private void sendMessageStatueForbidden(MessageInfo messageInfo) {
        if (mChatFragment == null || messageInfo == null) return;
        messageInfo.getImMessage().setStatus(MessageType.SEND_FORBIDDEN);
        mChatFragment.chatLogAdapter().notifyItemChanged(mChatFragment.chatLog().indexOf(messageInfo));

        if (messageInfo.getImMessage() != null && messageInfo.getImMessage().getToUser() != null && mFriendBean != null) {
            HnSendMsgUpdataMsgListEvent mSendMsg = new HnSendMsgUpdataMsgListEvent(
                    messageInfo.getImMessage().getToUser().getUser_avatar(),
                    messageInfo.getImMessage().getToUser().getUser_nickname(),
                    messageInfo.getImMessage().getTime(),
                    "内容违规，发送失败",
                    mFriendBean.getFriendUid()
            );
            mSendMsg.setIs_forbidden(true);
            EventBus.getDefault().post(mSendMsg);
        }
    }

    private void sendMsgSuccess(MessageInfo messageInfo, V2TIMMessage msg) {
        messageInfo.setTimMessage(msg);
        messageInfo.getImMessage().setStatus(MessageType.SENDSUCCESS);
        messageInfo.getImMessage().setTime(msg.getTimestamp());
        sendMessageStatue(messageInfo, true);

        HnSendMsgUpdataMsgListEvent mSendMsg = new HnSendMsgUpdataMsgListEvent(messageInfo.getImMessage().getToUser().getUser_avatar(),
                messageInfo.getImMessage().getToUser().getUser_nickname(), messageInfo.getImMessage().getTime(),
                messageInfo.getContent(), mFriendBean.getFriendUid());
        if (MessageType.VIDEO.equals(messageInfo.getImMessage().getMsgType())) {
            mSendMsg.setContent("发送一个视频");
        } else if (MessageType.IMAGE.equals(messageInfo.getImMessage().getMsgType())) {
            mSendMsg.setContent("发送一张图片");
        } else if (MessageType.AUDIO.equals(messageInfo.getImMessage().getMsgType())) {
            mSendMsg.setContent("发送一段语音");
        } else if (MessageType.GIFT.equals(messageInfo.getImMessage().getMsgType())) {
            mSendMsg.setContent("送了" + messageInfo.getImMessage().getGift().getGiftNum() + "个" + messageInfo.getImMessage().getGift().getGiftName());
        }
        EventBus.getDefault().post(mSendMsg);
    }

    /**
     * 发送消息的状态 成功、失败
     *
     * @param messageInfo
     * @param success
     */
    private void sendMessageStatue(MessageInfo messageInfo, boolean success) {
        if (mChatFragment == null || messageInfo == null) return;
        if (success) {
            messageInfo.getImMessage().setStatus(MessageType.SENDSUCCESS);
        } else {
            messageInfo.getImMessage().setStatus(MessageType.SENDFAIL);
        }
        mChatFragment.chatLogAdapter().notifyItemChanged(mChatFragment.chatLog().indexOf(messageInfo));
    }


    private void showSkillRunningDialog(String orderId, int pos) {
        if (mActivity == null) return;
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                if (mActivity == null) return;
                mSkillBiz.getOrderUserFinish(orderId, pos);
            }
        })
                .setContent("确认达人已为你服务？\n确认完成后钱款将打入达人账户\n无法发起退款或申诉，请谨慎操作！")
                .showDialog();
    }

    private void sendMsgErrorDialog(final int code, String msg, final MessageInfo info) {
        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {
                if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                    startActivity(new Intent(getActivity(), HnRechargeCoinActivity.class));
                } else if (HnServiceErrorUtil.SEND_PRI_MSG_NEED_PAY == code) {
                    info.getImMessage().setStatus(MessageType.SENDING);
                    if (mChatFragment != null)
                        mChatFragment.chatLogAdapter().notifyItemChanged(mChatFragment.chatLog().indexOf(info));
                    sendMessage(info, true);
                }
            }

            @Override
            public void rightClick() {
//                openActivity(HnMyVipMemberActivity.class);
            }
        })
                .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        code,
                        msg,
                        HnServiceErrorUtil.SEND_PRI_MSG_NEED_PAY == code
                                ? msg
                                : "对不起，您的余额已不足，请前往充值或购买声音VIP与主播无限畅聊哦~"))
                .setRightText("购买VIP")
                .setLeftText(HnServiceErrorUtil.SEND_PRI_MSG_NEED_PAY == code ? "忽略继续" : "去充值")
                .setCancleShow(true)
                .show();
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "msgChat");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        dismissAllowingStateLoss();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        //将此会话的所有消息标记为已读
        if (mMessageBiz != null && mFriendBean != null)
            mMessageBiz.clearStrangerUnreadNum(mFriendBean.getFriendUid());
        EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_Clear_UnRead, mFriendBean.getFriendUid()));

        HnPrefUtils.setString(HnConstants.NOW_PRIVITE_CHAT_ID, "");
        EventBus.getDefault().unregister(this);
    }


    @OnClick(R.id.mIvClose)
    public void onViewClicked() {
        dialogDismiss();
    }

    /**
     * 焚毁消息成功
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void destoryMsgSuccess(EventBusBean event) {
        if (getActivity() == null || event == null) return;
        if (HnConstants.EventBus.Message_Forbid.equals(event.getType())) {
            getData(false);
        } else if (HnSkillConstans.EventBus_SubmitResult.equals(event.getType())) {
            if (event.getPos() == -1 || event.getPos() >= mChatFragment.chatLog().size()) return;
            mChatFragment.chatLog().get(event.getPos()).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderSubmitResult);
            mChatFragment.chatLogAdapter().notifyItemChanged(event.getPos());
        } else if (HnSkillConstans.EventBus_ChatChangeState.equals(event.getType())) {
            getData(false);
        }
    }

    /**
     * 接收到webscoket推送过来的私信消息数据
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void receivePrivateEvent(MessageInfo event) {
        if (getActivity() == null) return;
        if (event != null) {
            if (HnConstants.EventBus.Send_Pri_Msg.equals(event.getType())) {
                String id = event.getImMessage().getFromUser().getUser_id();
                if ((!TextUtils.isEmpty(id) && mFriendBean.getFriendUid().equals(id))) {
                    if (event.getImMessage().getFromUser() == null)
                        event.getImMessage().setFromUser(new IMMessageImpl.UserBean());
                    event.getImMessage().getFromUser().setUser_frame_source(mFriendBean.getUser_frame_source());
                    event.getImMessage().getFromUser().setUser_bubble_info(mFriendBean.getUser_bubble_info());


                    mChatFragment.chatLog().add(event);
                    mChatFragment.chatLogAdapter().notifyDataSetChanged();
                    setScrollToPosition(false, 0);

                } else if (MessageType.ORDER.equals(event.getImMessage().getMsgType())) {
                    if (mFriendBean == null) return;
                    if (!mFriendBean.getFriendUid().equals(id) && !mFriendBean.getFriendUid().equals(event.getImMessage().getToUser().getUser_id())) {
                        return;
                    }
                    if (event.getImMessage().getFromUser() == null)
                        event.getImMessage().setFromUser(new IMMessageImpl.UserBean());
                    event.getImMessage().getFromUser().setUser_frame_source(mFriendBean.getUser_frame_source());
                    event.getImMessage().getFromUser().setUser_bubble_info(mFriendBean.getUser_bubble_info());

                    mChatFragment.chatLog().add(event);
                    mChatFragment.chatLogAdapter().notifyDataSetChanged();
                    setScrollToPosition(false, 0);

                } else if (MessageType.VOICE_CALL.equals(event.getImMessage().getMsgType())) {
                    if (!mFriendBean.getFriendUid().equals(event.getImMessage().getToUser().getUser_id())) {
                        return;
                    }

                    if (event.getImMessage().getFromUser() == null)
                        event.getImMessage().setFromUser(new IMMessageImpl.UserBean());
                    event.getImMessage().getFromUser().setUser_frame_source(mFriendBean.getUser_frame_source());
                    event.getImMessage().getFromUser().setUser_bubble_info(mFriendBean.getUser_bubble_info());

                    mChatFragment.chatLog().add(event);
                    mChatFragment.chatLogAdapter().notifyDataSetChanged();
                    setScrollToPosition(false, 0);
                }


            }
        }
    }


    private HnUserMessageDetailModel.DBean mUserBean;

    /**
     * 用户信息
     */
    public void getUserMessageDetail(String userId) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        OkGo.<HnUserMessageDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INDEX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserMessageDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnUserMessageDetailModel model, String response) {
                        if (getActivity() == null || isDetached()) return;
                        mUserBean = model.getD();
                        if (model.getD() != null && model.getD().getUserShowNew()) {
                            HnLevelUtil.setNewUserIcon(mTvName, model.getD().getUser_agent_category());
                        } else {
                            if (mTvName != null) mTvName.setLeftDrawable(0);
                        }
                        if (mFriendBean == null) mFriendBean = new HnChatFriendMsgBean();
                        mFriendBean.setUser_bubble_info(mUserBean.getUser_bubble_info());
                        mFriendBean.setUser_frame_source(mUserBean.getUser_frame_source());


                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });

    }

    /**
     * 关注用户
     *
     * @param flg
     */
    private void followUser(String flg) {
        HnUserControl.getInstance().setFollowState(mFriendBean.getFriendUid(), flg, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (getActivity() == null) return;
                if (mUserBean != null) {
                    if ("Y".equals(state)) {
                        mUserBean.setUser_follow_flg("N");
                    } else {
                        mUserBean.setUser_follow_flg("Y");
                    }
                }
                if ("N".equals(state)) {
                    HnFollowModel model = (HnFollowModel) obj;
                    HnUserControl.getInstance().setCollectRoom(getActivity(), model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (getActivity() == null) return;
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    public void getMessageNotify() {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", mFriendBean.getFriendUid());
        map.put("category", "three_consecutive_replies");
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_NOTIFICATIONSEND))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || !isAdded() || mSkillBiz == null) return;
        if (mSkillBiz.OrderUserConfirmFinish.equals(type) || mSkillBiz.OrderUserFinish.equals(type)) {
            HnToastUtils.showToastShort("订单完成");
            int pos = Integer.parseInt(response);
            if (pos >= mChatFragment.chatLog().size()) return;
            if (pos == -1) {
            } else {
                mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderUserSureFinish);
                mChatFragment.chatLogAdapter().notifyItemChanged(pos);
                IMMessageImpl imMessage = mChatFragment.chatLog().get(pos).getImMessage();
                HnSkillOrderCommentDialog.newInstance(imMessage.getOrder().getOrder_id(),
                        imMessage.getFromUser().getUser_avatar(),
                        imMessage.getFromUser().getUser_nickname(),
                        imMessage.getOrder().getSkill_name(),
                        imMessage.getOrder().getSkill_id(), false).show(mActivity.getSupportFragmentManager(), "");
            }
        } else if (mSkillBiz.OrderApplyFinish.equals(type)) {
            int pos = Integer.parseInt(response);
            if (pos == -1 || pos >= mChatFragment.chatLog().size()) return;
            mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderSubmitResult);
            mChatFragment.chatLogAdapter().notifyItemChanged(pos);

        } else if (mSkillBiz.OrderAccept.equals(type)) {
            int pos = Integer.parseInt(response);

            if (pos == -1 || pos >= mChatFragment.chatLog().size()) return;
            mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderAcceptOrder);
            mChatFragment.chatLogAdapter().notifyItemChanged(pos);
        } else if (mSkillBiz.OrderSendStart.equals(type)) {
            int pos = Integer.parseInt(response);

            if (pos == -1 || pos >= mChatFragment.chatLog().size()) return;
            mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderClickNowServer);
            mChatFragment.chatLogAdapter().notifyItemChanged(pos);
        }
    }

    @Override
    public void requestFail(String type, int pos, String msg) {
        if (getActivity() == null || mSkillBiz == null) return;
        if (mSkillBiz.OrderApplyFinish.equals(type) && pos == HnServiceErrorUtil.ORDER_OrderApplyFinish) {
            HnToastUtils.showCenterToast(msg);
        } else if (mSkillBiz.OrderUserConfirmFinish.equals(type)
                || mSkillBiz.OrderAccept.equals(type)
                || mSkillBiz.OrderSendStart.equals(type)
                || mSkillBiz.OrderDetail.equals(type)
                || mSkillBiz.OrderApplyFinish.equals(type)) {
            HnToastUtils.showToastShort(msg);
            if (pos == -1 || pos >= mChatFragment.chatLog().size()) return;
            mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderHasOperation);
            mChatFragment.chatLogAdapter().notifyItemChanged(pos);
        } else {
            HnToastUtils.showCenterToast(msg);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mMessageBiz != null && mFriendBean != null) {
            mMessageBiz.clearStrangerUnreadNum(mFriendBean.getFriendUid());
        }

        if (mUnbinder != null) mUnbinder.unbind();
    }
}
