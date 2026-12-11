package com.hn.library;

public class PushBean {

    private String content;
    private String time;

    public PushBean(String content) {
        this.content = content;
    }

    public PushBean(String content, String time) {
        this.content = content;
        this.time = time;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
