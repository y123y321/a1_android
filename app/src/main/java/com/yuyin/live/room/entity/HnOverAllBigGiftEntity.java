package com.yuyin.live.room.entity;

/**
 */

public class HnOverAllBigGiftEntity {
    private String sendUserName;
    private String sendUserAvatar;
    private String sendUserId;
    private String incomeName;
    private String giftName;
    private String giftLogo;
    private String giftNum;

    public HnOverAllBigGiftEntity() {

    }

    public HnOverAllBigGiftEntity(String sendUserName, String sendUserAvatar, String sendUserId, String incomeName, String giftName, String giftLogo, String giftNum) {
        this.sendUserName = sendUserName;
        this.sendUserAvatar = sendUserAvatar;
        this.sendUserId = sendUserId;
        this.incomeName = incomeName;
        this.giftName = giftName;
        this.giftLogo = giftLogo;
        this.giftNum = giftNum;
    }

    public String getSendUserName() {
        return sendUserName;
    }

    public void setSendUserName(String sendUserName) {
        this.sendUserName = sendUserName;
    }

    public String getSendUserAvatar() {
        return sendUserAvatar;
    }

    public void setSendUserAvatar(String sendUserAvatar) {
        this.sendUserAvatar = sendUserAvatar;
    }

    public String getSendUserId() {
        return sendUserId;
    }

    public void setSendUserId(String sendUserId) {
        this.sendUserId = sendUserId;
    }

    public String getIncomeName() {
        return incomeName;
    }

    public void setIncomeName(String incomeName) {
        this.incomeName = incomeName;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getGiftLogo() {
        return giftLogo;
    }

    public void setGiftLogo(String giftLogo) {
        this.giftLogo = giftLogo;
    }

    public String getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(String giftNum) {
        this.giftNum = giftNum;
    }
}
