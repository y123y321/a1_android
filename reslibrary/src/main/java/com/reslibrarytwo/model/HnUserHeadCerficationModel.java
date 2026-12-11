package com.reslibrarytwo.model;

/**
 */

public class HnUserHeadCerficationModel extends BaseResponseModel {

    /**
     * d : {"certification_url":"http://b.hiphotos.baidu.com/image/pic/item/908fa0ec08fa513db777cf78376d55fbb3fbd9b3.jpg","check_flg":"Y","check_remark":""}
     * t : 1534926331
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
         * certification_url : http://b.hiphotos.baidu.com/image/pic/item/908fa0ec08fa513db777cf78376d55fbb3fbd9b3.jpg
         * check_flg : Y
         * check_remark :
         */

        private String certification_url;
        private String check_flg;
        private String check_remark;

        public String getCertification_url() {
            return certification_url;
        }

        public void setCertification_url(String certification_url) {
            this.certification_url = certification_url;
        }

        public String getCheck_flg() {
            return check_flg;
        }

        public void setCheck_flg(String check_flg) {
            this.check_flg = check_flg;
        }

        public String getCheck_remark() {
            return check_remark;
        }

        public void setCheck_remark(String check_remark) {
            this.check_remark = check_remark;
        }
    }
}
