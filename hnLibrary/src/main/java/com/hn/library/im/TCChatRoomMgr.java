package com.hn.library.im;

import android.text.TextUtils;
import android.util.Log;


import com.hn.library.HnBaseApplication;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.tencent.imsdk.v2.V2TIMAdvancedMsgListener;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMCustomElem;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMMessage;

import java.util.Arrays;

/**
 */
public class TCChatRoomMgr extends V2TIMAdvancedMsgListener {

    public static final String TAG = TCChatRoomMgr.class.getSimpleName();
    private TCChatRoomListener mTCChatRoomListener;

    private TCChatRoomMgr() {
    }


    public static TCChatRoomMgr getInstance() {
        /*if (TextUtils.isEmpty(TIMManager.getInstance().getLoginUser())) {
            TCLoginMgr.getInstance().checkCacheAndLogin();
        }*/
        return new TCChatRoomMgr();
    }

    /**
     * IMSDK消息回调接口
     * @return 默认情况下所有消息监听器都将按添加顺序被回调一次
     * 除非用户在OnNewMessages回调中返回true
     * 此时将不再继续回调下一个消息监听器，此处默认返回false
     */


    private String[] lastMsgId = new String[5];

    @Override
    public void onRecvNewMessage(V2TIMMessage msg) {
        super.onRecvNewMessage(msg);
        //消息去重
        String msgID = msg.getMsgID();
        for (String s : lastMsgId) {
            if (msgID.equals(s)) {
                return;
            }
        }
        System.arraycopy(lastMsgId, 1, lastMsgId, 0, lastMsgId.length - 1);
        lastMsgId[lastMsgId.length - 1] = msgID;
        // 解析出 groupID 和 userID
//        String groupID = msg.getGroupID();
//        String userID = msg.getUserID();
        // 判断当前是单聊还是群聊：
        // 如果 groupID 不为空，表示此消息为群聊；如果 userID 不为空，表示此消息为单聊

        // 解析出 msg 中的自定义消息


        if (msg.getElemType() == V2TIMMessage.V2TIM_ELEM_TYPE_CUSTOM) {
            V2TIMCustomElem customElem = msg.getCustomElem();
//            String data = new String(customElem.getData());
            if (null != mTCChatRoomListener) {
                mTCChatRoomListener.onReceiveMsg(0, new String(customElem.getData()), msg);

            }

//            HnWriteLogSDCard.writeLog("消息推送分类","消息推送分类:groupID="+groupID+"-----userID="+userID+"-------msg="+new String(customElem.getData()));

        }


    }

    /**
     * 注入消息回调监听类
     * 需要实现并注入TCChatRoomListener才能获取相应消息回调
     *
     * @param listener
     */
    public void setMessageListener(TCChatRoomListener listener) {
        mTCChatRoomListener = listener;
        if (!HnImInit.ensureStarted(HnBaseApplication.getContext())) {
            return;
        }
        V2TIMManager.getMessageManager().addAdvancedMsgListener(this);

    }


    /**
     * 退出房间
     */
    public void removeMsgListener() {
        mTCChatRoomListener = null;
        if (!HnImInit.isSdkAvailable()) {
            return;
        }
        V2TIMManager.getMessageManager().removeAdvancedMsgListener(this);
    }

    public TCChatRoomListener getTCChatRoomListener() {
        return mTCChatRoomListener;
    }



    /**
     * 消息循环监听类
     */
    public interface TCChatRoomListener {

        /**
         * 加入群组回调
         *
         * @param code 错误码，成功时返回0，失败时返回相应错误码
         * @param msg  返回信息，成功时返回群组Id，失败时返回相应错误信息
         */
        void onJoinGroupCallback(int code, String msg);



        /**
         * 接受消息监听接口
         * 文本消息回调
         *
         * @param type    消息类型
         * @param content 内容
         */
        void onReceiveMsg(int type, String content, V2TIMMessage timMessage);


        /**
         * 群组删除回调，在主播群组解散时被调用
         */
        void onGroupDelete(String roomId);
    }


    /**
     * 退出群组
     *
     * @param roomId
     */
    public void quitGroup(final String roomId) {
        if (!HnImInit.ensureStarted(HnBaseApplication.getContext())) {
            return;
        }
        V2TIMManager.getInstance().quitGroup(roomId, new V2TIMCallback() {
            @Override
            public void onError(int i, String s) {
                HnWriteLogSDCard.writeLog("退出群组Error", "roomId=" + roomId + ",code=" + i + ",msg=" + s, null);
            }

            @Override
            public void onSuccess() {
                HnWriteLogSDCard.writeLog("退出群组Success", "roomId=" + roomId, null);

            }
        });
    }

    /**
     * 加入群组
     *
     * @param roomId
     */
    public void joinGroup(final String roomId) {
        if (TextUtils.isEmpty(roomId)) return;
        if (!HnImInit.ensureStarted(HnBaseApplication.getContext())) {
            if (null != mTCChatRoomListener) {
                mTCChatRoomListener.onJoinGroupCallback(HnImInit.ERROR_CODE_SDK_NOT_INIT, HnImInit.getSdkUnavailableMessage());
            }
            return;
        }
        V2TIMManager.getInstance().joinGroup(roomId, "", new V2TIMCallback() {
            @Override
            public void onError(int i, String s) {
                Log.e("------onerror",i+" "+s);
                if (6014 == i) {
                    HnUserControl.getInstance().checkImLoginIn();
                } else if (10013 != i) {
                    HnToastUtils.showToastShort("房间服务加入失败，将无法获取最新消息，请重新进入房间");
                }
                if (null != mTCChatRoomListener)
                    mTCChatRoomListener.onJoinGroupCallback(i, s);
                HnWriteLogSDCard.writeLog("加入群组Error", "roomId=" + roomId + ",code=" + i + ",msg=" + s, null);
            }

            @Override
            public void onSuccess() {
                Log.e("------onSuccess","");
                //加入群组成功后，发送加入消息
                if (null != mTCChatRoomListener) {
                    mTCChatRoomListener.onJoinGroupCallback(0, roomId);
                }
                HnWriteLogSDCard.writeLog("加入群组Success", "roomId=" + roomId, null);
            }
        });
    }


}
