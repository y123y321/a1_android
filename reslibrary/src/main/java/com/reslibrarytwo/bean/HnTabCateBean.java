package com.reslibrarytwo.bean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 * 类描述：视频分类
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnTabCateBean {


    /**
     * d : {"video_category":[{"id":"1","name":"热门"}]}
     */


    public HnTabCateBean(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public HnTabCateBean(String type, String name, String id) {
        this.id = id;
        this.name = name;
        this.type = type;
    }
    public HnTabCateBean(String type, String name, int pos) {
        this.pos = pos;
        this.name = name;
        this.type = type;
    }
    public HnTabCateBean(int  pos, String name) {
        this.pos = pos;
        this.name = name;
    }
    /**
     * id : 1
     * name : 热门
     */

    private String id;
    private String logo;
    private String name;
    private String type;
    private int pos=0;
    private Object obj;

    public Object getObj() {
        return obj;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }

    public int getPos() {
        return pos;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
