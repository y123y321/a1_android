package com.reslibrarytwo.model;

public class HnOrderReasonModel extends BaseResponseModel {


    /**
     * d : {"reason":"技术太差,爆粗口,浑水摸鱼"}
     * r : 18.471956253052ms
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
         * reason : 技术太差,爆粗口,浑水摸鱼
         */

        private String reason;
        private String technician_cancel_reason;

        public String getTechnician_cancel_reason() {
            return technician_cancel_reason;
        }

        public void setTechnician_cancel_reason(String technician_cancel_reason) {
            this.technician_cancel_reason = technician_cancel_reason;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }
}
