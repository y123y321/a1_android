package com.reslibrarytwo.model;

public class HnShareUrlModel extends BaseResponseModel {


    /**
     * d : {"share_icon":"https://lebolive-1255651273.image.myqcloud.com/image/20180510/1525919307360510.jpg","share_title":"分享1","share_detail":"分享222","share_url":"https://www.baidu.com?invite_code=X41568"}
     * r : 21.298170089722ms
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
         * share_icon : https://lebolive-1255651273.image.myqcloud.com/image/20180510/1525919307360510.jpg
         * share_title : 分享1
         * share_detail : 分享222
         * share_url : https://www.baidu.com?invite_code=X41568
         */

        private String share_icon;
        private String share_title;
        private String share_detail;
        private String share_url;

        public String getShare_icon() {
            return share_icon;
        }

        public void setShare_icon(String share_icon) {
            this.share_icon = share_icon;
        }

        public String getShare_title() {
            return share_title;
        }

        public void setShare_title(String share_title) {
            this.share_title = share_title;
        }

        public String getShare_detail() {
            return share_detail;
        }

        public void setShare_detail(String share_detail) {
            this.share_detail = share_detail;
        }

        public String getShare_url() {
            return share_url;
        }

        public void setShare_url(String share_url) {
            this.share_url = share_url;
        }
    }
}
