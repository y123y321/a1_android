package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnRoomGameMethodModel {

    /**
     * d : {"list":[{"room_game_id":"16","room_game_config_id":"0","room_game_name":"添加游戏","room_game_detail":"添加游戏"},{"room_game_id":"15","room_game_config_id":"4","room_game_name":"逛三园","room_game_detail":"从第一个人开始说，今天我们逛3园（果园、菜园、动物园），按照顺序往下接，不能和别人重复，不能说不符合园子里的东西。说错的人接受惩罚，老板说错刷礼物"},{"room_game_id":"14","room_game_config_id":"1","room_game_name":"场景小游戏","room_game_detail":"电影经典剧情表演，支持方言表达"}]}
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

        public static class ListBean implements Parcelable {
            /**
             * room_game_id : 16
             * room_game_config_id : 0
             * room_game_name : 添加游戏
             * room_game_detail : 添加游戏
             */

            private String room_game_id;
            private String room_game_config_id;
            private String room_game_name;
            private String room_game_detail;

            protected ListBean(Parcel in) {
                room_game_id = in.readString();
                room_game_config_id = in.readString();
                room_game_name = in.readString();
                room_game_detail = in.readString();
            }

            public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel in) {
                    return new ListBean(in);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };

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

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(room_game_id);
                dest.writeString(room_game_config_id);
                dest.writeString(room_game_name);
                dest.writeString(room_game_detail);
            }
        }
    }
}
