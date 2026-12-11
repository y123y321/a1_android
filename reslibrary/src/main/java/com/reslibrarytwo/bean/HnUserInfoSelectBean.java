package com.reslibrarytwo.bean;

/**
 */

public class HnUserInfoSelectBean {
    private String content;
    private boolean isChoose=false;

    public HnUserInfoSelectBean(String content, boolean isChoose) {
        this.content = content;
        this.isChoose = isChoose;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isChoose() {
        return isChoose;
    }

    public void setChoose(boolean choose) {
        isChoose = choose;
    }
}
