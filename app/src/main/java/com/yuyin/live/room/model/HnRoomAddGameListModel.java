package com.yuyin.live.room.model;

import java.util.List;

public class HnRoomAddGameListModel {

    /**
     * d : {"list":[{"room_game_id":"14","room_game_config_id":"1","selected":"Y","room_game_name":"场景小游戏","room_game_detail":"电影经典剧情表演，支持方言表达","type":"config"},{"room_game_id":"13","room_game_config_id":"2","selected":"N","room_game_name":"逢7必过","room_game_detail":"主持人在0-99的数字里面随机说一个数字，麦序往下接数字。当数字带7或者是7的倍数时候，需要说过。说错者接受惩罚。","type":"config"},{"room_game_id":"1","room_game_config_id":"3","selected":"N","room_game_name":"共享大脑","room_game_detail":"主持人发起一个词","type":"config"},{"room_game_id":"15","room_game_config_id":"4","selected":"Y","room_game_name":"逛三园","room_game_detail":"从第一个人开始说，今天我们逛3园（果园、菜园、动物园），按照顺序往下接，不能和别人重复，不能说不符合园子里的东西。说错的人接受惩罚，老板说错刷礼物","type":"config"},{"room_game_id":"16","room_game_config_id":"0","selected":"N","room_game_name":"添加游戏","room_game_detail":"添加游戏","type":"user"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * room_game_id : 14
             * room_game_config_id : 1
             * selected : Y
             * room_game_name : 场景小游戏
             * room_game_detail : 电影经典剧情表演，支持方言表达
             * type : config
             */

            private String room_game_id;
            private String room_game_config_id;
            private String selected;//swichbutton是否选中
            private String room_game_name;
            private String room_game_detail;
            private String type;

            private boolean isDelete;//是否显示删除
            private boolean isChecked;//单选按钮是否选中

            public boolean isChecked() {
                return isChecked;
            }

            public void setChecked(boolean checked) {
                isChecked = checked;
            }

            public boolean isDelete() {
                return isDelete;
            }

            public void setDelete(boolean delete) {
                isDelete = delete;
            }

            public String getRoom_game_id() {
                return room_game_id;
            }

            public void setRoom_game_id(String room_game_id) {
                this.room_game_id = room_game_id;
            }

            public String getRoom_game_config_id() {
                return room_game_config_id;
            }

            public void setRoom_game_config_id(String room_game_config_id) {
                this.room_game_config_id = room_game_config_id;
            }

            public String getSelected() {
                return selected;
            }

            public void setSelected(String selected) {
                this.selected = selected;
            }

            public String getRoom_game_name() {
                return room_game_name;
            }

            public void setRoom_game_name(String room_game_name) {
                this.room_game_name = room_game_name;
            }

            public String getRoom_game_detail() {
                return room_game_detail;
            }

            public void setRoom_game_detail(String room_game_detail) {
                this.room_game_detail = room_game_detail;
            }

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }
        }
    }
}
