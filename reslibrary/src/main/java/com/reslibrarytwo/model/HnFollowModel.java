package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnFollowModel extends BaseResponseModel {


    /**
     * d : {"gift_id":"1","gift_name":"气球钻戒","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png","gift_number":"10","user_list":[{"user_id":"17","user_nickname":"呼伦贝尔的小卞","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/04/0eb5c42c9b.jpg"},{"user_id":"18","user_nickname":"咸宁的碰碰香","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png"}],"user_coin":80}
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
         * gift_id : 1
         * gift_name : 气球钻戒
         * gift_logo : https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png
         * gift_number : 10
         * user_list : [{"user_id":"17","user_nickname":"呼伦贝尔的小卞","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/04/0eb5c42c9b.jpg"},{"user_id":"18","user_nickname":"咸宁的碰碰香","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png"}]
         * user_coin : 80
         */

        private String room_collect_flg;
        private String room_id;

        public String getRoom_collect_flg() {
            return room_collect_flg;
        }

        public void setRoom_collect_flg(String room_collect_flg) {
            this.room_collect_flg = room_collect_flg;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }
    }
}
