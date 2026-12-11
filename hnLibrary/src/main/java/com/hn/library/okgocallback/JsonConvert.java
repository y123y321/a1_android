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

import com.hn.library.config.NetConstant;
import com.lzy.okgo.convert.Converter;
import com.reslibrarytwo.model.BaseResponseModel;

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class JsonConvert<T> implements Converter<T> {

    private final Type type;

    public JsonConvert(Type type) {
        this.type = type;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T convertResponse(Response response) throws Exception {
        ResponseBody body = response.body();
        if (body == null) return null;

        String json = body.string();
        if (isAppApi(response) && type != String.class && type != JSONArray.class) {
            JSONObject envelope = new JSONObject(json);
            if (envelope.has("code")) {
                // Keep the existing model and callback contract for the rest of the App.
                int code = envelope.getInt("code");
                envelope.put("c", code == 200 ? 0 : code);
                envelope.put("m", envelope.optString("msg"));
                envelope.put("d", envelope.opt("data"));
                JSONObject data = envelope.optJSONObject("data");
                if (data != null && data.has("extra_msg")) {
                    envelope.put("extra_msg", data.optString("extra_msg"));
                }
                envelope.put("traceId", response.header("X-Request-ID"));
                json = envelope.toString();
            }
        }

        if (type == String.class) return (T) json;
        if (type == JSONObject.class) return (T) new JSONObject(json);
        if (type == JSONArray.class) return (T) new JSONArray(json);

        T model = (T) Convert.fromJson(json, type);
        if (type instanceof ParameterizedType
                && ((ParameterizedType) type).getRawType() == BaseResponseModel.class) {
            BaseResponseModel result = (BaseResponseModel) model;
            if (result.getC() != 0) throw new IllegalStateException(result.getM());
        }
        return model;
    }

    static boolean isAppApi(Response response) {
        HttpUrl api = HttpUrl.parse(NetConstant.getBaseHttpUrl());
        HttpUrl url = response.request().url();
        return api != null && api.scheme().equals(url.scheme())
                && api.host().equals(url.host()) && api.port() == url.port();
    }
}
