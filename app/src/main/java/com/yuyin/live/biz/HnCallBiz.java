package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.NetConstant;
import com.hn.library.config.HnUrl;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnCallUserModel;
import com.reslibrarytwo.model.HnStringModel;

/**
 * 修改备注：
 * Version:  1.0.0
 */
public class HnCallBiz {
    /**
     * 连接状态
     */
    public static final String CONNECT_Not="not";//未连接
    public static final String CONNECT_Success="success";//连接成功
    public static final  String CONNECT_Answer="answer";//已接听



    public final String CallVoiceUser = "CallVoiceUser";//拨打
    public final String CallVideoAnswer = "CallVideoAnswer";//接听
    public final String CallVideoRefuse = "CallVideoRefuse";//拒绝
    public final String CallVideoCancel = "CallVideoCancel";//拨打者取消
    public final String CallVideoHangup = "CallVideoHangup";//挂断
    public final String CallVoiceStart = "CallVoiceStart";//开始语音
    public final String CallCheckStart = "CallCheckStart";//监测开始
    public final String CallIsEnd = "CallIsEnd";


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnCallBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    /**
     * 视频拨打
     */
    public void callVoiceUser(String to_user_id) {
        if(listener!=null)listener.requesting();
        OkGo.<HnCallUserModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_CALLINDEX))
                .params("to_user_id",to_user_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnCallUserModel>() {
                    @Override
                    public void onRequestSuccess(HnCallUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CallVoiceUser, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallVoiceUser, code, msg);
                        }
                    }
                });
    }

    /**
     * 接听
     * @param call_id
     */
    public void callVideoAnswer(String call_id) {
        if(listener!=null)listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_CALLANSWER))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CallVideoAnswer, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallVideoAnswer, code, msg);
                        }
                    }
                });
    }

    /**
     * 视频取消
     * @param call_id
     */
    public void callVideoCancelAnswer(String call_id,boolean autoCancel) {
        if(listener!=null)listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(autoCancel?HnUrl.CALL_USER_USER_CALLAUTOMATIC:HnUrl.CALL_USER_USER_MATCHINGNOANSWER))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CallVideoCancel, autoCancel?"Y":"N", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallVideoCancel, code, msg);
                        }
                    }
                });
    }

    /**
     * 视频拒绝
     * @param call_id
     */
    public void callVideoRefuseAnswer(String call_id) {
        if(listener!=null)listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_MATCHINGDECLINE))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CallVideoRefuse, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallVideoRefuse, code, msg);
                        }
                    }
                });
    }

    /**
     * 视频挂断
     * @param call_id
     */
    public void callVideoHangup(String call_id) {
        if(listener!=null)listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_HANGUP))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CallVideoHangup, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallVideoHangup, code, msg);
                        }
                    }
                });
    }


    /**
     * 视频 心跳
     * @param call_id
     */
    public static void callVoiceHeart(String call_id) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_MONITORVOICE))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {


                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {

                    }
                });
    }

    /**
     * 接听前心跳
     * @param call_id
     */
    public static void callVoiceWaitAnswerHeart(String call_id) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_PAGEHEARTBEATCALL))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {


                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {

                    }
                });
    }




    /**
     * 开始语音
     * @param call_id
     */
    public void callVoiceStart(String call_id) {
        if(listener!=null)listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_STARTVOICECALL))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CallVoiceStart, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallVoiceStart, code, msg);
                        }
                    }
                });
    }

    /**
     * 检查是否开启
     * @param call_id
     */
    public void callCheckStart(String call_id) {
        if(listener!=null)listener.requesting();
        OkGo.<HnCallUserModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_USER_MONITORCALLNORMAL))
                .params("call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnCallUserModel>() {
                    @Override
                    public void onRequestSuccess(HnCallUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CallCheckStart, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallCheckStart, code, msg);
                        }
                    }
                });
    }

    public void callIsEnd(String call_id) {
        if(listener!=null)listener.requesting();
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.CALL_USER_IS_END))
                .params("match_call_id",call_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null && model != null && model.getD() != null) {
                            listener.requestSuccess(CallIsEnd, model.getD().getIs_hang_up(), model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CallIsEnd, code, msg);
                        }
                    }
                });
    }
}
