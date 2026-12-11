package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnMessageRoomModel extends BaseResponseModel {


    /**
     * d : {"list":[{"room_id":"141","room_host_user_id":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","category":"follow"},{"room_id":"6","room_host_user_id":"14","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif","category":"visited"},{"room_id":"14","room_host_user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","category":"visited"},{"room_id":"41","room_host_user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","category":"visited"},{"room_id":"99","room_host_user_id":"403","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/dbaxbv1dxDwibnXjxseGvcVc18ychkHAZ3RQwrcicVwENjMxuAKA01icw4jiaGWoAbiajFTQibII5CFKB08j5QBXFtqQ/132","category":"visited"},{"room_id":"212","room_host_user_id":"630","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","category":"visited"},{"room_id":"223","room_host_user_id":"409","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","category":"visited"},{"room_id":"14","room_host_user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","category":"recommend"},{"room_id":"41","room_host_user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","category":"recommend"},{"room_id":"99","room_host_user_id":"403","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/dbaxbv1dxDwibnXjxseGvcVc18ychkHAZ3RQwrcicVwENjMxuAKA01icw4jiaGWoAbiajFTQibII5CFKB08j5QBXFtqQ/132","category":"recommend"}]}
     * r : 597.1097946167ms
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
             * room_id : 141
             * room_host_user_id : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * category : follow
             */

            private String room_id;
            private String room_host_user_id;
            private String user_avatar;
            private String category;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;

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

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_host_user_id() {
                return room_host_user_id;
            }

            public void setRoom_host_user_id(String room_host_user_id) {
                this.room_host_user_id = room_host_user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getCategory() {
                return category;
            }

            public void setCategory(String category) {
                this.category = category;
            }
        }
    }
}
