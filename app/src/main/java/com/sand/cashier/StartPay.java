package com.sand.cashier;

import android.content.Context;

import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.json.JSONException;
import org.json.JSONObject;

//不能被混淆，类名和方法名不能修改，方法实现可以修改。里面的方法由SDK调用，app不需要调用。
//如果不接杉德宝支付，可以删除startSandBaoPay方法以及SandbaoSps.aar
public class StartPay {

    //微信支付 支付结果在WXEntryActivity的onResp返回
    public void startWxPay(Context context, String payExtra) throws JSONException{
        JSONObject payExtraObj = new JSONObject(payExtra);
        String subAppId = payExtraObj.getString("subAppId"); //移动应用AppId
        String ghOriId = payExtraObj.getString("ghOriId"); //小程序原始id
        String pathUrl = payExtraObj.getString("pathUrl");
        String miniProgramType = payExtraObj.getString("miniProgramType");
        String tokenId = payExtraObj.getString("tokenId");
        IWXAPI api = WXAPIFactory.createWXAPI(context, subAppId);
        api.registerApp(subAppId);
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = ghOriId;
        req.path = pathUrl + "token_id=" + tokenId + "&funcCode=02010005";
        req.miniprogramType = Integer.parseInt(miniProgramType);// 正式版:0、开发版:1、体验版:2
        api.sendReq(req);
    }
}