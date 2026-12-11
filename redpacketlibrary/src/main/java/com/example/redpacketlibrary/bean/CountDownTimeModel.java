package com.example.redpacketlibrary.bean;

public class CountDownTimeModel {
    private String displayTime;
    private int time;

    public CountDownTimeModel(String displayTime, int time) {
        this.displayTime = displayTime;
        this.time = time;
    }

    public String getDisplayTime() {
        return displayTime;
    }

    public void setDisplayTime(String displayTime) {
        this.displayTime = displayTime;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }
}
