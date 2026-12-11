package com.yuyin.live.room.view.giftMarquee;

/**
 */

public class HnGiftMarqueeBean {
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    private String sendName;
    private String incomeName;
    private String giftName;
    private String giftNum;
    private String giftLogo;
    private String giftCoin;
    public HnGiftMarqueeBean() {
    }
    public HnGiftMarqueeBean(String sendName, String incomeName, String giftName, String giftNum, String giftLogo, String giftCoin) {
        this.sendName = sendName;
        this.incomeName = incomeName;
        this.giftName = giftName;
        this.giftNum = giftNum;
        this.giftLogo = giftLogo;
        this.giftCoin = giftCoin;
    }

    public String getSendName() {
        return sendName;
    }

    public void setSendName(String sendName) {
        this.sendName = sendName;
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

    public String getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(String giftNum) {
        this.giftNum = giftNum;
    }

    public String getGiftLogo() {
        return giftLogo;
    }

    public void setGiftLogo(String giftLogo) {
        this.giftLogo = giftLogo;
    }

    public String getGiftCoin() {
        return giftCoin;
    }

    public void setGiftCoin(String giftCoin) {
        this.giftCoin = giftCoin;
    }
}
