package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.hn.library.ext.StringExtKt;
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableBuyResultModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableExchangeResultModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableExchangeShopModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableInfoModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableIntroModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableRecordDetailModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableResultModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableRewardRecordModel;
import com.yuyin.live.room.game.turntable.model.HnTurntableSettingModel;

public class HnTurntableBiz {

    public final String TurntableInfo = "TurntableInfo";
    public final String TurntableBuy = "TurntableBuy";
    public final String TurntableStart = "TurntableStart";
    public final String TurntableIntro = "TurntableIntro";
    public final String TurntableShop = "TurntableShop";
    public final String TurntableExchangeResult = "TurntableExchangeResult";
    public final String TurntableRecordDetail = "TurntableRecordDetail";
    public final String TurntableRewardRecord = "TurntableRewardRecord";
    public final String TurntableSetting = "TurntableSetting";

    private BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    public final static String TURNTABLE_ENERGY = "S";
    public final static String TURNTABLE_LUXURY = "M";
    //转盘信息  M= 大宝箱；S=小宝箱
    public void getTurntableInfo(String category) {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableInfoModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_INFO))
                .params("category",category)
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableInfo, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableInfo, errCode, msg);
                        }
                    }
                });
    }

    public void buyTools(int number,String room_id) {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableBuyResultModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_BUY))
                .params("number",number + "")
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableBuyResultModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableBuyResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableBuy, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableBuy, errCode, msg);
                        }
                    }
                });
    }

    public void startTurntable(int number,String category) {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableResultModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_START))
                .params("number",number + "")
                .params("category",category)
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableResultModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableStart, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableStart, errCode, msg);
                        }
                    }
                });
    }

    public void turntableIntro(String category) {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableIntroModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_ENERGY_INTRO))
                .params("category",category)
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableIntroModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableIntroModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableIntro, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableIntro, errCode, msg);
                        }
                    }
                });
    }

    public void turntableExchangeShop() {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableExchangeShopModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_EXCHANGE_LIST))
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableExchangeShopModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableExchangeShopModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableShop, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableShop, errCode, msg);
                        }
                    }
                });
    }

    public void turntableExchange(boolean isGift,String exchange_id,int number) {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableExchangeResultModel>post(NetConstant.setHttpUrl(isGift ? HnUrl.TURNTABLE_EXCHANGE_GIFT : HnUrl.TURNTABLE_EXCHANGE_ORNAMENT))
                .params("exchange_id",exchange_id)
                .params("number",number + "")
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableExchangeResultModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableExchangeResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableExchangeResult, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableExchangeResult, errCode, msg);
                        }
                    }
                });
    }

    public void turntableRecordDetail() {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableRecordDetailModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_REWARD_DETAIL))
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableRecordDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableRecordDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableRecordDetail, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableRecordDetail, errCode, msg);
                        }
                    }
                });
    }

    public void turntableRewardRecord(int page) {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableRewardRecordModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_REWARD_RECORD))
                .params("page",page +  "")
                .params("pagesize","20")
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableRewardRecordModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableRewardRecordModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableRewardRecord, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableRewardRecord, errCode, msg);
                        }
                    }
                });
    }

    public void turntableNotifySetting(String page) {
        if (listener != null) listener.requesting();
        OkGo.<HnTurntableSettingModel>post(NetConstant.setHttpUrl(HnUrl.TURNTABLE_SETTING))
                .params("status",page)
                .isMultipart(true)
                .execute(new JsonCallback<HnTurntableSettingModel>() {
                    @Override
                    public void onRequestSuccess(HnTurntableSettingModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TurntableSetting, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TurntableSetting, errCode, msg);
                        }
                    }
                });
    }


}
