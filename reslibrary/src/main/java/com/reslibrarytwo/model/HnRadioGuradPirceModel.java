package com.reslibrarytwo.model;

/**
 */

public class HnRadioGuradPirceModel extends BaseResponseModel {

    /**
     * d : {"radio_room_guard_gold_price":"52000","radio_room_guard_silver_price":"5200","radio_room_guard_bronze_price":"520"}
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
         * radio_room_guard_gold_price : 52000
         * radio_room_guard_silver_price : 5200
         * radio_room_guard_bronze_price : 520
         */

        private String radio_room_guard_gold_price;
        private String radio_room_guard_silver_price;
        private String radio_room_guard_bronze_price;
        private String radio_room_guard_gold_single_day;
        private String radio_room_guard_silver_single_day;
        private String radio_room_guard_bronze_single_day;


        public String getRadio_room_guard_gold_single_day() {
            return radio_room_guard_gold_single_day;
        }

        public void setRadio_room_guard_gold_single_day(String radio_room_guard_gold_single_day) {
            this.radio_room_guard_gold_single_day = radio_room_guard_gold_single_day;
        }

        public String getRadio_room_guard_silver_single_day() {
            return radio_room_guard_silver_single_day;
        }

        public void setRadio_room_guard_silver_single_day(String radio_room_guard_silver_single_day) {
            this.radio_room_guard_silver_single_day = radio_room_guard_silver_single_day;
        }

        public String getRadio_room_guard_bronze_single_day() {
            return radio_room_guard_bronze_single_day;
        }

        public void setRadio_room_guard_bronze_single_day(String radio_room_guard_bronze_single_day) {
            this.radio_room_guard_bronze_single_day = radio_room_guard_bronze_single_day;
        }

        public String getRadio_room_guard_gold_price() {
            return radio_room_guard_gold_price;
        }

        public void setRadio_room_guard_gold_price(String radio_room_guard_gold_price) {
            this.radio_room_guard_gold_price = radio_room_guard_gold_price;
        }

        public String getRadio_room_guard_silver_price() {
            return radio_room_guard_silver_price;
        }

        public void setRadio_room_guard_silver_price(String radio_room_guard_silver_price) {
            this.radio_room_guard_silver_price = radio_room_guard_silver_price;
        }

        public String getRadio_room_guard_bronze_price() {
            return radio_room_guard_bronze_price;
        }

        public void setRadio_room_guard_bronze_price(String radio_room_guard_bronze_price) {
            this.radio_room_guard_bronze_price = radio_room_guard_bronze_price;
        }
    }
}
