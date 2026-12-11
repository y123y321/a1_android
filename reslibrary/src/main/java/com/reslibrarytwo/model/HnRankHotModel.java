package com.reslibrarytwo.model;

import java.util.List;

public class HnRankHotModel {


    /**
     * d : {"rank_time":"14:00-15:00","list":[{"room_id":"106","room_name":"玩柚冰淇淋的房间","room_cover":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","room_category":"order","room_online_count":"1","room_hot_rank_total_value":2891946,"room_hot_rank_online_value":"2","live_status":"N","change_number":1},{"room_id":"112","room_name":"哟哟哟玩WOW","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20201118/1605680199752705.png","room_category":"normal","room_online_count":"4","room_hot_rank_total_value":8,"room_hot_rank_online_value":"8","live_status":"N","change_number":1},{"room_id":"166","room_name":"413的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_category":"normal","room_online_count":"2","room_hot_rank_total_value":4,"room_hot_rank_online_value":"4","live_status":"N","change_number":-2},{"room_id":"109","room_name":"丽水的鱼蛋粉的房间","room_cover":"","room_category":"normal","room_online_count":"1","room_hot_rank_total_value":2,"room_hot_rank_online_value":"2","live_status":"N","change_number":1}],"rule_href":"http://tiantongkeji.baiduux.com/h5/c7b4602c-68b3-71d1-257e-ba1514cc3696.html"}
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
         * rank_time : 14:00-15:00
         * list : [{"room_id":"106","room_name":"玩柚冰淇淋的房间","room_cover":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","room_category":"order","room_online_count":"1","room_hot_rank_total_value":2891946,"room_hot_rank_online_value":"2","live_status":"N","change_number":1},{"room_id":"112","room_name":"哟哟哟玩WOW","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20201118/1605680199752705.png","room_category":"normal","room_online_count":"4","room_hot_rank_total_value":8,"room_hot_rank_online_value":"8","live_status":"N","change_number":1},{"room_id":"166","room_name":"413的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_category":"normal","room_online_count":"2","room_hot_rank_total_value":4,"room_hot_rank_online_value":"4","live_status":"N","change_number":-2},{"room_id":"109","room_name":"丽水的鱼蛋粉的房间","room_cover":"","room_category":"normal","room_online_count":"1","room_hot_rank_total_value":2,"room_hot_rank_online_value":"2","live_status":"N","change_number":1}]
         * rule_href : http://tiantongkeji.baiduux.com/h5/c7b4602c-68b3-71d1-257e-ba1514cc3696.html
         */

        private String rank_time;
        private String rule_href;
        private List<ListBean> list;

        public String getRank_time() {
            return rank_time;
        }

        public void setRank_time(String rank_time) {
            this.rank_time = rank_time;
        }

        public String getRule_href() {
            return rule_href;
        }

        public void setRule_href(String rule_href) {
            this.rule_href = rule_href;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * room_id : 106
             * room_name : 玩柚冰淇淋的房间
             * room_cover : https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132
             * room_category : order
             * room_online_count : 1
             * room_hot_rank_total_value : 2891946
             * room_hot_rank_online_value : 2
             * live_status : N
             * change_number : 1
             */

            private String room_id;
            private String room_name;
            private String room_cover;
            private String room_category;
            private String room_online_count;
            private int room_hot_rank_total_value;
            private String room_hot_rank_online_value;
            private String live_status;
            private int change_number;

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_category() {
                return room_category;
            }

            public void setRoom_category(String room_category) {
                this.room_category = room_category;
            }

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public int getRoom_hot_rank_total_value() {
                return room_hot_rank_total_value;
            }

            public void setRoom_hot_rank_total_value(int room_hot_rank_total_value) {
                this.room_hot_rank_total_value = room_hot_rank_total_value;
            }

            public String getRoom_hot_rank_online_value() {
                return room_hot_rank_online_value;
            }

            public void setRoom_hot_rank_online_value(String room_hot_rank_online_value) {
                this.room_hot_rank_online_value = room_hot_rank_online_value;
            }

            public String getLive_status() {
                return live_status;
            }

            public void setLive_status(String live_status) {
                this.live_status = live_status;
            }

            public int getChange_number() {
                return change_number;
            }

            public void setChange_number(int change_number) {
                this.change_number = change_number;
            }
        }
    }
}
