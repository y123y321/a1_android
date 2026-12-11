package com.reslibrarytwo.model;

public class HnSkillNowCallMoreModel {

    private int id;
    private String content;
    private boolean isCheck = false;

    public HnSkillNowCallMoreModel(int id, String content, boolean isCheck) {
        this.id = id;
        this.content = content;
        this.isCheck = isCheck;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isCheck() {
        return isCheck;
    }

    public void setCheck(boolean check) {
        isCheck = check;
    }
}
