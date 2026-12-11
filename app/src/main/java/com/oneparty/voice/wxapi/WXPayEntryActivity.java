package com.oneparty.voice.wxapi;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.hn.library.config.NetConstant;
import com.reslibrarytwo.event.HnWeiXinPayEvent;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.yuyin.live.R;

import org.greenrobot.eventbus.EventBus;


/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：红金鸟直播
 * 类描述：微信支付的回调
 * 创建人：
 * 创建时间：2017/3/6 16:16
 * 修改人：
 * 修改时间：2017/3/6 16:16
 * 修改备注：
 * Version:  1.0.0
 */
public class WXPayEntryActivity extends AppCompatActivity implements IWXAPIEventHandler {

    private IWXAPI api;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pay_entey);
        //创建wxapi工程
        api = WXAPIFactory.createWXAPI(this, NetConstant.WX_APPKEY);
        api.handleIntent(getIntent(), this);
    }


    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        api.handleIntent(intent, this);
    }


    @Override
    public void onReq(BaseReq baseReq) {

    }

    @Override
    public void onResp(BaseResp baseResp) {
        if (baseResp.getType() == ConstantsAPI.COMMAND_PAY_BY_WX) {
            if (baseResp.errCode == 0) {
                EventBus.getDefault().post(new HnWeiXinPayEvent());
            } else if (baseResp.errCode == -2) {
                EventBus.getDefault().post(new HnWeiXinPayEvent().setResult(false));
            } else {
                EventBus.getDefault().post(new HnWeiXinPayEvent().setResult(false));

            }
            finish();
        }
    }


}
