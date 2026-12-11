package com.reslibrarytwo.bean;

import java.io.Serializable;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：本地图片类
 * 创建人：刘勇
 * 创建时间：2017/3/13 14：00
 * 修改备注：
 * Version:  1.0.0
 */

public class HnLocalImageModel implements Serializable {
    public static final String ADD="add";

    public static final String LOCAL_PATH="localPath";
    public static final String URL_PATH="urlPath";

    private String url;
    private String type;
    private String statue;


    public HnLocalImageModel() {
    }

    public HnLocalImageModel(String url, String type) {
        this.url = url;
        this.type = type;
    }

    public HnLocalImageModel(String url, String type, String statue) {
        this.url = url;
        this.type = type;
        this.statue = statue;
    }

    public String getStatue() {
        return statue;
    }

    public void setStatue(String statue) {
        this.statue = statue;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
