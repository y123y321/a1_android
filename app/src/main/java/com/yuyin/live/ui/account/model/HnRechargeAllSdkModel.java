package com.yuyin.live.ui.account.model;

import com.google.gson.annotations.SerializedName;
import com.reslibrarytwo.model.BaseResponseModel;

/**
 */

public class HnRechargeAllSdkModel extends BaseResponseModel {



    /**
     * 微信原生返回
     */
    private String appid;
    private String partnerid;
    private String prepayid;
    @SerializedName("package")
    private String packageX;
    private String noncestr;
    private int timestamp;
    private String sign;

    /**
     * 微信小程序
     */
    private String path;
    private String userName;



    /**
     * 支付宝返回
     */
    private String data;


    /**
     * 衫德
     */
    private String shandeType;
    private String shandeData;

    public String getShandeType() {
        return shandeType;
    }

    public void setShandeType(String shandeType) {
        this.shandeType = shandeType;
    }

    public String getShandeData() {
        return shandeData;
    }

    public void setShandeData(String shandeData) {
        this.shandeData = shandeData;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public String getPartnerid() {
        return partnerid;
    }

    public void setPartnerid(String partnerid) {
        this.partnerid = partnerid;
    }

    public String getPrepayid() {
        return prepayid;
    }

    public void setPrepayid(String prepayid) {
        this.prepayid = prepayid;
    }

    public String getPackageX() {
        return packageX;
    }

    public void setPackageX(String packageX) {
        this.packageX = packageX;
    }

    public String getNoncestr() {
        return noncestr;
    }

    public void setNoncestr(String noncestr) {
        this.noncestr = noncestr;
    }

    public int getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(int timestamp) {
        this.timestamp = timestamp;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
