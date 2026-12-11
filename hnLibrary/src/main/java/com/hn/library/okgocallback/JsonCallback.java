/*
 * Copyright 2016 jeasonlzy(廖子尧)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.hn.library.okgocallback;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;

import com.google.gson.Gson;
import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseParseModel;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.network.a1.A1ApiInterceptor;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.reslibrarytwo.model.BaseResponseModel;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.lzy.okgo.callback.AbsCallback;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.request.base.Request;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;
import java.util.Map;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;

import okhttp3.HttpUrl;
import okhttp3.Response;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

/**
 * ================================================
 * 作    者：jeasonlzy（廖子尧）Github地址：https://github.com/jeasonlzy
 * 版    本：1.0
 * 创建日期：2016/1/14
 * 描    述：默认将返回的数据解析成需要的Bean,可以是 BaseBean，String，List，Map
 * 修订历史：
 * ================================================
 */
public abstract class JsonCallback<T> extends AbsCallback<T> {

    private Type type;
    private Class<T> clazz;

    public abstract void onRequestSuccess(T model, String response);

    public abstract void onRequestFailure(int code, String msg);

    public JsonCallback() {
    }

    public JsonCallback(Type type) {
        this.type = type;
    }

    public JsonCallback(Class<T> clazz) {
        this.clazz = clazz;
    }

    @Override
    public void onStart(Request<T, ? extends Request> request) {
        super.onStart(request);
        request
                .params("public_imei", HnBaseApplication.getDeviceId())
                .params("public_app_os", "Android")
                .params("public_app_flg", HnBaseApplication.APP_NAME)
                .params("public_app_version",HnBaseApplication.APP_VERSION_NAME)
                .params("public_app_version_code", HnBaseApplication.APP_VERSION_CODE)
                .params("public_device_id", HnBaseApplication.getUniqueid());


        if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
            request.params("public_app_channel", HnAppConfigUtil.getmOpenInstallBean().getInvite_code());
        } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
            request.params("public_app_channel", HnAppConfigUtil.getmOpenInstallBean().getChannelCode());
        } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
            request.params("public_app_channel", HnUiUtils.getAppMetaData());
        }
        request.params("public_oaid", HnPrefUtils.getString(HnConstants.Setting.OAID, ""));
        HttpUrl url = HttpUrl.parse(request.getUrl());
        if (request instanceof PostRequest && url != null && A1ApiInterceptor.isAppPost(url)
                && request.getParams().fileParamsMap.isEmpty()) {
            // OkGo wraps the actual RequestBody in its upload progress body.
            // Preserve the original form values before handing the JSON bytes to OkHttp.
            JSONObject fields = new JSONObject();
            for (Map.Entry<String, List<String>> field : request.getParams().urlParamsMap.entrySet()) {
                List<String> values = field.getValue();
                if (values.isEmpty()) continue;
                try {
                    String name = field.getKey();
                    if (name.endsWith("[]")) {
                        fields.put(name.substring(0, name.length() - 2), new JSONArray(values));
                    } else {
                        fields.put(name, values.get(values.size() - 1));
                    }
                } catch (org.json.JSONException e) {
                    throw new IllegalArgumentException("Invalid a1api parameter name", e);
                }
            }
            ((PostRequest<?>) request).upJson(fields);
        }
    }

    /**
     * 该方法是子线程处理，不能做ui相关的工作
     * 主要作用是解析网络返回的 response 对象,生产onSuccess回调中需要的数据对象
     * 这里的解析工作不同的业务逻辑基本都不一样,所以需要自己实现,以下给出的时模板代码,实际使用根据需要修改
     */
    @Override
    public T convertResponse(Response response) throws Throwable {

        // 重要的事情说三遍，不同的业务，这里的代码逻辑都不一样，如果你不修改，那么基本不可用
        //详细自定义的原理和文档，看这里： https://github.com/jeasonlzy/okhttp-OkGo/wiki/JsonCallback

        if (type == null) {
            if (clazz == null) {
                Type genType = getClass().getGenericSuperclass();
                type = ((ParameterizedType) genType).getActualTypeArguments()[0];
            } else {
                JsonConvert<T> convert = new JsonConvert<>(clazz);
                return convert.convertResponse(response);
            }
        }

        JsonConvert<T> convert = new JsonConvert<>(type);
        if(response.code()==401){
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.TYPE_REFRESH_OFFSET, null));

//            EventBus.getDefault().post(new BaseParseModel(BaseParseModel.TYPE_REFRESH_OFFSET, ""));
        }
        return convert.convertResponse(response);
    }

    @Override
    public void onError(com.lzy.okgo.model.Response<T> response) {
        super.onError(response);
        Response raw = response.getRawResponse();
        if (raw != null && raw.body() != null && JsonConvert.isAppApi(raw)) {
            int code = raw.code();
            String message = null;
            try {
                JSONObject envelope = new JSONObject(raw.body().string());
                code = envelope.optInt("code", code);
                message = envelope.optString("msg");
            } catch (Exception ignored) {
                // Fall through to the existing connection message.
            }
            if (!TextUtils.isEmpty(message)) {
                onRequestFailure(code, message);
                return;
            }
        }
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
//            onRequestFailure(response.code(), "网络已断开连接，请检查网络设置code:"+response.code()+"；"+response.getException().toString());
            onRequestFailure(response.code(), "网络已断开连接，请检查网络设置");
        } else {
//            onRequestFailure(response.code(), "当前网络不给力，请稍后重试code:"+response.code()+"；"+response.getException().toString());
            onRequestFailure(response.code(), "当前网络不给力，请稍后重试");
        }
        if (response.getRawCall() != null && response.getRawCall().request() != null) {
            HnWriteLogSDCard.writeLog("数据JsonCallback-onError", response.getRawCall().request().toString() + ";;;;" + response.getException().toString());

        } else {
            HnWriteLogSDCard.writeLog("数据JsonCallback-onError", response.getException().toString());
        }


    }


    private boolean isCurrentSession(com.lzy.okgo.model.Response<T> response) {
        Response raw = response.getRawResponse();
        if (raw == null) return false;
        String signedKey = raw.request().header("X-Key-Id");
        return signedKey != null && signedKey.equals(HnPrefUtils.getString(NetConstant.User.KEY_ID, ""));
    }

    @Override
    public void onSuccess(com.lzy.okgo.model.Response<T> response) {
        if (response.code() == 200) {
            if (response.body() instanceof BaseResponseModel) {
                BaseResponseModel model = (BaseResponseModel) response.body();
                if (HnServiceErrorUtil.isAccessTokenInvalid(model.getC()) && isCurrentSession(response)) {
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.LoginFailure, model.getM()));
                }
                if (HnServiceErrorUtil.USER_NOT_IN_THIS_ROOM == model.getC()) {
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.User_Not_InThisRoom, model));
                }
                if (HnServiceErrorUtil.TEENAGERS_MODEL_TWO == model.getC() || HnServiceErrorUtil.TEENAGERS_MODEL_THREE == model.getC() || HnServiceErrorUtil.TEENAGERS_MODEL_ONE == model.getC()) {
                    if (HnServiceErrorUtil.TEENAGERS_MODEL_TWO == model.getC() || HnServiceErrorUtil.TEENAGERS_MODEL_THREE == model.getC()) {
                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.User_Not_InThisRoom, model));
                    }
                    EventBus.getDefault().post(new EventBusBean(model.getC(), HnConstants.EventBus.Teenagers_Model, model.getM()));
                }




                if (HnServiceErrorUtil.TO_BIND_PHONE == model.getC()) {
                    EventBus.getDefault().post(new EventBusBean(model.getC(), "-2", model.getM()));
                }

                if (model.getC() == 0) {
                    onRequestSuccess(response.body(), "");
                    Response raw = response.getRawResponse();
                    if (isCurrentSession(response) && raw != null
                            && HnUrl.ACCOUNT_SETTING_PASSWORD.equals(raw.request().url().encodedPath())) {
                        HnConstants.clearCacheData();
                        EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.LoginFailure,
                                "密码已修改，请重新登录"));
                    }
                } else if (HnServiceErrorUtil.CHECK_TIME == model.getC()) {
                    HnToastUtils.showBottomToast(model.getM());
                } else if (model.getC() == HnServiceErrorUtil.NEED_REAL_NAME) {
                    EventBus.getDefault().post(new BaseParseModel(BaseParseModel.TYPE_REAL_NAME, model.getM()));
                    onRequestFailure(model.getC(), model.getM());
                } else if (model.getC() == HnServiceErrorUtil.NEED_REAL_NAME_DIRECT) {
                    EventBus.getDefault().post(new BaseParseModel(BaseParseModel.TYPE_REAL_NAME_DIRECT, model.getM()));
                    onRequestFailure(model.getC(), model.getM());
                } else if (model.getC() == HnServiceErrorUtil.SHOW_ONE_BTN_DIALOG) {
                    EventBus.getDefault().post(new BaseParseModel(BaseParseModel.TYPE_SHOW_ONE_BTN_DIALOG, model.getM()));
                    onRequestFailure(model.getC(), model.getM());
                } else if (model.getC() == HnServiceErrorUtil.CANT_SEND_TO_SELF) {
                    if (!TextUtils.isEmpty(model.getM())) {
                        HnToastUtils.showBottomToast(model.getM());
                    }
                    onRequestFailure(model.getC(), model.getM());
                } else {
                    if (HnServiceErrorUtil.PARAM_ERROR == model.getC() ) {
                        onRequestFailure(model.getC(), model.getM());//操作失败
                    } else {
                        onRequestFailure(model.getC(), model.getM());
                    }
                }
            } else if (response.body() != null) {
                onRequestSuccess(response.body(), "");
            } else {
                if (!checkConnectionOk(HnBaseApplication.getContext())) {
                    onRequestFailure(HnServiceErrorUtil.RESPONSE_CODE_ERR, "网络已断开连接，请检查网络设置");
                } else {
                    onRequestFailure(HnServiceErrorUtil.RESPONSE_CODE_ERR, "当前网络不给力，请稍后重试code:"+response.code());//+"；"+response.getException().toString()
                }

            }
        } else {
            if (!checkConnectionOk(HnBaseApplication.getContext())) {
                onRequestFailure(response.code(), "网络已断开连接，请检查网络设置");
            } else {
                onRequestFailure(response.code(), "当前网络不给力，请稍后重试code:"+response.code());//+"；"+response.getException().toString()
            }
        }
    }
}
