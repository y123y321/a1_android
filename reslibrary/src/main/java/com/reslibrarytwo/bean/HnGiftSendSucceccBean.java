package com.reslibrarytwo.bean;

import android.text.TextUtils;


/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：youbo
 * 类描述：送礼后成功回调
 * 创建人：mj
 * 创建时间：2017/9/20 20:43
 * 修改人：Administrator
 * 修改时间：2017/9/20 20:43
 * 修改备注：
 * Version:  1.0.0
 */
public class HnGiftSendSucceccBean {


    private String mGiftId;
    private String mGiftName;
    private String mGiftUrl;
    private String sendNum;
    private String rich_exp;
    private String charm_exp;
    private String gift_source;

    public HnGiftSendSucceccBean(String mGiftId, String mGiftName, String mGiftUrl, String sendNum, String rich_exp, String charm_exp) {
        this.mGiftId = mGiftId;
        this.mGiftName = mGiftName;
        this.mGiftUrl = mGiftUrl;
        this.sendNum = sendNum;
        this.rich_exp = rich_exp;
        this.charm_exp = charm_exp;
    }

    public HnGiftSendSucceccBean(String mGiftId, String mGiftName, String mGiftUrl, String sendNum, String rich_exp, String charm_exp,String gift_source) {
        this.mGiftId = mGiftId;
        this.mGiftName = mGiftName;
        this.mGiftUrl = mGiftUrl;
        this.sendNum = sendNum;
        this.rich_exp = rich_exp;
        this.charm_exp = charm_exp;
        this.gift_source = gift_source;
    }

    public HnGiftSendSucceccBean() {
    }

    public String getGift_source() {
        return gift_source;
    }

    public void setGift_source(String gift_source) {
        this.gift_source = gift_source;
    }

    public String getRich_exp() {
        return rich_exp;
    }

    public void setRich_exp(String rich_exp) {
        this.rich_exp = rich_exp;
    }

    public String getCharm_exp() {
        return charm_exp;
    }

    public void setCharm_exp(String charm_exp) {
        this.charm_exp = charm_exp;
    }

    public String getmGiftId() {
        return mGiftId;
    }

    public void setmGiftId(String mGiftId) {
        this.mGiftId = mGiftId;
    }

    public String getmGiftName() {
        return mGiftName;
    }

    public void setmGiftName(String mGiftName) {
        this.mGiftName = mGiftName;
    }

    public String getmGiftUrl() {
        return mGiftUrl;
    }

    public void setmGiftUrl(String mGiftUrl) {
        this.mGiftUrl = mGiftUrl;
    }

    public String getSendNum() {
        if (TextUtils.isEmpty(sendNum)) return "0";
        return sendNum;
    }

    public void setSendNum(String sendNum) {
        this.sendNum = sendNum;
    }
}
