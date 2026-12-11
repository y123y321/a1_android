package com.yuyin.live.room.entity;

/**
 * 相亲动画
 */

public class HnBlindAnimBean {
    private HnRoomImMsgEntity.DataBean.SuccessListBean successBean;
    private HnMicSeatLocationEntity sendLoc;
    private HnMicSeatLocationEntity toLoc;
    private String svgaName;

    public HnBlindAnimBean(HnRoomImMsgEntity.DataBean.SuccessListBean successBean, HnMicSeatLocationEntity sendLoc, HnMicSeatLocationEntity toLoc) {
        this.successBean = successBean;
        this.sendLoc = sendLoc;
        this.toLoc = toLoc;
    }

    public String getSvgaName() {
        return svgaName;
    }

    public void setSvgaName(String svgaName) {
        this.svgaName = svgaName;
    }

    public HnRoomImMsgEntity.DataBean.SuccessListBean getSuccessBean() {
        return successBean;
    }

    public void setSuccessBean(HnRoomImMsgEntity.DataBean.SuccessListBean successBean) {
        this.successBean = successBean;
    }

    public HnMicSeatLocationEntity getSendLoc() {
        return sendLoc;
    }

    public void setSendLoc(HnMicSeatLocationEntity sendLoc) {
        this.sendLoc = sendLoc;
    }

    public HnMicSeatLocationEntity getToLoc() {
        return toLoc;
    }

    public void setToLoc(HnMicSeatLocationEntity toLoc) {
        this.toLoc = toLoc;
    }
}
