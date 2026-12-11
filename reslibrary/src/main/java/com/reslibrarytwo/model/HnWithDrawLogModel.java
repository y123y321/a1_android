package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnWithDrawLogModel extends BaseResponseModel {

    /**
     * d : {"list":[{"consume":"50.0000","user_realname":"黄智","money":"48.00","category":"dot","user_withdraw_account":"372962671@qq.com","status":"Y","remark":"通过","create_time":"1539750178","check_time":"1539750298"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * consume : 50.0000
             * user_realname : 黄智
             * money : 48.00
             * category : dot
             * user_withdraw_account : 372962671@qq.com
             * status : Y
             * remark : 通过
             * create_time : 1539750178
             * check_time : 1539750298
             */

            private String consume;
            private String user_realname;
            private String money;
            private String service_charge;
            private String category;
            private String user_withdraw_account;
            private String status;
            private String detail;
            private String remark;
            private String create_time;
            private String check_time;
            private String account_category_name;
            private String cardNo;
            private String account_category;


            public String getService_charge() {
                return service_charge;
            }

            public void setService_charge(String service_charge) {
                this.service_charge = service_charge;
            }

            public String getDetail() {
                return detail;
            }

            public void setDetail(String detail) {
                this.detail = detail;
            }

            public String getConsume() {
                return consume;
            }

            public void setConsume(String consume) {
                this.consume = consume;
            }

            public String getUser_realname() {
                return user_realname;
            }

            public void setUser_realname(String user_realname) {
                this.user_realname = user_realname;
            }

            public String getMoney() {
                return money;
            }

            public void setMoney(String money) {
                this.money = money;
            }

            public String getCategory() {
                return category;
            }

            public void setCategory(String category) {
                this.category = category;
            }

            public String getUser_withdraw_account() {
                return user_withdraw_account;
            }

            public void setUser_withdraw_account(String user_withdraw_account) {
                this.user_withdraw_account = user_withdraw_account;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getRemark() {
                return remark;
            }

            public void setRemark(String remark) {
                this.remark = remark;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getCheck_time() {
                return check_time;
            }

            public void setCheck_time(String check_time) {
                this.check_time = check_time;
            }

            public String getAccount_category_name() {
                return account_category_name;
            }

            public void setAccount_category_name(String account_category_name) {
                this.account_category_name = account_category_name;
            }

            public String getCardNo() {
                return cardNo;
            }

            public void setCardNo(String cardNo) {
                this.cardNo = cardNo;
            }

            public String getAccount_category() {
                return account_category;
            }

            public void setAccount_category(String account_category) {
                this.account_category = account_category;
            }
        }
    }
}
