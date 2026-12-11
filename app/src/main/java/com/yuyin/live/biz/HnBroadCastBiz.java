package com.yuyin.live.biz;

import android.app.Activity;
import android.text.TextUtils;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnAccreditsModel;
import com.reslibrarytwo.model.HnBroadCastConfigModel;
import com.reslibrarytwo.model.HnBroadCastCurrentModel;
import com.reslibrarytwo.model.HnBroadCastListModel;

public class HnBroadCastBiz {

    public final String BroadCastConfig = "BroadCastConfig";
    public final String BroadCastSend = "BroadCastSend";
    public final String BroadCastList = "BroadCastList";
    public final String BroadCastCurrent = "BroadCastCurrent";
    public final String BroadCastAccredits = "BroadCastAccredits";

    private Activity context;
    private BaseRequestStateListener listener;

    public HnBroadCastBiz(Activity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public void getBroadCastConfig() {
        OkGo.<HnBroadCastConfigModel>post(NetConstant.setHttpUrl(HnUrl.BroadCast_CONFIG))
                .isMultipart(true)
                .execute(new JsonCallback<HnBroadCastConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnBroadCastConfigModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BroadCastConfig, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BroadCastConfig, errCode, msg);
                        }
                    }
                });

    }

    public void getBroadCastAccredits() {
        OkGo.<HnAccreditsModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_ACCREDITS))
                .execute(new JsonCallback<HnAccreditsModel>() {
                    @Override
                    public void onRequestSuccess(HnAccreditsModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BroadCastAccredits, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BroadCastAccredits, errCode, msg);
                        }
                    }
                });
    }

    public void sendBroadCast(String content, String pay_coin, String room_id, boolean selected) {
        HnHashMap param = new HnHashMap();
        param.put("content",content);
        param.put("pay_coin",pay_coin);
        param.put("room_id",room_id);
        param.put("use_coupon", selected ? "Y" : "N");
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.BROADCAST_SEND))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BroadCastSend, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BroadCastSend, errCode, msg);
                        }
                    }
                });

    }

    public void getBroadCastList(int page,String last_log_id) {
        HnHashMap param = new HnHashMap();
        if (!TextUtils.isEmpty(last_log_id)){
            param.put("last_log_id",last_log_id);
        }
        param.put("page",page + "");
        param.put("pagesize","20");
        OkGo.<HnBroadCastListModel>post(NetConstant.setHttpUrl(HnUrl.BROADCAST_LIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnBroadCastListModel>() {
                    @Override
                    public void onRequestSuccess(HnBroadCastListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BroadCastList, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BroadCastList, errCode, msg);
                        }
                    }
                });

    }

    public void getCurrentBroadCast() {
        OkGo.<HnBroadCastCurrentModel>post(NetConstant.setHttpUrl(HnUrl.BROADCAST_CURRENT))
                .isMultipart(true)
                .execute(new JsonCallback<HnBroadCastCurrentModel>() {
                    @Override
                    public void onRequestSuccess(HnBroadCastCurrentModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BroadCastCurrent, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BroadCastCurrent, errCode, msg);
                        }
                    }
                });

    }

}
