package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

public class HnBonusLogModel extends BaseResponseModel {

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
            private String log_id;
            private String id;
            private String target_user_id;
            private String target_user_number;
            private String target_user_nickname;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String number;
            private String dot;
            private String amount;
            private String category_id;
            private String category_name;
            private String user_bonus_category_id;
            private String user_bonus_category_name;
            private String bonus_category_name;
            private String create_time;
            private String update_time;
            private String status;
            private String status_name;
            private String status_text;
            private String remark;

            private String organization_name;

            public String getOrganization_name() {
                return organization_name;
            }

            public void setOrganization_name(String organization_name) {
                this.organization_name = organization_name;
            }

            public String getLog_id() {
                return TextUtils.isEmpty(log_id) ? id : log_id;
            }

            public void setLog_id(String log_id) {
                this.log_id = log_id;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getTarget_user_id() {
                return target_user_id;
            }

            public void setTarget_user_id(String target_user_id) {
                this.target_user_id = target_user_id;
            }

            public String getTarget_user_number() {
                return target_user_number;
            }

            public void setTarget_user_number(String target_user_number) {
                this.target_user_number = target_user_number;
            }

            public String getTarget_user_nickname() {
                return target_user_nickname;
            }

            public void setTarget_user_nickname(String target_user_nickname) {
                this.target_user_nickname = target_user_nickname;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getNumber() {
                return number;
            }

            public void setNumber(String number) {
                this.number = number;
            }

            public String getDot() {
                return dot;
            }

            public void setDot(String dot) {
                this.dot = dot;
            }

            public String getAmount() {
                return amount;
            }

            public void setAmount(String amount) {
                this.amount = amount;
            }

            public String getCategory_id() {
                return category_id;
            }

            public void setCategory_id(String category_id) {
                this.category_id = category_id;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
            }

            public String getUser_bonus_category_id() {
                return user_bonus_category_id;
            }

            public void setUser_bonus_category_id(String user_bonus_category_id) {
                this.user_bonus_category_id = user_bonus_category_id;
            }

            public String getUser_bonus_category_name() {
                return user_bonus_category_name;
            }

            public void setUser_bonus_category_name(String user_bonus_category_name) {
                this.user_bonus_category_name = user_bonus_category_name;
            }

            public String getBonus_category_name() {
                return bonus_category_name;
            }

            public void setBonus_category_name(String bonus_category_name) {
                this.bonus_category_name = bonus_category_name;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getUpdate_time() {
                return update_time;
            }

            public void setUpdate_time(String update_time) {
                this.update_time = update_time;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getStatus_name() {
                return status_name;
            }

            public void setStatus_name(String status_name) {
                this.status_name = status_name;
            }

            public String getStatus_text() {
                return status_text;
            }

            public void setStatus_text(String status_text) {
                this.status_text = status_text;
            }

            public String getRemark() {
                return remark;
            }

            public void setRemark(String remark) {
                this.remark = remark;
            }

            public String getShowUserName() {
                if (!TextUtils.isEmpty(target_user_nickname)) return target_user_nickname;
                if (!TextUtils.isEmpty(user_nickname)) return user_nickname;
                if (!TextUtils.isEmpty(target_user_number)) return target_user_number;
                if (!TextUtils.isEmpty(user_number)) return user_number;
                if (!TextUtils.isEmpty(target_user_id)) return target_user_id;
                if (!TextUtils.isEmpty(user_id)) return user_id;
                return "未知用户";
            }

            public String getShowUserId() {
                if (!TextUtils.isEmpty(target_user_number)) return "主播ID：" + target_user_number;
                if (!TextUtils.isEmpty(target_user_id)) return "用户ID：" + target_user_id;
                if (!TextUtils.isEmpty(user_number)) return "主播ID：" + user_number;
                if (!TextUtils.isEmpty(user_id)) return "用户ID：" + user_id;
                return "";
            }

            public String getShowNumber() {
                if (!TextUtils.isEmpty(number)) return number;
                if (!TextUtils.isEmpty(dot)) return dot;
                if (!TextUtils.isEmpty(amount)) return amount;
                return "0";
            }

            public String getShowCategoryName() {
                if (!TextUtils.isEmpty(category_name)) return category_name;
                if (!TextUtils.isEmpty(user_bonus_category_name)) return user_bonus_category_name;
                if (!TextUtils.isEmpty(bonus_category_name)) return bonus_category_name;
                return "发放金币";
            }

            public String getShowTime() {
                return TextUtils.isEmpty(create_time) ? update_time : create_time;
            }

            public String getShowStatus() {
                if (!TextUtils.isEmpty(status_text)) return status_text;
                if (!TextUtils.isEmpty(status_name)) return status_name;
                return status;
            }
        }
    }
}
