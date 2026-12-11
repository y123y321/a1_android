package com.yuyin.live.ui.gift.biganim;

import android.graphics.Bitmap;

import com.yuyin.live.ui.gift.biganim.scrawl.GraffitiPosition;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;

import java.util.HashMap;
import java.util.List;

/**
 */

public class HnBigGiftBean {

    public HnBigGiftBean() {

    }

    public HnBigGiftBean(String userId,boolean isScrawl, List<GraffitiPosition> mPointData, HashMap<String,Bitmap> mBitmapData,
                         HnRoomImGiftMsgEntity.DataBean bean) {
        this.isScrawl = isScrawl;
        this.mPointData = mPointData;
        this.mBitmapData = mBitmapData;
        this.sendUserId = userId;
        this.bean = bean;
    }

    public HnBigGiftBean(String userId,String bigGiftUrl, String giftid, String giftName, String sendUserName) {
        this.bigGiftUrl = bigGiftUrl;
        this.giftid = giftid;
        this.sendUserName = sendUserName;
        this.giftName = giftName;
        this.isScrawl =false;
        this.sendUserId = userId;
    }

    public HnBigGiftBean(String userId,String giftid, String bigGiftAddress,
                         String bigGiftUrl, String giftName, String sendUserName,
                         String toUserName, int singleDuration,HnRoomImGiftMsgEntity.DataBean bean) {
        this.giftid = giftid;
        this.bigGiftAddress = bigGiftAddress;
        this.bigGiftUrl = bigGiftUrl;
        this.giftName = giftName;
        this.sendUserName = sendUserName;
        this.toUserName = toUserName;
        this.singleDuration = singleDuration;
        this.isScrawl =false;
        this.sendUserId = userId;
        this.bean = bean;
    }

    private String bigGiftAddress;
    private String bigGiftUrl;
    //视频礼物资源地址
    private String bigGiftUrlMp4;
    private String giftid;
    private String giftName;
    private String sendUserName;
    private String sendUserId;
    private String toUserName;
    private boolean isScrawl=false;
    private List<GraffitiPosition> mPointData;
    private HashMap<String,Bitmap> mBitmapData;
    private int singleDuration = 100;
    private HnRoomImGiftMsgEntity.DataBean bean;
    private String svgaGiftCachePath;

    public String getBigGiftUrlMp4() {
        return bigGiftUrlMp4;
    }

    public void setBigGiftUrlMp4(String bigGiftUrlMp4) {
        this.bigGiftUrlMp4 = bigGiftUrlMp4;
    }

    public String getSvgaGiftCachePath() {
        return svgaGiftCachePath;
    }

    public void setSvgaGiftCachePath(String svgaGiftCachePath) {
        this.svgaGiftCachePath = svgaGiftCachePath;
    }

    public HnRoomImGiftMsgEntity.DataBean getBean() {
        return bean;
    }

    public void setBean(HnRoomImGiftMsgEntity.DataBean bean) {
        this.bean = bean;
    }

    public String getSendUserId() {
        return sendUserId;
    }

    public void setSendUserId(String sendUserId) {
        this.sendUserId = sendUserId;
    }

    public boolean isScrawl() {
        return isScrawl;
    }

    public void setScrawl(boolean scrawl) {
        isScrawl = scrawl;
    }

    public List<GraffitiPosition> getmPointData() {
        return mPointData;
    }

    public void setmPointData(List<GraffitiPosition> mPointData) {
        this.mPointData = mPointData;
    }

    public HashMap<String, Bitmap> getmBitmapData() {
        return mBitmapData;
    }

    public void setmBitmapData(HashMap<String, Bitmap> mBitmapData) {
        this.mBitmapData = mBitmapData;
    }

    public String getGiftid() {
        return giftid;
    }

    public void setGiftid(String giftid) {
        this.giftid = giftid;
    }

    public String getBigGiftUrl() {
        return bigGiftUrl;
    }

    public void setBigGiftUrl(String bigGiftUrl) {
        this.bigGiftUrl = bigGiftUrl;
    }

    public int getSingleDuration() {
        return singleDuration;
    }

    public void setSingleDuration(int singleDuration) {
        this.singleDuration = singleDuration;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getSendUserName() {
        return sendUserName;
    }

    public void setSendUserName(String sendUserName) {
        this.sendUserName = sendUserName;
    }

    public String getToUserName() {
        return toUserName;
    }

    public void setToUserName(String toUserName) {
        this.toUserName = toUserName;
    }

    public String getBigGiftAddress() {
        return bigGiftAddress;
    }

    public void setBigGiftAddress(String bigGiftAddress) {
        this.bigGiftAddress = bigGiftAddress;
    }

}
