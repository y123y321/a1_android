package com.reslibrarytwo.model;

/**
 * 创建日期：2022/4/1 2:58 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnHeartbeatMatchTechnicianModel extends BaseResponseModel {

    private Order d;
    private String r;

    public Order getD() {
        return d;
    }

    public void setD(Order d) {
        this.d = d;
    }

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

    public static class Order {
        private String user_release_order_id;

        public String getUser_release_order_id() {
            return user_release_order_id;
        }

        public void setUser_release_order_id(String user_release_order_id) {
            this.user_release_order_id = user_release_order_id;
        }
    }
}
