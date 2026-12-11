package com.reslibrarytwo.event;

/**
 */

public class HnSendMsgUpdataMsgListEvent {

    private String avater;
    private String name;
    private long time;
    private String content;
    private String toUserId;

    public HnSendMsgUpdataMsgListEvent() {
    }

    public HnSendMsgUpdataMsgListEvent(String avater, String name,  long time, String content, String toUserId) {
        this.avater = avater;
        this.name = name;
        this.time = time;
        this.content = content;
        this.toUserId = toUserId;
    }

    private String is_stranger;//是否是陌生人
    private boolean is_forbidden;//是否是陌生人

    public boolean getIs_forbidden() {
        return is_forbidden;
    }

    public void setIs_forbidden(boolean is_forbidden) {
        this.is_forbidden = is_forbidden;
    }

    public String getIs_stranger() {
        return is_stranger;
    }

    public void setIs_stranger(String is_stranger) {
        this.is_stranger = is_stranger;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getAvater() {
        return avater;
    }

    public void setAvater(String avater) {
        this.avater = avater;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }
}
