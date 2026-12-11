package com.reslibrarytwo.model;

/**
 * 创建日期：2022/3/30 5:07 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnHeartbeatAgainOrderModel extends BaseResponseModel {

    private Order d;

    public Order getD() {
        return d;
    }

    public void setD(Order d) {
        this.d = d;
    }

    public static class Order {
        // "user_release_order_id": "11"
        private String user_release_order_id;

        public void setUser_release_order_id(String user_release_order_id) {
            this.user_release_order_id = user_release_order_id;
        }

        public String getUser_release_order_id() {
            return user_release_order_id;
        }
    }
}
