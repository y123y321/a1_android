package com.reslibrarytwo.model;

/**
 * 创建日期：2022/4/20 11:31 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnLuckyBagOpenModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String user_coin;

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }
    }
}
