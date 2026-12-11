package com.yuyin.live.ui.chat.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.hn.library.config.LyRedpacketContents;
import com.google.gson.Gson;
import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.OkGo;
import com.rance.chatui.ChatController;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageBuilder;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.ui.fragment.ChatPublicFragment;
import com.reslibrarytwo.model.HnPublicChatTopModel;
import com.reslibrarytwo.model.HnPublicMsgTopRankModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.hn.library.im.TCChatRoomMgr;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.ui.chat.dialog.HnUserMsgDialog;
import com.yuyin.live.ui.chat.model.HnPublicChatHistoryModel;
import com.yuyin.live.ui.chat.model.HnPublicChatSendModel;
import com.yuyin.live.room.utils.TtRoomJoinGroupUtil;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.model.HnFragmentCollectBoostMessage;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import butterknife.BindView;

/**
 */

public class HnChatPublicFragment extends BaseFragment implements BaseRequestStateListener, TCChatRoomMgr.TCChatRoomListener {
    @BindView(R.id.mFrame)
    FrameLayout mFrame;
    @BindView(R.id.mLlContent)
    LinearLayout mLlContent;

    private HnHomeBiz mHomeBiz;
    private ChatPublicFragment mChatFragment;
    private String mRoomId;

    private HnPublicChatTopModel.DBean mRoomBean;
    private TCChatRoomMgr mTcChatRoomListener;
    private Gson mGson;
    private boolean mIsDialog=false;
    private final Set<String> handledFragmentBoostMessages = new HashSet<>();

    private int chatLogSize = 50;

    public static HnChatPublicFragment getInstance(String mRoomId,boolean isDialog) {
        HnChatPublicFragment fragment = new HnChatPublicFragment();
        Bundle bundle = new Bundle();
        bundle.putString("roomId",mRoomId);
        bundle.putBoolean("isDialog",isDialog);
        fragment.setArguments(bundle);
        return fragment;
    }

    public void backAttachEditText(){
        if (mChatFragment != null){
            mChatFragment.backAttachToEditText();
        }
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_chat_public_message;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mRoomId = getArguments().getString("roomId");
        mIsDialog=getArguments().getBoolean("isDialog",false);

        if(mIsDialog) {
            mLlContent.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            mFrame.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        }
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        mTcChatRoomListener = TCChatRoomMgr.getInstance();
        mTcChatRoomListener.setMessageListener(this);

        initChatFragment();
    }

    @Override
    protected void initData() {
        mHomeBiz.getPublicChatTop();
        mHomeBiz.getPublicChatHistory(false);
    }



    private void initChatFragment() {
        mChatFragment = new ChatPublicFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("dialog", mIsDialog);
        mChatFragment.setArguments(bundle);
        getChildFragmentManager().beginTransaction().replace(R.id.mFrame, mChatFragment).commitAllowingStateLoss();
        mChatFragment.setChatController(new ChatController() {
            @Override
            public void loadChatLog(boolean isLoadMore) {//加载更多
            }

            @Override
            public void onMusicTeam(String roomId) {

            }

            @Override
            public IMessage onSendTextMsg(String content, boolean topSelect) {//发送文本
                if (mActivity != null && !HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(mActivity, "请先绑定手机号哦~");
                    return null;
                }
                mChatFragment.setSendEnabled(false);
                if (topSelect) {
                    mHomeBiz.getTopMsgRank(content);
                    return null;
                } else {
                    MessageInfo messageInfo = setSendTextMsgBean(content, false);
                    boolean b = !mChatFragment.canScrollVertically();
                    mChatFragment.chatLog().add(messageInfo);

                    while (mChatFragment.chatLog().size() > chatLogSize) {
                        mChatFragment.chatLog().remove(0);
                    }
                    mChatFragment.chatLogAdapter().notifyDataSetChanged();

                    if (b) {
                        mChatFragment.scrollChatLogBottom();
                    } else {
                        mChatFragment.showNewMsgNum();
                    }
                    sendMessage(messageInfo, false);
                    return messageInfo;
                }


            }

            @Override
            public IMessage onSendSayHiMsg(String content) {
                return null;
            }

            @Override
            public IMessage onSendImgMsg(String imgPath, boolean onDestory) {//发送图片
                return null;
            }

            @Override
            public IMessage onSendEmotionMsg(String imgPath, String emotionId) {
                return null;
            }

            @Override
            public IMessage onSendVideoMsg(String videoPath,String cover, boolean onDestory) {//发送视频
                return null;
            }

            @Override
            public IMessage onSendVoiceMsg(long time, String filePath) {//发送语音
                return null;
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
                   HnToastUtils.showCenterToast( "连接失败，请检查网络是否正常");
                    return;
                }
                if (position < 0 || position > mChatFragment.chatLog().size() - 1) return;
                MessageInfo messageInfo = (MessageInfo) mChatFragment.chatLog().get(position);
                if (messageInfo == null || messageInfo.getImMessage() == null || MessageType.SENDING.equals(messageInfo.getImMessage().getMsgType()))
                    return;
                messageInfo.getImMessage().setStatus(MessageType.SENDING);
                if (mChatFragment != null)
                    mChatFragment.chatLogAdapter().notifyItemChanged(mChatFragment.chatLog().indexOf(messageInfo));

                if (MessageType.TEXT.equals(messageInfo.getImMessage().getMsgType())) {
                    sendMessage(messageInfo, true);
                }
            }

            @Override
            public void onAvatarClick(int position) {//头像点击
                if (position < 0) return;
                if (position >= mChatFragment.chatLog().size()||mIsDialog) return;
                mChatFragment.hintSoftAndMoreFun();
                try {
                    showUserDialog(mChatFragment.chatLog().get(position).getFromUserId());
                } catch (Exception e) {
                }

            }

            @Override
            public void onShowGiftDialog() {//显示礼物弹窗
            }

            @Override
            public void onFollowUser() {
            }

            @Override
            public void enterRoom(String roomId) {
                if (!TextUtils.isEmpty(roomId)) {
//                    HnRoomEnterActivity.luncher(mActivity, roomId, false, "0", null);
                    HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_INVITE_MSG(),roomId, false, "0", null);
                }
            }

            @Override
            public void onSkillOrder(int position, int click, String orderId, boolean toDetail) {

            }

            @Override
            public void onCallVoice() {

            }

            @Override
            public void onRelationAccept(String intimacy_log_id, int position) {

            }

            @Override
            public void onRelationRefuse(String intimacy_log_id, int position) {

            }

            @Override
            public void onRelationSplitAccept(String intimacy_log_id, int position) {

            }

            @Override
            public void onRelationSplitRefuse(String intimacy_log_id, int position) {

            }
        });

    }


    private void showUserDialog(String userId) {
        /**
         * 用户信息
         */
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        OkGo.<HnUserMessageDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INDEX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserMessageDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnUserMessageDetailModel model, String response) {
                        if (getActivity()==null) return;
                        HnUserMsgDialog.newInstance(model.getD(), userId, mRoomId)
                                .setOnUserMsgClickListener((type, userName) -> {
                                    if (HnRoomUserMsgDialog.UserAtUser.equals(type)) {
                                        mChatFragment.setTextHint("@" + userName + "  ");
                                        mChatFragment.showSoft();
                                    }
                                }).show(getFragmentManager(), "userMessageDialog");
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (mActivity==null) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });

    }

    public void showSoftAndSelectTopMsg(){
        if (mChatFragment != null){
            mChatFragment.showSoftAndSelectTopMsg();
        }
    }


    public void hintSoftAndMoreFun(){
        if (mChatFragment != null){
            mChatFragment.hintSoftAndMoreFun();
        }
    }



    public void atUser(String userName){
        if (mChatFragment != null){
            mChatFragment.setTextHint("@" + userName + "  ");
            mChatFragment.showSoft();
        }
    }

    /**
     * 发送消息
     *
     * @param isResend 是否重发
     * @return
     */
    private void sendMessage(MessageInfo messageInfo, boolean isResend) {
        sendMessage(messageInfo, isResend, false);
    }

    private void sendMessage(MessageInfo messageInfo, boolean isResend, boolean useCoupon) {
        if (getActivity()==null) return;
        if (HnUserControl.getInstance().isImNotLogin()) {
            TtRoomJoinGroupUtil.getInstence().loginAndJoinRoom(mRoomId, true, null);
        }
        sendPublicChat(messageInfo.getContent(), messageInfo.getImMessage().isTop(), useCoupon, messageInfo);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity()==null|| mHomeBiz == null) return;
        if (mHomeBiz.PublicChatTop.equals(type)) {
            HnPublicChatTopModel model = (HnPublicChatTopModel) obj;
            mRoomBean = model.getD();
            setTopMessage();

        } else if (mHomeBiz.PublicChatHistory.equals(type)) {
            HnPublicChatHistoryModel model = (HnPublicChatHistoryModel) obj;
            if (model.getD() != null && model.getD().getList() != null && model.getD().getList().size() > 0) {
                //遍历取得的消息
                if (mChatFragment != null) mChatFragment.setRefreshComplete();
                if (mChatFragment == null || mChatFragment.chatLogAdapter() == null) return;
                mLogs.clear();
                for (HnPublicChatHistoryModel.DBean.ListBean item : model.getD().getList()) {
                    setData(item);
                }
                mChatFragment.chatLog().clear();
                mChatFragment.chatLog().addAll(mLogs);
                mChatFragment.chatLogAdapter().notifyDataSetChanged();
                setScrollToPosition(false, model.getD().getList().size());
                mLogs.clear();
            }
        } else if (mHomeBiz.PublicChatTopRank.equals(type)) {
            if (mChatFragment != null) mChatFragment.setSendEnabled(true);
            HnPublicMsgTopRankModel model = (HnPublicMsgTopRankModel) obj;
            if (model.getD() != null && mChatFragment != null) {
                boolean useCoupon = mChatFragment.isHeadlineCouponSelected();
                String confirmContent = useCoupon
                        ? getString(R.string.public_chat_send_top_coupon_hint,
                        model.getD().getExpected_rank())
                        : String.format(HnUiUtils.getString(R.string.public_chat_send_top_hint),
                        model.getD().getTop_msg_coin(), HnAppConfigUtil.getCoinName(),
                        model.getD().getExpected_rank());
                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {
                    }

                    @Override
                    public void rightClick() {
                        if (getActivity() == null || mChatFragment == null) {
                            return;
                        }
                        MessageInfo messageInfo = setSendTextMsgBean(response, true);
                        mChatFragment.addItemMsgUI(messageInfo);
                        sendMessage(messageInfo, false, useCoupon);
                    }
                })
                        .setCanceledOnOutside(false)
                        .setContent(confirmContent)
                        .showDialog();

            }
        }
    }

    private MessageInfo setSendTextMsgBean(String content, boolean isTop) {
        IMMessageImpl textMessage = MessageBuilder.initSendMessage(mRoomId, MessageType.GROUP);
        textMessage.setMsgType(MessageType.PUBLIC_CHAT_WORD);
        textMessage.setTop(isTop);
        textMessage.setContent(content);
        textMessage.setReadType(MessageType.READ_NORAML);
        textMessage.setToUser(new IMMessageImpl.UserBean("", "0", ""));
        IMMessageImpl.UserBean fromUser = new IMMessageImpl.UserBean(
                HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserId(),
                HnUserControl.getInstance().getUserName(), HnUserControl.getInstance().getUserNumber());
        fromUser.setUser_colorful_nickname(HnUserControl.getInstance().getUserColorfulNickname());
        textMessage.setFromUser(fromUser);

        MessageInfo messageInfo = new MessageInfo(textMessage);
        messageInfo.setType(HnConstants.EventBus.Send_Pub_Msg);
        return messageInfo;
    }


    private void setScrollToPosition(boolean isLoadMore, int newNum) {
        if (getActivity()==null || mChatFragment.chatLog() == null || mChatFragment == null) return;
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
     * 设置历史数据
     */
    private  ArrayList<IMessage> mLogs = new ArrayList<>();
    private synchronized void setData(HnPublicChatHistoryModel.DBean.ListBean msg) {
        try {

            if (msg == null || msg.getPublic_chat_extra() == null) return;
            HnPublicChatHistoryModel.DBean.ListBean.PublicChatExtraBean extra =
                    msg.getPublic_chat_extra();
            boolean isMidAutumnActivity = "mid_autumn".equals(extra.getActivity_code());
            if (!isMidAutumnActivity && extra.getFromUser() == null) return;

            MessageInfo info = new MessageInfo();
            IMMessageImpl imMessage = new IMMessageImpl();

            imMessage.setSessionId(mRoomId);
            imMessage.setSessionType(MessageType.GROUP);
            imMessage.setMessageId(msg.hashCode() + "");
            imMessage.setStatus(MessageType.SENDSUCCESS);

            IMMessageImpl.UserBean fromUser = extra.getFromUser();
            if (fromUser == null) {
                fromUser = new IMMessageImpl.UserBean("", "fragment_collect_boost", "");
            } else {
                fromUser.setUser_show_new(msg.getUser_show_new());
                if (fromUser.getUser_colorful_nickname() == null) {
                    fromUser.setUser_colorful_nickname(msg.getUser_colorful_nickname());
                }
            }
            imMessage.setFromUser(fromUser);
            imMessage.setToUser(extra.getToUser());
            imMessage.setGift(extra.getGift());

            imMessage.setTime(extra.getTime());
            imMessage.setReadType(MessageType.READ_NORAML);
            imMessage.setMsgType(isMidAutumnActivity
                    ? MessageType.FRAGMENT_COLLECT_BOOST : extra.getMsgType());
            String content = extra.getContent();
            if (isMidAutumnActivity && TextUtils.isEmpty(content)) {
                content = msg.getPublic_chat_content();
            }
            imMessage.setContent(content);

            imMessage.setRoom_name(extra.getRoom_name());
            imMessage.setRoom_id(extra.getRoom_id());

            if (isMidAutumnActivity
                    || !HnUserControl.getInstance().isMe(fromUser.getUser_id())) {
                imMessage.setDirect(MessageType.IN);
            } else {
                imMessage.setDirect(MessageType.OUT);
            }
            info.setImMessage(imMessage);
            mLogs.add(0, info);
        } catch (Exception e) {
        }

    }


    private void setTopMessage() {
        if (getActivity()==null) return;
        if (mRoomBean == null) {
            showTopMsg(false);
            return;
        }
        mRoomId = mRoomBean.getRoom_id();
        mTcChatRoomListener.joinGroup(mRoomId);

        mChatFragment.setNeedTopCoin(mRoomBean.getTop_msg_coin() + "");
        setTopMsg();
    }

    private void setTopMsg() {
        if (mRoomBean != null && mRoomBean.getTop_msg() != null
                && !TextUtils.isEmpty(mRoomBean.getTop_msg().getUser_id())
                && !"0".equals(mRoomBean.getTop_msg().getUser_id())) {
            showTopMsg(true);

        } else {
            showTopMsg(false);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity()==null|| mHomeBiz == null) return;
        if (mChatFragment != null) mChatFragment.setSendEnabled(true);
        if (mHomeBiz.PublicChatTop.equals(type)) {
            showTopMsg(false);
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    private void showTopMsg(boolean show) {

    }


    private void sendPublicChat(String msg, boolean topFlg, boolean useCoupon, MessageInfo info) {
        if (mChatFragment != null) mChatFragment.setSendEnabled(false);
        OkGo.<HnPublicChatSendModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PUBLICCHAT_SEND))
                .params("top_flg", topFlg ? "Y" : "N")
                .params("use_coupon", topFlg && useCoupon ? "Y" : "N")
                .params("content", msg)
                .isMultipart(true)
                .execute(new JsonCallback<HnPublicChatSendModel>() {
                    @Override
                    public void onRequestSuccess(HnPublicChatSendModel model, String response) {
                        if (getActivity()==null) return;
                        if (mChatFragment != null) mChatFragment.setSendEnabled(true);
                        info.getImMessage().setStatus(MessageType.SENDSUCCESS);
                        info.getImMessage().setMessageId(info.hashCode() + "");
                        if (model.getD() != null) {
                            if (!TextUtils.isEmpty(model.getD().getUser_coin()))
                                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                            if (0 != model.getD().getTime())
                                info.getImMessage().setTime(model.getD().getTime());
                            if (model.getD().getFromUser() != null) {
                                IMMessageImpl.UserBean fromUser = model.getD().getFromUser();
                                if (fromUser.getUser_colorful_nickname() == null) {
                                    IMMessageImpl.UserBean localFromUser = info.getImMessage().getFromUser();
                                    fromUser.setUser_colorful_nickname(localFromUser == null
                                            ? HnUserControl.getInstance().getUserColorfulNickname()
                                            : localFromUser.getUser_colorful_nickname());
                                }
                                info.getImMessage().setFromUser(fromUser);
                            }
                        }
                        sendMessageStatue(info, true);
                        if (model.getD().getIntervalSecond() > 0 && mChatFragment != null) {
                            mChatFragment.startCountDown(model.getD().getIntervalSecond());
                        }
                        if (topFlg && useCoupon && mChatFragment != null) {
                            mChatFragment.refreshHeadlineCoupons();
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity()==null) return;
                        if (mChatFragment != null) mChatFragment.setSendEnabled(true);
                        sendMessageStatue(info, false);
                        if (topFlg && useCoupon && mChatFragment != null) {
                            mChatFragment.refreshHeadlineCoupons();
                        }
                        HnToastUtils.showToastShort(msg);
                    }
                });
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

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        if (mTcChatRoomListener != null) mTcChatRoomListener.quitGroup(mRoomId);
        if (mTcChatRoomListener != null) mTcChatRoomListener.removeMsgListener();

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void topMsgUpdata(HnPublicChatTopModel.DBean.TopMsgBean bean) {
        if (bean != null) {
            if (mRoomBean == null) {
                mRoomBean = new HnPublicChatTopModel.DBean();
            }
            mRoomBean.setTop_msg(bean);
            setTopMsg();
        }

    }


    @Override
    public void onJoinGroupCallback(int code, String msg) {

    }


    @Override
    public void onReceiveMsg(int type, String content, V2TIMMessage timMessage) {
        try {
            if (mActivity==null) return;
            if (TextUtils.isEmpty(content)) return;
            if (mGson == null) mGson = new Gson();
            JSONObject jsonObject = new JSONObject(content);
            String msgType = jsonObject.getString("type");
            if (HnConstants.EventBus.Send_Pub_Msg.equals(msgType)) {//公聊消息
                IMMessageImpl msg = mGson.fromJson(jsonObject.getJSONObject("data").toString(), IMMessageImpl.class);
                if (msg == null || (MessageType.PUBLIC_CHAT_WORD.equals(msg.getMsgType()) && HnUserControl.getInstance().isMe(msg.getFromUser().getUser_id()))) {
                    return;
                }
                msg.setMessageId(msg.hashCode() + "");
                MessageInfo info = new MessageInfo(msg);
                info.setType(HnConstants.EventBus.Send_Pub_Msg);
                boolean b = !mChatFragment.canScrollVertically();
                mChatFragment.chatLog().add(info);

                while (mChatFragment.chatLog().size() > chatLogSize) {
                    mChatFragment.chatLog().remove(0);
                }
                mChatFragment.chatLogAdapter().notifyDataSetChanged();

                if (b) {
                    setScrollToPosition(false, 0);
                } else {
                    mChatFragment.showNewMsgNum();
                }


            } else if (HnConstants.RoomImMsg.FRAGMENT_COLLECT_BOOST.equals(msgType)) {
                HnFragmentCollectBoostMessage message = mGson.fromJson(content, HnFragmentCollectBoostMessage.class);
                HnFragmentCollectBoostMessage.DataBean data = message == null ? null : message.getData();
                if (message == null || data == null || !"hot_chat".equals(data.getChannel())) return;
                String event = data.getEvent();
                if (!"upcoming".equals(event) && !"active".equals(event)) return;
                String key = data.getBoostEventId() + ":" + data.getChannel();
                if (!handledFragmentBoostMessages.add(key)) return;
                appendFragmentCollectBoostMessage(message, data, key);
            } else if (HnConstants.RoomImMsg.Red_Envelope_Coming.equals(msgType)) {
                HnRoomImMsgEntity entity = mGson.fromJson(content, HnRoomImMsgEntity.class);
                if (LyRedpacketContents.Redpacket_Type_All.equals(entity.getData().getGet_type())) {
                    IMMessageImpl msg =new IMMessageImpl();
                    IMMessageImpl.UserBean user=new IMMessageImpl.UserBean();
                    user.setUser_id(entity.getData().getFuser().getUser_id());
                    user.setUser_number(entity.getData().getFuser().getUser_number());
                    user.setUser_nickname(entity.getData().getFuser().getUser_nickname());
                    user.setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
                    user.setUser_avatar(entity.getData().getFuser().getUser_avatar());
                    user.setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                    user.setUser_show_new(entity.getData().getFuser().getUser_show_new());
                    user.setUser_rich_level(entity.getData().getFuser().getUser_rich_level());
                    user.setUser_charm_level(entity.getData().getFuser().getUser_charm_level());
                    user.setUser_gender(entity.getData().getFuser().getUser_gender());
                    user.setUser_nobility_source(entity.getData().getFuser().getUser_nobility_source());
                    user.setUser_title_source(entity.getData().getFuser().getUser_title_source());
                    msg.setFromUser(user);

                    IMMessageImpl.UserBean toUser=new IMMessageImpl.UserBean();
                    toUser.setUser_id("0");
                    toUser.setUser_nickname("");
                    toUser.setUser_avatar("");
                    msg.setToUser(toUser);

                    msg.setRoom_id(entity.getData().getRoom_id());
                    msg.setRoom_name(entity.getData().getRoom_name());
                    msg.setContent("在【"+entity.getData().getRoom_name()+"】发了一个全局红包 将在3分钟后开抢");
                    msg.setReadType(MessageType.READ_NORAML);
                    msg.setMsgType(MessageType.PUBLIC_CHAT_REDPACKET);
                    msg.setTime(System.currentTimeMillis()/1000);
                    msg.setMessageId(msg.hashCode() + "");
                    MessageInfo info = new MessageInfo(msg);
                    info.setType(HnConstants.EventBus.Send_Pub_Msg);
                    boolean b = !mChatFragment.canScrollVertically();
                    mChatFragment.chatLog().add(info);

                    while (mChatFragment.chatLog().size() > chatLogSize) {
                        mChatFragment.chatLog().remove(0);
                    }
                    mChatFragment.chatLogAdapter().notifyDataSetChanged();

                    if (b) {
                        setScrollToPosition(false, 0);
                    } else {
                        mChatFragment.showNewMsgNum();
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    private void appendFragmentCollectBoostMessage(HnFragmentCollectBoostMessage message,
                                                    HnFragmentCollectBoostMessage.DataBean data,
                                                    String messageId) {
        if (mChatFragment == null) return;
        String displayContent = TextUtils.isEmpty(data.getContent()) ? message.getMsg() : data.getContent();
        if (TextUtils.isEmpty(displayContent)) return;

        IMMessageImpl msg = new IMMessageImpl();
        msg.setSessionId(mRoomId);
        msg.setSessionType(MessageType.GROUP);
        msg.setMessageId(messageId);
        msg.setStatus(MessageType.SENDSUCCESS);
        msg.setDirect(MessageType.IN);
        msg.setReadType(MessageType.READ_NORAML);
        msg.setMsgType(MessageType.FRAGMENT_COLLECT_BOOST);
        msg.setContent(displayContent);
        msg.setRoom_id(String.valueOf(data.getRoomId()));
        // ChatUI stores message times as Unix seconds, matching the IM payload.
        msg.setTime(message.getTime() > 0L ? message.getTime() : System.currentTimeMillis() / 1000L);

        IMMessageImpl.UserBean fromUser = new IMMessageImpl.UserBean("", "fragment_collect_boost", "");
        msg.setFromUser(fromUser);
        msg.setToUser(new IMMessageImpl.UserBean("", "0", ""));

        MessageInfo info = new MessageInfo(msg);
        info.setType(HnConstants.EventBus.Send_Pub_Msg);
        boolean shouldScroll = !mChatFragment.canScrollVertically();
        mChatFragment.chatLog().add(info);
        while (mChatFragment.chatLog().size() > chatLogSize) {
            mChatFragment.chatLog().remove(0);
        }
        mChatFragment.chatLogAdapter().notifyDataSetChanged();
        if (shouldScroll) {
            setScrollToPosition(false, 0);
        } else {
            mChatFragment.showNewMsgNum();
        }
    }


    @Override
    public void onGroupDelete(String roomId) {

    }


}
