package com.yuyin.live.room.game.nugget.model;

public class HnNuggetChangeModel {


    /**
     * type : mining_change
     * msg : 矿池变更
     * data : {"mining_value_config":"1000","mining_change":"N","mining_progress":641,"mining_flg":"mining_dream"}
     */

    private String type;
    private String msg;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * mining_value_config : 1000
         * mining_change : N
         * mining_progress : 641
         * mining_flg : mining_dream
         */

        private String mining_value_config;
        private String mining_change;
        private int mining_progress;
        private String mining_flg;

        public String getMining_value_config() {
            return mining_value_config;
        }

        public void setMining_value_config(String mining_value_config) {
            this.mining_value_config = mining_value_config;
        }

        public String getMining_change() {
            return mining_change;
        }

        public void setMining_change(String mining_change) {
            this.mining_change = mining_change;
        }

        public int getMining_progress() {
            return mining_progress;
        }

        public void setMining_progress(int mining_progress) {
            this.mining_progress = mining_progress;
        }

        public String getMining_flg() {
            return mining_flg;
        }

        public void setMining_flg(String mining_flg) {
            this.mining_flg = mining_flg;
        }
    }
}
