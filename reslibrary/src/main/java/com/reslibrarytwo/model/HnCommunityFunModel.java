package com.reslibrarytwo.model;

import com.reslibrarytwo.model.BaseResponseModel;

/**
 */

public class HnCommunityFunModel extends BaseResponseModel {


    /**
     * d : {"is_follow":"N","is_collect":"N"}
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
         * is_follow : N
         * is_collect : N
         */

        private String is_follow;
        private String is_collect;

        public String getIs_follow() {
            return is_follow;
        }

        public void setIs_follow(String is_follow) {
            this.is_follow = is_follow;
        }

        public String getIs_collect() {
            return is_collect;
        }

        public void setIs_collect(String is_collect) {
            this.is_collect = is_collect;
        }
    }
}
