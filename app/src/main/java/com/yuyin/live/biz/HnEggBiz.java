package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.HnRoomPushConst;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.ui.eggfrenzy.model.HnEggHammerModel;
import com.reslibrarytwo.model.HnEggRankModel;
import com.reslibrarytwo.model.HnEggRankNotifyModel;
import com.reslibrarytwo.model.HnUserEggInfoModel;
import com.reslibrarytwo.model.HnEggWinningsLogModel;

import org.greenrobot.eventbus.EventBus;

/**
 * 首页接口类
 */

public class HnEggBiz {
    public final String UserEggInfo = "UserEggInfo";//用户金蛋信息
    public final String UserEggBuyHammer = "UserEggBuyHammer";//购买金蛋锤子
    public final String UserNowHammerEggLog = "UserNowHammerEggLog";//本次中奖纪录
    public final String UserEggWinningsLog = "UserEggWinningsLog";//中奖纪录
    public final String UserEggSetAllRoomHint = "UserEggSetAllRoomHint";//设置全服中奖提示
    public final String UserEggRank = "UserEggRank";//排行榜
    public final String UserEggRankNotify = "UserEggRankNotify";//排行榜公告
    public final String UserEggHammer = "UserEggHammer";//金蛋


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnEggBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 用户金蛋信息
     */
    public void getUserEggInfo(String room_id) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<HnUserEggInfoModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_EGG_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserEggInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnUserEggInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserEggInfo, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserEggInfo, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 购买锤子
     */
    public void buyEggHammer(String room_id, int number) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("number", number + "");
        OkGo.<HnUserEggInfoModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_EGG_BUYHAMMER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserEggInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnUserEggInfoModel model, String response) {
                        if (model != null && model.getD() != null){
                            HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin() + "");
                        }
                        if (listener != null) {
                            listener.requestSuccess(UserEggBuyHammer, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserEggBuyHammer, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 本次金蛋纪录
     */
    public void getNowHammerEggLog(String room_id) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(""))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserNowHammerEggLog, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserNowHammerEggLog, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 本次金蛋纪录
     */
    public void getHammerEggWinningsLog() {
        OkGo.<HnEggWinningsLogModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_EGG_MYHISTORY))
                .execute(new JsonCallback<HnEggWinningsLogModel>() {
                    @Override
                    public void onRequestSuccess(HnEggWinningsLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserEggWinningsLog, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserEggWinningsLog, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 设置全服中奖提示
     * 允许值: 'Y(开启)', 'N(关闭)'
     */
    public void setWinningHint(String flg) {
        HnHashMap param = new HnHashMap();
        param.put("notice_gift_flg", flg);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_EGG_UPDATASETTING))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserEggSetAllRoomHint, flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserEggSetAllRoomHint, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 排行榜
     */
    public void getEggsRank(boolean isDay) {

        HnHashMap param = new HnHashMap();
        param.put("category", isDay ? "day" : "week");
        OkGo.<HnEggRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_EGG_RANK))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnEggRankModel>() {
                    @Override
                    public void onRequestSuccess(HnEggRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserEggRank, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserEggRank, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 排行榜公告
     */
    public void getEggsRankNotify() {

        OkGo.<HnEggRankNotifyModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_EGG_REWARDLOG))
                .execute(new JsonCallback<HnEggRankNotifyModel>() {
                    @Override
                    public void onRequestSuccess(HnEggRankNotifyModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserEggRankNotify, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserEggRankNotify, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 金蛋
     * '1', '10', '100'
     */
    public void hammerEgg(int number, String roomId, boolean isClick) {
        if (isClick && listener != null) listener.requesting();
        OkGo.<HnEggHammerModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_EGG_BREAK))
                .params("number", number + "")
                .params("room_id", roomId)
                .params("client_send_flg", "Y")
                .isMultipart(true)
                .execute(new JsonCallback<HnEggHammerModel>() {
                    @Override
                    public void onRequestSuccess(HnEggHammerModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserEggHammer, null, model);
                        }
                        EventBus.getDefault().post(new HnRoomPushConst(HnRoomPushConst.ROOM_EGG_BREAK,model));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserEggHammer, errCode, msg);
                        }
                    }
                });
    }

}
