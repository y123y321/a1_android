package com.reslibrarytwo.model;

/**
 */

public class HnRealNameStateModel extends BaseResponseModel {


    /**
     * d : {"user_certification_flg":"C","real_name":"XXXXX","id_number":"430111100505120054","remark":"我们将在1~3工作日内完成审核，请耐心等待"}
     * t : 1534911421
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
         * user_certification_flg : C
         * real_name : XXXXX
         * id_number : 430111100505120054
         * remark : 我们将在1~3工作日内完成审核，请耐心等待
         */

        private String user_certification_flg;
        private String real_name;
        private String id_number;
        private String remark;

        public String getUser_certification_flg() {
            return user_certification_flg;
        }

        public void setUser_certification_flg(String user_certification_flg) {
            this.user_certification_flg = user_certification_flg;
        }

        public String getReal_name() {
            return real_name;
        }

        public void setReal_name(String real_name) {
            this.real_name = real_name;
        }

        public String getId_number() {
            return id_number;
        }

        public void setId_number(String id_number) {
            this.id_number = id_number;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }
}
