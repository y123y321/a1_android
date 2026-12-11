package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.room.model.pk.HnRoomPkModel;
import com.yuyin.live.room.model.pk.HnRoomPkReceiveModel;
import com.yuyin.live.room.model.HnAcceptPkInviteModel;

public class HnRoomPkBiz {

    public static final String PK_INVITE_CATEGORY_RANDOM = "rand";
    public static final String PK_INVITE_CATEGORY_SELECT = "select";

    /**
     * 随机获取pk房间列表
     */
    public void getRandomPkList(String room_id, BaseRequestStateListener listener){
        OkGo.<HnRoomPkModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_RANDOM_LIST))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPkModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPkModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 随机获取pk房间列表
     */
    public void getSearchPkList(String room_id,String key, BaseRequestStateListener listener){
        OkGo.<HnRoomPkModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_SEARCH_PK_ROOM))
                .params("room_id",room_id)
                .params("search_key",key)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPkModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPkModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 展示历史pk过的房间列表
     */
    public void getHistoryPkList(String room_id, BaseRequestStateListener listener){
        OkGo.<HnRoomPkModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_INVITE_LIST_HISTORY))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPkModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPkModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 邀请列表
     */
    public void getInvitePkList(String room_id, BaseRequestStateListener listener){
        OkGo.<HnRoomPkReceiveModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_INVITE_LIST))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPkReceiveModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPkReceiveModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 发起邀请PK
     */
    public void sendPkInvite(String room_id,String toRoomId,String category, BaseRequestStateListener listener){
        OkGo.<HnRoomPkModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_SEND_PK_INVITE))
                .params("category",category)
                .params("room_id",room_id)
                .params("to_room_id",toRoomId)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPkModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPkModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 接受邀请
     * @param room_id
     * @param toRoomId
     * @param listener
     */
    public void acceptPkInvite(String room_id,String toRoomId, BaseRequestStateListener listener){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnAcceptPkInviteModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_GTEINVITE))
                .params("room_pk_invite_id",toRoomId)
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnAcceptPkInviteModel>() {
                    @Override
                    public void onRequestSuccess(HnAcceptPkInviteModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 拒绝邀请
     * @param room_id
     * @param toRoomId
     * @param listener
     */
    public void refusePkInvite(String room_id,String toRoomId, BaseRequestStateListener listener){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_REFUSEINVITE))
                .params("room_pk_invite_id",toRoomId)
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }
}
