package com.reslibrarytwo.model;

import java.util.List;

public class WithdrawAccountModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String account;
        private String real_name;
        private String account_phone;
        private List<WithdrawAccount> withdrawTypes;

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

        public String getReal_name() {
            return real_name;
        }

        public void setReal_name(String real_name) {
            this.real_name = real_name;
        }

        public String getAccount_phone() {
            return account_phone;
        }

        public void setAccount_phone(String account_phone) {
            this.account_phone = account_phone;
        }

        public List<WithdrawAccount> getWithdrawTypes() {
            return withdrawTypes;
        }

        public void setWithdrawTypes(List<WithdrawAccount> withdrawTypes) {
            this.withdrawTypes = withdrawTypes;
        }
    }

    public static class WithdrawAccount {
        private String id;
        private String name;
        private String des;
        private String recommended;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDes() {
            return des;
        }

        public void setDes(String des) {
            this.des = des;
        }

        public String getRecommended() {
            return recommended;
        }

        public void setRecommended(String recommended) {
            this.recommended = recommended;
        }
    }
}
