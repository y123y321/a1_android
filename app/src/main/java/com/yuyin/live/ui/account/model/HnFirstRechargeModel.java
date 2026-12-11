package com.yuyin.live.ui.account.model;

public class HnFirstRechargeModel {

    private int iconRes;
    private String title;

    public HnFirstRechargeModel(int iconRes, String title) {
        this.iconRes = iconRes;
        this.title = title;
    }

    public int getIconRes() {
        return iconRes;
    }

    public void setIconRes(int iconRes) {
        this.iconRes = iconRes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
