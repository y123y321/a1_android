package com.yuyin.live.ui.relationship.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRelationShipTypeModel extends BaseResponseModel {


    /**
     * d : {"list":[{"intimacy_category_id":"5","intimacy_category_name":"情侣","intimacy_category_price":"5200","intimacy_category_declaration":"我们是情侣","intimacy_category_intimacy_sort":"0","intimacy_category_icon_1":"","intimacy_category_icon_2":"","intimacy_category_icon_3":"","intimacy_category_space_bg":"","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"male_female","intimacy_category_num":"1","intimacy_category_status":"0","intimacy_category_create_time":"0","intimacy_category_update_time":"0","error_msg":""},{"intimacy_category_id":"3","intimacy_category_name":"闺蜜","intimacy_category_price":"1990","intimacy_category_declaration":"我们是好闺蜜","intimacy_category_intimacy_sort":"1","intimacy_category_icon_1":"","intimacy_category_icon_2":"","intimacy_category_icon_3":"","intimacy_category_space_bg":"","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"female_female","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"0","intimacy_category_update_time":"0","error_msg":"该关系需要双方都是女生才可以建立~"},{"intimacy_category_id":"2","intimacy_category_name":"兄弟","intimacy_category_price":"990","intimacy_category_declaration":"我们是好兄弟","intimacy_category_intimacy_sort":"2","intimacy_category_icon_1":"","intimacy_category_icon_2":"","intimacy_category_icon_3":"","intimacy_category_space_bg":"","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"male_male","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"0","intimacy_category_update_time":"0","error_msg":"该关系需要双方都是男生才可以建立~"},{"intimacy_category_id":"4","intimacy_category_name":"挚友","intimacy_category_price":"2900","intimacy_category_declaration":"我们是挚友","intimacy_category_intimacy_sort":"3","intimacy_category_icon_1":"","intimacy_category_icon_2":"","intimacy_category_icon_3":"","intimacy_category_space_bg":"","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"2","intimacy_category_status":"0","intimacy_category_create_time":"0","intimacy_category_update_time":"0","error_msg":""},{"intimacy_category_id":"1","intimacy_category_name":"小跟班","intimacy_category_price":"300","intimacy_category_declaration":"他是我的小跟班","intimacy_category_intimacy_sort":"4","intimacy_category_icon_1":"","intimacy_category_icon_2":"","intimacy_category_icon_3":"","intimacy_category_space_bg":"","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"1000","intimacy_category_status":"0","intimacy_category_create_time":"0","intimacy_category_update_time":"0","error_msg":""}]}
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
             * intimacy_category_id : 5
             * intimacy_category_name : 情侣
             * intimacy_category_price : 5200
             * intimacy_category_declaration : 我们是情侣
             * intimacy_category_intimacy_sort : 0
             * intimacy_category_icon_1 :
             * intimacy_category_icon_2 :
             * intimacy_category_icon_3 :
             * intimacy_category_space_bg :
             * intimacy_category_enter_room_url :
             * intimacy_category_seat_url :
             * intimacy_category_gender : male_female
             * intimacy_category_num : 1
             * intimacy_category_status : 0
             * intimacy_category_create_time : 0
             * intimacy_category_update_time : 0
             * error_msg :
             */

            private String intimacy_category_id;
            private String intimacy_category_name;
            private String intimacy_category_price;
            private String intimacy_category_declaration;
            private String intimacy_category_intimacy_sort;
            private String intimacy_category_icon_1;
            private String intimacy_category_icon_2;
            private String intimacy_category_icon_3;
            private String intimacy_category_space_bg;
            private String intimacy_category_enter_room_url;
            private String intimacy_category_seat_url;
            private String intimacy_category_gender;
            private String intimacy_category_num;
            private String intimacy_category_status;
            private String intimacy_category_create_time;
            private String intimacy_category_update_time;
            private String error_msg;

            private String intimacy_category_avatar;
            private String intimacy_category_text_color;
            private String intimacy_category_bg_color;
            private String intimacy_category_split_coin;

            protected ListBean(Parcel in) {
                intimacy_category_id = in.readString();
                intimacy_category_name = in.readString();
                intimacy_category_price = in.readString();
                intimacy_category_declaration = in.readString();
                intimacy_category_intimacy_sort = in.readString();
                intimacy_category_icon_1 = in.readString();
                intimacy_category_icon_2 = in.readString();
                intimacy_category_icon_3 = in.readString();
                intimacy_category_space_bg = in.readString();
                intimacy_category_enter_room_url = in.readString();
                intimacy_category_seat_url = in.readString();
                intimacy_category_gender = in.readString();
                intimacy_category_num = in.readString();
                intimacy_category_status = in.readString();
                intimacy_category_create_time = in.readString();
                intimacy_category_update_time = in.readString();
                error_msg = in.readString();
                intimacy_category_avatar = in.readString();
                intimacy_category_text_color = in.readString();
                intimacy_category_bg_color = in.readString();
                intimacy_category_split_coin = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(intimacy_category_id);
                dest.writeString(intimacy_category_name);
                dest.writeString(intimacy_category_price);
                dest.writeString(intimacy_category_declaration);
                dest.writeString(intimacy_category_intimacy_sort);
                dest.writeString(intimacy_category_icon_1);
                dest.writeString(intimacy_category_icon_2);
                dest.writeString(intimacy_category_icon_3);
                dest.writeString(intimacy_category_space_bg);
                dest.writeString(intimacy_category_enter_room_url);
                dest.writeString(intimacy_category_seat_url);
                dest.writeString(intimacy_category_gender);
                dest.writeString(intimacy_category_num);
                dest.writeString(intimacy_category_status);
                dest.writeString(intimacy_category_create_time);
                dest.writeString(intimacy_category_update_time);
                dest.writeString(error_msg);
                dest.writeString(intimacy_category_avatar);
                dest.writeString(intimacy_category_text_color);
                dest.writeString(intimacy_category_bg_color);
                dest.writeString(intimacy_category_split_coin);
            }

            @Override
            public int describeContents() {
                return 0;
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

            public String getIntimacy_category_avatar() {
                return intimacy_category_avatar;
            }

            public void setIntimacy_category_avatar(String intimacy_category_avatar) {
                this.intimacy_category_avatar = intimacy_category_avatar;
            }

            public String getIntimacy_category_text_color() {
                return intimacy_category_text_color;
            }

            public void setIntimacy_category_text_color(String intimacy_category_text_color) {
                this.intimacy_category_text_color = intimacy_category_text_color;
            }

            public String getIntimacy_category_bg_color() {
                return intimacy_category_bg_color;
            }

            public void setIntimacy_category_bg_color(String intimacy_category_bg_color) {
                this.intimacy_category_bg_color = intimacy_category_bg_color;
            }

            public String getIntimacy_category_split_coin() {
                return intimacy_category_split_coin;
            }

            public void setIntimacy_category_split_coin(String intimacy_category_split_coin) {
                this.intimacy_category_split_coin = intimacy_category_split_coin;
            }

            public String getIntimacy_category_id() {
                return intimacy_category_id;
            }

            public void setIntimacy_category_id(String intimacy_category_id) {
                this.intimacy_category_id = intimacy_category_id;
            }

            public String getIntimacy_category_name() {
                return intimacy_category_name;
            }

            public void setIntimacy_category_name(String intimacy_category_name) {
                this.intimacy_category_name = intimacy_category_name;
            }

            public String getIntimacy_category_price() {
                return intimacy_category_price;
            }

            public void setIntimacy_category_price(String intimacy_category_price) {
                this.intimacy_category_price = intimacy_category_price;
            }

            public String getIntimacy_category_declaration() {
                return intimacy_category_declaration;
            }

            public void setIntimacy_category_declaration(String intimacy_category_declaration) {
                this.intimacy_category_declaration = intimacy_category_declaration;
            }

            public String getIntimacy_category_intimacy_sort() {
                return intimacy_category_intimacy_sort;
            }

            public void setIntimacy_category_intimacy_sort(String intimacy_category_intimacy_sort) {
                this.intimacy_category_intimacy_sort = intimacy_category_intimacy_sort;
            }

            public String getIntimacy_category_icon_1() {
                return intimacy_category_icon_1;
            }

            public void setIntimacy_category_icon_1(String intimacy_category_icon_1) {
                this.intimacy_category_icon_1 = intimacy_category_icon_1;
            }

            public String getIntimacy_category_icon_2() {
                return intimacy_category_icon_2;
            }

            public void setIntimacy_category_icon_2(String intimacy_category_icon_2) {
                this.intimacy_category_icon_2 = intimacy_category_icon_2;
            }

            public String getIntimacy_category_icon_3() {
                return intimacy_category_icon_3;
            }

            public void setIntimacy_category_icon_3(String intimacy_category_icon_3) {
                this.intimacy_category_icon_3 = intimacy_category_icon_3;
            }

            public String getIntimacy_category_space_bg() {
                return intimacy_category_space_bg;
            }

            public void setIntimacy_category_space_bg(String intimacy_category_space_bg) {
                this.intimacy_category_space_bg = intimacy_category_space_bg;
            }

            public String getIntimacy_category_enter_room_url() {
                return intimacy_category_enter_room_url;
            }

            public void setIntimacy_category_enter_room_url(String intimacy_category_enter_room_url) {
                this.intimacy_category_enter_room_url = intimacy_category_enter_room_url;
            }

            public String getIntimacy_category_seat_url() {
                return intimacy_category_seat_url;
            }

            public void setIntimacy_category_seat_url(String intimacy_category_seat_url) {
                this.intimacy_category_seat_url = intimacy_category_seat_url;
            }

            public String getIntimacy_category_gender() {
                return intimacy_category_gender;
            }

            public void setIntimacy_category_gender(String intimacy_category_gender) {
                this.intimacy_category_gender = intimacy_category_gender;
            }

            public String getIntimacy_category_num() {
                return intimacy_category_num;
            }

            public void setIntimacy_category_num(String intimacy_category_num) {
                this.intimacy_category_num = intimacy_category_num;
            }

            public String getIntimacy_category_status() {
                return intimacy_category_status;
            }

            public void setIntimacy_category_status(String intimacy_category_status) {
                this.intimacy_category_status = intimacy_category_status;
            }

            public String getIntimacy_category_create_time() {
                return intimacy_category_create_time;
            }

            public void setIntimacy_category_create_time(String intimacy_category_create_time) {
                this.intimacy_category_create_time = intimacy_category_create_time;
            }

            public String getIntimacy_category_update_time() {
                return intimacy_category_update_time;
            }

            public void setIntimacy_category_update_time(String intimacy_category_update_time) {
                this.intimacy_category_update_time = intimacy_category_update_time;
            }

            public String getError_msg() {
                return error_msg;
            }

            public void setError_msg(String error_msg) {
                this.error_msg = error_msg;
            }
        }
    }
}
