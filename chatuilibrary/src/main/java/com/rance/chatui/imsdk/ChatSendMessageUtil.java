package com.rance.chatui.imsdk;

import android.text.TextUtils;

import com.google.gson.Gson;
import com.hn.library.im.HnImInit;
import com.hn.library.im.OfflineMessageBean;
import com.hn.library.im.OfflineMessageContainerBean;
import com.hn.library.base.BaseParseModel;
import com.hn.library.control.HnUserControl;
import com.hn.library.im.TCLoginMgr;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.reslibrarytwo.model.HnLoginModel;
import com.tencent.imsdk.v2.V2TIMCustomElem;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.imsdk.v2.V2TIMOfflinePushInfo;
import com.tencent.imsdk.v2.V2TIMSendCallback;

import org.greenrobot.eventbus.EventBus;

/**
 */

public class ChatSendMessageUtil {
    private static ChatSendMessageUtil instence;
    private Gson mGson;
    public static ChatSendMessageUtil getInstence() {
        if (instence == null) {
            synchronized (ChatSendMessageUtil.class) {
                if (instence == null) {
                    instence = new ChatSendMessageUtil();
                }
            }
        }
        return instence;
    }

    public void sendP2PMessage(String userId, final MessageInfo messageInfo, boolean offline, final OnMessageSendListener listener) {
        if(TextUtils.isEmpty(userId)|| HnUserControl.getInstance().isMe(userId)){
            if(listener!=null)listener.onFailure(-1,"",null,messageInfo,false);
            return;
        }
        if (!ensureImSdkReady(listener, messageInfo)) {
            return;
        }


        if (mGson == null) mGson = new Gson();

        String json = mGson.toJson(messageInfo);
        V2TIMMessage msg = V2TIMManager.getMessageManager().createCustomMessage(json.getBytes());


        // 设置当前消息的离线推送配置
        OfflineMessageContainerBean containerBean = new OfflineMessageContainerBean();
        OfflineMessageBean entity = new OfflineMessageBean();
        entity.content = messageInfo.getContent();
        entity.sender = messageInfo.getFromUserId();
        entity.nickname =messageInfo.getImMessage().getFromUser().getUser_nickname();
        entity.faceUrl = messageInfo.getImMessage().getFromUser().getUser_avatar();
        switch (messageInfo.getImMessage().getMsgType()) {
            case MessageType.AUDIO:
                entity.setContent("给您发送了一段语音");
                break;
            case MessageType.GIFT:
                entity.setContent("给您送了一个礼物");
                break;
            case MessageType.IMAGE:
                entity.setContent("给您发送了一张图片");
                break;
            case MessageType.VIDEO:
                entity.setContent("给您发送了一段视频");
                break;
            case MessageType.PRI_REDPACKET:
                entity.setContent("给您发送了一个红包");
                break;
            case MessageType.ROOMINVITE:
                entity.setContent("邀请您进入房间");
                break;
            default:
                entity.setContent(messageInfo.getContent());
                break;
        }
        containerBean.entity = entity;
        V2TIMOfflinePushInfo v2TIMOfflinePushInfo = new V2TIMOfflinePushInfo();
        v2TIMOfflinePushInfo.setExt(new Gson().toJson(containerBean).getBytes());
// OPPO必须设置ChannelID才可以收到推送消息，这个channelID需要和控制台一致
//        v2TIMOfflinePushInfo.setAndroidOPPOChannelID("tuikit");



        V2TIMManager.getMessageManager().sendMessage(msg,userId, null, V2TIMMessage.V2TIM_PRIORITY_NORMAL, false, v2TIMOfflinePushInfo,new V2TIMSendCallback<V2TIMMessage>() {
            @Override
            public void onProgress(int i) {

            }//发送消息回调

            @Override
            public void onSuccess(V2TIMMessage v2TIMMessage) {
                String mIsStranger="";
                try {
                    V2TIMCustomElem element =  v2TIMMessage.getCustomElem();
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

                if(listener!=null)listener.onSuccess(messageInfo,msg,mIsStranger);

            }

            @Override
            public void onError(int code, String desc) {//发送消息失败
                //错误码 code 和错误描述 desc，可用于定位请求失败原因
                if (code == HnServiceErrorUtil.PRIVATE_MESSAGE_ERROR_SHOW_SUCCESS) {
                    if(listener!=null)listener.onSuccess(messageInfo,msg,"");
                } else if (code == HnServiceErrorUtil.PRIVATE_MESSAGE_ERROR_SHOW_FORBIDDEN) {
                    HnWriteLogSDCard.writeLog("TIMManager", "发送消息失败 --> mTIMConversation onError：code=" + code + ",desc" + desc);
                    if(listener!=null)listener.onFailure(code,desc,msg,messageInfo,true);
                } else {
                    HnWriteLogSDCard.writeLog("TIMManager", "发送消息失败 --> mTIMConversation onError：code=" + code + ",desc" + desc);
                    if(listener!=null)listener.onFailure(code,desc,msg,messageInfo,false);
                }


                switch (code) {
                    case HnServiceErrorUtil.PRIVATE_MESSAGE_ERROR_SHOW_SUCCESS:
                        break;
                    case 6013:
                        HnImInit.ensureStarted(HnUiUtils.getContext());
                        break;
                    case 6206:
                    case 70001:
                    case 70052:
                    case 20002:
                    case 6226:
                    case 6014:
                    case 6004:
                        HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                            @Override
                            public void onSuccess(String uid, HnLoginModel model, String response) {
                                TCLoginMgr.getInstance().checkCacheAndLogin();
                            }

                            @Override
                            public void onError(int errCode, String msg) {

                            }
                        });

                        break;
                    case HnServiceErrorUtil.NEED_TO_REAL_NAME:
                        EventBus.getDefault().post(new BaseParseModel(BaseParseModel.TYPE_REAL_NAME, desc));
                        break;
                    case HnServiceErrorUtil.SEND_PRI_MSG_FORBID:
                    case HnServiceErrorUtil.SEND_PRI_MSG_IN_OTHER_BLACK:
                    case HnServiceErrorUtil.SEND_PRI_MSG_USER_NOT_EXIT:
                    default:
                        if ("Sdk_Not_Login".equals(desc)) {
                            HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                                @Override
                                public void onSuccess(String uid, HnLoginModel model, String response) {
                                    TCLoginMgr.getInstance().checkCacheAndLogin();
                                }

                                @Override
                                public void onError(int errCode, String msg) {

                                }
                            });
                        }
                        break;
                }

            }


        });
    }

    public void sendGroupMessage(String groupId, Object obj, final OnMessageSendListener listener){
        if (!ensureImSdkReady(listener, null)) {
            return;
        }
        if(mGson==null)mGson=new Gson();
        //构造一条消息
        //向 TIMMessage 中添加自定义内容
        String json = mGson.toJson(obj);
        V2TIMMessage msg = V2TIMManager.getMessageManager().createCustomMessage(json.getBytes());

        HnWriteLogSDCard.writeLog("玩柚房推送消息",json);
        V2TIMManager.getMessageManager().sendMessage(msg,null, groupId, V2TIMMessage.V2TIM_PRIORITY_NORMAL, false, null, new V2TIMSendCallback<V2TIMMessage>() {
            @Override
            public void onProgress(int i) {

            }//发送消息回调

            @Override
            public void onSuccess(V2TIMMessage v2TIMMessage) {
                if(listener!=null)listener.onSuccess(null,v2TIMMessage,"");
                HnWriteLogSDCard.writeLog("玩柚房sendGroupMsg","matchImMessage---发送消息成功");

            }

            @Override
            public void onError(int code, String desc) {//发送消息失败
                if (code == 6013) {
                    HnImInit.ensureStarted(HnUiUtils.getContext());
                } else if (code == 6206 || code == 70001 || code == 70052 || code == 20002 || code == 6226 || code == 6014 || code == 6004||"Sdk_Not_Login".equals(desc)) {
                    HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                        @Override
                        public void onSuccess(String uid, HnLoginModel model, String response) {
                            TCLoginMgr.getInstance().checkCacheAndLogin();
                        }

                        @Override
                        public void onError(int errCode, String msg) {

                        }
                    });
                }
                if(listener!=null)listener.onFailure(code,desc,msg,null,false);
            }

        });
    }
    public void sendGroupMessage(String groupId, String str, final OnMessageSendListener listener){
        //构造一条消息
        if(TextUtils.isEmpty(groupId)){
            if(listener!=null)listener.onFailure(-1,"",null,null,false);

            return;
        }
        if (!ensureImSdkReady(listener, null)) {
            return;
        }
        V2TIMMessage msg = V2TIMManager.getMessageManager().createCustomMessage(str.getBytes());
//        HnWriteLogSDCard.writeLog("玩柚房推送消息",str);
        V2TIMManager.getMessageManager().sendMessage(msg,null, groupId, V2TIMMessage.V2TIM_PRIORITY_NORMAL, false, null, new V2TIMSendCallback<V2TIMMessage>() {
            @Override
            public void onProgress(int i) {

            }//发送消息回调

            @Override
            public void onSuccess(V2TIMMessage v2TIMMessage) {
                if(listener!=null)listener.onSuccess(null,msg,"");
                HnWriteLogSDCard.writeLog("玩柚房sendGroupMsg","matchImMessage---发送消息成功");

            }

            @Override
            public void onError(int code, String desc) {//发送消息失败
                if (code == 6013) {
                    HnImInit.ensureStarted(HnUiUtils.getContext());
                } else if (code == 6206 || code == 70001 || code == 70052 || code == 20002 || code == 6226 || code == 6014 || code == 6004||"Sdk_Not_Login".equals(desc)) {
                    HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                        @Override
                        public void onSuccess(String uid, HnLoginModel model, String response) {
                            TCLoginMgr.getInstance().checkCacheAndLogin();
                        }

                        @Override
                        public void onError(int errCode, String msg) {

                        }
                    });
                }
                if(listener!=null)listener.onFailure(code,desc,msg,null,false);
                HnWriteLogSDCard.writeLog("玩柚房sendGroupMsg", "matchImMessage---发送消息失败code："+code+"---desc："+desc);

            }

        });
    }
    private boolean ensureImSdkReady(OnMessageSendListener listener, MessageInfo messageInfo) {
        if (HnImInit.ensureStarted(HnUiUtils.getContext())) {
            return true;
        }
        if (listener != null) {
            listener.onFailure(HnImInit.ERROR_CODE_SDK_NOT_INIT, HnImInit.getSdkUnavailableMessage(), null, messageInfo, false);
        }
        return false;
    }

    public interface OnMessageSendListener {
        void onSuccess(MessageInfo messageInfo, V2TIMMessage msg,String isStranger);

        void onFailure(int code, String desc, V2TIMMessage msg,MessageInfo messageInfo,boolean forbid);
    }


    public void sendPrivateMessageSuccess(MessageInfo messageInfo,long time,String userId){
        if(messageInfo==null)return;
        messageInfo.getImMessage().setStatus(MessageType.SENDSUCCESS);
        messageInfo.getImMessage().setTime(time);

//        ChatSendMsgSuccessEvent mSendMsg = new ChatSendMsgSuccessEvent(messageInfo.getImMessage().getToUser().getUser_avatar(),
//                messageInfo.getImMessage().getToUser().getUser_nickname(), messageInfo.getImMessage().getTime(),
//                messageInfo.getContent(), userId);
//        if (ChatMessageType.VIDEO.equals(messageInfo.getImMessage().getMsgType())) {
//            mSendMsg.setContent(TxUiUtils.getString(R.string.chat_send_video));
//        } else if (ChatMessageType.IMAGE.equals(messageInfo.getImMessage().getMsgType())) {
//            mSendMsg.setContent(TxUiUtils.getString(R.string.chat_send_image));
//        } else if (ChatMessageType.AUDIO.equals(messageInfo.getImMessage().getMsgType())) {
//            mSendMsg.setContent(TxUiUtils.getString(R.string.chat_send_voice));
//        } else if (ChatMessageType.EXPRESSION.equals(messageInfo.getImMessage().getMsgType())) {
//            mSendMsg.setContent(TxUiUtils.getString(R.string.chat_send_expression));
//        }  else if (ChatMessageType.POSTS.equals(messageInfo.getImMessage().getMsgType())) {
//            mSendMsg.setContent(TxUiUtils.getString(R.string.chat_send_community));
//        } else if (ChatMessageType.GIFT.equals(messageInfo.getImMessage().getMsgType())) {
//            mSendMsg.setContent(String.format(TxUiUtils.getString(R.string.chat_send_gift), messageInfo.getImMessage().getGift().getGiftNum(), messageInfo.getImMessage().getGift().getGiftName()));
//        }
//        EventBus.getDefault().post(mSendMsg);
//        if (ChatMessageType.POSTS.equals(messageInfo.getImMessage().getMsgType())) {
//            EventBus.getDefault().post(messageInfo);
//        }
    }

}
