package com.reslibrarytwo.bean;

/**
 */

public class HnMessageHeadBean {
    public static final int TYPE_NOTICE = 0;
    public static final int TYPE_INTERACTION = 1;
    public static final int TYPE_STRANGER = 2;

    private int num;
    private String name;
    private int position;
    private String time;
    private String content;

    public HnMessageHeadBean() {
    }

    public HnMessageHeadBean(String name,int num , int position,String time,String content) {
        this.num = num;
        this.name = name;
        this.position = position;
        this.time = time;
        this.content = content;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getNum() {
        if(num<0)num=0;
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
