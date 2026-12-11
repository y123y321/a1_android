package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.yuyin.live.room.game.nugget.model.HnNuggetBuyModel;
import com.reslibrarytwo.model.HnNuggetInfoModel;
import com.yuyin.live.room.game.nugget.model.HnNuggetMyRewardLogModel;
import com.yuyin.live.room.game.nugget.model.HnNuggetResultModel;
import com.yuyin.live.room.game.nugget.model.HnNuggetRewardLogModel;
import com.yuyin.live.room.game.nugget.model.HnNuggetRuleConfigModel;
import com.yuyin.live.room.game.nugget.model.HnNuggetSettingModel;

/**
 * 炼金实验室
 */

public class HnNuggetBiz {

    public final String NuggetInfo = "NuggetInfo";
    public final String NuggetResult = "NuggetResult";
    public final String NuggetBuy = "NuggetBuy";
    public final String NuggetSetting = "NuggetSetting";
    public final String NuggetRewardLog = "NuggetRewardLog";
    public final String NuggetRuleConfig = "NuggetRuleConfig";
    public final String NuggetMyRewardLog = "NuggetMyRewardLog";

    private BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    //矿池基本信息
    public void getNuggetInfo(String mRoomId) {
        if (listener != null) listener.requesting();
        OkGo.<HnNuggetInfoModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_NUGGET_INFO))
                .params("room_id",mRoomId)
                .isMultipart(true)
                .execute(new JsonCallback<HnNuggetInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnNuggetInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NuggetInfo, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NuggetInfo, errCode, msg);
                        }
                    }
                });
    }

    //幸运挖坑
    public void nuggetLuck(boolean isLuck,String room_id,String number){
        OkGo.<HnNuggetResultModel>post(NetConstant.setHttpUrl(isLuck ? HnUrl.ROOM_GAME_NUGGET_TOOL_LUCKY :HnUrl.ROOM_GAME_NUGGET_TOOL_DREAM))
                .params("room_id",room_id)
                .params("number",number)
                .isMultipart(true)
                .execute(new JsonCallback<HnNuggetResultModel>() {
                    @Override
                    public void onRequestSuccess(HnNuggetResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NuggetResult, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NuggetResult, errCode, msg);
                        }
                    }
                });
    }


    //购买铲子
    public void buyTools(boolean isGold,String room_id,String number){
        OkGo.<HnNuggetBuyModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_NUGGET_TOOL_BUY))
                .params("room_id",room_id)
                .params("number",number)
                .params("mining_flg",isGold ? "mining_dream" : "mining_lucky")
                .isMultipart(true)
                .execute(new JsonCallback<HnNuggetBuyModel>() {
                    @Override
                    public void onRequestSuccess(HnNuggetBuyModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NuggetBuy, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NuggetBuy, errCode, msg);
                        }
                    }
                });
    }

    //更新矿池通知设置
    public void notifySetting(String notice_gift_flg){
        OkGo.<HnNuggetSettingModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_NUGGET_SETTING))
                .params("notice_gift_flg",notice_gift_flg)
                .isMultipart(true)
                .execute(new JsonCallback<HnNuggetSettingModel>() {
                    @Override
                    public void onRequestSuccess(HnNuggetSettingModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NuggetSetting, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NuggetSetting, errCode, msg);
                        }
                    }
                });
    }

    //平台中奖记录
    public void getNuggetRewardLog(){
        OkGo.<HnNuggetRewardLogModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_NUGGET_REWARD_LOG))
                .params("page","1")
                .params("pagesize","50")
                .isMultipart(true)
                .execute(new JsonCallback<HnNuggetRewardLogModel>() {
                    @Override
                    public void onRequestSuccess(HnNuggetRewardLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NuggetRewardLog, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NuggetRewardLog, errCode, msg);
                        }
                    }
                });
    }

    //矿池规则配置
    public void getNuggetRuleConfig(){
        OkGo.<HnNuggetRuleConfigModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_NUGGET_RULE_CONFIG))
                .isMultipart(true)
                .execute(new JsonCallback<HnNuggetRuleConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnNuggetRuleConfigModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NuggetRuleConfig, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NuggetRuleConfig, errCode, msg);
                        }
                    }
                });
    }

    //我的中奖信息
    public void getMyHistoryLog(boolean isLuck){
        OkGo.<HnNuggetMyRewardLogModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_NUGGET_My_HISTORY))
                .params("mining_flg",isLuck ? "mining_lucky" : "mining_dream")
                .isMultipart(true)
                .execute(new JsonCallback<HnNuggetMyRewardLogModel>() {
                    @Override
                    public void onRequestSuccess(HnNuggetMyRewardLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NuggetMyRewardLog, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NuggetMyRewardLog, errCode, msg);
                        }
                    }
                });

    }
}
