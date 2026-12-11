package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

/**
 * 首页在玩列表
 */
public class HnHomeUserAtPlayModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"108","show_title":"","show_flg":"room","room_name":"六盘水的正明斋糕点的房间","room_cover":"","room_notice_word":"认识一下吗，我在直播间等你来哦~","verified_anchor":"Y","light_show_name":"情感"},{"user_id":"71","user_number":"66767212","user_nickname":"71","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/10/17/cba715e6d5.jpg","user_birth":"1997-05-15","user_gender":"female","user_enter_room_id":"26","show_title":"","show_flg":"user","room_name":"墨菲mommm","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","room_notice_word":"","verified_anchor":"N","light_show_name":"墨菲mommm"},{"user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"108","show_title":"","show_flg":"room","room_name":"六盘水的正明斋糕点的房间","room_cover":"","room_notice_word":"认识一下吗，我在直播间等你来哦~","verified_anchor":"N","light_show_name":"情感"},{"user_id":"397","user_number":"66762367","user_nickname":"397","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"0","show_title":"","show_flg":"room","room_name":"阿勒泰的小丁的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_notice_word":"认识一下吗，我在直播间等你来哦~","verified_anchor":"N","light_show_name":"情感"}],"count":4}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * list : [{"user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"108","show_title":"","show_flg":"room","room_name":"六盘水的正明斋糕点的房间","room_cover":"","room_notice_word":"认识一下吗，我在直播间等你来哦~","verified_anchor":"Y","light_show_name":"情感"},{"user_id":"71","user_number":"66767212","user_nickname":"71","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/10/17/cba715e6d5.jpg","user_birth":"1997-05-15","user_gender":"female","user_enter_room_id":"26","show_title":"","show_flg":"user","room_name":"墨菲mommm","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","room_notice_word":"","verified_anchor":"N","light_show_name":"墨菲mommm"},{"user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"108","show_title":"","show_flg":"room","room_name":"六盘水的正明斋糕点的房间","room_cover":"","room_notice_word":"认识一下吗，我在直播间等你来哦~","verified_anchor":"N","light_show_name":"情感"},{"user_id":"397","user_number":"66762367","user_nickname":"397","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_birth":"1997-05-15","user_gender":"male","user_enter_room_id":"0","show_title":"","show_flg":"room","room_name":"阿勒泰的小丁的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_notice_word":"认识一下吗，我在直播间等你来哦~","verified_anchor":"N","light_show_name":"情感"}]
         * count : 4
         */

        private int count;
        private List<ListBean> list;

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements MultiItemEntity {
            /**
             * user_id : 432
             * user_number : 66766971
             * user_nickname : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * user_birth : 1997-05-15
             * user_gender : male
             * user_enter_room_id : 108
             * show_title :
             * show_flg : room
             * room_name : 六盘水的正明斋糕点的房间
             * room_cover :
             * room_notice_word : 认识一下吗，我在直播间等你来哦~
             * verified_anchor : Y
             * light_show_name : 情感
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_birth;
            private String user_gender;
            private String user_enter_room_id;
            private String show_title;
            private String show_flg;//显示类型：user 显示为用户, room 显示为房间
            private String room_name;
            private String room_cover;
            private String room_notice_word;
            private String verified_anchor;//已验证主播：Y是，N否
            private String light_show_name;
            private String user_show_new;
            private String room_category;//房间类型：live直播房，normal普通玩柚房,radio(电台),'music(音乐)','friend''(交友),team_battles''(团战),order(派单)

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getUser_show_new() {
                return user_show_new;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
            }

            public ListBean(String user_id) {
                this.user_id = user_id;
            }

            public ListBean() {
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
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

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_enter_room_id() {
                return user_enter_room_id;
            }

            public void setUser_enter_room_id(String user_enter_room_id) {
                this.user_enter_room_id = user_enter_room_id;
            }

            public String getShow_title() {
                return show_title;
            }

            public void setShow_title(String show_title) {
                this.show_title = show_title;
            }

            public String getShow_flg() {
                return show_flg;
            }

            public void setShow_flg(String show_flg) {
                this.show_flg = show_flg;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_notice_word() {
                return room_notice_word;
            }

            public void setRoom_notice_word(String room_notice_word) {
                this.room_notice_word = room_notice_word;
            }

            public String getVerified_anchor() {
                return verified_anchor;
            }

            public void setVerified_anchor(String verified_anchor) {
                this.verified_anchor = verified_anchor;
            }

            public String getLight_show_name() {
                return light_show_name;
            }

            public void setLight_show_name(String light_show_name) {
                this.light_show_name = light_show_name;
            }

            public boolean haveRoomId(){
                if(TextUtils.isEmpty(user_enter_room_id)||"0".equals(user_enter_room_id)){
                    return false;
                }
                return true;
            }

            @Override
            public int getItemType() {
                return "-1".equals(getUser_id()) ? HnHomeCateRoomModel.ROOM_MORE : HnHomeCateRoomModel.ROOM_NORMAL;
            }
        }
    }
}
