package com.yuyin.live.biz;

import android.app.Activity;
import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnFollowMsgModel;
import com.reslibrarytwo.model.HnMessageListDataModel;
import com.reslibrarytwo.model.HnMessageRoomModel;
import com.reslibrarytwo.model.HnMessageUnredModel;
import com.reslibrarytwo.model.HnMusicLeaderDetailModel;
import com.reslibrarytwo.model.HnSystemMessageModel;
import com.reslibrarytwo.model.HnSystemNotifyModel;
import com.reslibrarytwo.model.HnUserListModel;

/**
 * 首页接口类
 */

public class HnMessageBiz {

    public final String Message_List = "Message_List";//消息列表
    public final String Message_List_Stranger = "Message_List_Stranger";//消息列表
    public final String Message_One_Key_Read_Stranger = "Message_One_Key_Read_Stranger";//一键已读
    public final String Message_Unread = "Message_Unread";//消息列表
    public final String Message_RemoveList = "Message_RemoveList";//删除列表
    public final String MessageSystem = "MessageSystem";//系统消息和系统公告
    public final String MessageFollow = "MessageFollow";//关注消息
    public final String MessageRecomedRoom = "MessageRecomedRoom";
    public final String MessageAcceptOrganization = "MessageAcceptOrganization";
    public final String MessageRejectOrganization = "MessageRejectOrganization";
    public final String MessageTop = "MessageTop";//消息置顶
    public final String MessageClearUnreadNum = "MessageClearUnreadNum";//消息置顶

    public final String MessageMusicLeaderDetail = "MessageMusicLeaderDetail";
    private Activity context;
    private BaseRequestStateListener listener;

    public HnMessageBiz(Activity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取消息
     */
    public void getMessageList() {
        OkGo.<HnMessageListDataModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_LIST))
                .params("page", "1")
                .params("pagesize", "200")
                .params("top_message", "1")
                .params("hide_stranger", "1")
                .isMultipart(true)
                .execute(new JsonCallback<HnMessageListDataModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageListDataModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Message_List, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Message_List, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取陌生人消息
     */
    public void getStrangerMessageList(int page) {
        OkGo.<HnMessageListDataModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_LIST_STRANGER))
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnMessageListDataModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageListDataModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Message_List_Stranger, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Message_List_Stranger, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 一键已读陌生人消息
     */
    public void oneKeyReadStrangerMessage() {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_ONE_KEY_READ_STRANGER))
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Message_One_Key_Read_Stranger, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Message_One_Key_Read_Stranger, errCode, msg);
                        }
                    }
                });
    }


    public void getStrangerMessageTop(BaseRequestStateListener ll) {
        OkGo.<HnMessageListDataModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_LIST_STRANGER))
                .params("page", "1")
                .params("pagesize", "1")
                .isMultipart(true)
                .execute(new JsonCallback<HnMessageListDataModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageListDataModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }

    public void getMessageUnderNum() {
        OkGo.<HnMessageUnredModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_INDEX))
                .execute(new JsonCallback<HnMessageUnredModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageUnredModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Message_Unread, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Message_Unread, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 删除消息
     */
    public void removeMessage(String userId, int pos) {
        if (-1 == pos && listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_REMOVEDIALOG))
                .params("to_user_id", userId)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Message_RemoveList, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Message_RemoveList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 系统消息和公告
     */
    public void getSystemNotify(int page) {
        OkGo.<HnSystemNotifyModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_SYSTEMNOTIFY))
                .params("page", page + "")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnSystemNotifyModel>() {
                    @Override
                    public void onRequestSuccess(HnSystemNotifyModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageSystem, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageSystem, errCode, msg);
                        }
                    }
                });
    }

    public void getSystemMessage(int page) {
        OkGo.<HnSystemMessageModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_SYSTEM))
                .params("page", page + "")
                .params("pagesize", "20")
                .params("show_list_flg", "Y")
                .isMultipart(true)
                .execute(new JsonCallback<HnSystemMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnSystemMessageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageSystem, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageSystem, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 关注消息
     */
    public void getFollowMessage(int page) {
        OkGo.<HnFollowMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_NOTIFICATION))
                .params("page", page + "")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnFollowMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnFollowMsgModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageFollow, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageFollow, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 接受公会要求
     */
    public void acceptOrganization(String system_message_id, int pos) {
        OkGo.<HnFollowMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_ACCEPTORGANIZATION))
                .params("system_message_id", system_message_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnFollowMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnFollowMsgModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageAcceptOrganization, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageAcceptOrganization, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 接受公会要求
     */
    public void rejectOrganization(String system_message_id, int pos) {
        OkGo.<HnFollowMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_REJECTORGANIZATION))
                .params("system_message_id", system_message_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnFollowMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnFollowMsgModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageRejectOrganization, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageRejectOrganization, errCode, msg);
                        }
                    }
                });
    }

    public void getMusicLeaderDetail(String id) {
        OkGo.<HnMusicLeaderDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSIC_LEADERDETAIL))
                .params("music_question_id", id)
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicLeaderDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicLeaderDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageMusicLeaderDetail, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageMusicLeaderDetail, errCode, msg);
                        }
                    }
                });
    }

    public void getMessageRoom() {
        OkGo.<HnMessageRoomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETMSGPAGEROOM))
                .execute(new JsonCallback<HnMessageRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageRecomedRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageRecomedRoom, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 设置聊天置顶
     *
     * @param isTop true：设置置顶  false：取消置顶
     */
    public void setMessageTop(String toUserId, boolean isTop) {
        OkGo.<HnMessageRoomModel>post(NetConstant.setHttpUrl(HnUrl.V3_MESSAGE_TOP))
                .params("to_user_id", toUserId)
                .params("top_flg", isTop ? "Y" : "N")
                .isMultipart(true)
                .execute(new JsonCallback<HnMessageRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageTop, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageTop, errCode, msg);
                        }
                    }
                });
    }

    public void clearStrangerUnreadNum(String toUserId) {
        OkGo.<HnMessageRoomModel>post(NetConstant.setHttpUrl(HnUrl.CLEAR_STRANGER_UNREAD_NUM))
                .params("to_user_id", toUserId)
                .isMultipart(true)
                .execute(new JsonCallback<HnMessageRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MessageClearUnreadNum, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MessageClearUnreadNum, errCode, msg);
                        }
                    }
                });
    }
    public void clearStrangerUnreadNum(String toUserId,BaseRequestStateListener ll) {
        OkGo.<HnMessageRoomModel>post(NetConstant.setHttpUrl(HnUrl.CLEAR_STRANGER_UNREAD_NUM))
                .params("to_user_id", toUserId)
                .isMultipart(true)
                .execute(new JsonCallback<HnMessageRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnMessageRoomModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }


    public void clearAllUnreadNum(BaseRequestStateListener ll) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.CLEAR_STRANGER_UNREAD_NUM_ALL))
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }

}
