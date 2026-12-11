package com.yuyin.live.ui.chat.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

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
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.picker.photo_picker.HnPhotoUtils;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.EncryptUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnNotifyUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.ExpandView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.poptransformerstip.TipGravity;
import com.hn.library.view.poptransformerstip.TransformersTip;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.luck.picture.lib.utils.ToastUtils;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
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
import com.rance.chatui.util.MediaManager;
import com.rance.chatui.util.PathUtil;
import com.rance.chatui.widget.EmotionInputDetector;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnCallUserModel;
import com.reslibrarytwo.model.HnChatHistoryModel;
import com.reslibrarytwo.model.HnChatSkillModel;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.hn.library.im.HnImInit;
import com.hn.library.im.TCLoginMgr;
import com.tencent.imsdk.v2.V2TIMCustomElem;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yuyin.live.HnApplication;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.skill.activity.HnOrderRefundDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderDownDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderReceivingDetailActivity;
import com.yuyin.live.ui.user.activity.HnUserForbiddenActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillChatGoldInfoAdapter;
import com.yuyin.live.ui.skill.adapter.HnSkillChatShowAdapter;
import com.yuyin.live.biz.HnCallBiz;
import com.yuyin.live.biz.HnMessageBiz;
import com.yuyin.live.biz.HnRelationShipBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.community.dialog.HnRemarksDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderCommentDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderHintDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftWallDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.ui.chat.model.HnCallVoiceSendGiftEventBusBean;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomReportActivity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import butterknife.BindView;
import butterknife.OnClick;


/**
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */
public class HnChatActivity extends BaseActivity implements BaseRequestStateListener, HnOnSendGiftListener {

    @BindView(R.id.mTvOnlineType)
    HnSkinTextView mTvOnlineType;
    @BindView(R.id.mTvTitleName)
    HnSkinTextView mTvTitleName;
    @BindView(R.id.mIvFollow)
    ImageView mIvFollow;
    @BindView(R.id.mIvService)
    ImageView mIvService;
    @BindView(R.id.mRecyclerSkill)
    RecyclerView mRecyclerSkill;

    @BindView(R.id.mIvUserHead)
    FrescoImageView mIvUserHead;
    @BindView(R.id.mTvSexAndAge)
    TextView mTvSexAndAge;
    @BindView(R.id.mTvStar)
    TextView mTvStar;
    @BindView(R.id.mTvJob)
    TextView mTvJob;
    @BindView(R.id.mTvCity)
    TextView mTvCity;
    @BindView(R.id.mRlUser)
    RelativeLayout mRlUser;

    @BindView(R.id.tvExpand)
    TextView tvExpand;
    @BindView(R.id.evUserInfo)
    ExpandView evUserInfo;
    private RecyclerView rvGoldInfo;
    private HnSkillChatGoldInfoAdapter mGoldAdapter;


    private ChatFragment mChatFragment;
    /**
     * 聊天对象ID  头像  聊天室ID
     */
    private HnChatFriendMsgBean mFriendBean = new HnChatFriendMsgBean();

    private boolean mSwitchVoice = false;//切换到语音

    private HnNotifyUtil mNotifyUtil;
    private Gson mGson;
    /**
     * 最后一条消息  用于获取历史
     */
    private HnSkillBiz mSkillBiz;
    private String mLastMsgId = "0";
    private HnCallBiz mCallBiz;
    private HnRelationShipBiz mRelationBiz;
    private HnSkillChatShowAdapter mSkillAdapter;

    private TransformersTip mFunPop;
    private String mIsStranger;
    private HnMessageBiz mMessageBiz;

    public static void luncher(Activity activity, HnChatFriendMsgBean bean, boolean switchVoice) {
        if (bean == null || TextUtils.isEmpty(bean.getFriendUid()) || "-1".equals(bean.getFriendUid())) {
            return;
        }
        activity.startActivity(new Intent(activity, HnChatActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP)
                .putExtra("bean", bean)
                .putExtra("switchVoice", switchVoice));
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        initIntentData();
        if (mChatFragment != null) {
            mChatFragment.setUserId(mFriendBean.getFriendUid());
        }
        getData(false);
        if (mFriendBean != null) {
            getUserMessageDetail(mFriendBean.getFriendUid());
            if (mSkillBiz != null) {
                mSkillBiz.getChatSkillOrOrder(mFriendBean.getFriendUid());
            }
        }
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_message;
    }


    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        HnUserControl.getInstance().checkImLoginIn();
        setColorStatue(R.color.main_color, true);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        mCallBiz = new HnCallBiz(this);
        mCallBiz.setListener(this);
        mRelationBiz = new HnRelationShipBiz();
        mMessageBiz = new HnMessageBiz(this);

        PathUtil.getInstance().initDirs("image", "image", this);
        setShowBack(false);
        setShowTitleBar(false);
        initIntentData();

        initChatFragment();
        initListener();

        initSkillRv();

        LiveDataBus.INSTANCE.with(BusConstant.Setting.PRIVATE_SEND_REDPACKET).observeStick(this, object -> {
            if (isFinishing()) return;
            EventBusBean eventBusBean = (EventBusBean) object;
            MessageInfo info = (MessageInfo) eventBusBean.getObj();
            if (info == null || !mFriendBean.getFriendUid().equals(info.getToUser().getUser_id()))
                return;
            mChatFragment.addItemMsgUI(info);
            if (0 == eventBusBean.getPos()) {
                sendMsgSuccess(info, (V2TIMMessage) eventBusBean.getOtherObj());
            } else if ("Y".equals(eventBusBean.getOtherObj())) {
                sendMessageStatueForbidden(info);
            } else {
                sendMessageStatue(info, false);
            }

        }, false);
    }

    private void initSkillRv() {
        mRecyclerSkill.setLayoutManager(new HnLinearLayoutManager(this, HnLinearLayoutManager.HORIZONTAL, false));
        mRecyclerSkill.setHasFixedSize(true);
        mSkillAdapter = new HnSkillChatShowAdapter(new ArrayList<>());
        mRecyclerSkill.setAdapter(mSkillAdapter);
//        mSkillAdapter.setOnItemClickListener(new OnItemClickListener() {
//            @Override
//            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                if (mSkillAdapter == null || position >= mSkillAdapter.getItemCount() || mFriendBean == null)
//                    return;
//                HnChatSkillModel.DBean.SkillListBean bean = mSkillAdapter.getData().get(position);
//                if ("0".equals(bean.getOrder_id())) {
//                    HnSkillSureOrderDialog.newInstance(mFriendBean.getFriendUid(), mSkillAdapter.getItem(position).getTechnician_id()).show(getSupportFragmentManager(), "");
//                } else {
//                    switch (bean.getOrder_status()) {
//                        case "1":
//                        case "2":
//                        case "3":
//                        case "4":
//                            HnSkillOrderDownDetailActivity.luncher(HnChatActivity.this, bean.getOrder_id(), HnUserControl.getInstance().getUserId());
//                            break;
//                        default:
//                            HnSkillSureOrderDialog.newInstance(mFriendBean.getFriendUid(), mSkillAdapter.getItem(position).getTechnician_id()).show(getSupportFragmentManager(), "");
//                            break;
//                    }
//                }
//
//            }
//        });
//        mSkillAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
//            @Override
//            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                if (position >= mSkillAdapter.getItemCount()) return;
//                switch (view.getId()) {
//                    case R.id.mTvDown:
//                        HnSkillSureOrderDialog.newInstance(mFriendBean.getFriendUid(), mSkillAdapter.getItem(position).getTechnician_id()).show(getSupportFragmentManager(), "");
//                        break;
//                }
//            }
//        });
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
        bundle.putBoolean("dialog", false);
        bundle.putString("uid", mFriendBean.getFriendUid());
        mChatFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(R.id.mFrame, mChatFragment).commitAllowingStateLoss();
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
                if (!HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(HnChatActivity.this, "请先绑定手机号哦~");
                    return null;
                }

                if("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_teenagers_flg())){
                    HnToastUtils.showBottomToast("青少年模式下，无法发送消息哦~");
                    return null;
                }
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
            public IMessage onSendImgMsg(String imgPath, boolean isEmotion) {//发送图片
                IMMessageImpl imageMessage = MessageBuilder.createImageMessage(mFriendBean.getFriendUid(), MessageType.P2P, imgPath);
                setMessageUserAndDestory(imageMessage, false);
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
                if (time > 60) time = 60;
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
                MessageInfo messageInfo = (MessageInfo) mChatFragment.chatLog().get(position);
//                mChatFragment.chatLog().remove(messageInfo);
//                mChatFragment.chatLogAdapter().notifyDataSetChanged();
                mChatFragment.chatLog().remove(position);
                mChatFragment.chatLogAdapter().notifyItemRemoved(position);
            }

            @Override
            public void onRevokeMsg(final int position) {//消息撤回
                if (mChatFragment == null) return;
                MessageInfo messageInfo = (MessageInfo) mChatFragment.chatLog().get(position);
//                mChatFragment.chatLog().remove(messageInfo);
//                mChatFragment.chatLogAdapter().notifyDataSetChanged();
                mChatFragment.chatLog().remove(position);
                mChatFragment.chatLogAdapter().notifyItemRemoved(position);
            }

            @Override
            public void resendMsg(int position) {//消息重发
                if (position >= 0) return;
                if (!HnUtils.checkConnectionOk(HnUiUtils.getContext())) {
                    HnToastUtils.showCenterToast("连接失败，请检查网络是否正常");
                    return;
                }
                if (position > mChatFragment.chatLog().size() - 1) return;
                MessageInfo messageInfo = (MessageInfo) mChatFragment.chatLog().get(position);
                if (messageInfo == null || messageInfo.getImMessage() == null || MessageType.SENDING.equals(messageInfo.getImMessage().getMsgType()))
                    return;
                messageInfo.getImMessage().setStatus(MessageType.SENDING);
                if (mChatFragment != null)
                    mChatFragment.chatLogAdapter().notifyItemChanged(position);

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
                if (position >= mChatFragment.chatLog().size()) return;
                try {
                    HnUserHomeActivity.luncher(HnChatActivity.this, mChatFragment.chatLog().get(position).getFromUserId());
                } catch (Exception e) {
                }

            }

            @Override
            public void onShowGiftDialog() {//显示礼物弹窗
                showGiftDialog();
            }


            @Override
            public void onFollowUser() {
                if (mUserBean != null && "Y".equals(mUserBean.getUser_follow_flg())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.followed_old));
                    return;
                }
                followUser("N");

            }

            @Override
            public void enterRoom(String roomId) {
                HnRoomEnterActivity.actionStart(HnChatActivity.this,
                        HnTrackingConstant.Companion.getENTER_ROOM_INVITE_MSG(),
                        roomId, false,
                        "", mFriendBean != null ? mFriendBean.getFriendUid() : null);
            }

            @Override
            public void onMusicTeam(String teamId) {
                if (TextUtils.isEmpty(teamId)) return;
                OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INVITE_CODEUSER))
                        .params("team_id", teamId)
                        .params("user_id", mFriendBean.getFriendUid())
                        .isMultipart(true)
                        .execute(new JsonCallback<HnStringModel>() {
                            @Override
                            public void onRequestSuccess(HnStringModel model, String response) {
                                if (isFinishing()) return;
                                if (model.getD() != null) {
                                    //可进入
                                    if ("game".equals(model.getD().getCategory())) {
                                        //进入进入游戏房
                                    } else if ("team".equals(model.getD().getCategory())) {
                                        //进入组队房
                                    } else {
                                        HnToastUtils.showCenterToast(model.getD().getMsg());
                                    }
                                } else {
                                    HnToastUtils.showCenterToast("当前房间不可进入");
                                }
                            }

                            @Override
                            public void onRequestFailure(int errCode, String msg) {
                                if (isFinishing()) return;
                                HnToastUtils.showCenterToast(msg);
                            }
                        });
            }

            @Override
            public void onSkillOrder(int position, int click, String orderId, boolean toDetail) {
                if (position < 0 || position >= mChatFragment.chatLog().size()) return;
                if (TextUtils.isEmpty(orderId)) return;
                IMessage iMessage = mChatFragment.chatLog().get(position);


                if (HnUserControl.getInstance().isMe(iMessage.getFromUserId())) {
                    if (HnSkillConstans.isRefund(iMessage.getImMessage().getOrder().getOrder_status())) {
                        HnOrderRefundDetailActivity.luncher(HnChatActivity.this, orderId, true);
                        return;
                    }
                    if (toDetail) {
                        HnSkillOrderDownDetailActivity.luncher(HnChatActivity.this, orderId, mFriendBean.getFriendUid());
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
                                }).show(getSupportFragmentManager(), "");
                            }
                            break;

                        case HnSkillConstans.ORDER_WaitComment://待评价
                            if (HnSkillConstans.CHAT_OrderUserCommented != iMessage.getImMessage().getOrder().getAction_status()
                                    && HnSkillConstans.CHAT_OrderHasOperation != iMessage.getImMessage().getOrder().getAction_status()) {
                                HnSkillOrderCommentDialog.newInstance(orderId,
                                        iMessage.getImMessage().getFromUser().getUser_avatar(),
                                        iMessage.getImMessage().getFromUser().getUser_nickname(),
                                        iMessage.getImMessage().getOrder().getSkill_name(),
                                        iMessage.getImMessage().getOrder().getSkill_id(), false).show(getSupportFragmentManager(), "");
                            }
                            break;
                        case HnSkillConstans.ORDER_Finish:
                            HnSkillOrderCommentDialog.newInstance(orderId,
                                    iMessage.getImMessage().getFromUser().getUser_avatar(),
                                    iMessage.getImMessage().getFromUser().getUser_nickname(),
                                    iMessage.getImMessage().getOrder().getSkill_name(),
                                    iMessage.getImMessage().getOrder().getSkill_id(), true).show(getSupportFragmentManager(), "");
                            break;

                    }
                } else {
                    if (HnSkillConstans.isRefund(iMessage.getImMessage().getOrder().getOrder_status())) {
                        HnOrderRefundDetailActivity.luncher(HnChatActivity.this, orderId, false);
                        return;
                    }
                    if (toDetail) {
                        HnSkillOrderReceivingDetailActivity.luncher(HnChatActivity.this, orderId, mFriendBean.getFriendUid());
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
                                }).show(getSupportFragmentManager(), "");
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
                                    iMessage.getImMessage().getOrder().getSkill_id(), true).show(getSupportFragmentManager(), "");
                            break;
                    }

                }
            }

            @Override
            public void onCallVoice() {
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }
                mCallBiz.callVoiceUser(mFriendBean.getFriendUid());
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
                            if (isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(false, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (isFinishing()) return;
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
                            if (isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(true, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (isFinishing()) return;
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
                            if (isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(false, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (isFinishing()) return;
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
                            if (isFinishing()) return;
                            if (mChatFragment != null) {
                                mChatFragment.updateRelationItem(true, position);
                            }
                        }

                        @Override
                        public void requestFail(String type, int code, String msg) {
                            if (isFinishing()) return;
                            if (!TextUtils.isEmpty(msg)) {
                                HnToastUtils.showBottomToast(msg);
                            }
                        }
                    });
                }
            }
        });
        if (mSwitchVoice) {
            mChatFragment.switchVoice();
        }
    }

    private void showGiftDialog() {
        HnGiftDialog.newInstance(null, mFriendBean.getFriendUid(),
                mFriendBean.getFriendName(), mFriendBean.getFriendHead(),
                null, HnGiftDialog.SendUser, false).setOnSendGiftListener(this).show(getSupportFragmentManager(), "gift");
    }

    private void initListener() {
        HnUpLoadControl.setUpStutaListener(new HnUpLoadControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, MessageInfo messageInfo, int type) {
                if (messageInfo == null) {
                    HnWriteLogSDCard.writeLog(TAG, "发送消息失败 --> uploadSuccess");
                    sendMessageStatue(messageInfo, false);
                } else if (MessageType.IMAGE.equals(messageInfo.getImMessage().getMsgType())) {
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
                if (isFinishing()) return;
                HnToastUtils.showCenterToast(msg);
                HnWriteLogSDCard.writeLog(TAG, "发送消息失败 --> uploadError：code=" + code + ",msg=" + msg);
                sendMessageStatue(messageInfo, false);
            }
        });


    }

    private void initIntentData() {
        //初始化数据
        mFriendBean = (HnChatFriendMsgBean) getIntent().getSerializableExtra("bean");
        mSwitchVoice = getIntent().getBooleanExtra("switchVoice", false);


        if (mFriendBean == null || TextUtils.isEmpty(mFriendBean.getFriendUid())) {
            mFriendBean = new HnChatFriendMsgBean(HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserName());
        }
        //获取会话扩展实例


        mTvTitleName.setText(HnColorfulNicknameUtil.buildNickname(
                mFriendBean.getFriendName(), mFriendBean.getUser_colorful_nickname()));
        HnPrefUtils.setString(HnConstants.NOW_PRIVITE_CHAT_ID, mFriendBean.getFriendUid());
        try {
            if (!TextUtils.isEmpty(mFriendBean.getFriendUid())) {
                mNotifyUtil = new HnNotifyUtil(this, HnConstants.Setting.MSG_NOTIFY_ID/*Integer.parseInt(mFriendBean.getFriendUid())*/);
                mNotifyUtil.clear(HnConstants.Setting.MSG_NOTIFY_ID/*Integer.parseInt(mFriendBean.getFriendUid())*/);
            }
        } catch (Exception e) {
        }
        ChatUiUtils.saveKeyboardHeight(this);
    }


    @Override
    public void getInitData() {
        getUserMessageDetail(mFriendBean.getFriendUid());
        if (mSkillBiz != null) {
            mSkillBiz.getChatSkillOrOrder(mFriendBean.getFriendUid());
        }
        mRlParent.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (isFinishing()) return;
                if (mChatFragment != null && 0 == Hawk.get(EmotionInputDetector.SHARE_PREFERENCE_TAG, 0)) {
                    mChatFragment.showSoft();
                }
            }
        }, 600);

    }


    private synchronized void getData(boolean isLoadMore) {
        if (isFinishing()) return;
        if (!isLoadMore) mLastMsgId = "0";
        if (HnUserControl.getInstance().isImNotLogin()) {
            HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                @Override
                public void onSuccess(String uid, HnLoginModel model, String response) {
                    if (isFinishing()) return;
                    TCLoginMgr.getInstance().imLogin(HnPrefUtils.getString(NetConstant.User.USER_IMSIG, ""));
                }

                @Override
                public void onError(int errCode, String msg) {
                    if (isFinishing()) return;
                    HnToastUtils.showToastShort(msg);
                }
            });
        }
        getServerHistoryMessage(isLoadMore);
    }

    private void getServerHistoryMessage(boolean isLoadMore) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", mFriendBean.getFriendUid());
        map.put("last_chat_id", mLastMsgId);
        OkGo.<HnChatHistoryModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_CHATLIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnChatHistoryModel>() {
                    @Override
                    public void onRequestSuccess(HnChatHistoryModel model, String response) {
                        if (isFinishing()) return;
                        if (mChatFragment != null) mChatFragment.setRefreshComplete();

                        if (model != null && model.getD() != null) {
                            mIsStranger = model.getD().getIs_stranger();
                        }

                        if (mChatFragment == null || mChatFragment.chatLogAdapter() == null) return;

                        if (!isLoadMore) {
                            int preNotifyCount = mChatFragment.chatLog().size();
                            mChatFragment.chatLog().clear();
                            //不应是 notifyItemRangeChanged 或 notifyDataSetChange(），因为list长度可能不相等
                            mChatFragment.chatLogAdapter().notifyItemRangeRemoved(0, preNotifyCount);
                        }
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
                        if (mChatFragment.chatLog().size() < 3) {
                            mChatFragment.getSayHiData();
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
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
                if ("Y".equals(msg.getUser_chat_forbid_flg())) {
                    imMessage.setStatus(MessageType.SEND_FORBIDDEN);
                } else {
                    imMessage.setStatus(MessageType.SENDSUCCESS);
                }
                if (imMessage.getFromUser() == null) {
                    imMessage.setFromUser(new IMMessageImpl.UserBean());
                }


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


    /**
     * 发送消息
     *
     * @param isResend 是否重发
     * @return
     */
    private void sendMessage(MessageInfo messageInfo, boolean isResend) {
        if (isFinishing()) return;
        if (mGson == null) mGson = new Gson();
        if (messageInfo != null && messageInfo.getImMessage() != null) {
            messageInfo.getImMessage().setIs_stranger(mIsStranger);
        }
        ChatSendMessageUtil.getInstence().sendP2PMessage(mFriendBean.getFriendUid(), messageInfo, true, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {
                if (isFinishing()) return;
                try {
                    V2TIMCustomElem element = (V2TIMCustomElem) msg.getCustomElem();
                    if (element != null) {
                        byte[] data = element.getData();
                        if (data != null) {
                            MessageInfo info = mGson.fromJson(new String(data), MessageInfo.class);
                            if (info != null && info.getImMessage() != null && !TextUtils.isEmpty(info.getImMessage().getIs_stranger())) {
                                mIsStranger = info.getImMessage().getIs_stranger();
                            }
                        }
                    }
                } catch (Exception e) {
                }
                messageInfo.setTimMessage(msg);
                sendMsgSuccess(messageInfo, msg);
            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {
                if (isFinishing()) return;
                if (code == HnServiceErrorUtil.PRIVATE_MESSAGE_ERROR_SHOW_SUCCESS) {
                    sendMsgSuccess(messageInfo, msg);
                } else if (code == HnServiceErrorUtil.PRIVATE_MESSAGE_ERROR_SHOW_FORBIDDEN) {
                    HnWriteLogSDCard.writeLog(TAG, "发送消息失败 --> mTIMConversation onError：code=" + code + ",desc" + desc);
                    sendMessageStatueForbidden(messageInfo);
                } else {
                    HnWriteLogSDCard.writeLog(TAG, "发送消息失败 --> mTIMConversation onError：code=" + code + ",desc" + desc);
                    sendMessageStatue(messageInfo, false);
                    HnToastUtils.showCenterToast(desc);
                }

            }
        });
    }

    private void sendMsgSuccess(MessageInfo messageInfo, V2TIMMessage msg) {
        messageInfo.getImMessage().setStatus(MessageType.SENDSUCCESS);
        messageInfo.getImMessage().setTime(msg.getTimestamp());
        messageInfo.getImMessage().setIs_stranger(mIsStranger);
        sendMessageStatue(messageInfo, true);
        mChatFragment.sendMsgSuccess();
        if (mChatFragment.chatLog().size() > 0) {
            mLastMsgId = mChatFragment.chatLog().get(0).getMsgId();
        }
        HnSendMsgUpdataMsgListEvent mSendMsg = new HnSendMsgUpdataMsgListEvent(
                messageInfo.getImMessage().getToUser().getUser_avatar(),
                messageInfo.getImMessage().getToUser().getUser_nickname(),
                messageInfo.getImMessage().getTime(),
                messageInfo.getContent(),
                mFriendBean.getFriendUid()
        );
        mSendMsg.setIs_stranger(mIsStranger);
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


    @Override
    protected void onResume() {
        super.onResume();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        HnPrefUtils.setString(HnConstants.NOW_PRIVITE_CHAT_ID, mFriendBean.getFriendUid());

        if (isFinishing() && mMessageBiz != null && mFriendBean != null) {
            mMessageBiz.clearStrangerUnreadNum(mFriendBean.getFriendUid());
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_Clear_UnRead, mFriendBean.getFriendUid()));

        }

    }

    @Override
    protected void onPause() {
        super.onPause();
        //将此会话的所有消息标记为已读
        if (isFinishing() && mMessageBiz != null && mFriendBean != null) {
            mMessageBiz.clearStrangerUnreadNum(mFriendBean.getFriendUid());
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Msg_Clear_UnRead, mFriendBean.getFriendUid()));

        }

        HnPrefUtils.setString(HnConstants.NOW_PRIVITE_CHAT_ID, "");
    }


    private void sendMsgErrorDialog(final int code, String msg, final MessageInfo info) {
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {
                if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                    openActivity(HnRechargeCoinActivity.class);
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
        }).setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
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


    @OnClick({R.id.mIvReport, R.id.mIvFollow, R.id.mIvBack, R.id.mIvUserHead})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvUserHead:
                if (mUserBean == null) return;
                HnUserHomeActivity.luncher(this, mUserBean.getUser_id());
                break;
            case R.id.mIvBack:
                finish();
                break;
            case R.id.mIvReport:
                showFunPop(view);
                break;
            case R.id.mIvFollow:
                if (mUserBean == null) return;
                followUser(mUserBean.getUser_follow_flg());
                break;
        }

    }


    /**
     * 关注用户
     *
     * @param flg
     */
    private void followUser(String flg) {
        mIvFollow.setEnabled(false);
        HnUserControl.getInstance().setFollowState(mFriendBean.getFriendUid(), flg, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (isFinishing()) return;
                mIvFollow.setEnabled(true);
                if (mUserBean != null) {
                    if ("Y".equals(state)) {
                        mUserBean.setUser_follow_flg("N");
                    } else {
                        mUserBean.setUser_follow_flg("Y");
                        HnToastUtils.showBottomToast("关注成功！");
                    }
                    setFollowState(mUserBean.getUser_follow_flg());
                }
                if ("N".equals(state)) {
                    HnFollowModel model = (HnFollowModel) obj;
                    HnUserControl.getInstance().setCollectRoom(HnChatActivity.this, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                    getUserMessageDetail(mFriendBean.getFriendUid());
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (isFinishing()) return;
                mIvFollow.setEnabled(true);
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    /**
     * 焚毁消息成功
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void destoryMsgSuccess(EventBusBean event) {
        if (isFinishing() || event == null) return;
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
    public synchronized void receivePrivateEvent(MessageInfo event) {
        if (isFinishing()) return;
        if (event != null) {
            if (HnConstants.EventBus.Send_Pri_Msg.equals(event.getType())) {
                String id = event.getImMessage().getFromUser().getUser_id();
                if (!TextUtils.isEmpty(id)
                        && HnUserControl.getInstance().isMe(id)
                        && MessageType.RELATIONSHIP.equals(event.getImMessage().getMsgType())) {
                    mChatFragment.chatLog().add(event);
                    mChatFragment.chatLogAdapter().notifyItemInserted(mChatFragment.chatLog().size());
                    setScrollToPosition(false, 0);
                    return;
                }
                if (MessageType.NOTICE.equals(event.getImMessage().getMsgType())
                        || (!TextUtils.isEmpty(id) && mFriendBean.getFriendUid().equals(id))) {
                    if (event.getImMessage().getFromUser() == null)
                        event.getImMessage().setFromUser(new IMMessageImpl.UserBean());
                    event.getImMessage().getFromUser().setUser_frame_source(mFriendBean.getUser_frame_source());
                    event.getImMessage().getFromUser().setUser_bubble_info(mFriendBean.getUser_bubble_info());

                    mChatFragment.chatLog().add(event);
                    mChatFragment.chatLogAdapter().notifyItemInserted(mChatFragment.chatLog().size());
//                    mChatFragment.chatLogAdapter().notifyDataSetChanged();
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
                    mChatFragment.chatLogAdapter().notifyItemInserted(mChatFragment.chatLog().size());
//                    mChatFragment.chatLogAdapter().notifyDataSetChanged();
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
                    mChatFragment.chatLogAdapter().notifyItemInserted(mChatFragment.chatLog().size());
//                    mChatFragment.chatLogAdapter().notifyDataSetChanged();
                    setScrollToPosition(false, 0);
                } else if (MessageType.RELATIONSHIP.equals(event.getImMessage().getMsgType())) {
                    //亲密关系


                }

            }
        }
    }

    private void setScrollToPosition(boolean isLoadMore, int newNum) {
        if (isFinishing() || mChatFragment.chatLog() == null || mChatFragment == null) return;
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnPrefUtils.setString(HnConstants.NOW_PRIVITE_CHAT_ID, "");
        EventBus.getDefault().unregister(this);
    }


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return super.onKeyDown(keyCode, event);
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
                        if (isFinishing()) return;
                        mUserBean = model.getD();
                        if (model.getD() != null && model.getD().getUserShowNew()) {
                            HnLevelUtil.setNewUserIcon(mTvTitleName, model.getD().getUser_agent_category());
                        } else {
                            if (mTvTitleName != null) mTvTitleName.setLeftDrawable(0);
                        }

                        mIvService.setVisibility(HnUserControl.getInstance().isSuperAdmin(mUserBean.getUser_group_flg())?View.VISIBLE:View.GONE);

                        if (mTvOnlineType != null) {
                            mTvOnlineType.setVisibility("Y".equals(mUserBean.getUser_online_flg()) ? View.VISIBLE : View.GONE);
                        }

                        if (mFriendBean == null) mFriendBean = new HnChatFriendMsgBean();
                        mFriendBean.setUser_bubble_info(mUserBean.getUser_bubble_info());
                        mFriendBean.setUser_frame_source(mUserBean.getUser_frame_source());
                        mFriendBean.setUser_colorful_nickname(mUserBean.getUser_colorful_nickname());
                        if (mTvTitleName != null) {
                            mTvTitleName.setText(HnColorfulNicknameUtil.buildNickname(
                                    mFriendBean.getFriendName(), mFriendBean.getUser_colorful_nickname()));
                        }

                        if (mUserBean.getUser_enter_room() == null
                                || "0".equals(mUserBean.getUser_enter_room().getRoom_id())
                                || !"Y".equals(mUserBean.getUser_enter_room().getRoom_open_flg())) {
                            if (mChatFragment != null) {
                                mChatFragment.showInRoom(false, "", "");
                            }
                        } else {
                            if (mChatFragment != null) {
                                mChatFragment.showInRoom(true,
                                        mUserBean.getUser_enter_room().getRoom_id(),
                                        mUserBean.getUser_enter_room().getRoom_cover());
                            }
                        }
                        setFollowState(mUserBean.getUser_follow_flg());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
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

    private void setFollowState(String followState) {
        if (mIvFollow == null) return;
        if ("Y".equals(followState)) {
            mIvFollow.setVisibility(View.GONE);
            mIvFollow.setImageResource(R.drawable.icon_userhome_follow_black);
        } else {
            mIvFollow.setVisibility(View.VISIBLE);
            mIvFollow.setImageResource(R.drawable.icon_userhome_unfollow_black);
        }
    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.OrderUserConfirmFinish.equals(type) || mSkillBiz.OrderUserFinish.equals(type)) {
            if (mSkillBiz.OrderUserFinish.equals(type)) {
                setTipDialog("交易成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            } else {
                HnToastUtils.showToastShort("订单完成");
            }
            int pos = Integer.parseInt(response);
            if (pos >= mChatFragment.chatLog().size()) return;
            if (pos == -1) {
            } else {
                try {
                    mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderUserSureFinish);
                    mChatFragment.chatLogAdapter().notifyItemChanged(pos);
                    IMMessageImpl imMessage = mChatFragment.chatLog().get(pos).getImMessage();
                    HnSkillOrderCommentDialog.newInstance(imMessage.getOrder().getOrder_id(),
                            imMessage.getFromUser().getUser_avatar(),
                            imMessage.getFromUser().getUser_nickname(),
                            imMessage.getOrder().getSkill_name(),
                            imMessage.getOrder().getSkill_id(), false).show(getSupportFragmentManager(), "");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (mSkillBiz.OrderApplyFinish.equals(type)) {
            int pos = Integer.parseInt(response);
            if (pos == -1 || pos >= mChatFragment.chatLog().size()) return;
            try {
                mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderSubmitResult);
                mChatFragment.chatLogAdapter().notifyItemChanged(pos);
            } catch (Exception ignored) {
            }
        } else if (mSkillBiz.OrderAccept.equals(type)) {
            int pos = Integer.parseInt(response);

            if (pos == -1 || pos >= mChatFragment.chatLog().size()) return;
            try {
                mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderAcceptOrder);
                mChatFragment.chatLogAdapter().notifyItemChanged(pos);
            } catch (Exception ignored) {
            }
        } else if (mSkillBiz.OrderSendStart.equals(type)) {
            int pos = Integer.parseInt(response);

            if (pos == -1 || pos >= mChatFragment.chatLog().size()) return;
            try {
                mChatFragment.chatLog().get(pos).getImMessage().getOrder().setAction_status(HnSkillConstans.CHAT_OrderClickNowServer);
                mChatFragment.chatLogAdapter().notifyItemChanged(pos);
            } catch (Exception ignored) {
            }
        } else if (mCallBiz.CallVoiceUser.equals(type)) {
            HnCallUserModel model = (HnCallUserModel) obj;
            if (model.getD() != null && model.getD().getRecipient_match_user() != null) {
                HnCallVoiceActivity.luncher(this, model.getD(), true);
            }
        } else if (mSkillBiz.SkillChatInfo.equals(type)) {
            HnChatSkillModel model = (HnChatSkillModel) obj;
            if (model == null || model.getD() == null) {
                return;
            }
            if (model.getD().getSkill_list() != null && model.getD().getSkill_list().size() > 0) {
                mSkillAdapter.setList(model.getD().getSkill_list());
                mRecyclerSkill.setVisibility(View.VISIBLE);
                mRlUser.setVisibility(View.GONE);
            } else {
                if (model.getD().getTo_user_info() == null || model.getD().getVisit_stat() == null) {
                    if (mRecyclerSkill != null) mRecyclerSkill.setVisibility(View.GONE);
                    if (mRlUser != null) mRlUser.setVisibility(View.GONE);
                    return;
                }
                mRecyclerSkill.setVisibility(View.GONE);
                mRlUser.setVisibility(View.VISIBLE);

//                HnChatSkillModel.DBean.VisitStatBean bean = new HnChatSkillModel.DBean.VisitStatBean();
//                bean.setDesc("查看了对话10次");
//                bean.setTime("1619756652");
//                model.getD().getVisit_stat().add(bean);
//                HnChatSkillModel.DBean.VisitStatBean bean2 = new HnChatSkillModel.DBean.VisitStatBean();
//                bean2.setDesc("偷看了你的主页1次");
//                bean2.setTime("1619756652");
//                model.getD().getVisit_stat().add(bean2);
//                HnChatSkillModel.DBean.VisitStatBean bean3 = new HnChatSkillModel.DBean.VisitStatBean();
//                bean3.setDesc("偷听了的你的语音1次");
//                bean3.setTime("1619756652");
//                model.getD().getVisit_stat().add(bean3);

                initExpandView(model.getD().getVisit_stat());
                if (TextUtils.isEmpty(model.getD().getTo_user_info().getUser_constellation())) {
                    mTvStar.setText("保密");
                } else {
                    mTvStar.setText(model.getD().getTo_user_info().getUser_constellation() + "");
                }

                if (TextUtils.isEmpty(model.getD().getTo_user_info().getUser_profession())) {
                    mTvJob.setText("职位：保密");
                } else {
                    mTvJob.setText("职位：" + model.getD().getTo_user_info().getUser_profession());
                }

                if (TextUtils.isEmpty(model.getD().getTo_user_info().getUser_city())) {
                    mTvCity.setText("城市：保密");
                } else {
                    mTvCity.setText("城市：" + model.getD().getTo_user_info().getUser_city());
                }

                FrescoExtKt.setControllerDefUrl(mIvUserHead, model.getD().getTo_user_info().getUser_avatar());

                if (mTvStar != null) {
                    mTvStar.setSelected(!HnConstants.BOY.equals(model.getD().getTo_user_info().getUser_gender()));
                }
                if (mTvJob != null) {
                    mTvJob.setSelected(!HnConstants.BOY.equals(model.getD().getTo_user_info().getUser_gender()));
                }
                if (mTvCity != null) {
                    mTvCity.setSelected(!HnConstants.BOY.equals(model.getD().getTo_user_info().getUser_gender()));
                }
                if (mTvSexAndAge != null) {
                    mTvSexAndAge.setSelected(!HnConstants.BOY.equals(model.getD().getTo_user_info().getUser_gender()));
                    mTvSexAndAge.setText(DateUtils.getAge(model.getD().getTo_user_info().getUser_birth()) + "");
                }
            }
        }
    }

    private void initExpandView(List<HnChatSkillModel.DBean.VisitStatBean> list) {
        if (tvExpand == null) return;
        if (list == null || list.size() <= 0) {
            tvExpand.setVisibility(View.GONE);
            return;
        }
        tvExpand.setVisibility(View.VISIBLE);
        if (evUserInfo != null) {
            View view = getLayoutInflater().inflate(R.layout.expand_chat_gold_info, null);
            rvGoldInfo = view.findViewById(R.id.rvGoldInfo);
            evUserInfo.setContentView(view);
        }
        if (rvGoldInfo != null) {
            rvGoldInfo.setLayoutManager(new HnLinearLayoutManager(this, HnLinearLayoutManager.VERTICAL, false));
            rvGoldInfo.setHasFixedSize(true);
            mGoldAdapter = new HnSkillChatGoldInfoAdapter();
            rvGoldInfo.setAdapter(mGoldAdapter);
        }
        if (tvExpand != null && evUserInfo != null) {
            tvExpand.setText("展开");
            tvExpand.setSelected(true);
            evUserInfo.setExpand(false);
            evUserInfo.setVisibility(View.GONE);
        }
        if (mGoldAdapter != null) {
            mGoldAdapter.setList(list);
        } else {
            if (evUserInfo != null) {
                evUserInfo.setExpand(false);
            }
        }

        if (tvExpand != null) {
            ExtKt.onClick(tvExpand, 1000, textView -> {
                if (rvGoldInfo != null && evUserInfo != null && tvExpand != null) {
                    if (evUserInfo.isExpand()) {
                        evUserInfo.collapse();
                        tvExpand.setText("展开");
                        tvExpand.setSelected(true);
                    } else {
                        evUserInfo.expandWithBg();
                        tvExpand.setText("收起");
                        tvExpand.setSelected(false);
                    }
                }
                return null;
            });
        }
    }

    @Override
    public void requestFail(String type, int pos, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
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
        } else if (mSkillBiz.SkillChatInfo.equals(type)) {
            if (mRecyclerSkill != null) mRecyclerSkill.setVisibility(View.GONE);
            if (mRlUser != null) mRlUser.setVisibility(View.GONE);
        } else if (mCallBiz.CallVoiceUser.equals(type)) {
            CommDialog
                    .newInstance(this)
                    .setRightText("知道了")
                    .setContent(msg)
                    .setClickListen(new CommDialog.OneSelDialog() {
                        @Override
                        public void sureClick() {
                        }
                    })
                    .show();
        } else {
            HnToastUtils.showCenterToast(msg);
        }
    }


    //消息推送
    @Override
    public void onSuccess(HnGiftSendSucceccBean bean) {
        pushGiftMsg(bean);
    }

    //私聊通话时发送礼物
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void onCallVoiceSendGift(HnCallVoiceSendGiftEventBusBean event) {
        if (event == null) return;
        if (event.getHnGiftSendSucceccBean() == null) return;

        HnGiftSendSucceccBean bean = event.getHnGiftSendSucceccBean();
        IMMessageImpl giftMessage = MessageBuilder.createGiftMessage(mFriendBean.getFriendUid(), MessageType.P2P, bean);
        if (giftMessage.getGift() != null && !TextUtils.isEmpty(bean.getGift_source())) {
            giftMessage.getGift().setGift_source(bean.getGift_source());
        }
        setMessageUserAndDestory(giftMessage, false);
        MessageInfo messageInfo = new MessageInfo(giftMessage);
        mChatFragment.addItemMsgUI(messageInfo);
    }

    private void pushGiftMsg(HnGiftSendSucceccBean bean) {
        IMMessageImpl giftMessage = MessageBuilder.createGiftMessage(mFriendBean.getFriendUid(), MessageType.P2P, bean);
        if (giftMessage.getGift() != null && !TextUtils.isEmpty(bean.getGift_source())) {
            giftMessage.getGift().setGift_source(bean.getGift_source());
        }
        setMessageUserAndDestory(giftMessage, false);
        MessageInfo messageInfo = new MessageInfo(giftMessage);
        mChatFragment.addItemMsgUI(messageInfo);
        sendMessage(messageInfo, false);
    }

    @Override
    public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {
        HnGiftWallDialog.newInstance(mRoomOrPostId, mUserId, mUserName, mUserAvater, mMicData, mSendType, mPublicChat, mInRoom, mSelectGift).setOnSendGiftListener(this)
                .show(getSupportFragmentManager(), "");
    }

    private void sendRedpacketMessage(String content, String coin, String state) {
        IMMessageImpl redpacketMessage = MessageBuilder.createRedpacketMessage(mFriendBean.getFriendUid(), MessageType.P2P, content);
        redpacketMessage.setRepacket_coin(coin);
        redpacketMessage.setRepacket_state(state);
        setMessageUserAndDestory(redpacketMessage, false);
        MessageInfo messageInfo = new MessageInfo(redpacketMessage);
        mChatFragment.addItemMsgUI(messageInfo);
        sendMessage(messageInfo, false);
    }

    private void dismissFunTip() {
        try {
            if (mFunPop != null) {
                mFunPop.dismissTip();
                mFunPop = null;
            }
        } catch (Exception e) {
        }
    }


    private void showFunPop(View view) {
        dismissFunTip();
        mFunPop = new TransformersTip(view, R.layout.pop_private_chat_fun) {

            @Override
            protected void initView(View contentView) {
                if (!HnUserControl.getInstance().meIsMaster()) {
                    contentView.findViewById(R.id.mTvForbid).setVisibility(View.GONE);
                }
                TextView mTvBlack = contentView.findViewById(R.id.mTvBlack);
                if (mUserBean != null && "Y".equals(mUserBean.getUser_black_flg())) {
                    mTvBlack.setText(R.string.room_black_cancel);
                } else {
                    mTvBlack.setText(R.string.room_black_set);
                }

                contentView.findViewById(R.id.mTvRemarks).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        HnRemarksDialog.newInstance(mFriendBean.getFriendName()).setOnItemClickListener(new HnRemarksDialog.OnSubmitClickListener() {
                            @Override
                            public void itemClick(String remark) {
                                HnUserControl.getInstance().setRemarks(mFriendBean.getFriendUid(), remark, new HnUserControl.OnUserHandlerListener() {
                                    @Override
                                    public void onSuccess() {
                                        mTvTitleName.setText(remark);
                                        HnToastUtils.showCenterToast("修改备注成功");
                                    }

                                    @Override
                                    public void onError(int errCode, String msg) {
                                        HnToastUtils.showCenterToast(msg);
                                    }
                                });
                            }
                        }).show(getSupportFragmentManager(), "communityRemark");
                        mFunPop.dismissTip();
                    }
                });

                contentView.findViewById(R.id.mTvForbid).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dismissFunTip();
                        if (mFriendBean == null) return;
                        HnUserForbiddenActivity.luncher(HnChatActivity.this, mUserBean.getUser_id(), mUserBean.getUser_nickname());
                    }
                });
                contentView.findViewById(R.id.mTvReport).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dismissFunTip();
                        if (mFriendBean == null) return;
                        HnRoomReportActivity.luncher(HnChatActivity.this, mFriendBean.getFriendUid(), mFriendBean.getFriendUid(), false);
                    }
                });
                contentView.findViewById(R.id.mTvBlack).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dismissFunTip();
                        if (mFriendBean == null || mUserBean == null) return;
                        if ("N".equals(mUserBean.getUser_black_flg())) {
                            CommDialog.newInstance(HnChatActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {

                                }

                                @Override
                                public void rightClick() {
                                    setBlack(mFriendBean.getFriendUid());
                                }
                            })
                                    .setContent(HnUiUtils.getString(R.string.user_home_black_content))
                                    .showDialog();
                        } else {
                            setBlack(mFriendBean.getFriendUid());
                        }
                    }
                });

            }
        }.setBgColor(ContextCompat.getColor(this, R.color.white)) // 设置背景色
                .setShadowColor(Color.parseColor("#192B273A")) // 设置阴影色
                .setArrowHeightDp(6) // 设置箭头高度
                .setRadiusDp(4) // 设置浮窗圆角半径
                .setTipGravity(TipGravity.TO_BOTTOM_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setTipOffsetXDp(-8) // 设置浮窗在 x 轴的偏移量
                .setTipOffsetYDp(-10) // 设置浮窗在 y 轴的偏移量
                .setArrowOffsetXDp(0) // 设置箭头在 x 轴的偏移量
                .setArrowOffsetYDp(0) // 设置箭头在 y 轴的偏移量
                .setArrowGravity(TipGravity.TO_TOP_ALIGN_END) // 设置浮窗相对于锚点控件展示的位置
                .setShadowSizeDp(4) // 设置阴影宽度
                .setBackgroundDimEnabled(false) // 设置是否允许浮窗的背景变暗
                .setDismissOnTouchOutside(true) // 设置点击浮窗外部时是否自动关闭浮窗
                .show(); // 显示浮窗


    }

    private void setBlack(String mUserId) {
        HnUserControl.getInstance().setBlackState(mUserId, mUserBean.getUser_black_flg(), new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object response) {
                if (isFinishing() || !mUserId.equals(uid)) return;
                if ("Y".equals(state)) {
                    mUserBean.setUser_black_flg("N");
                    HnToastUtils.showCenterToast(R.string.have_cancel);
                } else {
                    mUserBean.setUser_black_flg("Y");
                    HnToastUtils.showCenterToast(R.string.have_black);
                }

            }

            @Override
            public void onError(int errCode, String msg) {
                if (isFinishing()) return;
                HnToastUtils.showCenterToast(msg);
            }
        });
    }


}
