package com.reslibrarytwo.model;

/**
 * 心跳信号心跳
 */
public class HnVoiceCallHeartbeatModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        //当前状态 0=匹配中,1=取消订单,2=通话中,3=通话结束,4=订单完成
        private String order_status;

        public String getOrder_status() {
            return order_status;
        }

        public void setOrder_status(String order_status) {
            this.order_status = order_status;
        }
    }
}
