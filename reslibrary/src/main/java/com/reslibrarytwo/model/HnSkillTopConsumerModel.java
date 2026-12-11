package com.reslibrarytwo.model;

public class HnSkillTopConsumerModel extends BaseResponseModel {


    /**
     * d : {"my_consumer_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/19.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/8.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/16.jpg","active_consumer_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/8.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/11.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/7.jpg","new_consumer_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/7.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/19.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/9.jpg","active_consumer_access_level_name":"LV4王牌"}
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
         * my_consumer_avatar : https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/19.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/8.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/16.jpg
         * active_consumer_avatar : https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/8.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/11.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/7.jpg
         * new_consumer_avatar : https://tiantong-1259630769.image.myqcloud.com/static/avatar/female/7.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/19.jpg,https://tiantong-1259630769.image.myqcloud.com/static/avatar/male/9.jpg
         * active_consumer_access_level_name : LV4王牌
         */

        private String my_consumer_avatar;
        private String active_consumer_avatar;
        private String new_consumer_avatar;
        private String active_consumer_access_level_name;

        public String getMy_consumer_avatar() {
            return my_consumer_avatar;
        }

        public void setMy_consumer_avatar(String my_consumer_avatar) {
            this.my_consumer_avatar = my_consumer_avatar;
        }

        public String getActive_consumer_avatar() {
            return active_consumer_avatar;
        }

        public void setActive_consumer_avatar(String active_consumer_avatar) {
            this.active_consumer_avatar = active_consumer_avatar;
        }

        public String getNew_consumer_avatar() {
            return new_consumer_avatar;
        }

        public void setNew_consumer_avatar(String new_consumer_avatar) {
            this.new_consumer_avatar = new_consumer_avatar;
        }

        public String getActive_consumer_access_level_name() {
            return active_consumer_access_level_name;
        }

        public void setActive_consumer_access_level_name(String active_consumer_access_level_name) {
            this.active_consumer_access_level_name = active_consumer_access_level_name;
        }
    }
}
