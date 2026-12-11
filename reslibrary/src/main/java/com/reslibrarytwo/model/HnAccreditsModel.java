package com.reslibrarytwo.model;

import java.util.List;

public class HnAccreditsModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<AccreditBean> accredits;

        public List<AccreditBean> getAccredits() {
            return accredits;
        }

        public void setAccredits(List<AccreditBean> accredits) {
            this.accredits = accredits;
        }
    }

    public static class AccreditBean {
        private String name;
        private String category;
        private List<ItemBean> items;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public List<ItemBean> getItems() {
            return items;
        }

        public void setItems(List<ItemBean> items) {
            this.items = items;
        }
    }

    public static class ItemBean {
        private long accredit_id;
        private String name;
        private long expire_time;
        private String number;
        private String unit;

        public long getAccredit_id() {
            return accredit_id;
        }

        public void setAccredit_id(long accredit_id) {
            this.accredit_id = accredit_id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public long getExpire_time() {
            return expire_time;
        }

        public void setExpire_time(long expire_time) {
            this.expire_time = expire_time;
        }

        public String getNumber() {
            return number;
        }

        public void setNumber(String number) {
            this.number = number;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }
    }
}
