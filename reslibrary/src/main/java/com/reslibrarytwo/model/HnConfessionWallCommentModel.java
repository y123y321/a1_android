package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnConfessionWallCommentModel extends BaseResponseModel {

    /**
     * d : {"list":[{"love_wall_reply_id":"2","user_id":"14","user_nickname":"啦啦啦啦啊啊啊hhh","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/18/1589785512873.png","user_rich_level":"59","user_charm_level":"22","love_wal_reply_content":"沙发士大夫撒的","at_user_id":"0","at_user_nickname":"","love_wall_reply_create_time":"1590200232","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200514/1589443925396449.png","user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942824550165.png","last_user_id":"0","last_user_nickname":"","love_wall_reply_number":"0","love_wall_last_reply_content":""}]}
     * r : 21.903991699219ms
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
             * love_wall_reply_id : 2
             * user_id : 14
             * user_nickname : 啦啦啦啦啊啊啊hhh
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/05/18/1589785512873.png
             * user_rich_level : 59
             * user_charm_level : 22
             * love_wal_reply_content : 沙发士大夫撒的
             * at_user_id : 0
             * at_user_nickname :
             * love_wall_reply_create_time : 1590200232
             * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20200514/1589443925396449.png
             * user_frame_source : https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942824550165.png
             * last_user_id : 0
             * last_user_nickname :
             * love_wall_reply_number : 0
             * love_wall_last_reply_content :
             */

            private String love_wall_reply_id;
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String user_rich_level;
            private String user_charm_level;
            private String love_wal_reply_content;
            private String at_user_id;
            private String at_user_nickname;
            private String love_wall_reply_create_time;
            private String user_nobility_source;
            private String user_frame_source;
            private String last_user_id;
            private String last_user_nickname;
            private String love_wall_reply_number;
            private String love_wall_last_reply_content;

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getLove_wall_reply_id() {
                return love_wall_reply_id;
            }

            public void setLove_wall_reply_id(String love_wall_reply_id) {
                this.love_wall_reply_id = love_wall_reply_id;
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

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getLove_wal_reply_content() {
                return love_wal_reply_content;
            }

            public void setLove_wal_reply_content(String love_wal_reply_content) {
                this.love_wal_reply_content = love_wal_reply_content;
            }

            public String getAt_user_id() {
                return at_user_id;
            }

            public void setAt_user_id(String at_user_id) {
                this.at_user_id = at_user_id;
            }

            public String getAt_user_nickname() {
                return at_user_nickname;
            }

            public void setAt_user_nickname(String at_user_nickname) {
                this.at_user_nickname = at_user_nickname;
            }

            public String getLove_wall_reply_create_time() {
                return love_wall_reply_create_time;
            }

            public void setLove_wall_reply_create_time(String love_wall_reply_create_time) {
                this.love_wall_reply_create_time = love_wall_reply_create_time;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }

            public String getLast_user_id() {
                return last_user_id;
            }

            public void setLast_user_id(String last_user_id) {
                this.last_user_id = last_user_id;
            }

            public String getLast_user_nickname() {
                return last_user_nickname;
            }

            public void setLast_user_nickname(String last_user_nickname) {
                this.last_user_nickname = last_user_nickname;
            }

            public String getLove_wall_reply_number() {
                try {
                    if (Integer.parseInt(love_wall_reply_number) < 0) return "0";
                    else  return love_wall_reply_number;
                } catch (Exception e) {
                    return "0";
                }
            }

            public void setLove_wall_reply_number(String love_wall_reply_number) {
                this.love_wall_reply_number = love_wall_reply_number;
            }

            public String getLove_wall_last_reply_content() {
                return love_wall_last_reply_content;
            }

            public void setLove_wall_last_reply_content(String love_wall_last_reply_content) {
                this.love_wall_last_reply_content = love_wall_last_reply_content;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.love_wall_reply_id);
                dest.writeString(this.user_id);
                dest.writeString(this.user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(this.user_avatar);
                dest.writeString(this.user_gender);
                dest.writeString(this.user_rich_level);
                dest.writeString(this.user_charm_level);
                dest.writeString(this.love_wal_reply_content);
                dest.writeString(this.at_user_id);
                dest.writeString(this.at_user_nickname);
                dest.writeString(this.love_wall_reply_create_time);
                dest.writeString(this.user_nobility_source);
                dest.writeString(this.user_frame_source);
                dest.writeString(this.last_user_id);
                dest.writeString(this.last_user_nickname);
                dest.writeString(this.love_wall_reply_number);
                dest.writeString(this.love_wall_last_reply_content);
            }

            public ListBean() {
            }

            protected ListBean(Parcel in) {
                this.love_wall_reply_id = in.readString();
                this.user_id = in.readString();
                this.user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                this.user_avatar = in.readString();
                this.user_gender = in.readString();
                this.user_rich_level = in.readString();
                this.user_charm_level = in.readString();
                this.love_wal_reply_content = in.readString();
                this.at_user_id = in.readString();
                this.at_user_nickname = in.readString();
                this.love_wall_reply_create_time = in.readString();
                this.user_nobility_source = in.readString();
                this.user_frame_source = in.readString();
                this.last_user_id = in.readString();
                this.last_user_nickname = in.readString();
                this.love_wall_reply_number = in.readString();
                this.love_wall_last_reply_content = in.readString();
            }

            public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel source) {
                    return new ListBean(source);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };
        }
    }
}
