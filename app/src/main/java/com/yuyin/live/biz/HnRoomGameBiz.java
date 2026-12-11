package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.room.model.HnRoomGameMethodModel;
import com.yuyin.live.room.model.HnRoomAddGameListModel;

/**
 * 房间内游戏
 */

public class HnRoomGameBiz {

    /**
     * 获取房间游戏
     */
    public void getRoomGameList(String room_id,BaseRequestStateListener listener){
        OkGo.<HnRoomAddGameListModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_LIST))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomAddGameListModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomAddGameListModel model, String response) {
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
     * 添加/保存房间游戏
     */
    public void saveRoomGame(String room_id,String game_id,String game_config_id,String game_title,String game_rule,BaseRequestStateListener listener){
        HnHashMap params = new HnHashMap();
        params.put("room_id",room_id);
        if (!TextUtils.isEmpty(game_id)){
            params.put("game_id",game_id);
        }
        if (!TextUtils.isEmpty(game_config_id)){
            params.put("game_config_id",game_config_id);
        }
        if (!TextUtils.isEmpty(game_title)){
            params.put("game_title",game_title);
        }
        if (!TextUtils.isEmpty(game_rule)){
            params.put("game_rule",game_rule);
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_SAVE))
                .params(params)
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

    /**
     * 保存房间游戏玩法
     */
    public void saveRoomGameMethod(String room_id,String room_game_config_id,String room_game_id,BaseRequestStateListener listener){
        HnHashMap params = new HnHashMap();
        params.put("room_id",room_id);
        if (!TextUtils.isEmpty(room_game_config_id)){
            params.put("room_game_config_id",room_game_config_id);
        }
        if (!TextUtils.isEmpty(room_game_id)){
            params.put("room_game_id",room_game_id);
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_Method_SAVE))
                .params(params)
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



    /**
     * 获取房间游戏玩法
     */
    public void getRoomGameMethodList(String room_id,BaseRequestStateListener listener){
        OkGo.<HnRoomGameMethodModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_Method_LIST))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomGameMethodModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomGameMethodModel model, String response) {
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
     * 发送我要玩
     */
    public void gameIWantToPlay(String room_id,String game_id,BaseRequestStateListener listener){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_I_WANT_TO_PLAY))
                .params("room_id",room_id)
                .params("game_id",game_id)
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

    /**
     * 删除房间游戏
     */
    public void deleteRoomGame(String room_id,String game_id,BaseRequestStateListener listener){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_DELETE))
                .params("room_id",room_id)
                .params("game_id",game_id)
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
