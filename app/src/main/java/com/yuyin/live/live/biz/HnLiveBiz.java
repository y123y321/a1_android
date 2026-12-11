package com.yuyin.live.live.biz;

import android.app.Activity;
import android.text.TextUtils;

import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnPrefUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnRoomExitModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.live.bean.HnLiveRoomEndModel;
import com.yuyin.live.live.bean.HnLiveRoomNotifyFansModel;
import com.yuyin.live.live.bean.HnLiveRoomSetModel;
import com.yuyin.live.live.bean.HnLiveRoomStartModel;
import com.yuyin.live.room.model.HnAcceptPkInviteModel;

/**
 * 首页接口类
 */

public class HnLiveBiz {

    public final String LiveRoomMessage = "LiveRoomMessage";//房间设置的信息
    public final String LiveRoomSetNotice = "LiveRoomSetNotice";//房间设置话题
    public final String LiveRoomGotoHostSeat = "LiveRoomGotoHostSeat";//直播房主播上麦
    public final String LiveRoomStart = "LiveRoomStart";//开始直播
    public final String LiveRoomEnd = "LiveRoomEnd";//结束直播
    public final String LiveRoomSetTopic = "LiveRoomSetTopic";//设置直播间话题
    public final String LiveRoomSetBg = "LiveRoomSetBg";//设置直播间背景
    public final String LiveRoomNotifyFans = "LiveRoomNotifyFans";//直播间通知粉丝
    public final String LiveRoomLeaveRoom = "LiveRoomLeaveRoom";//退出直播间
    public final String RoomPKInfo = "RoomPKInfo";//房间PK信息
    public final String RoomSendSuspendNotify = "RoomSendSuspendNotify";

    public static String LIVE_ROOM_SET_NORMAL = "normal";//普通房
    public static String LIVE_ROOM_SET_LIVE = "live";//直播间

    private BaseRequestStateListener listener;

    public HnLiveBiz(Activity context) {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取房间设置的信息
     */
    public void getRoomSetMessage(String room_id,String category) {
        HnHashMap param = new HnHashMap();
        if (!TextUtils.isEmpty(room_id)){
            param.put("room_id", room_id);
        }
        param.put("category", category);
        param.put("room_background", "Y");
        OkGo.<HnLiveRoomSetModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SET))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomSetModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomSetModel model, String response) {
                        if (model != null){
                            String s = new Gson().toJson(model);
                            HnPrefUtils.setString(HnConstants.Setting.CACHE_LIVE_ROOM_START,s);
                        }
                        if (listener != null) {
                            listener.requestSuccess(LiveRoomMessage, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoomMessage, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 设置房间话题
     */
    public void setRoomNotice(String room_id, String notice_word) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
//        param.put("notice_title", notice_title);
        param.put("notice_word", notice_word);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETNOTICE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LiveRoomSetNotice, model.getM(), model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoomSetNotice, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 房主默认上主持位
     */
    public void setGoToHostSeat(String room_id,BaseRequestStateListener l) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ENTER_HOSTSEAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (l != null) {
                            l.requestSuccess(LiveRoomGotoHostSeat, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (l != null) {
                            l.requestFail(LiveRoomGotoHostSeat, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 开始直播
     */
    public void startLive(String room_name,String room_cover,String room_background,String room_live_category_id,String room_notice_word){
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("room_name",room_name);
        map.put("room_cover",room_cover);
        map.put("room_background",room_background);
        map.put("room_live_category_id",room_live_category_id);
        map.put("room_notice_word",room_notice_word);
        OkGo.<HnLiveRoomStartModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_START))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomStartModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomStartModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LiveRoomStart, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoomStart, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 结束直播
     */
    public void endLive(){
        OkGo.<HnLiveRoomEndModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_END))
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomEndModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomEndModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LiveRoomEnd, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoomEnd, code,msg);
                        }
                    }
                });
    }

    public void endLive(BaseRequestStateListener l){
        OkGo.<HnLiveRoomEndModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_END))
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomEndModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomEndModel model, String response) {
                        if (l != null) {
                            l.requestSuccess(LiveRoomEnd, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (l != null) {
                            l.requestFail(LiveRoomEnd, code,msg);
                        }
                    }
                });
    }

    /**
     * 设置直播间话题
     */
    public void setLiveRoomTopic(String room_id,String notice_word,BaseRequestStateListener stateListener) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
//        param.put("notice_title", notice_title);
        param.put("notice_word", notice_word);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETNOTICE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (stateListener != null) {
                            stateListener.requestSuccess(LiveRoomSetTopic, model.getM(), model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (stateListener != null) {
                            stateListener.requestFail(LiveRoomSetTopic, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 设置房间背景
     */
    public void setLiveRoomBg(String room_id,String room_background,BaseRequestStateListener l){
        HnHashMap param = new HnHashMap();
        param.put("room_id",room_id);
        param.put("room_background",room_background);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETTING_BG))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (l != null){
                            l.requestSuccess(LiveRoomSetBg,response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (l != null){
                            l.requestFail(LiveRoomSetBg,code,msg);
                        }
                    }
                });
    }

    /**
     * 通知粉丝
     */
    public void notifyFans(String roomId,BaseRequestStateListener l){
        HnHashMap param = new HnHashMap();
        param.put("room_id",roomId);
        OkGo.<HnLiveRoomNotifyFansModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_NOTIFY_FANS))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomNotifyFansModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomNotifyFansModel model, String response) {
                        if (l != null){
                            l.requestSuccess(LiveRoomNotifyFans,response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (l != null){
                            l.requestFail(LiveRoomNotifyFans,code,msg);
                        }
                    }
                });
    }

    /**
     * 退出直播间
     */
    public void leaveRoom(String room_id) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        OkGo.<HnRoomExitModel>post(NetConstant.setHttpUrl(TextUtils.isEmpty(room_id)?HnUrl.USER_PROFILE_LEAVEROOM: HnUrl.LIVE_ROOM_LEAVEROOM))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomExitModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomExitModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LiveRoomLeaveRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoomLeaveRoom, errCode, msg);
                        }
                    }
                });
    }

    public void exitMusicGameRoom(String id) {
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_EXITGAMEROOM))
//                .params("game_id",id)
//                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess("MusicExitGameRoom", "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail("MusicExitGameRoom", errCode, msg);
                        }
                    }
                });
    }

    //------------------------------------ PK ----------------------------------
    public void getRoomPKInfo(String room_id){
        OkGo.<HnAcceptPkInviteModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_INFO))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnAcceptPkInviteModel>() {
                    @Override
                    public void onRequestSuccess(HnAcceptPkInviteModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPKInfo, "", model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPKInfo, errCode, msg);
                        }
                    }
                });
    }

    public void sendSuspendNotify(String room_host_user_id){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_SEND_SUSPEND_NOTIFY))
                .params("room_host_user_id",room_host_user_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomSendSuspendNotify, "", model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomSendSuspendNotify, errCode, msg);
                        }
                    }
                });
    }
}
