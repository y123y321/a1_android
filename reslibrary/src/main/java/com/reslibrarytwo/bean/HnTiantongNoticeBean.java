package com.reslibrarytwo.bean;

import java.util.List;

/**
 * 玩柚公告
 */
public class HnTiantongNoticeBean {

    private String title;
    private String content;
    private String create_time;
    private List<String> app_flg;

    public String getCreate_time() {
        return create_time;
    }

    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<String> getApp_flg() {
        return app_flg;
    }

    public void setApp_flg(List<String> app_flg) {
        this.app_flg = app_flg;
    }
}
