package com.reslibrarytwo.model;

import com.chad.library.adapter.base.entity.MultiItemEntity;

public class HnSystemMessageItemBean  implements MultiItemEntity {
    private String show_type;
    private String show_info;
    private String target_type;
    private String show_target_info;


    public String getShow_type() {
        return show_type;
    }

    public void setShow_type(String show_type) {
        this.show_type = show_type;
    }

    public String getShow_info() {
        return show_info;
    }

    public void setShow_info(String show_info) {
        this.show_info = show_info;
    }

    public String getTarget_type() {
        return target_type;
    }

    public void setTarget_type(String target_type) {
        this.target_type = target_type;
    }

    public String getShow_target_info() {
        return show_target_info;
    }

    public void setShow_target_info(String show_target_info) {
        this.show_target_info = show_target_info;
    }

    @Override
    public int getItemType() {
        if("image".equals(show_type)){
            return 0;
        }
        return 1;
    }
}
