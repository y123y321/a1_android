package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class MyRelationModel extends BaseResponseModel {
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
    }

    public static class ListBean implements Parcelable {
        private String user_intimacy_id;
        private String user_intimacy_user_id;
        private String user_intimacy_to_user_id;
        private String user_intimacy_create_time;
        private String user_intimacy_category_id;
        private String user_intimacy_declaration;
        private String user_intimacy_intimacy_value;
        private String user_intimacy_end_timestamp;
        private String intimacy_category_id;
        private String intimacy_category_name;
        private String intimacy_category_avatar;
        private String intimacy_category_text_color;
        private String intimacy_category_bg_color;
        private String intimacy_category_split_coin;
        private String nUserId;
        private String user_id;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String build_day_duration;
        private String build_hour_duration;
        private String build_minute_duration;
        private String user_level;
        private String level_exp_start;
        private String level_exp_end;
        private String user_exp;
        private float upgrade_progress;
        private String my_user_id;
        private String my_user_nickname;
        private String my_user_avatar;
        private String level_icon_prev;
        private String level_icon_next;

        protected ListBean(Parcel in) {
            user_intimacy_id = in.readString();
            user_intimacy_user_id = in.readString();
            user_intimacy_to_user_id = in.readString();
            user_intimacy_create_time = in.readString();
            user_intimacy_category_id = in.readString();
            user_intimacy_declaration = in.readString();
            user_intimacy_intimacy_value = in.readString();
            user_intimacy_end_timestamp = in.readString();
            intimacy_category_id = in.readString();
            intimacy_category_name = in.readString();
            intimacy_category_avatar = in.readString();
            intimacy_category_text_color = in.readString();
            intimacy_category_bg_color = in.readString();
            intimacy_category_split_coin = in.readString();
            nUserId = in.readString();
            user_id = in.readString();
            user_nickname = in.readString();
            user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
            user_avatar = in.readString();
            build_day_duration = in.readString();
            build_hour_duration = in.readString();
            build_minute_duration = in.readString();
            user_level = in.readString();
            level_exp_start = in.readString();
            level_exp_end = in.readString();
            user_exp = in.readString();
            upgrade_progress = in.readFloat();
            my_user_id = in.readString();
            my_user_nickname = in.readString();
            my_user_avatar = in.readString();
            level_icon_prev = in.readString();
            level_icon_next = in.readString();
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(user_intimacy_id);
            dest.writeString(user_intimacy_user_id);
            dest.writeString(user_intimacy_to_user_id);
            dest.writeString(user_intimacy_create_time);
            dest.writeString(user_intimacy_category_id);
            dest.writeString(user_intimacy_declaration);
            dest.writeString(user_intimacy_intimacy_value);
            dest.writeString(user_intimacy_end_timestamp);
            dest.writeString(intimacy_category_id);
            dest.writeString(intimacy_category_name);
            dest.writeString(intimacy_category_avatar);
            dest.writeString(intimacy_category_text_color);
            dest.writeString(intimacy_category_bg_color);
            dest.writeString(intimacy_category_split_coin);
            dest.writeString(nUserId);
            dest.writeString(user_id);
            dest.writeString(user_nickname);
            dest.writeSerializable(user_colorful_nickname);
            dest.writeString(user_avatar);
            dest.writeString(build_day_duration);
            dest.writeString(build_hour_duration);
            dest.writeString(build_minute_duration);
            dest.writeString(user_level);
            dest.writeString(level_exp_start);
            dest.writeString(level_exp_end);
            dest.writeString(user_exp);
            dest.writeFloat(upgrade_progress);
            dest.writeString(my_user_id);
            dest.writeString(my_user_nickname);
            dest.writeString(my_user_avatar);
            dest.writeString(level_icon_prev);
            dest.writeString(level_icon_next);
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

        public String getUser_intimacy_id() {
            return user_intimacy_id;
        }

        public void setUser_intimacy_id(String user_intimacy_id) {
            this.user_intimacy_id = user_intimacy_id;
        }

        public String getUser_intimacy_user_id() {
            return user_intimacy_user_id;
        }

        public void setUser_intimacy_user_id(String user_intimacy_user_id) {
            this.user_intimacy_user_id = user_intimacy_user_id;
        }

        public String getUser_intimacy_to_user_id() {
            return user_intimacy_to_user_id;
        }

        public void setUser_intimacy_to_user_id(String user_intimacy_to_user_id) {
            this.user_intimacy_to_user_id = user_intimacy_to_user_id;
        }

        public String getUser_intimacy_create_time() {
            return user_intimacy_create_time;
        }

        public void setUser_intimacy_create_time(String user_intimacy_create_time) {
            this.user_intimacy_create_time = user_intimacy_create_time;
        }

        public String getUser_intimacy_category_id() {
            return user_intimacy_category_id;
        }

        public void setUser_intimacy_category_id(String user_intimacy_category_id) {
            this.user_intimacy_category_id = user_intimacy_category_id;
        }

        public String getUser_intimacy_declaration() {
            return user_intimacy_declaration;
        }

        public void setUser_intimacy_declaration(String user_intimacy_declaration) {
            this.user_intimacy_declaration = user_intimacy_declaration;
        }

        public String getUser_intimacy_intimacy_value() {
            return user_intimacy_intimacy_value;
        }

        public void setUser_intimacy_intimacy_value(String user_intimacy_intimacy_value) {
            this.user_intimacy_intimacy_value = user_intimacy_intimacy_value;
        }

        public String getUser_intimacy_end_timestamp() {
            return user_intimacy_end_timestamp;
        }

        public void setUser_intimacy_end_timestamp(String user_intimacy_end_timestamp) {
            this.user_intimacy_end_timestamp = user_intimacy_end_timestamp;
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

        public String getnUserId() {
            return nUserId;
        }

        public void setnUserId(String nUserId) {
            this.nUserId = nUserId;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getUser_nickname() {
            return user_nickname;
        }

        public void setUser_nickname(String user_nickname) {
            this.user_nickname = user_nickname;
        }

        public HnColorfulNicknameBean getUser_colorful_nickname() {
            return user_colorful_nickname;
        }

        public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
            this.user_colorful_nickname = user_colorful_nickname;
        }

        public String getUser_avatar() {
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public String getBuild_day_duration() {
            return build_day_duration;
        }

        public void setBuild_day_duration(String build_day_duration) {
            this.build_day_duration = build_day_duration;
        }

        public String getBuild_hour_duration() {
            return build_hour_duration;
        }

        public void setBuild_hour_duration(String build_hour_duration) {
            this.build_hour_duration = build_hour_duration;
        }

        public String getBuild_minute_duration() {
            return build_minute_duration;
        }

        public void setBuild_minute_duration(String build_minute_duration) {
            this.build_minute_duration = build_minute_duration;
        }

        public String getUser_level() {
            return user_level;
        }

        public void setUser_level(String user_level) {
            this.user_level = user_level;
        }

        public String getLevel_exp_start() {
            return level_exp_start;
        }

        public void setLevel_exp_start(String level_exp_start) {
            this.level_exp_start = level_exp_start;
        }

        public String getLevel_exp_end() {
            return level_exp_end;
        }

        public void setLevel_exp_end(String level_exp_end) {
            this.level_exp_end = level_exp_end;
        }

        public String getUser_exp() {
            return user_exp;
        }

        public void setUser_exp(String user_exp) {
            this.user_exp = user_exp;
        }

        public float getUpgrade_progress() {
            return upgrade_progress;
        }

        public void setUpgrade_progress(float upgrade_progress) {
            this.upgrade_progress = upgrade_progress;
        }

        public String getMy_user_id() {
            return my_user_id;
        }

        public void setMy_user_id(String my_user_id) {
            this.my_user_id = my_user_id;
        }

        public String getMy_user_nickname() {
            return my_user_nickname;
        }

        public void setMy_user_nickname(String my_user_nickname) {
            this.my_user_nickname = my_user_nickname;
        }

        public String getMy_user_avatar() {
            return my_user_avatar;
        }

        public void setMy_user_avatar(String my_user_avatar) {
            this.my_user_avatar = my_user_avatar;
        }

        public String getLevel_icon_prev() {
            return level_icon_prev;
        }

        public void setLevel_icon_prev(String level_icon_prev) {
            this.level_icon_prev = level_icon_prev;
        }

        public String getLevel_icon_next() {
            return level_icon_next;
        }

        public void setLevel_icon_next(String level_icon_next) {
            this.level_icon_next = level_icon_next;
        }
    }
}
