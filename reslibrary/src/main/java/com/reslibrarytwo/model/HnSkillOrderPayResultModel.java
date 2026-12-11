package com.reslibrarytwo.model;

public class HnSkillOrderPayResultModel extends BaseResponseModel {


    /**
     * d : {"wait_accept_duration":300,"wait_confirm_duration":120,"user_release_order_id":"1"}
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
         * wait_accept_duration : 300
         * wait_confirm_duration : 120
         * user_release_order_id : 1
         */

        private int wait_accept_duration;
        private int wait_confirm_duration;
        private String user_release_order_id;

        public int getWait_accept_duration() {
            return wait_accept_duration;
        }

        public void setWait_accept_duration(int wait_accept_duration) {
            this.wait_accept_duration = wait_accept_duration;
        }

        public int getWait_confirm_duration() {
            return wait_confirm_duration;
        }

        public void setWait_confirm_duration(int wait_confirm_duration) {
            this.wait_confirm_duration = wait_confirm_duration;
        }

        public String getUser_release_order_id() {
            return user_release_order_id;
        }

        public void setUser_release_order_id(String user_release_order_id) {
            this.user_release_order_id = user_release_order_id;
        }
    }
}
