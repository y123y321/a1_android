package com.yuyin.live.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import com.google.gson.Gson;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.EncryptUtils;
import com.hn.library.utils.HnPrefUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.listener.OnGetOaidListener;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Locale;

public final class VivoNotifyUtils {
    public static final String EVENT_ACTIVATION = "ACTIVATION";
    public static final String EVENT_REGISTER = "REGISTER";
    public static final String EVENT_PAY = "PAY";

    private VivoNotifyUtils() {
    }

    public static void reportClick(Context context, String eventType) {
        reportClick(context, eventType, -1);
    }

    public static void reportClick(Context context, String eventType, long payAmount) {
        if (TextUtils.isEmpty(eventType)) return;
        String oaid = HnPrefUtils.getString(HnConstants.Setting.OAID, "");
        if (!TextUtils.isEmpty(oaid)) {
            reportClick(eventType, oaid, payAmount);
            return;
        }
        if (context == null) return;
        Context appContext = context.getApplicationContext();
        UMConfigure.getOaid(appContext, new OnGetOaidListener() {
            @Override
            public void onGetOaid(String s) {
                if (TextUtils.isEmpty(s)) return;
                HnPrefUtils.setString(HnConstants.Setting.OAID, s);
                reportClick(eventType, s, payAmount);
            }
        });
    }

    private static void reportClick(String eventType, String oaid, long payAmount) {
        if (TextUtils.isEmpty(oaid)) return;
        String encryptedOaid = EncryptUtils.encryptSHA256ToString(oaid);
        if (TextUtils.isEmpty(encryptedOaid)) return;
        try {
            JSONObject params = new JSONObject();
            params.put("event_type", eventType);
//            "2270a8337ac1a4690b65b7a249b60ca18fc11aa5de6303ed114a8898e9276782"
//               23a750218734725a111cc37a97142ad3d5285c915bafd5ead08e491cff92f774
            params.put("oaid", encryptedOaid.toLowerCase(Locale.ROOT));
            params.put("raw_oaid",oaid);
            params.put("user_id", HnUserControl.getInstance().getUserId());
            if (payAmount >= 0) {
                params.put("pay_amount", payAmount);
            }else {
                params.put("pay_amount", "0.01");
            }
            params.put("event_time", System.currentTimeMillis());
            Log.e("VivoNotifyUtils", "reportClick: " + params.toString());
            OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.NOTIFY_VIVO_CONVERSION))
                    .upJson(params)
                    .isSpliceUrl(true)
                    .retryCount(0)
                    .execute(new JsonCallback<BaseResponseModel>() {
                        @Override
                        public void onRequestSuccess(BaseResponseModel model, String response) {
                        }

                        @Override
                        public void onRequestFailure(int code, String msg) {
                        }
                    });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
