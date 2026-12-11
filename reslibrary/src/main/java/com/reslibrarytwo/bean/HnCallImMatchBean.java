package com.reslibrarytwo.bean;

/**
 * 匹配消息
 */
public class HnCallImMatchBean {

    private String type;
    private String msg;
    private HnCallVoiceBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public HnCallVoiceBean getData() {
        return data;
    }

    public void setData(HnCallVoiceBean data) {
        this.data = data;
    }


}
