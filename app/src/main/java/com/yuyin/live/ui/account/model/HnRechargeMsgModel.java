package com.yuyin.live.ui.account.model;

import com.google.gson.annotations.SerializedName;
import com.reslibrarytwo.model.BaseResponseModel;

/**
 */

public class HnRechargeMsgModel extends BaseResponseModel {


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
        /**
         * appid : wx54e1dcd14c22ff22
         * partnerid : 1519576351
         * prepayid : wx0218402232183824882aaab51313560200
         * package : Sign=WXpay
         * noncestr : 8626276839
         * timestamp : 1562064022
         * sign : C23BADD4851E6070ED8FD5BE45C3F0C9
         */
        private String pay_model;

        /**
         * 微信原生返回
         */
        private String appid;
        private String partnerid;
        private String prepayid;
        @SerializedName("package")
        private String packageX;
        private String noncestr;
        private int timestamp;
        private String sign;

        /**
         * 微信小程序
         */
        private String path;
        private String userName;

        /**
         * 微信H5返回
         */
        private String code_url;
        private String rule_url;

        /**
         * 支付宝返回
         */
        private String data;

        private String today_agreement;//Y需要弹窗提醒；N不需要弹窗提醒
        private String recharge_agreement_url; //同意协议url

        private String pay_info;
        private String pay_way;

        public String getPay_info() {
            return pay_info;
        }

        public void setPay_info(String pay_info) {
            this.pay_info = pay_info;
        }

        public String getPay_way() {
            return pay_way;
        }

        public void setPay_way(String pay_way) {
            this.pay_way = pay_way;
        }

        public String getPay_model() {
            return pay_model;
        }

        public void setPay_model(String pay_model) {
            this.pay_model = pay_model;
        }

        public String getToday_agreement() {
            return today_agreement;
        }

        public void setToday_agreement(String today_agreement) {
            this.today_agreement = today_agreement;
        }

        public String getRecharge_agreement_url() {
            return recharge_agreement_url;
        }

        public void setRecharge_agreement_url(String recharge_agreement_url) {
            this.recharge_agreement_url = recharge_agreement_url;
        }

        public String getData() {
//            return data;
            return pay_info;
        }

        public void setData(String data) {
            this.data = data;
        }

        public String getCode_url() {
//            return code_url;
            return pay_info;
        }

        public void setCode_url(String code_url) {
            this.code_url = code_url;
        }

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public String getAppid() {
            return appid;
        }

        public void setAppid(String appid) {
            this.appid = appid;
        }

        public String getPartnerid() {
            return partnerid;
        }

        public void setPartnerid(String partnerid) {
            this.partnerid = partnerid;
        }

        public String getPrepayid() {
            return prepayid;
        }

        public void setPrepayid(String prepayid) {
            this.prepayid = prepayid;
        }

        public String getPackageX() {
            return packageX;
        }

        public void setPackageX(String packageX) {
            this.packageX = packageX;
        }

        public String getNoncestr() {
            return noncestr;
        }

        public void setNoncestr(String noncestr) {
            this.noncestr = noncestr;
        }

        public int getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(int timestamp) {
            this.timestamp = timestamp;
        }

        public String getSign() {
            return sign;
        }

        public void setSign(String sign) {
            this.sign = sign;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }
    }
}
