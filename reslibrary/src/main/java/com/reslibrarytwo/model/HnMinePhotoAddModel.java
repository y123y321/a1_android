package com.reslibrarytwo.model;

/**
 */

public class HnMinePhotoAddModel extends BaseResponseModel {

    /**
     * d : {"user_image_id":"1","user_image_url":"http://b.hiphotos.baidu.com/image/pic/item/908fa0ec08fa513db777cf78376d55fbb3fbd9b3.jpg","user_image_check_flg":"C","user_image_check_remark":""}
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
         * user_image_id : 1
         * user_image_url : http://b.hiphotos.baidu.com/image/pic/item/908fa0ec08fa513db777cf78376d55fbb3fbd9b3.jpg
         * user_image_check_flg : C
         * user_image_check_remark :
         */

        private String user_image_id;
        private String user_image_url;
        private String user_image_check_flg;
        private String user_image_check_remark;

        public String getUser_image_id() {
            return user_image_id;
        }

        public void setUser_image_id(String user_image_id) {
            this.user_image_id = user_image_id;
        }

        public String getUser_image_url() {
            return user_image_url;
        }

        public void setUser_image_url(String user_image_url) {
            this.user_image_url = user_image_url;
        }

        public String getUser_image_check_flg() {
            return user_image_check_flg;
        }

        public void setUser_image_check_flg(String user_image_check_flg) {
            this.user_image_check_flg = user_image_check_flg;
        }

        public String getUser_image_check_remark() {
            return user_image_check_remark;
        }

        public void setUser_image_check_remark(String user_image_check_remark) {
            this.user_image_check_remark = user_image_check_remark;
        }
    }
}
