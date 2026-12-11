package com.yuyin.live.room.entity;

import java.util.List;

public class HnIntimacyRelationEnterNotifyEntity {


    /**
     * notify : 别偷我头像的挚友、吐鲁番的老相的小跟班 四零一 进入了房间
     * color_text : [{"text":"挚友","color":"#00FFEB"},{"text":"小跟班","color":"#00FFEB"},{"text":"四零一","color":"#00FFEB"}]
     */

    private String notify;
    private List<ColorTextBean> color_text;

    public String getNotify() {
        return notify;
    }

    public void setNotify(String notify) {
        this.notify = notify;
    }

    public List<ColorTextBean> getColor_text() {
        return color_text;
    }

    public void setColor_text(List<ColorTextBean> color_text) {
        this.color_text = color_text;
    }

    public static class ColorTextBean {
        /**
         * text : 挚友
         * color : #00FFEB
         */

        private String text;
        private String color;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }
    }
}
