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

import android.text.TextUtils;

import com.google.gson.stream.JsonReader;
import com.hn.library.config.HnConstants;
import com.hn.library.utils.Base64;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.hn.library.utils.AESCBCUtil;
import com.lzy.okgo.convert.Converter;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URLDecoder;
import java.util.zip.Inflater;

import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * ================================================
 * 作    者：jeasonlzy（廖子尧）Github地址：https://github.com/jeasonlzy
 * 版    本：1.0
 * 创建日期：16/9/11
 * 描    述：
 * 修订历史：
 * ================================================
 */
public class JsonConvert<T> implements Converter<T> {

    private Type type;
    private Class<T> clazz;

    public JsonConvert() {
    }

    public JsonConvert(Type type) {
        this.type = type;
    }

    public JsonConvert(Class<T> clazz) {
        this.clazz = clazz;
    }

    /**
     * 该方法是子线程处理，不能做ui相关的工作
     * 主要作用是解析网络返回的 response 对象，生成onSuccess回调中需要的数据对象
     * 这里的解析工作不同的业务逻辑基本都不一样,所以需要自己实现,以下给出的时模板代码,实际使用根据需要修改
     */
    @Override
    public T convertResponse(Response response) throws Throwable {

        // 重要的事情说三遍，不同的业务，这里的代码逻辑都不一样，如果你不修改，那么基本不可用
        // 重要的事情说三遍，不同的业务，这里的代码逻辑都不一样，如果你不修改，那么基本不可用
        // 重要的事情说三遍，不同的业务，这里的代码逻辑都不一样，如果你不修改，那么基本不可用

        // 如果你对这里的代码原理不清楚，可以看这里的详细原理说明: https://github.com/jeasonlzy/okhttp-OkGo/wiki/JsonCallback
        // 如果你对这里的代码原理不清楚，可以看这里的详细原理说明: https://github.com/jeasonlzy/okhttp-OkGo/wiki/JsonCallback
        // 如果你对这里的代码原理不清楚，可以看这里的详细原理说明: https://github.com/jeasonlzy/okhttp-OkGo/wiki/JsonCallback

        if (type == null) {
            if (clazz == null) {
                // 如果没有通过构造函数传进来，就自动解析父类泛型的真实类型（有局限性，继承后就无法解析到）
                Type genType = getClass().getGenericSuperclass();
                type = ((ParameterizedType) genType).getActualTypeArguments()[0];
            } else {
                return parseClass(response, clazz);
            }
        }

        if (type instanceof ParameterizedType) {
            return parseParameterizedType(response, (ParameterizedType) type);
        } else if (type instanceof Class) {
            return parseClass(response, (Class<?>) type);
        } else {
            return parseType(response, type);
        }
    }

    private T parseClass(Response response, Class<?> rawType) throws Exception {
        if (rawType == null) return null;
        ResponseBody body = response.body();
        if (body == null) return null;
//        JsonReader jsonReader = new JsonReader(body.charStream());


        if (rawType == String.class) {
            //noinspection unchecked
            return (T) body.string();
        } else if (rawType == JSONObject.class) {
            //noinspection unchecked
            return (T) new JSONObject(body.string());
        } else if (rawType == JSONArray.class) {
            //noinspection unchecked
            return (T) new JSONArray(body.string());
        } else {
            String string = body.string();
            String decrypt = AESCBCUtil.decrypt(string);


            T t;
            String zlibStr = "";
            if (TextUtils.isEmpty(decrypt)) {
                try {
                    zlibStr = decompress(URLDecoder.decode(string, "ISO-8859-1"), "ISO-8859-1");
                }catch (Exception e){ }
                if (TextUtils.isEmpty(zlibStr)) {
                    HnWriteLogSDCard.writeLog("数据请求",response.toString()+",body:"+string,null);
                    t = (T) Convert.fromJson(string, rawType);
                } else {
                    HnWriteLogSDCard.writeLog("数据请求",response.toString()+",body:"+zlibStr,null);
                    t = (T) Convert.fromJson(zlibStr, rawType);
                }

            } else {
                try {
                    zlibStr = decompress(URLDecoder.decode(decrypt, "ISO-8859-1"), "ISO-8859-1");
                }catch (Exception e){ }
                if (TextUtils.isEmpty(zlibStr)) {
                    HnWriteLogSDCard.writeLog("数据请求",response.toString()+",body:"+decrypt,null);
                    t = (T) Convert.fromJson(decrypt, rawType);
                } else {
                    HnWriteLogSDCard.writeLog("数据请求",response.toString()+",body:"+zlibStr,null);
                    t = (T) Convert.fromJson(zlibStr, rawType);
                }
            }

            if (!TextUtils.isEmpty(string)){
                if (t instanceof BaseResponseModel && HnServiceErrorUtil.USER_NOT_IN_THIS_ROOM == ((BaseResponseModel)t).getC()){
                    String extra_msg;
                    try{
                        JSONObject jsonObject = new JSONObject(string);
                        JSONObject d = jsonObject.getJSONObject("d");
                        extra_msg = d.optString("extra_msg","");
                        ((BaseResponseModel) t).setExtra_msg(extra_msg);
                    }catch (Exception e){}
                }
            }else if (!TextUtils.isEmpty(zlibStr)){
                if (t instanceof BaseResponseModel && HnServiceErrorUtil.USER_NOT_IN_THIS_ROOM == ((BaseResponseModel)t).getC()){
                    String extra_msg;
                    try{
                        JSONObject jsonObject = new JSONObject(zlibStr);
                        JSONObject d = jsonObject.getJSONObject("d");
                        extra_msg = d.optString("extra_msg","");
                        ((BaseResponseModel) t).setExtra_msg(extra_msg);
                    }catch (Exception e){}
                }
            }

            response.close();

            return t;
        }
    }


    private T parseType(Response response, Type type) throws Exception {
        if (type == null) return null;
        ResponseBody body = response.body();
        if (body == null) return null;
        JsonReader jsonReader = new JsonReader(body.charStream());

        // 泛型格式如下： new JsonCallback<任意JavaBean>(this)
        T t = Convert.fromJson(jsonReader, type);
        response.close();
        return t;
    }

    private T parseParameterizedType(Response response, ParameterizedType type) throws Exception {
        if (type == null) return null;
        ResponseBody body = response.body();
        if (body == null) return null;
        JsonReader jsonReader = new JsonReader(body.charStream());

        Type rawType = type.getRawType();                     // 泛型的实际类型
        Type typeArgument = type.getActualTypeArguments()[0]; // 泛型的参数
        if (rawType != BaseResponseModel.class) {
            // 泛型格式如下： new JsonCallback<外层BaseBean<内层JavaBean>>(this)
            T t = Convert.fromJson(jsonReader, type);
            response.close();
            return t;
        } else {
            // 泛型格式如下： new JsonCallback<LzyResponse<内层JavaBean>>(this)
            BaseResponseModel lzyResponse = Convert.fromJson(jsonReader, type);
            response.close();
            int code = lzyResponse.getC();
            //这里的0是以下意思
            //一般来说服务器会和客户端约定一个数表示成功，其余的表示失败，这里根据实际情况修改
            if (code == 0) {
                //noinspection unchecked
                return (T) lzyResponse;
            } else if (code == 104) {
                throw new IllegalStateException("用户授权信息无效");
            } else if (code == 105) {
                throw new IllegalStateException("用户收取信息已过期");
            } else {
                //直接将服务端的错误信息抛出，onError中可以获取
                throw new IllegalStateException("错误代码：" + code + "，错误信息：" + lzyResponse.getM());
            }
        }
    }


    private String decompress(String data, String charset) throws Exception {
        byte[] bytes = data.getBytes(charset);
        byte[] output = new byte[0];
        Inflater decompresser = new Inflater();
        decompresser.reset();
        decompresser.setInput(bytes);

        ByteArrayOutputStream o = new ByteArrayOutputStream(bytes.length);
        try {
            byte[] buf = new byte[1024];
            while (!decompresser.finished()) {
                int i = decompresser.inflate(buf);
                o.write(buf, 0, i);
            }
            output = o.toByteArray();
        } catch (Exception e) {
//            e.printStackTrace();
        } finally {
            try {
                o.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        decompresser.end();
        return new String(output);
    }

}
