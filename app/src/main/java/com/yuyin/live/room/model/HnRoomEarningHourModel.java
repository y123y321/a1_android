package com.yuyin.live.room.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRoomEarningHourModel extends BaseResponseModel {


    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private StatBean stat;
        private StatBean hour;
        private List<ListBean> list;

        public StatBean getHour() {
            return hour;
        }

        public void setHour(StatBean hour) {
            this.hour = hour;
        }

        public StatBean getStat() {
            return stat;
        }

        public void setStat(StatBean stat) {
            this.stat = stat;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class StatBean {
            private String room_stat_consume_coin;
            private String room_stat_enter_user_count;
            private String room_stat_new_consume_coin;
            private String room_stat_old_consume_coin;
            private String room_stat_new_user_count;
            private String room_stat_old_user_count;

            public String getRoom_stat_consume_coin() {
                return room_stat_consume_coin;
            }

            public void setRoom_stat_consume_coin(String room_stat_consume_coin) {
                this.room_stat_consume_coin = room_stat_consume_coin;
            }

            public String getRoom_stat_enter_user_count() {
                return room_stat_enter_user_count;
            }

            public void setRoom_stat_enter_user_count(String room_stat_enter_user_count) {
                this.room_stat_enter_user_count = room_stat_enter_user_count;
            }

            public String getRoom_stat_new_consume_coin() {
                return room_stat_new_consume_coin;
            }

            public void setRoom_stat_new_consume_coin(String room_stat_new_consume_coin) {
                this.room_stat_new_consume_coin = room_stat_new_consume_coin;
            }

            public String getRoom_stat_old_consume_coin() {
                return room_stat_old_consume_coin;
            }

            public void setRoom_stat_old_consume_coin(String room_stat_old_consume_coin) {
                this.room_stat_old_consume_coin = room_stat_old_consume_coin;
            }

            public String getRoom_stat_new_user_count() {
                return room_stat_new_user_count;
            }

            public void setRoom_stat_new_user_count(String room_stat_new_user_count) {
                this.room_stat_new_user_count = room_stat_new_user_count;
            }

            public String getRoom_stat_old_user_count() {
                return room_stat_old_user_count;
            }

            public void setRoom_stat_old_user_count(String room_stat_old_user_count) {
                this.room_stat_old_user_count = room_stat_old_user_count;
            }
        }

        public static class ListBean {
            private String room_stat_time;
            private String room_stat_consume_coin;
            private String room_stat_enter_user_count;
            private String room_stat_new_consume_coin;
            private String room_stat_old_consume_coin;
            private String room_stat_new_user_count;
            private String room_stat_old_user_count;

            public String getRoom_stat_time() {
                return room_stat_time;
            }

            public void setRoom_stat_time(String room_stat_time) {
                this.room_stat_time = room_stat_time;
            }

            public String getRoom_stat_consume_coin() {
                return room_stat_consume_coin;
            }

            public void setRoom_stat_consume_coin(String room_stat_consume_coin) {
                this.room_stat_consume_coin = room_stat_consume_coin;
            }

            public String getRoom_stat_enter_user_count() {
                return room_stat_enter_user_count;
            }

            public void setRoom_stat_enter_user_count(String room_stat_enter_user_count) {
                this.room_stat_enter_user_count = room_stat_enter_user_count;
            }

            public String getRoom_stat_new_consume_coin() {
                return room_stat_new_consume_coin;
            }

            public void setRoom_stat_new_consume_coin(String room_stat_new_consume_coin) {
                this.room_stat_new_consume_coin = room_stat_new_consume_coin;
            }

            public String getRoom_stat_old_consume_coin() {
                return room_stat_old_consume_coin;
            }

            public void setRoom_stat_old_consume_coin(String room_stat_old_consume_coin) {
                this.room_stat_old_consume_coin = room_stat_old_consume_coin;
            }

            public String getRoom_stat_new_user_count() {
                return room_stat_new_user_count;
            }

            public void setRoom_stat_new_user_count(String room_stat_new_user_count) {
                this.room_stat_new_user_count = room_stat_new_user_count;
            }

            public String getRoom_stat_old_user_count() {
                return room_stat_old_user_count;
            }

            public void setRoom_stat_old_user_count(String room_stat_old_user_count) {
                this.room_stat_old_user_count = room_stat_old_user_count;
            }
        }
    }
}
