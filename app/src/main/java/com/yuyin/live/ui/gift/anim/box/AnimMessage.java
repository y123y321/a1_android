package com.yuyin.live.ui.gift.anim.box;


import java.util.Comparator;

public class AnimMessage  {

    private String giftType = "";
    private String cfm;
    private String userName;
    private int giftDesc;
    private String headUrl;
    private String userId;
    private int giftNum;
    private boolean isComboAnimationOver;
    private long updateTime;
    private String couponName;
    private String giftName;
    private String giftTitle;
    private String giftLogo;
    private String giftId;
    private String toUserId;
    private String toUserName;
    private String treasureName;  //宝箱名称
    private long current_time;
    private int treasure_combo_times;
    public AnimMessage(){}
    public AnimMessage(String userId,String userName,  String headUrl, int giftNum, String giftname,String giftLogo,String giftId,String toUserId,String toUserName,String treasureName,long current_time,int treasure_combo_times){
        this.userId = userId;
        this.userName = userName;
        this.giftNum = giftNum;
        this.giftDesc = giftDesc;
        this.headUrl = headUrl;
        this.giftName = giftname;
        this.giftLogo = giftLogo;
        this.giftId = giftId;
        this.toUserId = toUserId;
        this.toUserName = toUserName;
        this.treasureName = treasureName;
        this.current_time = current_time;
        this.treasure_combo_times = treasure_combo_times;
    }

    public int getTreasure_combo_times() {
        return treasure_combo_times;
    }

    public void setTreasure_combo_times(int treasure_combo_times) {
        this.treasure_combo_times = treasure_combo_times;
    }

    public long getCurrent_time() {
        return current_time;
    }

    public void setCurrent_time(long current_time) {
        this.current_time = current_time;
    }

    public String getTreasureName() {
        return treasureName;
    }

    public void setTreasureName(String treasureName) {
        this.treasureName = treasureName;
    }

    public String getGiftId() {
        return giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }

    public String getToUserName() {
        return toUserName;
    }

    public void setToUserName(String toUserName) {
        this.toUserName = toUserName;
    }

    public String getGiftLogo() {
        return giftLogo;
    }

    public void setGiftLogo(String giftLogo) {
        this.giftLogo = giftLogo;
    }

    public String getGiftType() {
        return giftType;
    }

    public void setGiftType(String giftType) {
        this.giftType = giftType;
    }

    public String getCfm() {
        return cfm;
    }

    public void setCfm(String cfm) {
        this.cfm = cfm;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getHeadUrl() {
        return headUrl;
    }

    public void setHeadUrl(String headUrl) {
        this.headUrl = headUrl;
    }

    public int getGiftDesc() {
        return giftDesc;
    }

    public void setGiftDesc(int giftDesc) {
        this.giftDesc = giftDesc;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(int giftNum) {
        this.giftNum = giftNum;
    }

    public boolean isComboAnimationOver() {
        return isComboAnimationOver;
    }

    public void setComboAnimationOver(boolean comboAnimationOver) {
        isComboAnimationOver = comboAnimationOver;
    }

    public long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }


    public String getGiftTitle() {
        return giftTitle;
    }

    public void setGiftTitle(String giftTitle) {
        this.giftTitle = giftTitle;
    }



}
