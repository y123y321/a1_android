package com.yuyin.live.ui.account.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.reslibrarytwo.model.BaseResponseModel;

/**
 */

public class HnRechargeCoinMsgModel extends BaseResponseModel {


    /**
     * d : {"appid":"wx54e1dcd14c22ff22","partnerid":"1519576351","prepayid":"wx0218402232183824882aaab51313560200","package":"Sign=WXpay","noncestr":"8626276839","timestamp":1562064022,"sign":"C23BADD4851E6070ED8FD5BE45C3F0C9"}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private String pay_model;
        private JsonElement pay_data;

        public String getPay_model() {
            return pay_model;
        }

        public void setPay_model(String pay_model) {
            this.pay_model = pay_model;
        }

        public String getPay_data() {
            if (pay_data == null || pay_data.isJsonNull()) {
                return null;
            }
            return pay_data.isJsonPrimitive() ? pay_data.getAsString() : pay_data.toString();
        }

        public void setPay_data(String pay_data) {
            this.pay_data = pay_data == null ? null : new JsonPrimitive(pay_data);
        }
    }
}
