package com.reslibrarytwo.model;

public class HnGameEnterModel extends BaseResponseModel {


    /**
     * d : {"turntable_url":"https://h5.dev.tiantongkeji.cn/turntable/index?token=5427675c-5db5-4174-a74f-00922796c1a2"}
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
         * turntable_url : https://h5.dev.tiantongkeji.cn/turntable/index?token=5427675c-5db5-4174-a74f-00922796c1a2
         */

        private String turntable_url;

        public String getTurntable_url() {
            return turntable_url;
        }

        public void setTurntable_url(String turntable_url) {
            this.turntable_url = turntable_url;
        }
    }
}
