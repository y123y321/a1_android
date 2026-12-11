package com.reslibrarytwo.model;

import java.util.List;

public class HnMallPersonalityNewModel extends BaseResponseModel {


    /**
     * d : {"list":[{"ornament_id":"587","ornament_name":"炫彩琉晶（红）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234870912871.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234878520603.png","ornament_effective_day":"7","ornament_sale_coin":"1999","ornament_sale_score":"0","ornament_9patch":"","ornament_buy_category":"coin","ornament_get_desc":"","bobble_gif_list":{}},{"ornament_id":"586","ornament_name":"一路繁花","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191127/1574845048367569.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191127/1574845211887126.gif","ornament_effective_day":"7","ornament_sale_coin":"2999","ornament_sale_score":"0","ornament_9patch":"","ornament_buy_category":"coin","ornament_get_desc":"","bobble_gif_list":{}},{"ornament_id":"585","ornament_name":"猫咪太空罩","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20201116/1605508693190323.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20201116/1605508694153294.png","ornament_effective_day":"7","ornament_sale_coin":"3999","ornament_sale_score":"0","ornament_9patch":"","ornament_buy_category":"coin","ornament_get_desc":"","bobble_gif_list":{}}]}
     */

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
            /**
             * ornament_id : 587
             * ornament_name : 炫彩琉晶（红）
             * ornament_static_img : https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234870912871.jpg
             * ornament_source : https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234878520603.png
             * ornament_effective_day : 7
             * ornament_sale_coin : 1999
             * ornament_sale_score : 0
             * ornament_9patch :
             * ornament_buy_category : coin
             * ornament_get_desc :
             * bobble_gif_list : {}
             */

            private String ornament_id;
            private String ornament_name;
            private String ornament_static_img;
            private String ornament_source;
            private String ornament_effective_day;
            private String ornament_sale_coin;
            private String ornament_sale_score;
            private String ornament_9patch;
            private String ornament_buy_category;
            private String ornament_get_desc;
            private BobbleGifListBean bobble_gif_list;

            public String getOrnament_id() {
                return ornament_id;
            }

            public void setOrnament_id(String ornament_id) {
                this.ornament_id = ornament_id;
            }

            public String getOrnament_name() {
                return ornament_name;
            }

            public void setOrnament_name(String ornament_name) {
                this.ornament_name = ornament_name;
            }

            public String getOrnament_static_img() {
                return ornament_static_img;
            }

            public void setOrnament_static_img(String ornament_static_img) {
                this.ornament_static_img = ornament_static_img;
            }

            public String getOrnament_source() {
                return ornament_source;
            }

            public void setOrnament_source(String ornament_source) {
                this.ornament_source = ornament_source;
            }

            public String getOrnament_effective_day() {
                return ornament_effective_day;
            }

            public void setOrnament_effective_day(String ornament_effective_day) {
                this.ornament_effective_day = ornament_effective_day;
            }

            public String getOrnament_sale_coin() {
                return ornament_sale_coin;
            }

            public void setOrnament_sale_coin(String ornament_sale_coin) {
                this.ornament_sale_coin = ornament_sale_coin;
            }

            public String getOrnament_sale_score() {
                return ornament_sale_score;
            }

            public void setOrnament_sale_score(String ornament_sale_score) {
                this.ornament_sale_score = ornament_sale_score;
            }

            public String getOrnament_9patch() {
                return ornament_9patch;
            }

            public void setOrnament_9patch(String ornament_9patch) {
                this.ornament_9patch = ornament_9patch;
            }

            public String getOrnament_buy_category() {
                return ornament_buy_category;
            }

            public void setOrnament_buy_category(String ornament_buy_category) {
                this.ornament_buy_category = ornament_buy_category;
            }

            public String getOrnament_get_desc() {
                return ornament_get_desc;
            }

            public void setOrnament_get_desc(String ornament_get_desc) {
                this.ornament_get_desc = ornament_get_desc;
            }

            public BobbleGifListBean getBobble_gif_list() {
                return bobble_gif_list;
            }

            public void setBobble_gif_list(BobbleGifListBean bobble_gif_list) {
                this.bobble_gif_list = bobble_gif_list;
            }

            public static class BobbleGifListBean {
            }
        }
    }
}
