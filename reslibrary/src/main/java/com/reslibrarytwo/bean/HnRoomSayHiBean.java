package com.reslibrarytwo.bean;

public class HnRoomSayHiBean {
    private String user_id;
    private String user_gender;

    public HnRoomSayHiBean(String user_id, String user_gender) {
        this.user_id = user_id;
        this.user_gender = user_gender;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getUser_gender() {
        return user_gender;
    }

    public void setUser_gender(String user_gender) {
        this.user_gender = user_gender;
    }
}
