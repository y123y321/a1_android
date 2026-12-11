package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.yuyin.live.room.game.alchemical.model.HnAlchemicalRecordModel;
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel;
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalResultModel;

/**
 * 炼金实验室
 */

public class HnAlchemicalBiz {

    public final String AlchemicalList = "AlchemicalList";
    public final String AlchemicalUpgrade = "AlchemicalUpgrade";
    public final String AlchemicalCompose = "AlchemicalCompose";
    public final String AlchemicalRecord = "AlchemicalRecord";

    private BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public static final String ALCHEMICAL_TYPE_COMPOSE = "1";//合成礼物
    public static final String ALCHEMICAL_TYPE_UPGRADE = "2";//升级礼物
    //合成或者升级的礼物列表
    public void getAlchemicalList(String room_id,String alchemy_type) {
        if (listener != null) listener.requesting();
        OkGo.<HnRoomAlchemicalModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_ALCHEMICAL_LIST))
                .params("alchemy_type",alchemy_type)
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomAlchemicalModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomAlchemicalModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(AlchemicalList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(AlchemicalList, errCode, msg);
                        }
                    }
                });
    }

    //升级礼物
    public void upgradeGift(String room_id,String alchemy_gift_setting_id){
        if (listener != null) listener.requesting();
        OkGo.<HnRoomAlchemicalResultModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_ALCHEMICAL_UPGRADE))
                .params("alchemy_gift_setting_id",alchemy_gift_setting_id)
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomAlchemicalResultModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomAlchemicalResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(AlchemicalUpgrade, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(AlchemicalUpgrade, errCode, msg);
                        }
                    }
                });
    }

    //合成礼物
    public void composeGift(String room_id,String alchemy_gift_setting_id){
        if (listener != null) listener.requesting();
        OkGo.<HnRoomAlchemicalResultModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_ALCHEMICAL_COMPOSE))
                .params("alchemy_gift_setting_id",alchemy_gift_setting_id)
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomAlchemicalResultModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomAlchemicalResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(AlchemicalCompose, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(AlchemicalCompose, errCode, msg);
                        }
                    }
                });
    }

    //获取炼金记录
    public void getAlchemicalRecord(String room_id,int page){
        if (listener != null) listener.requesting();
        OkGo.<HnAlchemicalRecordModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_ALCHEMICAL_RECORD))
                .params("room_id",room_id)
                .params("page",page+"")
                .params("pagesize","20")
                .isMultipart(true)
                .execute(new JsonCallback<HnAlchemicalRecordModel>() {
                    @Override
                    public void onRequestSuccess(HnAlchemicalRecordModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(AlchemicalRecord, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(AlchemicalRecord, errCode, msg);
                        }
                    }
                });
    }
}
