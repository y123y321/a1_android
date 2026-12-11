package com.yuyin.live.model;

public class HnSettingSayHelloModel {

    private int id;//0：主色背景  其他：白色
    private String status;
    private String content;

    public HnSettingSayHelloModel(int id,String content) {
        this.content = content;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
