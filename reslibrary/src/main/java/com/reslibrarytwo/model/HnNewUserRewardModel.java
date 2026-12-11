package com.reslibrarytwo.model;

public class HnNewUserRewardModel {

    private String gift_logo;
    private String gift_name;
    private String gift_num;

    public HnNewUserRewardModel(String gift_logo, String gift_name, String gift_num) {
        this.gift_logo = gift_logo;
        this.gift_name = gift_name;
        this.gift_num = gift_num;
    }

    public String getGift_logo() {
        return gift_logo;
    }

    public void setGift_logo(String gift_logo) {
        this.gift_logo = gift_logo;
    }

    public String getGift_name() {
        return gift_name;
    }

    public void setGift_name(String gift_name) {
        this.gift_name = gift_name;
    }

    public String getGift_num() {
        return gift_num;
    }

    public void setGift_num(String gift_num) {
        this.gift_num = gift_num;
    }
}
