package com.reslibrarytwo.model;

public class HnRealNameAliMsgModel extends BaseResponseModel{


    /**
     * d : {"result":"https://openapi.alipay.com/gateway.do?alipay_root_cert_sn=687b59193f3f462dd5336e5abf83c5d8_02941eef3187dddf3d3b83462e1dfcf6&alipay_sdk=alipay-sdk-php-2020-04-15&app_cert_sn=e9bbb58d0674d7644b38eb6ca9cc90d2&app_id=2019073066014394&biz_content=%7B%22certify_id%22%3A%2297c8d50aed2133df658749b606ccc8e4%22%7D&charset=UTF-8&format=json&method=alipay.user.certify.open.certify&sign=PF%2FEjGnx5AcswlD%2BCW4vAIr0ClgstSVZZch06O1XoIXeHk0DbO2EHIK38F3WefEe9vlBOH4KEe3RyxtSBnw2rlid8BTxWYR25lctCakqSDTS98xGy2jJN7JBAhSR%2FySGjIVPfv8Gzw5Y2lklTtHPsIez04Il1tNd9dYyCxU57q%2BY5ZSJ8TafYocTBesuZm6aO7G26n95tRSOMyrQvyB7HeQMsoqwrKYFKnDY9KxpwB96sheAJEsv%2FDl%2B69h27Hb0gRio2dmBkHrxDzjS0FA7I7lF8i4q5%2BRWqPnC5rleE4PEN3v1b5HWEuzwG1bR1yIbzdMI1PE9wDbuqnPN55APsg%3D%3D&sign_type=RSA2&timestamp=2020-11-17+20%3A39%3A09&version=1.0","certify_id":"97c8d50aed2133df658749b606ccc8e4","order_id":"111"}
     * r : 477.56695747375ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private String   check_flg;
        private String target_url;
        private String certify_id;
        private String order_id;

        public String getCheck_flg() {
            return check_flg;
        }

        public void setCheck_flg(String check_flg) {
            this.check_flg = check_flg;
        }

        public String getTarget_url() {
            return target_url;
        }

        public void setTarget_url(String target_url) {
            this.target_url = target_url;
        }

        public String getCertify_id() {
            return certify_id;
        }

        public void setCertify_id(String certify_id) {
            this.certify_id = certify_id;
        }

        public String getOrder_id() {
            return order_id;
        }

        public void setOrder_id(String order_id) {
            this.order_id = order_id;
        }
    }
}
