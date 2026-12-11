package com.reslibrarytwo.model;

import java.util.List;

public class CapsuleToysHistoryModel extends BaseResponseModel {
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
    }

    public static class ListBean {
        private String category;
        private String show_time;
        private List<CapsuleToysPlayResult.RewardBean> capsule_toys_start_result;

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getShow_time() {
            return show_time;
        }

        public void setShow_time(String show_time) {
            this.show_time = show_time;
        }

        public List<CapsuleToysPlayResult.RewardBean> getCapsule_toys_start_result() {
            return capsule_toys_start_result;
        }

        public void setCapsule_toys_start_result(List<CapsuleToysPlayResult.RewardBean> capsule_toys_start_result) {
            this.capsule_toys_start_result = capsule_toys_start_result;
        }
    }
}
