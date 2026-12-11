package com.reslibrarytwo.model;

/**
 * 基本响应数据模型(对应接口数据模型)
 */
public class BaseResponseModel {

    public boolean result = true;// 状态信息
    private int c = -1; //	返回状态码
    private String m = ""; //	提示信息
    private String t = ""; //	服务器时间
    private String n="";
    private String extra_msg;//多端被挤掉
    private String traceId;//多端被挤掉
    public BaseResponseModel() {
    }
    public BaseResponseModel(int c, String m) {
        this.c = c;
        this.m = m;
    }

    public String getTraceId() {
        return traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public String getT() {
        return t;
    }

    public String getExtra_msg() {
        return extra_msg;
    }

    public void setExtra_msg(String extra_msg) {
        this.extra_msg = extra_msg;
    }

    public void setT(String t) {
        this.t = t;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    public String getM() {
        return m;
    }

    public void setM(String m) {
        this.m = m;
    }

    public String getN() {
        return n;
    }

    public void setN(String n) {
        this.n = n;
    }

    public BaseResponseModel setResult(boolean result) {
        this.result = result;
        return this;
    }


}
