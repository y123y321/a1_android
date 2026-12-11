package com.reslibrarytwo.event;

/**
 */

public class HnSearchEvent {
    private String key;
    private int position;
    public HnSearchEvent() {

    }

    public HnSearchEvent(String key,int position) {
        this.key = key;
        this.position=position;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
}
