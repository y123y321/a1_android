package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnHomeFollowOnlineModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"150","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195078679447.png","user_nickname":"150","user_category":"live","user_enter_room_id":"137"},{"user_id":"429","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","user_category":"user","user_enter_room_id":"0"},{"user_id":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210311/1615464031977787.png","user_nickname":"432","user_category":"user","user_enter_room_id":"0"},{"user_id":"446","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","user_nickname":"446","user_category":"live","user_enter_room_id":"139"}]}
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
             * user_id : 150
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566195078679447.png
             * user_nickname : 150
             * user_category : live
             * user_enter_room_id : 137
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_category;
            private String user_enter_room_id;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getUser_category() {
                return user_category;
            }

            public void setUser_category(String user_category) {
                this.user_category = user_category;
            }

            public String getUser_enter_room_id() {
                return user_enter_room_id;
            }

            public void setUser_enter_room_id(String user_enter_room_id) {
                this.user_enter_room_id = user_enter_room_id;
            }
        }
    }
}
