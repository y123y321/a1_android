package com.reslibrarytwo.model;

import java.util.ArrayList;
import java.util.List;

public class HnLiveRoomIncomeModel extends BaseResponseModel {


    /**
     * d : {"total_live_dot":0,"today_live_dot":0,"today_live_duration":0,"yesterday_live_dot":0,"yesterday_live_duration":0,"month_total_dot":149.995,"month_list":[{"date_timestamp":1618156800,"dot":"149.9950"}]}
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
         * total_live_dot : 0
         * today_live_dot : 0
         * today_live_duration : 0
         * yesterday_live_dot : 0
         * yesterday_live_duration : 0
         * month_total_dot : 149.995
         * month_list : [{"date_timestamp":1618156800,"dot":"149.9950"}]
         */

        private String total_live_dot;
        private String today_live_dot;
        private String today_live_duration;
        private String yesterday_live_dot;
        private String yesterday_live_duration;
        private String month_total_dot;
        private String year_month;
        private String online_day_number;
        private String accomplish_day_number;
        private List<MonthListBean> month_list;

        public String getOnline_day_number() {
            return online_day_number;
        }

        public void setOnline_day_number(String online_day_number) {
            this.online_day_number = online_day_number;
        }

        public String getAccomplish_day_number() {
            return accomplish_day_number;
        }

        public void setAccomplish_day_number(String accomplish_day_number) {
            this.accomplish_day_number = accomplish_day_number;
        }

        public String getYear_month() {
            return year_month;
        }

        public void setYear_month(String year_month) {
            this.year_month = year_month;
        }

        public String getTotal_live_dot() {
            return total_live_dot;
        }

        public void setTotal_live_dot(String total_live_dot) {
            this.total_live_dot = total_live_dot;
        }

        public String getToday_live_dot() {
            return today_live_dot;
        }

        public void setToday_live_dot(String today_live_dot) {
            this.today_live_dot = today_live_dot;
        }

        public String getToday_live_duration() {
            return today_live_duration;
        }

        public void setToday_live_duration(String today_live_duration) {
            this.today_live_duration = today_live_duration;
        }

        public String getYesterday_live_dot() {
            return yesterday_live_dot;
        }

        public void setYesterday_live_dot(String yesterday_live_dot) {
            this.yesterday_live_dot = yesterday_live_dot;
        }

        public String getYesterday_live_duration() {
            return yesterday_live_duration;
        }

        public void setYesterday_live_duration(String yesterday_live_duration) {
            this.yesterday_live_duration = yesterday_live_duration;
        }

        public String getMonth_total_dot() {
            return month_total_dot;
        }

        public void setMonth_total_dot(String month_total_dot) {
            this.month_total_dot = month_total_dot;
        }

        public List<MonthListBean> getMonth_list() {
            if (month_list == null){
                month_list = new ArrayList<>();
            }
            return month_list;
        }

        public void setMonth_list(List<MonthListBean> month_list) {
            this.month_list = month_list;
        }

        public static class MonthListBean {
            /**
             * date_timestamp : 1618156800
             * dot : 149.9950
             */

            private long date_timestamp;
            private String dot;

            public MonthListBean() { }

            public MonthListBean(long date_timestamp, String dot) {
                this.date_timestamp = date_timestamp;
                this.dot = dot;
            }

            public long getDate_timestamp() {
                return date_timestamp;
            }

            public void setDate_timestamp(long date_timestamp) {
                this.date_timestamp = date_timestamp;
            }

            public String getDot() {
                return dot;
            }

            public void setDot(String dot) {
                this.dot = dot;
            }
        }
    }
}
