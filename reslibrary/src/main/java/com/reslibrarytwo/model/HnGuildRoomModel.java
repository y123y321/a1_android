package com.reslibrarytwo.model;

import java.util.List;

public class HnGuildRoomModel extends BaseResponseModel {


    /**
     * d : {"room_name":"丽水的鱼蛋粉的房间","room_number":"55555","room_week_coin":0,"room_last_week_coin":0,"room_days_coin_list":[{"stat_date":"2022-01-17","stat_coin":0},{"stat_date":"2022-01-11","stat_coin":1},{"stat_date":"2022-01-10","stat_coin":2},{"stat_date":"2022-01-07","stat_coin":3},{"stat_date":"2021-12-28","stat_coin":4},{"stat_date":"2021-12-27","stat_coin":5},{"stat_date":"2021-12-24","stat_coin":6},{"stat_date":"2021-12-23","stat_coin":7},{"stat_date":"2021-12-22","stat_coin":8},{"stat_date":"2021-12-21","stat_coin":9},{"stat_date":"2021-12-20","stat_coin":10},{"stat_date":"2021-12-17","stat_coin":11},{"stat_date":"2021-12-16","stat_coin":12},{"stat_date":"2021-12-15","stat_coin":13},{"stat_date":"2021-12-14","stat_coin":14},{"stat_date":"2021-12-13","stat_coin":15},{"stat_date":"2021-12-09","stat_coin":16},{"stat_date":"2021-12-08","stat_coin":17},{"stat_date":"2021-12-07","stat_coin":18},{"stat_date":"2021-12-06","stat_coin":19},{"stat_date":"2021-12-02","stat_coin":20},{"stat_date":"2021-11-30","stat_coin":21},{"stat_date":"2021-11-29","stat_coin":22},{"stat_date":"2021-11-26","stat_coin":23},{"stat_date":"2021-11-24","stat_coin":24},{"stat_date":"2021-11-23","stat_coin":25},{"stat_date":"2021-11-22","stat_coin":26},{"stat_date":"2021-11-18","stat_coin":27},{"stat_date":"2021-11-17","stat_coin":28},{"stat_date":"2021-11-15","stat_coin":29},{"stat_date":"2021-11-12","stat_coin":30},{"stat_date":"2021-11-11","stat_coin":31},{"stat_date":"2021-11-10","stat_coin":32},{"stat_date":"2021-11-09","stat_coin":33},{"stat_date":"2021-11-08","stat_coin":34},{"stat_date":"2021-11-05","stat_coin":35},{"stat_date":"2021-11-04","stat_coin":36},{"stat_date":"2021-11-03","stat_coin":37},{"stat_date":"2021-11-02","stat_coin":38},{"stat_date":"2021-11-01","stat_coin":39},{"stat_date":"2021-10-29","stat_coin":40},{"stat_date":"2021-10-28","stat_coin":41},{"stat_date":"2021-10-27","stat_coin":42},{"stat_date":"2021-10-26","stat_coin":43},{"stat_date":"2021-10-25","stat_coin":44},{"stat_date":"2021-10-22","stat_coin":45},{"stat_date":"2021-10-14","stat_coin":46},{"stat_date":"2021-10-11","stat_coin":47},{"stat_date":"2021-10-09","stat_coin":48},{"stat_date":"2021-10-08","stat_coin":49},{"stat_date":"2021-09-30","stat_coin":50},{"stat_date":"2021-09-29","stat_coin":51},{"stat_date":"2021-09-26","stat_coin":52},{"stat_date":"2021-09-24","stat_coin":53},{"stat_date":"2021-09-22","stat_coin":54},{"stat_date":"2021-09-18","stat_coin":55},{"stat_date":"2021-09-17","stat_coin":56},{"stat_date":"2021-09-16","stat_coin":57},{"stat_date":"2021-09-15","stat_coin":58},{"stat_date":"2021-09-14","stat_coin":59},{"stat_date":"2021-09-13","stat_coin":60},{"stat_date":"2021-09-10","stat_coin":61},{"stat_date":"2021-09-09","stat_coin":62},{"stat_date":"2021-09-08","stat_coin":63},{"stat_date":"2021-09-07","stat_coin":64},{"stat_date":"2021-09-06","stat_coin":65},{"stat_date":"2021-09-03","stat_coin":66},{"stat_date":"2021-09-02","stat_coin":67},{"stat_date":"2021-08-31","stat_coin":68},{"stat_date":"2021-08-30","stat_coin":69},{"stat_date":"2021-08-26","stat_coin":70},{"stat_date":"2021-08-24","stat_coin":71},{"stat_date":"2021-08-23","stat_coin":72},{"stat_date":"2021-08-20","stat_coin":73},{"stat_date":"2021-08-19","stat_coin":74},{"stat_date":"2021-08-18","stat_coin":75},{"stat_date":"2021-08-17","stat_coin":76},{"stat_date":"2021-08-12","stat_coin":77},{"stat_date":"2021-08-11","stat_coin":78},{"stat_date":"2021-08-10","stat_coin":79},{"stat_date":"2021-08-09","stat_coin":80},{"stat_date":"2021-08-06","stat_coin":81},{"stat_date":"2021-08-05","stat_coin":82},{"stat_date":"2021-08-03","stat_coin":83},{"stat_date":"2021-07-30","stat_coin":84},{"stat_date":"2021-07-29","stat_coin":85},{"stat_date":"2021-07-28","stat_coin":86},{"stat_date":"2021-07-27","stat_coin":87},{"stat_date":"2021-07-26","stat_coin":88},{"stat_date":"2021-07-22","stat_coin":89},{"stat_date":"2021-07-21","stat_coin":90},{"stat_date":"2021-07-20","stat_coin":91},{"stat_date":"2021-07-19","stat_coin":92},{"stat_date":"2021-07-18","stat_coin":93},{"stat_date":"2021-07-16","stat_coin":94},{"stat_date":"2021-07-15","stat_coin":95},{"stat_date":"2021-07-13","stat_coin":96},{"stat_date":"2021-07-12","stat_coin":97},{"stat_date":"2021-07-09","stat_coin":98},{"stat_date":"2021-07-08","stat_coin":99},{"stat_date":"2021-07-07","stat_coin":100}]}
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
         * room_name : 丽水的鱼蛋粉的房间
         * room_number : 55555
         * room_week_coin : 0
         * room_last_week_coin : 0
         * room_days_coin_list : [{"stat_date":"2022-01-17","stat_coin":0},{"stat_date":"2022-01-11","stat_coin":1},{"stat_date":"2022-01-10","stat_coin":2},{"stat_date":"2022-01-07","stat_coin":3},{"stat_date":"2021-12-28","stat_coin":4},{"stat_date":"2021-12-27","stat_coin":5},{"stat_date":"2021-12-24","stat_coin":6},{"stat_date":"2021-12-23","stat_coin":7},{"stat_date":"2021-12-22","stat_coin":8},{"stat_date":"2021-12-21","stat_coin":9},{"stat_date":"2021-12-20","stat_coin":10},{"stat_date":"2021-12-17","stat_coin":11},{"stat_date":"2021-12-16","stat_coin":12},{"stat_date":"2021-12-15","stat_coin":13},{"stat_date":"2021-12-14","stat_coin":14},{"stat_date":"2021-12-13","stat_coin":15},{"stat_date":"2021-12-09","stat_coin":16},{"stat_date":"2021-12-08","stat_coin":17},{"stat_date":"2021-12-07","stat_coin":18},{"stat_date":"2021-12-06","stat_coin":19},{"stat_date":"2021-12-02","stat_coin":20},{"stat_date":"2021-11-30","stat_coin":21},{"stat_date":"2021-11-29","stat_coin":22},{"stat_date":"2021-11-26","stat_coin":23},{"stat_date":"2021-11-24","stat_coin":24},{"stat_date":"2021-11-23","stat_coin":25},{"stat_date":"2021-11-22","stat_coin":26},{"stat_date":"2021-11-18","stat_coin":27},{"stat_date":"2021-11-17","stat_coin":28},{"stat_date":"2021-11-15","stat_coin":29},{"stat_date":"2021-11-12","stat_coin":30},{"stat_date":"2021-11-11","stat_coin":31},{"stat_date":"2021-11-10","stat_coin":32},{"stat_date":"2021-11-09","stat_coin":33},{"stat_date":"2021-11-08","stat_coin":34},{"stat_date":"2021-11-05","stat_coin":35},{"stat_date":"2021-11-04","stat_coin":36},{"stat_date":"2021-11-03","stat_coin":37},{"stat_date":"2021-11-02","stat_coin":38},{"stat_date":"2021-11-01","stat_coin":39},{"stat_date":"2021-10-29","stat_coin":40},{"stat_date":"2021-10-28","stat_coin":41},{"stat_date":"2021-10-27","stat_coin":42},{"stat_date":"2021-10-26","stat_coin":43},{"stat_date":"2021-10-25","stat_coin":44},{"stat_date":"2021-10-22","stat_coin":45},{"stat_date":"2021-10-14","stat_coin":46},{"stat_date":"2021-10-11","stat_coin":47},{"stat_date":"2021-10-09","stat_coin":48},{"stat_date":"2021-10-08","stat_coin":49},{"stat_date":"2021-09-30","stat_coin":50},{"stat_date":"2021-09-29","stat_coin":51},{"stat_date":"2021-09-26","stat_coin":52},{"stat_date":"2021-09-24","stat_coin":53},{"stat_date":"2021-09-22","stat_coin":54},{"stat_date":"2021-09-18","stat_coin":55},{"stat_date":"2021-09-17","stat_coin":56},{"stat_date":"2021-09-16","stat_coin":57},{"stat_date":"2021-09-15","stat_coin":58},{"stat_date":"2021-09-14","stat_coin":59},{"stat_date":"2021-09-13","stat_coin":60},{"stat_date":"2021-09-10","stat_coin":61},{"stat_date":"2021-09-09","stat_coin":62},{"stat_date":"2021-09-08","stat_coin":63},{"stat_date":"2021-09-07","stat_coin":64},{"stat_date":"2021-09-06","stat_coin":65},{"stat_date":"2021-09-03","stat_coin":66},{"stat_date":"2021-09-02","stat_coin":67},{"stat_date":"2021-08-31","stat_coin":68},{"stat_date":"2021-08-30","stat_coin":69},{"stat_date":"2021-08-26","stat_coin":70},{"stat_date":"2021-08-24","stat_coin":71},{"stat_date":"2021-08-23","stat_coin":72},{"stat_date":"2021-08-20","stat_coin":73},{"stat_date":"2021-08-19","stat_coin":74},{"stat_date":"2021-08-18","stat_coin":75},{"stat_date":"2021-08-17","stat_coin":76},{"stat_date":"2021-08-12","stat_coin":77},{"stat_date":"2021-08-11","stat_coin":78},{"stat_date":"2021-08-10","stat_coin":79},{"stat_date":"2021-08-09","stat_coin":80},{"stat_date":"2021-08-06","stat_coin":81},{"stat_date":"2021-08-05","stat_coin":82},{"stat_date":"2021-08-03","stat_coin":83},{"stat_date":"2021-07-30","stat_coin":84},{"stat_date":"2021-07-29","stat_coin":85},{"stat_date":"2021-07-28","stat_coin":86},{"stat_date":"2021-07-27","stat_coin":87},{"stat_date":"2021-07-26","stat_coin":88},{"stat_date":"2021-07-22","stat_coin":89},{"stat_date":"2021-07-21","stat_coin":90},{"stat_date":"2021-07-20","stat_coin":91},{"stat_date":"2021-07-19","stat_coin":92},{"stat_date":"2021-07-18","stat_coin":93},{"stat_date":"2021-07-16","stat_coin":94},{"stat_date":"2021-07-15","stat_coin":95},{"stat_date":"2021-07-13","stat_coin":96},{"stat_date":"2021-07-12","stat_coin":97},{"stat_date":"2021-07-09","stat_coin":98},{"stat_date":"2021-07-08","stat_coin":99},{"stat_date":"2021-07-07","stat_coin":100}]
         */

        private String room_name;
        private String room_number;
        private String room_week_coin;
        private String room_last_week_coin;
        private String cattle_last_week_coin;
        private String cattle_week_coin;


        public String getCattle_last_week_coin() {
            return cattle_last_week_coin;
        }

        public void setCattle_last_week_coin(String cattle_last_week_coin) {
            this.cattle_last_week_coin = cattle_last_week_coin;
        }

        public String getCattle_week_coin() {
            return cattle_week_coin;
        }

        public void setCattle_week_coin(String cattle_week_coin) {
            this.cattle_week_coin = cattle_week_coin;
        }

        private List<RoomDaysCoinListBean> room_days_coin_list;

        public String getRoom_name() {
            return room_name;
        }

        public void setRoom_name(String room_name) {
            this.room_name = room_name;
        }

        public String getRoom_number() {
            return room_number;
        }

        public void setRoom_number(String room_number) {
            this.room_number = room_number;
        }

        public String getRoom_week_coin() {
            return room_week_coin;
        }

        public void setRoom_week_coin(String room_week_coin) {
            this.room_week_coin = room_week_coin;
        }

        public String getRoom_last_week_coin() {
            return room_last_week_coin;
        }

        public void setRoom_last_week_coin(String room_last_week_coin) {
            this.room_last_week_coin = room_last_week_coin;
        }

        public List<RoomDaysCoinListBean> getRoom_days_coin_list() {
            return room_days_coin_list;
        }

        public void setRoom_days_coin_list(List<RoomDaysCoinListBean> room_days_coin_list) {
            this.room_days_coin_list = room_days_coin_list;
        }

        public static class RoomDaysCoinListBean {
            /**
             * stat_date : 2022-01-17
             * stat_coin : 0
             */

            private String stat_date;
            private String stat_coin;

            public String getStat_date() {
                return stat_date;
            }

            public void setStat_date(String stat_date) {
                this.stat_date = stat_date;
            }

            public String getStat_coin() {
                return stat_coin;
            }

            public void setStat_coin(String stat_coin) {
                this.stat_coin = stat_coin;
            }
        }
    }
}
