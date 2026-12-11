package com.reslibrarytwo.bean;

public class HnOrderTimeSelectBean {
    private String time;
    private boolean today;
    private long timestamp;
    public HnOrderTimeSelectBean() {
    }
    public HnOrderTimeSelectBean(String time, boolean today,long timestamp) {
        this.time = time;
        this.today = today;
        this.timestamp = timestamp;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }



    public boolean isToday() {
        return today;
    }

    public void setToday(boolean today) {
        this.today = today;
    }
}
