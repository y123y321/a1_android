package com.reslibrarytwo.model;

/**
 */

public class HnAboutUsModel extends BaseResponseModel {


    /**
     * d : {"slogan":"sloganslogansloganslogan","service_phone":"17603031266","service_qq":"1232121221","service_wechat":"1232121221","service_email":"1232121221@qq.com","qrcode_image":"12321.png","qrcode_remark":"xxxx公众号","copyright_first":"Copyright © 2019 Sweet Talk","copyright_second":"深圳市玩柚网络科技有限公司 版权所有"}
     * t : 1534911421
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
         * slogan : sloganslogansloganslogan
         * service_phone : 17603031266
         * service_qq : 1232121221
         * service_wechat : 1232121221
         * service_email : 1232121221@qq.com
         * qrcode_image : 12321.png
         * qrcode_remark : xxxx公众号
         * copyright_first : Copyright © 2019 Sweet Talk
         * copyright_second : 深圳市玩柚网络科技有限公司 版权所有
         */

        private String slogan;
        private String service_phone;
        private String service_qq;
        private String service_wechat;
        private String service_email;
        private String qrcode_image;
        private String qrcode_remark;
        private String copyright_first;
        private String copyright_second;

        public String getSlogan() {
            return slogan;
        }

        public void setSlogan(String slogan) {
            this.slogan = slogan;
        }

        public String getService_phone() {
            return service_phone;
        }

        public void setService_phone(String service_phone) {
            this.service_phone = service_phone;
        }

        public String getService_qq() {
            return service_qq;
        }

        public void setService_qq(String service_qq) {
            this.service_qq = service_qq;
        }

        public String getService_wechat() {
            return service_wechat;
        }

        public void setService_wechat(String service_wechat) {
            this.service_wechat = service_wechat;
        }

        public String getService_email() {
            return service_email;
        }

        public void setService_email(String service_email) {
            this.service_email = service_email;
        }

        public String getQrcode_image() {
            return qrcode_image;
        }

        public void setQrcode_image(String qrcode_image) {
            this.qrcode_image = qrcode_image;
        }

        public String getQrcode_remark() {
            return qrcode_remark;
        }

        public void setQrcode_remark(String qrcode_remark) {
            this.qrcode_remark = qrcode_remark;
        }

        public String getCopyright_first() {
            return copyright_first;
        }

        public void setCopyright_first(String copyright_first) {
            this.copyright_first = copyright_first;
        }

        public String getCopyright_second() {
            return copyright_second;
        }

        public void setCopyright_second(String copyright_second) {
            this.copyright_second = copyright_second;
        }
    }
}
