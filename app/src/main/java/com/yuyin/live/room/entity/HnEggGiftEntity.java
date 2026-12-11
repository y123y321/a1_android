package com.yuyin.live.room.entity;

/**
 */

public class HnEggGiftEntity {
    private String userName;
    private String userAvatar;
    private String userId;
    private String coin;

    private String giftName;
    private String giftLogo;
    private String giftNum;

    private boolean isAllRoom = false;

    public HnEggGiftEntity() {

    }

    public HnEggGiftEntity(String userName, String userAvatar, String userId, String coin,
                           String giftName, String giftLogo, String giftNum, boolean isAllRoom) {
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.userId = userId;
        this.coin = coin;
        this.giftName = giftName;
        this.giftLogo = giftLogo;
        this.giftNum = giftNum;
        this.isAllRoom = isAllRoom;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getCoin() {
        return coin;
    }

    public void setCoin(String coin) {
        this.coin = coin;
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

    public boolean isAllRoom() {
        return isAllRoom;
    }

    public void setAllRoom(boolean allRoom) {
        isAllRoom = allRoom;
    }
}
