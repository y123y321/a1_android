package com.yuyin.live.ui.skill.model;

public class HnPriceFilterModel {

    private String id;
    private String text;
    private boolean isCheck;

    public HnPriceFilterModel(String id,String text, boolean isCheck) {
        this.id = id;
        this.text = text;
        this.isCheck = isCheck;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isCheck() {
        return isCheck;
    }

    public void setCheck(boolean check) {
        isCheck = check;
    }
}
