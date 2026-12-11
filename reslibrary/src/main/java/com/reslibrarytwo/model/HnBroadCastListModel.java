package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.ArrayList;
import java.util.List;

public class HnBroadCastListModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播"},{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播2"},{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播2"},{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播2"},{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播2"},{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播2"}]}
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
            if (list == null){
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements MultiItemEntity {
            /**
             * user_id : 429
             * user_number : 66666666
             * user_nickname : 别偷我头像
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif
             * user_gender : male
             * room_id : 109
             * content : 这是一条全服广播
             */

            private String broadcast_id;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String room_id;
            private String content;
            private String coin;
            private int item_type = 1;

            public void setItem_type(int item_type) {
                this.item_type = item_type;
            }

            public String getId() {
                return broadcast_id;
            }

            public String getCoin() {
                return coin;
            }

            public void setCoin(String coin) {
                this.coin = coin;
            }

            public void setId(String id) {
                this.broadcast_id = id;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            @Override
            public int getItemType() {
                return item_type;
            }
        }
    }
}
