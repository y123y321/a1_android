package com.yuyin.live.biz;

import android.app.Activity;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnHeartbeatAgainOrderModel;
import com.reslibrarytwo.model.HnHeartbeatCardModel;
import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnHeartbeatMatchTechnicianModel;
import com.reslibrarytwo.model.HnVoiceCallHeartbeatModel;

/**
 * 心动信号模块相关数据获取
 * Version:  1.0.0
 */
public class HnHeartBeatCallBiz {

    public final String PlayWithCallVoiceCancel = "PlayWithCallVoiceCancel";//达人挂断语音
    public final String HEARTBEAT_CARD = "heartbeatCard";//心动信号卡片
    public final String HEARTBEAT_CONFIG = "heartbeatConfig";//心动信号配置
    public final String HEARTBEAT_MATCH = "matchTechnician";//支付并匹配达人
    public final String HEARTBEAT_CONTINUE_MATCH = "continue_match";//继续匹配
    public final String HEARTBEAT_RENEWAL_VOICE_CALL = "renewalVoiceCall";//续费订单时长
    public final String HEARTBEAT_AGAIN_ORDER = "againOrder";//再来一单
    public final String HEARTBEAT_CHANGE_TECHNICIAN = "changeTechnician";//换一位达人
    public final String HEARTBEAT_VOICE_CALL_HEARTBEAT = "voice_call_heartbeat";//心跳
    public final String HEARTBEAT_CANCEL_ORDER = "cancelOrder";//心跳

    public final String HEARTBEAT_ACCEPT_ORDER = "heartbeatAcceptOrder";//接受订单

    public final String HEARTBEAT_HANGUP = "heartbeatHangup";//挂断通话

    private Activity context;

    private BaseRequestStateListener listener;

    public HnHeartBeatCallBiz(Activity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 接受订单
     *
     * @param order_id 订单ID
     */
    public void acceptOrder(String order_id) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("order_id", order_id);
        OkGo.<HnHeartbeatConfigModel>post(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_ACCEPT_ORDER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnHeartbeatConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnHeartbeatConfigModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_ACCEPT_ORDER, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_ACCEPT_ORDER, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 挂断通话
     *
     * @param order_id
     */
    public void hangUpVoice(String order_id) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_HANGEUP))
                .params("order_id", order_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_HANGUP, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_HANGUP, code, msg);
                        }
                    }
                });
    }


    /**
     * 取消订单
     *
     * @param order_id
     */
    public void cancelOrder(String order_id) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_CANCEL_ORDER))
                .params("order_id", order_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_CANCEL_ORDER, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_CANCEL_ORDER, code, msg);
                        }
                    }
                });
    }


    /**
     * 心动信号卡片
     *
     * @param isSuper true=明星卡片，false=普通卡片
     * @param gender  性别
     */
    public void getHeartbeatCard(boolean isSuper, String gender) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnHeartbeatCardModel>get(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_CARD))
                .params("type", isSuper ? "senior" : "normal")
                .params("gender", gender)
                .execute(new JsonCallback<HnHeartbeatCardModel>() {

                    @Override
                    public void onRequestSuccess(HnHeartbeatCardModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_CARD, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_CARD, code, msg);
                        }
                    }
                });
    }

    /**
     * 心动信号配置
     */
    public void getHeartbeatConfig() {
        OkGo.<HnHeartbeatConfigModel>get(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_CONFIG))
                .execute(new JsonCallback<HnHeartbeatConfigModel>() {

                    @Override
                    public void onRequestSuccess(HnHeartbeatConfigModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_CONFIG, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_CONFIG, code, msg);
                        }
                    }
                });
    }

    /**
     * 支付并匹配达人
     */
    public void matchTechnician(String cardId) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnHeartbeatMatchTechnicianModel>get(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_MATCH_TECHNICIAN))
                .params("card_id", cardId)
                .execute(new JsonCallback<HnHeartbeatMatchTechnicianModel>() {

                    @Override
                    public void onRequestSuccess(HnHeartbeatMatchTechnicianModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_MATCH, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_MATCH, code, msg);
                        }
                    }
                });
    }

    /**
     * 继续匹配
     */
    public void continueMatch(String orderId) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>get(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_CONTINUE_MATCH))
                .params("order_id", orderId)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_CONTINUE_MATCH, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_CONTINUE_MATCH, code, msg);
                        }
                    }
                });
    }

    /**
     * 续费订单时长
     */
    public void renewalVoiceCall(String orderId) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>get(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_RENEWAL_VOICE_CALL))
                .params("order_id", orderId)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_RENEWAL_VOICE_CALL, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_RENEWAL_VOICE_CALL, code, msg);
                        }
                    }
                });
    }

    /**
     * 再来一单
     */
    public void againOrder(String orderId) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnHeartbeatAgainOrderModel>get(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_AGAIN_ORDER))
                .params("order_id", orderId)
                .execute(new JsonCallback<HnHeartbeatAgainOrderModel>() {

                    @Override
                    public void onRequestSuccess(HnHeartbeatAgainOrderModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_AGAIN_ORDER, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_AGAIN_ORDER, code, msg);
                        }
                    }
                });
    }

    /**
     * 换一位达人
     */
    public void changeTechnician(String orderId) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>get(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_CHANGE_TECHNICIAN))
                .params("order_id", orderId)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_CHANGE_TECHNICIAN, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_CHANGE_TECHNICIAN, code, msg);
                        }
                    }
                });
    }

    /**
     * 心跳。请求频率：5秒/次
     * 收到陪玩接单通知后就开始请求心跳
     *
     * @param order_id
     */
    public void voiceCallHeartbeat(String order_id) {
        OkGo.<HnVoiceCallHeartbeatModel>post(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_VOICE_CALL_HEARTBEAT))
                .params("order_id", order_id)
                .execute(new JsonCallback<HnVoiceCallHeartbeatModel>() {
                    @Override
                    public void onRequestSuccess(HnVoiceCallHeartbeatModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HEARTBEAT_VOICE_CALL_HEARTBEAT, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HEARTBEAT_VOICE_CALL_HEARTBEAT, code, msg);
                        }
                    }
                });
    }
}
