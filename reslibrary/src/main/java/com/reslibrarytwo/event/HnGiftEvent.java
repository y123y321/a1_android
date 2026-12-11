package com.reslibrarytwo.event;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/**
 */

public class HnGiftEvent implements Parcelable {
    public static final String ClearSelect="clearSelect";

    private String giftId;
    private String giftName;
    private String giftCoin;
    private String giftImage;
    private String giftSource;
    private String giftBackpackId;
    private String giftType;
    private String backGiftNum = "0";
    private boolean isBackpack = false;
    private boolean isIntegral=false;
    private String giftScore;
    private boolean giftDrawFlg;
    private String wallShowDay="0";
    private String gift_fans_group_level;
    private boolean giftWallFlg=false;
    private boolean notSendMineFlg=true;
    private boolean canDouble=true;
    private String knapsack_category;
    private String blindBoxV2ConfigId;
    private String blindBoxV2Name;
    private String blindBoxV2Logo;
    private String blindBoxV2OpenUrl;
    private String blindBoxV2RuleUrl;
    private String blindBoxV2RuleImageUrl;
    private String blindBoxV2DrawCost;

    public HnGiftEvent() {
    }
    public HnGiftEvent(String giftId, String giftCoin, String giftImage) {
        this.giftId = giftId;
        this.giftCoin = giftCoin;
        this.giftImage = giftImage;
        this.isBackpack = false;
        this.notSendMineFlg = false;
    }
    public HnGiftEvent(String giftId, String giftName, String giftCoin, String giftImage, String giftSource) {
        this.giftId = giftId;
        this.giftName = giftName;
        this.giftCoin = giftCoin;
        this.giftImage = giftImage;
        this.giftSource = giftSource;
        this.isBackpack = false;
        this.notSendMineFlg = false;
    }
    public HnGiftEvent(String giftId, String giftName, String giftCoin, String giftImage, String giftSource,String giftScore,
                       boolean isIntegral,boolean giftDrawFlg,boolean giftWallFlg,String wallShowDay,String giftType,boolean canDouble) {
        this.giftId = giftId;
        this.giftName = giftName;
        this.giftCoin = giftCoin;
        this.giftImage = giftImage;
        this.giftSource = giftSource;
        this.giftScore=giftScore;
        this.isIntegral=isIntegral;
        this.isBackpack = false;
        this.giftDrawFlg = giftDrawFlg;
        this.giftWallFlg=giftWallFlg;
        this.wallShowDay=wallShowDay;
        this.giftType=giftType;
        this.canDouble=canDouble;
        this.notSendMineFlg = false;
    }

    public HnGiftEvent(String giftId, String giftName, String giftCoin,
                       String giftImage, String giftSource,String giftScore,
                       boolean isIntegral,boolean giftDrawFlg,boolean giftWallFlg,
                       String wallShowDay,String giftType,boolean canDouble,String gift_fans_group_level) {
        this.giftId = giftId;
        this.giftName = giftName;
        this.giftCoin = giftCoin;
        this.giftImage = giftImage;
        this.giftSource = giftSource;
        this.giftScore=giftScore;
        this.isIntegral=isIntegral;
        this.isBackpack = false;
        this.giftDrawFlg = giftDrawFlg;
        this.giftWallFlg=giftWallFlg;
        this.wallShowDay=wallShowDay;
        this.giftType=giftType;
        this.canDouble=canDouble;
        this.gift_fans_group_level=gift_fans_group_level;
        this.notSendMineFlg = false;
    }

    public HnGiftEvent(String giftId, String giftName, String giftCoin, String giftImage, String giftSource,
                       String giftBackpackId, String backGiftNum, boolean isBackpack,boolean notSendMineFlg,
                       String giftType,String knapsack_category,boolean canDouble) {
        this.giftId = giftId;
        this.giftName = giftName;
        this.giftCoin = giftCoin;
        this.giftImage = giftImage;
        this.giftSource = giftSource;
        this.giftBackpackId = giftBackpackId;
        this.backGiftNum = backGiftNum;
        this.isBackpack = isBackpack;
        this.giftDrawFlg = false;
        this.giftWallFlg=false;
        this.notSendMineFlg = notSendMineFlg;
        this.giftType=giftType;

        this.knapsack_category=knapsack_category;
        this.canDouble=canDouble;
    }

    public String getKnapsack_category() {
        return knapsack_category;
    }

    public String getBlindBoxV2ConfigId() {
        return blindBoxV2ConfigId;
    }

    public void setBlindBoxV2ConfigId(String blindBoxV2ConfigId) {
        this.blindBoxV2ConfigId = blindBoxV2ConfigId;
    }

    public String getBlindBoxV2Name() {
        return blindBoxV2Name;
    }

    public void setBlindBoxV2Name(String blindBoxV2Name) {
        this.blindBoxV2Name = blindBoxV2Name;
    }

    public String getBlindBoxV2Logo() {
        return blindBoxV2Logo;
    }

    public void setBlindBoxV2Logo(String blindBoxV2Logo) {
        this.blindBoxV2Logo = blindBoxV2Logo;
    }

    public String getBlindBoxV2OpenUrl() {
        return blindBoxV2OpenUrl;
    }

    public void setBlindBoxV2OpenUrl(String blindBoxV2OpenUrl) {
        this.blindBoxV2OpenUrl = blindBoxV2OpenUrl;
    }

    public String getBlindBoxV2RuleUrl() { return blindBoxV2RuleUrl; }
    public void setBlindBoxV2RuleUrl(String ruleUrl) { blindBoxV2RuleUrl = ruleUrl; }
    public String getBlindBoxV2RuleImageUrl() { return blindBoxV2RuleImageUrl; }
    public void setBlindBoxV2RuleImageUrl(String imageUrl) { blindBoxV2RuleImageUrl = imageUrl; }

    public String getBlindBoxV2DrawCost() {
        return blindBoxV2DrawCost;
    }

    public void setBlindBoxV2DrawCost(String blindBoxV2DrawCost) {
        this.blindBoxV2DrawCost = blindBoxV2DrawCost;
    }

    public void setKnapsack_category(String knapsack_category) {
        this.knapsack_category = knapsack_category;
    }

    public String getGift_fans_group_level() {
        return gift_fans_group_level;
    }

    public void setGift_fans_group_level(String gift_fans_group_level) {
        this.gift_fans_group_level = gift_fans_group_level;
    }

    public boolean isCanDouble() {
        return canDouble;
    }

    public void setCanDouble(boolean canDouble) {
        this.canDouble = canDouble;
    }

    public boolean isNotSendMineFlg() {
        return notSendMineFlg;
    }

    public void setNotSendMineFlg(boolean notSendMineFlg) {
        this.notSendMineFlg = notSendMineFlg;
    }

    public String getGiftType() {
        return giftType;
    }

    public void setGiftType(String giftType) {
        this.giftType = giftType;
    }

    public String getWallShowDay() {
        return wallShowDay;
    }

    public void setWallShowDay(String wallShowDay) {
        this.wallShowDay = wallShowDay;
    }

    public boolean isGiftWallFlg() {
        return giftWallFlg;
    }

    public void setGiftWallFlg(boolean giftWallFlg) {
        this.giftWallFlg = giftWallFlg;
    }

    public boolean isBigGift() {
        if (TextUtils.isEmpty(giftSource) ) return false;
        return true;
    }

    public boolean isGiftDrawFlg() {
        return giftDrawFlg;
    }

    public void setGiftDrawFlg(boolean giftDrawFlg) {
        this.giftDrawFlg = giftDrawFlg;
    }

    public boolean isIntegral() {
        return isIntegral;
    }

    public void setIntegral(boolean integral) {
        isIntegral = integral;
    }

    public String getGiftScore() {
        return giftScore;
    }

    public void setGiftScore(String giftScore) {
        this.giftScore = giftScore;
    }

    public String getBackGiftNum() {
        return backGiftNum;
    }

    public void setBackGiftNum(String backGiftNum) {
        this.backGiftNum = backGiftNum;
    }

    public String getGiftBackpackId() {
        return giftBackpackId;
    }

    public void setGiftBackpackId(String giftBackpackId) {
        this.giftBackpackId = giftBackpackId;
    }

    public boolean isBackpack() {
        return isBackpack;
    }

    public void setBackpack(boolean backpack) {
        isBackpack = backpack;
    }

    public String getGiftSource() {
        return giftSource;
    }

    public void setGiftSource(String giftSource) {
        this.giftSource = giftSource;
    }

    public String getGiftImage() {
        return giftImage;
    }

    public void setGiftImage(String giftImage) {
        this.giftImage = giftImage;
    }

    public String getGiftId() {
        return giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getGiftCoin() {
        if(TextUtils.isEmpty(giftCoin))giftCoin="0";
        return giftCoin;
    }

    public void setGiftCoin(String giftCoin) {
        this.giftCoin = giftCoin;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.giftId);
        dest.writeString(this.giftName);
        dest.writeString(this.giftCoin);
        dest.writeString(this.giftImage);
        dest.writeString(this.giftSource);
        dest.writeString(this.giftBackpackId);
        dest.writeString(this.backGiftNum);
        dest.writeByte(this.isBackpack ? (byte) 1 : (byte) 0);
        dest.writeByte(this.isIntegral ? (byte) 1 : (byte) 0);
        dest.writeString(this.giftScore);
        dest.writeByte(this.giftDrawFlg ? (byte) 1 : (byte) 0);
        dest.writeString(this.wallShowDay);
        dest.writeByte(this.giftWallFlg ? (byte) 1 : (byte) 0);
        dest.writeString(this.knapsack_category);
        dest.writeString(this.blindBoxV2ConfigId);
        dest.writeString(this.blindBoxV2Name);
        dest.writeString(this.blindBoxV2Logo);
        dest.writeString(this.blindBoxV2OpenUrl);
        dest.writeString(this.blindBoxV2DrawCost);
        dest.writeString(this.blindBoxV2RuleUrl);
        dest.writeString(this.blindBoxV2RuleImageUrl);
    }

    protected HnGiftEvent(Parcel in) {
        this.giftId = in.readString();
        this.giftName = in.readString();
        this.giftCoin = in.readString();
        this.giftImage = in.readString();
        this.giftSource = in.readString();
        this.giftBackpackId = in.readString();
        this.backGiftNum = in.readString();
        this.isBackpack = in.readByte() != 0;
        this.isIntegral = in.readByte() != 0;
        this.giftScore = in.readString();
        this.giftDrawFlg = in.readByte() != 0;
        this.wallShowDay = in.readString();
        this.giftWallFlg = in.readByte() != 0;
        this.knapsack_category = in.readString();
        this.blindBoxV2ConfigId = in.readString();
        this.blindBoxV2Name = in.readString();
        this.blindBoxV2Logo = in.readString();
        this.blindBoxV2OpenUrl = in.readString();
        this.blindBoxV2DrawCost = in.readString();
        this.blindBoxV2RuleUrl = in.readString();
        this.blindBoxV2RuleImageUrl = in.readString();
    }

    public static final Creator<HnGiftEvent> CREATOR = new Creator<HnGiftEvent>() {
        @Override
        public HnGiftEvent createFromParcel(Parcel source) {
            return new HnGiftEvent(source);
        }

        @Override
        public HnGiftEvent[] newArray(int size) {
            return new HnGiftEvent[size];
        }
    };
}
