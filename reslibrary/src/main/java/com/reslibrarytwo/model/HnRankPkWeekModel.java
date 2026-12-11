package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnRankPkWeekModel extends BaseResponseModel {

    /**
     * d : {"list":[{"room_id":"109","room_number":"22053408","room_name":"丽水的鱼蛋粉的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg","room_cover_gif":"","score":14,"pk_title":"first_place","user_id":"429","user_number":"66759937","user_nickname":"429","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"},{"room_id":"166","room_number":"22043122","room_name":"413的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_cover_gif":"","score":15,"pk_title":"second_place","user_id":"413","user_number":"66760784","user_nickname":"413","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"},{"room_id":"230","room_number":"22047561","room_name":"278的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_cover_gif":"","score":16,"pk_title":"third_place","user_id":"278","user_number":"66750389","user_nickname":"278","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"},{"room_id":"108","room_number":"22040537","room_name":"六盘水的正明斋糕点的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20201120/1605860906126269.png","room_cover_gif":"","score":17,"pk_title":"","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"}]}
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
             * room_id : 109
             * room_number : 22053408
             * room_name : 丽水的鱼蛋粉的房间
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg
             * room_cover_gif :
             * score : 14
             * pk_title : first_place
             * user_id : 429
             * user_number : 66759937
             * user_nickname : 429
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             */

            private String room_id;
            private String room_number;
            private String room_name;
            private String room_cover;
            private String room_cover_gif;
            private long score;
            private String pk_title;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String live_status;
            private String in_pk_flg;

            public String getIn_pk_flg() {
                return in_pk_flg;
            }

            public void setIn_pk_flg(String in_pk_flg) {
                this.in_pk_flg = in_pk_flg;
            }

            public String getLive_status() {
                return live_status;
            }

            public void setLive_status(String live_status) {
                this.live_status = live_status;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_number() {
                return room_number;
            }

            public void setRoom_number(String room_number) {
                this.room_number = room_number;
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

            public String getRoom_cover_gif() {
                return room_cover_gif;
            }

            public void setRoom_cover_gif(String room_cover_gif) {
                this.room_cover_gif = room_cover_gif;
            }

            public long getScore() {
                return score;
            }

            public void setScore(long score) {
                this.score = score;
            }

            public String getPk_title() {
                return pk_title;
            }

            public void setPk_title(String pk_title) {
                this.pk_title = pk_title;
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
        }
    }
}
